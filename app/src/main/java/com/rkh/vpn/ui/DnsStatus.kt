package com.rkh.vpn.ui

internal data class DnsStatus(
    val state: String = "IDLE",
    val owner: String = "",
    val detail: String = "Ready"
) {
    val active get() = state == "STARTING" || state == "RUNNING"
    fun button(page: String): String = when {
        !active -> "CONNECT"
        owner != page -> when (owner) {
            "dnstt" -> "STOP DNSTT"
            "soardns" -> "STOP SOAR"
            else -> "STOP VPN"
        }
        state == "STARTING" -> "CANCEL"
        else -> "DISCONNECT"
    }
}
