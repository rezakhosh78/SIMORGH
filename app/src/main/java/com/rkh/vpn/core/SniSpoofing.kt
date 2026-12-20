package com.rkh.vpn.core

import org.json.JSONObject

internal object SniSpoofing {

    fun build(input: String, address: String, dialMode: String): JSONObject {
        SniDialMode.check(dialMode)?.let { error(it) }
        val raw = input.removePrefix("\uFEFF").trim()
        val json = when {
            raw.startsWith("{") -> raw
            raw.startsWith("vless://") || raw.startsWith("trojan://") -> XrayConfigBuilder.configFromRaw(raw)
            else -> error("Enter a VLESS or Trojan profile")
        }
        val root = JSONObject(PattConfig.runtime(json))
        val out = root.getJSONArray("outbounds")
        val nodes = (0 until out.length()).map { out.getJSONObject(it) }
        val targets = nodes.filter { it.optString("protocol").lowercase() in setOf("vless", "trojan") }
        require(targets.isNotEmpty()) { "No VLESS or Trojan outbound" }
        require(address.isBlank() || targets.size == 1) { "Address override requires a single proxy" }
        root.remove("finalmask")
        for (target in targets) {
            val settings = target.getJSONObject("settings")
            val original = settings.getString("address")
            val stream = target.optJSONObject("streamSettings") ?: JSONObject()
            val network = stream.optString("network", "tcp").lowercase()
            require(network !in setOf("quic", "kcp", "mkcp", "hysteria", "hysteria2")) { "Decoy222 requires TCP" }
            val security = stream.optString("security").lowercase()
            require(security == "tls" || security == "reality") { "Select a TLS or REALITY profile for SNI Spoofing" }
            if (address.isNotBlank()) {
                val key = security + "Settings"
                val tls = stream.optJSONObject(key) ?: JSONObject()
                if (tls.optString("serverName").isBlank()) tls.put("serverName", original)
                stream.put(key, tls)
                settings.put("address", address.trim())
            }
            var node = target
            val visited = mutableSetOf<String>()
            while (true) {
                val transport = node.optJSONObject("streamSettings") ?: JSONObject()
                val socket = transport.optJSONObject("sockopt") ?: JSONObject()
                val next = socket.optString("dialerProxy")
                if (next.isBlank()) {
                    socket.remove("tcpFastOpen")
                    socket.remove("tcpMptcp")
                    socket.put("dialMode", dialMode)
                    node.put("streamSettings", transport.put("sockopt", socket))
                    break
                }
                check(visited.add(next)) { "Circular dialerProxy" }
                node = nodes.firstOrNull { it.optString("tag") == next } ?: error("Missing dialerProxy outbound")
            }
        }
        return root
    }
}
