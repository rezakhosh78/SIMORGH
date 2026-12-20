<div align="center" dir="ltr">

<h1>SIMORGH VPN</h1>

**3.0.0 · Aurora Glass**

![Android 10+](https://img.shields.io/badge/Android-10%2B-176B51) ![ABI arm64-v8a](https://img.shields.io/badge/ABI-arm64--v8a-35445C) ![Xray](https://img.shields.io/badge/Xray-26.12.15-26569C) ![NipoVPN](https://img.shields.io/badge/NipoVPN-3.2.0-6947A5)

[English](README.md) · [فارسی](README_FA.md) · [Telegram](https://t.me/pingplas_channel)

</div>

SIMORGH is an Android VPN client with nine connection options. Use **Free V2Ray** to test a subscription, **MSP** to compare routes on your network, or a dedicated engine for your server profile.

## Quick start

1. Install the release APK on an Android 10 or newer device with an ARM64 processor.
2. Open **Free V2Ray** and tap **Update**. Run **Ping All** and select a configuration that responds.
3. Tap **Connect** and approve Android’s VPN request. To change engines, disconnect first.

> A working network route is required. A successful ping does not guarantee access to every destination.

## Connection options

| Section | Connection options |
| --- | --- |
| 🌐 Core Tunnels | MSP · Free V2Ray · ServerLess |
| 🛡️ DPI Bypass & Obfuscation | SNI Spoofing · Desync · NipoVPN |
| 📡 DNS Engines | DNSTT SSH · SoarDNS · MasterDNS |

- Tap the sun or moon in the header to switch between light and dark modes. SIMORGH remembers your choice.
- The Telegram channel link now appears below the version number at the bottom of the home screen.

## 🛡️ From Fragment to SNI Spoofing

Existing profiles keep their names, addresses and configurations. The old Fragment parameters no longer apply. Each profile now stores its own SNI domain, TTL and editable `dialMode` value.

- **Profiles** lets you add, select, edit, delete and ping profiles. Use the same **Profile Name** field to rename the selected profile.
- **Settings** lets you choose automatic TTL or a manual value from 1 to 255, edit `dialMode` directly and restore the default.
- Ping tests use the selected profile’s Xray route. If that test fails, SIMORGH no longer displays a direct server ping as the tunnel result.

> 💡 Upgrading from 2.0.1? Run a fresh ping test for your existing profiles. SNI Spoofing is designed for TCP connections using TLS or REALITY.

## 📡 Two new DNS engines

**DNSTT SSH** supports UDP, DoH and DoT for DNS transport. Tap **Connect** to save and use the current form values. SIMORGH encrypts the SSH password using Android Keystore.

> 🔑 Your DNSTT server must forward to SSH. SIMORGH remembers the SSH host key on the first successful connection and checks it on subsequent connections. You no longer need to enter a fingerprint manually.

**SoarDNS** separates the zone, server public key and resolver list from **Advance Settings**. The advanced panel offers 11 controls covering four TCP modes, query and response sizes, concurrent queries and streams, buffers and timeouts. Use **Reset to defaults** to restore the original values.

Both screens now have an independent **Log** panel. The connection button shows **Cancel** during startup and **Disconnect** once connected. The app reads live VPN service status to prevent stale button states after unexpected disconnects.

## ⚙️ Core updates and configuration compatibility

- **Xray** moves from `26.6.27` to `26.12.15`. Free V2Ray converts legacy VLESS, VMess, Trojan, Shadowsocks, SOCKS and HTTP settings to the new format for both ping tests and connections.
- **ServerLess** now includes the missing `CATEGORY-AI-RU` GeoSite entry. Its absence prevented some configurations from opening a local port.
- **NipoVPN** moves to `3.2.0` with an updated YAML layout and a per-profile AES switch. Match the AES setting to your server.

## Profile guides

**ServerLess** uses the bundled configuration. **Desync** is a separate option under **DPI Bypass & Obfuscation**. For **NipoVPN**, import a `nipovpn://` link and check the server address, port and AES setting before connecting.

<details dir="ltr">
<summary><strong>MSP</strong></summary>

The **MSP** page is the key section for special Iran network conditions.

It is designed for cases where international internet access is blocked, heavily restricted, or unstable, while Iran's national intranet / domestic network / local routes are still available. In such cases, MSP uses the **RKh-MSP** engine, IP scanning, SNI selection, and route building to provide a method for accessing websites.

> ✅ **MSP is suitable for Iran national intranet conditions, full international internet outages, and severe internet restrictions, as long as the local network or required route is still available.**

### MSP Features

- **RKh-MSP** engine
- ISP selection
- SNI selection
- IP scan on port 443
- Manual IP support
- Scan speed selection
- Max IP count selection
- Proxy Mode
- VPN Mode
- Internal SOCKS5 proxy
- Internal HTTP proxy
- saved clean IPs
- Next IP
- Ping All for clean IPs
- Routing Strategy
- CF Config for VLESS
- Active route display
- Scanned / Clean / Saved counters
- Live speed display
- Background scanning
- SIMORGH is excluded from its own VPN tunnel for more accurate scanning

### Proxy Mode in MSP

In **Proxy Mode**, the app only starts the local proxy.

Ports:

```text
SOCKS5: 127.0.0.1:9990
HTTP:   127.0.0.1:9991
```

Proxy Mode is useful for:

- Using SIMORGH with apps like v2rayNG
- Testing the RKh-MSP route without starting a full Android VPN
- Debugging
- Cases where only a local proxy is needed

### VPN Mode in MSP

In **VPN Mode**, all Android traffic is routed through SIMORGH.

General flow:

```text
Android TUN
   ↓
tun2socks
   ↓
Xray
   ↓
Local RKh-MSP Proxy
   ↓
Clean IP Pool
```

VPN Mode is useful for:

- Full-device tunneling
- Connecting directly from SIMORGH
- Using discovered clean IPs
- Easier usage compared to Proxy Mode

### MSP Settings

Settings are available from the Settings icon.

#### ISP

Select the ISP used for IP scanning.

Default:

```text
AbrArvan CDN and IaaS
```

#### SNI

Select SNI values for TLS testing.

Default:

```text
chatgpt.com
```

#### Manual IP

You can manually paste IPs, CIDR ranges, or IP ranges.

When Manual IP mode is enabled:

- ISP range scanning is skipped
- Manual IPs are tested by the app
- The app tests only the provided manual IPs

#### Scan

Scan options:

- Slow
- Normal
- Fast
- Max IPs

Default maximum:

```text
33000
```

#### Proxy

Choose the local proxy protocol:

- SOCKS5
- HTTP

#### Route

Available routing strategies:

| Option | Description |
|---|---|
| Default | Tries clean/saved IPs for the requested host and keeps the working route |
| Random | Random selection from healthy IPs |
| Round Robin | Rotates through healthy IPs |
| Least Loss | Chooses the route with lower failure rate |
| Lowest Latency | Chooses the route with the lowest latency |
| Hybrid Score | Combines quality, latency, and failures for better route selection |

</details>

<details dir="ltr">
<summary><strong>CF Config</strong></summary>

**CF Config** is available inside the Advance page.

It is designed for Cloudflare VLESS WS TLS configs.

Displayed title:

```text
CF Config
Cloudflare VLESS WS TLS Config
```

### CF Config Features

- Enable/disable CF Config
- Paste VLESS config
- Use clean IPs from MSP scan results
- Test latency for IPs
- **Latency All** button
- **Connect** button
- Sort by Latency
- Replace only the VLESS address with the selected clean IP

> In CF Config, only the VLESS address is replaced by the clean IP. SNI, Host, and Path remain from the original config.

</details>

<details dir="ltr">
<summary><strong>NipoVPN</strong></summary>

The **NipoVPN** page is one of the most important additions in the latest SIMORGH version.

It supports `nipovpn://` profiles and uses the native NipoVPN core.

The NipoVPN core is bundled internally with the app, and its default config is managed inside SIMORGH.

### NipoVPN Traffic Flow

```text
Android VPN TUN
   ↓
tun2socks
   ↓
Xray local SOCKS inbound
   ↓
Xray SOCKS outbound
   ↓
NipoVPN SOCKS5 Agent
```

Internal NipoVPN port:

```text
127.0.0.1:9992
```

Displayed in the UI as:

```text
SOCKS5 9992 → XRAY
```

### NipoVPN Features

- Dedicated **NipoVPN** tab
- NipoVPN Agent connection
- `nipovpn://` link import
- **Add Profile** button
- Profile list
- Profile selection
- Profile editing with the pencil icon
- Profile export/copy with the copy icon
- Profile delete
- Profile save
- NipoVPN server test
- Config reset
- Ping display
- Nipo Server display
- Local SOCKS5 display
- `NipoVPN connected` status
- Google DNS
- App excluded from VPN loop

### Editable NipoVPN Fields

After importing a profile, these fields can be edited:

- Name
- Token
- Protocol
- Fake URLs
- Methods
- Endpoints
- Timeout
- Pull Timeout
- Tunnel Enable
- Connection Reuse
- TLS Enable
- TLS Verify Peer
- TLS Cert File
- TLS Key File
- TLS CA File
- Log Level
- Server IP
- Server Port
- HTTP Version
- User Agent

</details>

<details dir="ltr">
<summary><strong>MasterDNS</strong></summary>

The **DNS (MasterDNS)** page provides DNS-focused routing and resolver profile management.


### DNS (MasterDNS) Features

- Dedicated **DNS** tab
- MasterDNS client profile management
- Resolver profile management
- Import resolver list
- Save resolver profile
- Add resolver profile
- Select resolver profile
- Delete resolver profile
- Refresh logs
- Clear logs
- SOCKS bridge support
- DNS status display
- Connection state display in the header
- Safer service lifecycle handling during Stop/Destroy

### MasterDNS Modes

MasterDNS can be used as a DNS-focused helper mode for routing and resolver testing.

Typical usage includes:

- Testing resolver behavior
- Managing resolver profiles
- Checking DNS logs
- Using DNS bridge behavior with local SOCKS routing
- Troubleshooting DNS-related connection problems

</details>

## Troubleshooting

- **No ping results** — Update the subscription, clear the latency cache and run **Ping All** again.
- **DNS connection fails** — Open **Log** after the attempt. Check the zone, resolver and server key against the server configuration.
- **Reporting a problem** — Include the app version, Android version, engine and error message. Remove passwords, private keys and subscription links before sharing logs.

## Permissions

SIMORGH uses network access and network state to test routes, Android VPN permission to route traffic and a foreground service to maintain the connection.

## Project and support

Developed by **RKh** · [Telegram](https://t.me/pingplas_channel) · [Donate via NOWPayments](https://nowpayments.io/donation/pingplas)

TRON address

<div dir="ltr">

`TUnX9wBWzhD2AK9GqB9FJekKaxCvYJNh18`

</div>

Use SIMORGH in accordance with local laws.
