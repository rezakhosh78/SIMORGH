package main

import (
	"crypto/ed25519"
	"crypto/rand"
	"encoding/json"
	"golang.org/x/crypto/ssh"
	"io"
	"net"
	"os"
	"testing"
	"time"
)

func TestLocalSSH(t *testing.T) {
	_, priv, _ := ed25519.GenerateKey(rand.Reader)
	key, _ := ssh.NewSignerFromKey(priv)
	cfg := &ssh.ServerConfig{PasswordCallback: func(_ ssh.ConnMetadata, p []byte) (*ssh.Permissions, error) {
		if string(p) != "demo" {
			return nil, os.ErrPermission
		}
		return nil, nil
	}}
	cfg.AddHostKey(key)
	l, e := net.Listen("tcp", "127.0.0.1:18089")
	if e != nil {
		t.Fatal(e)
	}
	defer l.Close()
	file := t.TempDir() + "/host"
	for _, pin := range []string{"first", "repeat", "SHA256:wrong"} {
		if pin == "SHA256:wrong" {
			if err := os.WriteFile(file, []byte(pin), 0600); err != nil {
				t.Fatal(err)
			}
		}
		go func() {
			c, e := l.Accept()
			if e != nil {
				return
			}
			defer c.Close()
			_, ch, r, e := ssh.NewServerConn(c, cfg)
			if e != nil {
				return
			}
			go ssh.DiscardRequests(r)
			a := <-ch
			if a == nil || a.ChannelType() != "direct-tcpip" {
				return
			}
			stream, _, _ := a.Accept()
			io.Copy(stream, stream)
		}()
		old := os.Stdin
		rd, wr, _ := os.Pipe()
		os.Stdin = rd
		json.NewEncoder(wr).Encode(map[string]string{"User": "test", "Password": "demo", "HostFile": file})
		wr.Close()
		done := make(chan error, 1)
		go func() { done <- runSSH() }()
		if pin == "SHA256:wrong" {
			if <-done == nil {
				t.Fatal("accepted wrong key")
			}
		} else {
			var c net.Conn
			for i := 0; i < 100; i++ {
				c, e = net.Dial("tcp", "127.0.0.1:18088")
				if e == nil {
					break
				}
				time.Sleep(10 * time.Millisecond)
			}
			if e != nil {
				t.Fatal(e)
			}
			c.SetDeadline(time.Now().Add(3 * time.Second))
			c.Write([]byte{5, 1, 0, 5, 1, 0, 1, 127, 0, 0, 1, 0, 80, 42})
			b := make([]byte, 13)
			if _, e = io.ReadFull(c, b); e != nil || b[1] != 0 || b[3] != 0 || b[12] != 42 {
				t.Fatal(e, b)
			}
			c.Close()
			<-done
			if data, err := os.ReadFile(file); err != nil || string(data) != ssh.FingerprintSHA256(key.PublicKey()) {
				t.Fatal("host not pinned")
			}
		}
		os.Stdin = old
		rd.Close()
	}
}
