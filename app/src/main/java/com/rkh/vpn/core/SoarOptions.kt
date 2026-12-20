package com.rkh.vpn.core

import org.json.JSONObject

internal object SoarOptions {
    data class Field(val key: String, val label: String, val initial: Int, val range: IntRange)
    val modes = listOf("auto", "on", "only", "off")
    val fields = listOf(
        Field("safeQName", "Initial query length", 101, 57..253),
        Field("maxQName", "Maximum query length", 253, 57..253),
        Field("maxAnswer", "DNS answer (bytes)", 1232, 512..1232),
        Field("holdMs", "Poll hold (ms)", 500, 1..30000),
        Field("maxInflight", "Total pending queries", 128, 1..1024),
        Field("maxPathWindow", "Queries per path", 32, 1..1024),
        Field("maxStreams", "Concurrent streams", 64, 1..256),
        Field("streamWindowKB", "Receive window (KiB)", 256, 1..4096),
        Field("sendBufferKB", "Send buffer (KiB)", 64, 1..4096),
        Field("sessionIdleSeconds", "Idle timeout (s)", 90, 1..3600)
    )

    fun checked(input: JSONObject, zone: String): JSONObject {
        val mode = input.optString("tcp", "auto")
        require(mode in modes) { "Invalid TCP mode" }
        val result = JSONObject().put("tcp", mode)
        for (f in fields) {
            val n = input.optString(f.key, f.initial.toString()).trim().toIntOrNull()
            require(n != null && n in f.range) { "${f.label} must be in ${f.range}" }
            result.put(f.key, if (f.key == "maxAnswer") 512 + (n - 512) / 48 * 48 else n)
        }
        // 34 handshake bytes occupy 55 base32 characters, plus one dot.
        val minName = zone.length + 56
        require(minName <= 253) { "Zone too long for a DNS handshake" }
        require(result.getInt("safeQName") >= minName) { "Initial query length must be at least $minName for this zone" }
        require(result.getInt("safeQName") <= result.getInt("maxQName")) { "Initial query length exceeds maximum" }
        require(result.getInt("maxPathWindow") <= result.getInt("maxInflight")) { "Queries per path exceed total pending queries" }
        return result
    }
}
