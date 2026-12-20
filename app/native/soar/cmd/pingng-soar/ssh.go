package main

import (
	"context"
	"encoding/json"
	"errors"
	"golang.org/x/crypto/ssh"
	"net"
	"os"
	"time"
)

// DNSTT forwards the local TCP stream to the server's SSH port.
func runSSH() error {
	var cfg struct{ User, Password, HostFile string }
	if err := json.NewDecoder(os.Stdin).Decode(&cfg); err != nil || cfg.User == "" || cfg.Password == "" || cfg.HostFile == "" {
		return errors.New("missing SSH settings")
	}
	saved, readErr := os.ReadFile(cfg.HostFile)
	if readErr != nil && !os.IsNotExist(readErr) {
		return readErr
	}
	var observed string
	raw, err := net.DialTimeout("tcp", "127.0.0.1:18089", 5*time.Second)
	if err != nil {
		return err
	}
	defer raw.Close()
	raw.SetDeadline(time.Now().Add(85 * time.Second))
	c, ch, req, err := ssh.NewClientConn(raw, "127.0.0.1:18089", &ssh.ClientConfig{
		User: cfg.User, Auth: []ssh.AuthMethod{ssh.Password(cfg.Password)},
		HostKeyCallback: func(_ string, _ net.Addr, key ssh.PublicKey) error {
			observed = ssh.FingerprintSHA256(key)
			if readErr == nil && string(saved) != observed {
				return errors.New("SSH host key mismatch")
			}
			return nil
		},
	})
	if err != nil {
		return err
	}
	// First use is authenticated by the configured DNSTT public key.
	if os.IsNotExist(readErr) {
		f, err := os.OpenFile(cfg.HostFile, os.O_CREATE|os.O_EXCL|os.O_WRONLY, 0600)
		if err != nil {
			c.Close()
			return err
		}
		_, err = f.WriteString(observed)
		closeErr := f.Close()
		if err != nil || closeErr != nil {
			os.Remove(cfg.HostFile)
			c.Close()
			return errors.New("cannot save SSH host key")
		}
	}
	raw.SetDeadline(time.Time{})
	client := ssh.NewClient(c, ch, req)
	defer client.Close()
	ln, err := net.Listen("tcp4", "127.0.0.1:18088")
	if err != nil {
		return err
	}
	defer ln.Close()
	go func() { client.Wait(); ln.Close() }()
	go func() {
		ticker := time.NewTicker(30 * time.Second)
		defer ticker.Stop()
		for range ticker.C {
			raw.SetReadDeadline(time.Now().Add(75 * time.Second))
			if _, _, err := client.SendRequest("keepalive@openssh.com", true, nil); err != nil {
				client.Close()
				return
			}
		}
	}()
	for {
		conn, err := ln.Accept()
		if err != nil {
			return err
		}
		go serveSocks(context.Background(), conn, client)
	}
}
