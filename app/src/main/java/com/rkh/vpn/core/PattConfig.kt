package com.rkh.vpn.core

import org.json.JSONObject

/** Upgrade only outbound objects at the executable boundary. Stored links remain unchanged. */
object PattConfig {
    fun runtime(json: String): String {
        val root = JSONObject(json)
        val out = root.optJSONArray("outbounds") ?: return json
        for (i in 0 until out.length()) {
            val node = out.optJSONObject(i) ?: continue
            val proto = node.optString("protocol").lowercase()
            val settings = node.optJSONObject("settings")
            val field = when (proto) {
                "vless", "vmess" -> "vnext"
                "trojan", "shadowsocks", "http", "socks" -> "servers"
                else -> null
            }
            if (settings != null && field != null && settings.has(field)) {
                val endpoints = settings.getJSONArray(field)
                require(endpoints.length() == 1) { "Expected one $proto endpoint per outbound" }
                val endpoint = endpoints.getJSONObject(0)
                settings.remove(field)
                fun merge(obj: JSONObject) {
                    val keys = obj.keys()
                    while (keys.hasNext()) {
                        val key = keys.next()
                        if (key != "users") settings.put(key, obj.get(key))
                    }
                }
                merge(endpoint)
                endpoint.optJSONArray("users")?.let { users ->
                    require(users.length() <= 1) { "Expected one $proto user per outbound" }
                    if (users.length() == 1) merge(users.getJSONObject(0))
                }
            }
            val tag = node.optJSONObject("proxySettings")?.optString("tag").orEmpty()
            if (tag.isNotBlank()) {
                val stream = node.optJSONObject("streamSettings") ?: JSONObject()
                val sock = stream.optJSONObject("sockopt") ?: JSONObject()
                if (!sock.has("dialerProxy")) sock.put("dialerProxy", tag)
                node.put("streamSettings", stream.put("sockopt", sock))
                node.remove("proxySettings")
            }
        }
        return root.toString()
    }
}
