package com.rkh.vpn.ui

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.Message
import android.os.Messenger
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import com.rkh.vpn.service.RavanVpnService
import kotlinx.coroutines.delay

@Composable
internal fun rememberDnsStatus(): DnsStatus {
    val context = LocalContext.current.applicationContext
    var live by remember { mutableStateOf(DnsStatus()) }
    var endpoint by remember { mutableStateOf<Messenger?>(null) }
    var retry by remember { mutableStateOf(0) }
    LaunchedEffect(endpoint, retry) {
        if (endpoint == null) {
            delay(2500L)
            if (endpoint == null) retry++
        }
    }
    DisposableEffect(context, retry) {
        val link = object : ServiceConnection {
            override fun onServiceConnected(name: ComponentName, binder: IBinder) {
                endpoint = Messenger(binder)
            }
            override fun onServiceDisconnected(name: ComponentName) {
                endpoint = null
                live = DnsStatus()
            }
            override fun onBindingDied(name: ComponentName) {
                onServiceDisconnected(name)
            }
        }
        val intent = Intent(context, RavanVpnService::class.java).setAction(RavanVpnService.ACTION_STATUS)
        val bound = runCatching { context.bindService(intent, link, Context.BIND_AUTO_CREATE) }.getOrDefault(false)
        onDispose {
            if (bound) runCatching { context.unbindService(link) }
        }
    }
    LaunchedEffect(endpoint) {
        val service = endpoint ?: return@LaunchedEffect
        val reply = Messenger(Handler(Looper.getMainLooper()) { msg ->
            if (endpoint === service) {
                val data = msg.data
                live = DnsStatus(data.getString("state") ?: "IDLE",
                    data.getString("owner").orEmpty(), data.getString("detail") ?: "Ready")
            }
            true
        })
        while (true) {
            try {
                service.send(Message.obtain().apply { replyTo = reply })
            } catch (_: android.os.RemoteException) {
                live = DnsStatus()
                endpoint = null
                retry++
                break
            }
            delay(if (live.state == "STARTING") 150L else 350L)
        }
    }
    return live
}
