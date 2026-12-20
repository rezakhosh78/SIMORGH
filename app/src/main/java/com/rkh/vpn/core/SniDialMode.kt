package com.rkh.vpn.core

internal data class SniDialMode(val prefix: String, val ttl: String, val domain: String) {
    val value get() = "$prefix.$ttl.$domain"
    val manual get() = ttl !in setOf("auto", "auto-ipopt", "ipopt", "md5")
    val hex get() = prefix.endsWith(".hex")

    fun error(): String? {
        if (manual) {
            val n = ttl.toIntOrNull()
            if (n == null || n !in 1..255 || ttl != n.toString()) return "TTL must be 1–255."
        }
        if (hex) return if (domain.length >= 12 && domain.length % 2 == 0 &&
            domain.all { it in "0123456789abcdefABCDEF" }) null else "Invalid hexadecimal payload."
        val labels = domain.split('.')
        if (domain.length > 253 || labels.any { it.length !in 1..63 || !it.matches(label) } ||
            (labels.size == 4 && labels.all { (it.toIntOrNull() ?: -1) in 0..255 }))
            return "Enter a domain without a scheme, port or path."
        return null
    }

    companion object {
        const val DEFAULT = "Decoy222.auto.chatgpt.com"
        private val label = Regex("[A-Za-z0-9-]+")
        private val format = Regex("""(Decoy222(?:\.strict)?(?:\.(?:clienthello|hellostart|fullhello|hostname|hex))?)\.([^.]*?)\.(.*)""")
        fun parse(text: String): SniDialMode? {
            val m = format.matchEntire(text) ?: return null
            return SniDialMode(m.groupValues[1], m.groupValues[2], m.groupValues[3])
        }
        fun check(text: String): String? {
            val parsed = parse(text) ?: return "Use Decoy222.auto.example.com or Decoy222.5.example.com"
            return parsed.error()
        }
    }
}
