package com.rkh.vpn.core

import android.content.Context
import java.io.File

internal object XrayAssets {
    @Synchronized fun directory(context: Context): File {
        val dir = File(context.filesDir, "xray-geo-27da53fc326b")
        check(dir.isDirectory || dir.mkdirs() || dir.isDirectory)
        for ((name, size) in mapOf("geosite.dat" to 10441022L, "geoip.dat" to 18486901L)) {
            val file = File(dir, name)
            if (file.length() == size) continue
            val tmp = File.createTempFile("geo", ".tmp", dir)
            try {
                context.assets.open("xray/$name").use { src -> tmp.outputStream().use { src.copyTo(it) } }
                check(tmp.length() == size) { "Incomplete Xray asset $name" }
                android.system.Os.rename(tmp.absolutePath, file.absolutePath)
            } finally { tmp.delete() }
        }
        return dir
    }
}
