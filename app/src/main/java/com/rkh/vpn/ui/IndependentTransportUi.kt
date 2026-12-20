package com.rkh.vpn.ui

import com.rkh.vpn.core.SoarOptions
import androidx.annotation.DrawableRes
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Dns
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.SettingsEthernet
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material.icons.rounded.Terminal
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.VpnKey
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text as MaterialText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rkh.vpn.R
import com.rkh.vpn.data.RKhVpnLogStore
import kotlinx.coroutines.delay

private data class LauncherEntry(
    @DrawableRes val iconRes: Int,
    val key: String,
    val title: String,
    val subtitle: String,
    val category: String,
    val color: Color
)

private val launcherEntries: List<LauncherEntry> get() = listOf(
    LauncherEntry(R.drawable.ic_simorgh_msp, "advance", "MSP", "Smart Scan", "core", AuroraPalette.AuroraCyan),
    LauncherEntry(R.drawable.ic_simorgh_free_v2ray, "simple", "Free V2Ray", "Auto Nodes", "core", AuroraPalette.AuroraViolet),
    LauncherEntry(R.drawable.ic_simorgh_serverless, "serverless", "ServerLess", "Configless", "core", AuroraPalette.AuroraAqua),
    LauncherEntry(R.drawable.ic_simorgh_fragment, "fragment", "SNI Spoofing", "TLS · SNI", "bypass", AuroraPalette.AuroraEmerald),
    LauncherEntry(R.drawable.ic_simorgh_desync, "desync", "Desync", "PingNG DPI", "bypass", AuroraPalette.AuroraRose),
    LauncherEntry(R.drawable.ic_simorgh_nipovpn, "nipo", "NipoVPN", "HTTP Tunnel", "bypass", AuroraPalette.AuroraAmber),
    LauncherEntry(R.drawable.ic_simorgh_ssh, "dnstt", "DNSTT SSH", "SSH Tunnel", "engine", AuroraPalette.AuroraViolet),
    LauncherEntry(R.drawable.ic_simorgh_soar, "soardns", "SoarDNS", "Resolvers", "engine", AuroraPalette.AuroraCyan),
    LauncherEntry(R.drawable.ic_simorgh_master_dns, "stormdns", "MasterDNS", "DNS Tunnel", "engine", AuroraPalette.AuroraMint)
)

@Composable
private fun Text(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = Color.Unspecified,
    fontSize: TextUnit = TextUnit.Unspecified,
    fontStyle: androidx.compose.ui.text.font.FontStyle? = null,
    fontWeight: FontWeight? = null,
    fontFamily: FontFamily? = null,
    letterSpacing: TextUnit = TextUnit.Unspecified,
    textDecoration: androidx.compose.ui.text.style.TextDecoration? = null,
    textAlign: TextAlign? = null,
    lineHeight: TextUnit = TextUnit.Unspecified,
    overflow: TextOverflow = TextOverflow.Clip,
    softWrap: Boolean = true,
    maxLines: Int = Int.MAX_VALUE,
    minLines: Int = 1,
    onTextLayout: (TextLayoutResult) -> Unit = {},
    style: TextStyle = LocalTextStyle.current
) {
    val renderedColor = if (color.red >= .96f && color.green >= .96f && color.blue >= .96f) {
        val inherited = LocalContentColor.current.takeUnless { it == Color.Unspecified } ?: MaterialTheme.colorScheme.onSurface
        inherited.copy(alpha = color.alpha)
    } else color
    MaterialText(
        text = text,
        modifier = modifier,
        color = renderedColor,
        fontSize = fontSize,
        fontStyle = fontStyle,
        fontWeight = fontWeight,
        fontFamily = fontFamily,
        letterSpacing = letterSpacing,
        textDecoration = textDecoration,
        textAlign = textAlign,
        lineHeight = lineHeight,
        overflow = overflow,
        softWrap = softWrap,
        maxLines = maxLines,
        minLines = minLines,
        onTextLayout = onTextLayout,
        style = style
    )
}

internal val LocalSectionAccent = staticCompositionLocalOf { AuroraPalette.AuroraCyan }
internal val LocalAppIsDarkTheme = staticCompositionLocalOf { true }

internal fun simorghPageBackground(darkTheme: Boolean): Color = AuroraPalette.DeepVoid

internal fun simorghCardSurface(darkTheme: Boolean): Color = AuroraPalette.GlassSurface

internal fun simorghInsetSurface(darkTheme: Boolean): Color = AuroraPalette.GlassInset

internal fun simorghControlSurface(darkTheme: Boolean): Color = AuroraPalette.GlassControl

@Composable
internal fun simorghSelectedSurface(darkTheme: Boolean): Color =
    LocalSectionAccent.current.copy(alpha = .28f)

internal fun simorghOutline(darkTheme: Boolean): Color = AuroraPalette.GlassBorderSoft

internal fun simorghPrimaryText(darkTheme: Boolean): Color = AuroraPalette.TextPrimary

internal fun simorghSecondaryText(darkTheme: Boolean): Color = AuroraPalette.TextSecondary

@Composable
internal fun simorghAdaptiveButtonColors() = ButtonDefaults.buttonColors(
    containerColor = AuroraPalette.GlassControl,
    contentColor = AuroraPalette.TextPrimary,
    disabledContainerColor = AuroraPalette.GlassInset.copy(alpha = .54f),
    disabledContentColor = AuroraPalette.TextSecondary.copy(alpha = .58f)
)

internal fun sectionAccentForPage(key: String): Color = when (key) {
    "home" -> AuroraPalette.AuroraCyan
    "warp", "warp_plus", "warp_wireguard", "warp_awg", "warp_in_warp" -> AuroraPalette.AuroraAmber
    else -> launcherEntries.firstOrNull { it.key == key }?.color ?: AuroraPalette.AuroraCyan
}

private data class DesyncCustomFields(
    val proto: String = "", val auto: String = "", val cacheTtl: String = "", val hosts: String = "",
    val portFilter: String = "", val split: String = "", val splitRange: String = "", val disorder: String = "", val oob: String = "",
    val disoob: String = "", val fake: String = "", val ttl: String = "", val ipOpt: String = "",
    val fakeOffset: String = "", val fakeData: String = "", val tlsSni: String = "", val oobData: String = "",
    val modHttp: String = "", val tlsRecord: String = "", val udpFake: String = "", val defTtl: String = "",
    val ttlRange: String = "", val oobTtl: String = "", val delay: String = "", val delayRange: String = "", val connIp: String = "", val bufferSize: String = "", val maxConn: String = "",
    val protectPath: String = "", val noDomain: Boolean = false, val noIpv6: Boolean = false,
    val noUdp: Boolean = false, val md5sig: Boolean = false, val fakeJitter: Boolean = false, val dropSack: Boolean = false, val notWaitSend: Boolean = false
) {
    private fun add(out: MutableList<String>, name: String, value: String) { if (value.isNotBlank()) out += listOf(name, value.trim()) }
    private fun quoted(value: String): String = if (value.any(Char::isWhitespace) || '"' in value || '\\' in value) {
        "\"${value.replace("\\", "\\\\").replace("\"", "\\\"")}\""
    } else value
    fun toCommandString(): String {
        val out = mutableListOf<String>()
        if (noDomain) out += "--no-domain"; if (noIpv6) out += "--no-ipv6"; if (noUdp) out += "--no-udp"
        add(out, "--proto", proto); add(out, "--auto", auto); add(out, "--cache-ttl", cacheTtl); add(out, "--hosts", hosts); add(out, "--pf", portFilter)
        add(out, "--split", split); add(out, "--split-range", splitRange); add(out, "--disorder", disorder); add(out, "--oob", oob); add(out, "--disoob", disoob); add(out, "--fake", fake); add(out, "--ttl", ttl); add(out, "--ttl-range", ttlRange); add(out, "--oob-ttl", oobTtl); add(out, "--ip-opt", ipOpt)
        if (fakeJitter) out += "--fake-jitter"
        if (md5sig) out += "--md5sig"; add(out, "--fake-offset", fakeOffset); add(out, "--fake-data", fakeData); add(out, "--tls-sni", tlsSni); add(out, "--oob-data", oobData); add(out, "--mod-http", modHttp); add(out, "--tlsrec", tlsRecord); add(out, "--udp-fake", udpFake); add(out, "--def-ttl", defTtl); add(out, "--delay", delay)
        if (notWaitSend) out += "--not-wait-send"; add(out, "--delay-range", delayRange); add(out, "--conn-ip", connIp); add(out, "--buf-size", bufferSize); add(out, "--max-conn", maxConn); if (dropSack) out += "--drop-sack"; add(out, "--protect-path", protectPath)
        return out.joinToString(" ", transform = ::quoted)
    }
}

private fun parseDesyncCustomFields(raw: String): DesyncCustomFields {
    val args = mutableListOf<String>()
    val token = StringBuilder()
    var quote: Char? = null
    var escaped = false
    fun flush() { if (token.isNotEmpty()) { args += token.toString(); token.clear() } }
    raw.forEach { c ->
        when {
            escaped -> { token.append(c); escaped = false }
            c == '\\' && quote != '\'' -> escaped = true
            quote != null && c == quote -> quote = null
            quote == null && (c == '\'' || c == '"') -> quote = c
            quote == null && c.isWhitespace() -> flush()
            else -> token.append(c)
        }
    }
    if (escaped) token.append('\\')
    flush()
    val values = linkedMapOf<String, String>()
    val flags = mutableSetOf<String>()
    var i = 0
    while (i < args.size) {
        val part = args[i++].removePrefix("--")
        val equal = part.indexOf('=')
        if (equal >= 0) {
            values[part.substring(0, equal)] = part.substring(equal + 1)
        } else if (part in setOf("no-domain", "no-ipv6", "no-udp", "md5sig", "fake-jitter", "drop-sack", "not-wait-send")) {
            flags += part
        } else if (i < args.size && !args[i].startsWith("--")) {
            values[part] = args[i++]
        }
    }
    return DesyncCustomFields(
        proto = values["proto"].orEmpty(), auto = values["auto"].orEmpty(), cacheTtl = values["cache-ttl"].orEmpty(), hosts = values["hosts"].orEmpty(),
        portFilter = values["pf"].orEmpty(), split = values["split"].orEmpty(), splitRange = values["split-range"].orEmpty(), disorder = values["disorder"].orEmpty(),
        oob = values["oob"].orEmpty(), disoob = values["disoob"].orEmpty(), fake = values["fake"].orEmpty(), ttl = values["ttl"].orEmpty(),
        ttlRange = values["ttl-range"].orEmpty(), oobTtl = values["oob-ttl"].orEmpty(), ipOpt = values["ip-opt"].orEmpty(),
        fakeOffset = values["fake-offset"].orEmpty(), fakeData = values["fake-data"].orEmpty(), tlsSni = values["tls-sni"].orEmpty(),
        oobData = values["oob-data"].orEmpty(), modHttp = values["mod-http"].orEmpty(), tlsRecord = values["tlsrec"].orEmpty(),
        udpFake = values["udp-fake"].orEmpty(), defTtl = values["def-ttl"].orEmpty(), delay = values["delay"].orEmpty(),
        delayRange = values["delay-range"].orEmpty(), connIp = values["conn-ip"].orEmpty(), bufferSize = values["buf-size"].orEmpty(),
        maxConn = values["max-conn"].orEmpty(), protectPath = values["protect-path"].orEmpty(), noDomain = "no-domain" in flags,
        noIpv6 = "no-ipv6" in flags, noUdp = "no-udp" in flags, md5sig = "md5sig" in flags, fakeJitter = "fake-jitter" in flags,
        dropSack = "drop-sack" in flags, notWaitSend = "not-wait-send" in flags,
    )
}

private data class DesyncPreset(val name: String, val fields: DesyncCustomFields)

private val DESYNC_CUSTOM_PRESETS = listOf(
    DesyncPreset("Split", DesyncCustomFields(proto = "tls", split = "1+s", tlsRecord = "1+s")),
    DesyncPreset("Disorder", DesyncCustomFields(proto = "tls", disorder = "1+s", tlsRecord = "1+s")),
    DesyncPreset("Fake SNI", DesyncCustomFields(proto = "tls", fake = "-1", tlsSni = "example.com", ttl = "8")),
    DesyncPreset("Out of Band", DesyncCustomFields(proto = "tls", oob = "1+s")),
    DesyncPreset("Disorder + OOB", DesyncCustomFields(proto = "tls", disorder = "1+s", oob = "1+s"))
)

private data class IndependentTheme(val accent: Color, val surface: Color)

@Composable
private fun independentTheme(key: String): IndependentTheme =
    IndependentTheme(sectionAccentForPage(key), simorghCardSurface(LocalAppIsDarkTheme.current))

@Composable
fun HomeLauncher(onOpen: (String) -> Unit) {
    val coreEntries = remember(AuroraPalette.night.value) { launcherEntries.filter { it.category == "core" } }
    val bypassEntries = remember(AuroraPalette.night.value) { launcherEntries.filter { it.category == "bypass" } }
    val engineEntries = remember(AuroraPalette.night.value) { launcherEntries.filter { it.category == "engine" } }
    var revealed by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { revealed = true }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 4.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        StaggeredAuroraBlock(visible = revealed, delayMs = 0) {
            AuroraGlassSurface(
                accent = AuroraPalette.AuroraCyan,
                cornerRadius = 26.dp,
                contentPadding = PaddingValues(14.dp),
                verticalSpacing = 12.dp
            ) {
                AuroraCategoryHeader(
                    icon = Icons.Rounded.Public,
                    title = "Core Tunnels",
                    subtitle = "MSP • Free V2Ray • ServerLess",
                    accent = AuroraPalette.AuroraCyan
                )
                LauncherGrid(entries = coreEntries, columns = 3, onOpen = onOpen)
            }
        }

        StaggeredAuroraBlock(visible = revealed, delayMs = 70) {
            AuroraGlassSurface(
                accent = AuroraPalette.AuroraEmerald,
                cornerRadius = 26.dp,
                contentPadding = PaddingValues(14.dp),
                verticalSpacing = 12.dp
            ) {
                AuroraCategoryHeader(
                    icon = Icons.Rounded.Security,
                    title = "DPI Bypass & Obfuscation",
                    subtitle = "SNI Spoofing • Desync • NipoVPN",
                    accent = AuroraPalette.AuroraEmerald
                )
                LauncherGrid(entries = bypassEntries, columns = 3, onOpen = onOpen)
            }
        }

        StaggeredAuroraBlock(visible = revealed, delayMs = 140) {
            AuroraGlassSurface(
                accent = AuroraPalette.AuroraMint,
                cornerRadius = 26.dp,
                contentPadding = PaddingValues(14.dp),
                verticalSpacing = 12.dp
            ) {
                AuroraCategoryHeader(
                    icon = Icons.Rounded.Dns,
                    title = "DNS Engines",
                    subtitle = "DNSTT SSH • SoarDNS • MasterDNS",
                    accent = AuroraPalette.AuroraMint
                )
                LauncherGrid(entries = engineEntries, columns = 3, onOpen = onOpen)
            }
        }
    }
}

@Composable
private fun StaggeredAuroraBlock(
    visible: Boolean,
    delayMs: Int,
    content: @Composable () -> Unit
) {
    val alpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(durationMillis = 380, delayMillis = delayMs, easing = FastOutSlowInEasing),
        label = "staggerAlpha"
    )
    val offsetY by animateFloatAsState(
        targetValue = if (visible) 0f else 28f,
        animationSpec = tween(durationMillis = 420, delayMillis = delayMs, easing = FastOutSlowInEasing),
        label = "staggerOffset"
    )
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                this.alpha = alpha
                translationY = offsetY
            }
    ) {
        content()
    }
}

@Composable
private fun LauncherGrid(entries: List<LauncherEntry>, columns: Int, onOpen: (String) -> Unit) {
    entries.chunked(columns).forEach { row ->
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            row.forEach { entry ->
                ServiceLauncherTile(entry = entry, modifier = Modifier.weight(1f)) {
                    onOpen(entry.key)
                }
            }
            repeat(columns - row.size) { Spacer(Modifier.weight(1f)) }
        }
    }
}

@Composable
private fun ServiceLauncherTile(entry: LauncherEntry, modifier: Modifier = Modifier, onClick: () -> Unit) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.94f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "launcherTileScale"
    )
    val shape = RoundedCornerShape(22.dp)
    Box(
        modifier = modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clip(shape)
            .background(
                Brush.verticalGradient(
                    listOf(
                        entry.color.copy(alpha = 0.16f),
                        AuroraPalette.GlassInset.copy(alpha = 0.88f)
                    )
                )
            )
            .border(
                1.dp,
                Brush.linearGradient(
                    listOf(
                        Color.White.copy(alpha = 0.34f),
                        entry.color.copy(alpha = 0.45f),
                        AuroraPalette.GlassBorderSoft
                    )
                ),
                shape
            )
            .clickable(interactionSource = interaction, indication = null, onClick = onClick)
            .padding(vertical = 14.dp, horizontal = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(7.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .shadow(10.dp, RoundedCornerShape(17.dp), ambientColor = entry.color, spotColor = entry.color)
                    .clip(RoundedCornerShape(17.dp))
                    .background(
                        Brush.linearGradient(
                            listOf(entry.color, entry.color.copy(alpha = 0.54f))
                        )
                    )
                    .border(1.dp, Color.White.copy(alpha = 0.38f), RoundedCornerShape(17.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(entry.iconRes),
                    contentDescription = entry.title,
                    tint = Color.Unspecified,
                    modifier = Modifier.size(30.dp)
                )
            }
            Text(
                text = entry.title,
                color = AuroraPalette.TextPrimary,
                fontSize = if (entry.key == "fragment") 10.sp else if (entry.key == "dnstt") 10.sp else 12.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.SansSerif,
                textAlign = TextAlign.Center,
                maxLines = if (entry.key == "fragment") 2 else 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = entry.subtitle,
                color = AuroraPalette.TextSecondary.copy(alpha = 0.80f),
                fontSize = 10.sp,
                fontFamily = FontFamily.SansSerif,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun IndependentConnectOrb(
    active: Boolean,
    connected: Boolean,
    color: Color,
    onClick: () -> Unit
) {
    AuroraConnectOrb(
        active = active,
        connected = connected,
        label = when {
            connected -> "DISCONNECT"
            active -> "CONNECTING"
            else -> "CONNECT"
        },
        accent = color,
        onClick = onClick
    )
}

@Composable
private fun CopyableLogBlock(
    logs: String,
    onClear: () -> Unit,
    emptyText: String
) {
    val clipboard = LocalClipboardManager.current
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            AuroraGlassButton(
                text = "Copy Log",
                icon = Icons.Rounded.ContentCopy,
                enabled = logs.isNotBlank(),
                style = AuroraButtonStyle.Primary,
                modifier = Modifier.weight(1f),
                height = 40.dp,
                onClick = { clipboard.setText(AnnotatedString(logs)) }
            )
            AuroraGlassButton(
                text = "Clear Log",
                icon = Icons.Rounded.DeleteOutline,
                style = AuroraButtonStyle.Danger,
                modifier = Modifier.weight(1f),
                height = 40.dp,
                onClick = onClear
            )
        }
        AuroraGlassInset(cornerRadius = 18.dp, contentPadding = PaddingValues(12.dp)) {
            SelectionContainer {
                Text(
                    logs.takeLast(6000).ifBlank { emptyText },
                    color = AuroraPalette.TextSecondary,
                    fontSize = 10.sp,
                    lineHeight = 14.sp,
                    fontFamily = FontFamily.Monospace,
                    modifier = Modifier.fillMaxWidth().height(172.dp)
                )
            }
        }
    }
}

@Composable
fun IndependentTransportCard(page: String, onStart: (String) -> Unit, onStop: () -> Unit) {
    val context = LocalContext.current
    val prefs = remember(context) { context.getSharedPreferences("simorgh_ravan_state", android.content.Context.MODE_PRIVATE) }
    var state by remember { mutableStateOf(prefs.getString("state", "IDLE").orEmpty()) }
    var detail by remember { mutableStateOf(prefs.getString("detail", "Ready").orEmpty()) }
    var showDiagnostics by remember { mutableStateOf(false) }
    var endpoint by remember { mutableStateOf(prefs.getString("ravanWarpEndpoint", "engage.cloudflareclient.com:443").orEmpty()) }
    var warpKey by remember { mutableStateOf(prefs.getString("ravanWarpKey", "").orEmpty()) }
    var logs by remember { mutableStateOf("") }
    LaunchedEffect(page) {
        while (true) {
            state = prefs.getString("state", "IDLE").orEmpty()
            detail = prefs.getString("detail", "Ready").orEmpty()
            logs = RKhVpnLogStore.readText(context)
            delay(600L)
        }
    }
    val usesRavanTunnel = page in setOf("warp", "warp_plus", "warp_in_warp", "warp_wireguard", "warp_awg")
    val showsWarpPlusOptions = page in setOf("warp", "warp_plus", "warp_in_warp")
    val title = when (page) {
        "warp", "warp_plus" -> "WARP Plus"
        "warp_wireguard" -> "WARP WireGuard"
        "warp_awg" -> "WARP AWG"
        "warp_in_warp" -> "WARP-in-WARP"
        else -> "WARP"
    }
    val description = when (page) {
        "warp", "warp_plus" -> "Cloudflare WARP Plus through SIMORGH's independent tunnel."
        "warp_wireguard" -> "A Cloudflare WARP WireGuard account registered automatically on first connect."
        "warp_awg" -> "Cloudflare WARP over the AmneziaWG Go engine with its own isolated TUN."
        "warp_in_warp" -> "Two independent WARP layers chained inside one transport page."
        else -> "A separate transport profile and backend slot."
    }
    val theme = independentTheme(page)
    val accent = theme.accent
    val active = usesRavanTunnel && (state == "RUNNING" || state == "STARTING")
    val connected = state == "RUNNING"

    AuroraGlassSurface(accent = accent, cornerRadius = 28.dp, contentPadding = PaddingValues(20.dp), verticalSpacing = 12.dp) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            AuroraCategoryHeader(
                icon = Icons.Rounded.VpnKey,
                title = title,
                subtitle = "Isolated WARP Engine",
                accent = accent,
                modifier = Modifier.weight(1f)
            )
            AuroraStatusBadge(
                text = if (connected) "ACTIVE" else if (active) "STARTING" else "READY",
                accent = if (connected) AuroraPalette.StatusConnected else accent,
                pulsing = active
            )
        }
        Text(description, color = AuroraPalette.TextSecondary, fontSize = 12.sp, fontFamily = FontFamily.SansSerif)
        IndependentConnectOrb(
            active = active,
            connected = connected,
            color = accent,
            onClick = { if (active) onStop() else onStart(page) }
        )
        AuroraGlassInset(cornerRadius = 18.dp, accent = accent, contentPadding = PaddingValues(horizontal = 12.dp, vertical = 9.dp)) {
            Text(
                detail.take(180).ifBlank { "Ready to connect." },
                color = AuroraPalette.TextPrimary.copy(alpha = 0.86f),
                fontSize = 11.5.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
        AuroraGlassSectionToggle(
            label = if (showDiagnostics) "Hide Settings & Logs" else "Settings & Diagnostics",
            expanded = showDiagnostics,
            icon = Icons.Rounded.Tune,
            accent = accent,
            onClick = { showDiagnostics = !showDiagnostics }
        )
        AuroraExpandableSection(visible = showDiagnostics) {
            AuroraGlassInset(accent = accent) {
                OutlinedTextField(
                    value = endpoint,
                    onValueChange = { endpoint = it },
                    label = { Text("WARP endpoint") },
                    singleLine = true,
                    colors = auroraTextFieldColors(accent),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                )
                if (showsWarpPlusOptions) {
                    OutlinedTextField(
                        value = warpKey,
                        onValueChange = { warpKey = it },
                        label = { Text("WARP Plus license key (optional)") },
                        singleLine = true,
                        colors = auroraTextFieldColors(accent),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                } else {
                    Text(
                        "SIMORGH registers a WARP account automatically when connecting. Set an endpoint only to override.",
                        color = AuroraPalette.TextSecondary,
                        fontSize = 11.sp
                    )
                }
                AuroraGlassButton(
                    text = "Save Settings",
                    icon = Icons.Rounded.Save,
                    style = AuroraButtonStyle.Primary,
                    accent = accent,
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        prefs.edit().putString("ravanWarpEndpoint", endpoint.trim()).putString("ravanWarpKey", warpKey.trim()).apply()
                        RKhVpnLogStore.append(context, "RavanUI", "WARP settings saved")
                        logs = RKhVpnLogStore.readText(context)
                    }
                )
            }
            AuroraCategoryHeader(
                icon = Icons.Rounded.Terminal,
                title = "Runtime Logs",
                accent = accent
            )
            CopyableLogBlock(
                logs = logs,
                onClear = { RKhVpnLogStore.clear(context); logs = "" },
                emptyText = "No logs yet. Tap CONNECT to collect diagnostics."
            )
        }
        Text(
            "Independent transport slot isolated from MSP, Free V2Ray, SNI Spoofing, NipoVPN and MasterDNS.",
            color = AuroraPalette.TextSecondary.copy(alpha = .72f),
            fontSize = 10.5.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun DnsTunnelTransportCard(page: String, onStart: (String, String) -> Unit, onStop: () -> Unit) {
    val context = LocalContext.current
    val prefs = remember(context) { context.getSharedPreferences("dns_profiles", android.content.Context.MODE_PRIVATE) }
    val soar = page == "soardns"
    val title = if (soar) "SoarDNS" else "DNSTT SSH"
    val theme = independentTheme(page)
    val accent = theme.accent
    val live = rememberDnsStatus()
    val state = live.state
    val owner = live.owner
    val detail = if (owner == page || live.active) live.detail else "Ready"
    var showSettings by remember { mutableStateOf(false) }
    var showAdvanced by remember(page) { mutableStateOf(false) }
    var showLogs by remember(page) { mutableStateOf(false) }
    val saved = remember(page) { runCatching { org.json.JSONObject(prefs.getString("soarAdvanced", "{}") ?: "{}") }.getOrElse { org.json.JSONObject() } }
    var tcpMode by remember(page) { mutableStateOf(saved.optString("tcp", "auto")) }
    val values = remember(page) {
        androidx.compose.runtime.mutableStateMapOf<String, String>().apply {
            for (f in SoarOptions.fields) put(f.key, saved.optString(f.key, f.initial.toString()))
        }
    }
    var logs by remember { mutableStateOf("") }
    var zone by remember { mutableStateOf(prefs.getString("soarZone", "").orEmpty()) }
    var serverKey by remember { mutableStateOf(prefs.getString("soarServerKey", "").orEmpty()) }
    var soarResolvers by remember { mutableStateOf(prefs.getString("soarResolvers", "1.1.1.1\n8.8.8.8").orEmpty()) }
    var dnsttDomain by remember { mutableStateOf(prefs.getString("dnsttDomain", "").orEmpty()) }
    var dnsttKey by remember { mutableStateOf(prefs.getString("dnsttPublicKey", "").orEmpty()) }
    var dnsttResolver by remember { mutableStateOf(prefs.getString("dnsttResolver", "1.1.1.1").orEmpty()) }
    var dnsttTransport by remember { mutableStateOf(prefs.getString("dnsttTransport", "udp").orEmpty()) }
    var user by remember { mutableStateOf(prefs.getString("sshUser", "").orEmpty()) }
    var password by remember(page) { mutableStateOf(if (soar) "" else DnsPassword.read(prefs)) }
    fun currentOptions(): String {
        val options = org.json.JSONObject()
        val editor = prefs.edit()
        fun field(key: String, value: String) {
            options.put(key, value)
            editor.putString(key, value)
        }
        if (soar) {
            zone = com.rkh.vpn.core.SimorghDnsTunnelConfig.normalizeZone(zone)
            val draft = org.json.JSONObject().put("tcp", tcpMode)
            for (f in SoarOptions.fields) draft.put(f.key, values[f.key].orEmpty())
            val advanced = try {
                SoarOptions.checked(draft, zone)
            } catch (e: IllegalArgumentException) {
                showAdvanced = true
                throw e
            }
            options.put("soarAdvanced", advanced)
            editor.putString("soarAdvanced", advanced.toString())
            for (f in SoarOptions.fields) values[f.key] = advanced.getInt(f.key).toString()
            field("soarZone", zone)
            field("soarServerKey", serverKey.trim())
            field("soarResolvers", soarResolvers.trim())
        } else {
            require(user.isNotBlank()) { "Enter SSH username" }
            require(password.isNotEmpty()) { "Enter SSH password" }
            field("dnsttDomain", dnsttDomain.trim())
            field("dnsttPublicKey", dnsttKey.trim())
            field("dnsttResolver", dnsttResolver.trim())
            field("dnsttTransport", dnsttTransport)
            field("sshUser", user.trim())
            options.put("sshPassword", password)
            val encrypted = runCatching { DnsPassword.encrypt(password) }.getOrNull()
            editor.remove("sshFingerprint").putString("sshCipher", encrypted)
            if (encrypted == null) android.widget.Toast.makeText(context,
                "Secure storage unavailable. Password used for this session only.", android.widget.Toast.LENGTH_LONG).show()
        }
        editor.apply()
        return options.toString()
    }
    var transportMenu by remember { mutableStateOf(false) }
    LaunchedEffect(page, showLogs) {
        while (showLogs) {
            logs = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
                runCatching { RKhVpnLogStore.readText(context) }.getOrDefault("")
            }
            delay(600L)
        }
    }
    val active = live.active
    val connected = owner == page && state == "RUNNING"

    AuroraGlassSurface(accent = accent, cornerRadius = 28.dp, contentPadding = PaddingValues(20.dp), verticalSpacing = 12.dp) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            AuroraCategoryHeader(
                icon = Icons.Rounded.Dns,
                title = title,
                subtitle = if (soar) "Local SOCKS5 DNS Tunnel" else "UDP / DoH / DoT Tunnel",
                accent = accent,
                modifier = Modifier.weight(1f)
            )
            AuroraStatusBadge(
                text = if (connected) "ACTIVE" else if (active && owner != page) "BUSY" else if (active) "STARTING" else "DNS MODE",
                accent = if (connected) AuroraPalette.StatusConnected else accent,
                pulsing = active
            )
        }
        Text(
            if (soar) "DNS tunnel with resolver selection and a local SOCKS route. Add your Soar zone and server public key."
            else "Use a DNSTT server forwarding to SSH. The SSH host key is remembered on first use.",
            color = AuroraPalette.TextSecondary,
            fontSize = 12.sp
        )
        AuroraConnectOrb(active = active, connected = connected, accent = accent,
            label = live.button(page)) {
            if (active) onStop()
            else runCatching { currentOptions() }
                .onSuccess { onStart(page, it) }
                .onFailure {
                    showSettings = true
                    android.widget.Toast.makeText(context, it.message ?: "Check DNS settings", android.widget.Toast.LENGTH_LONG).show()
                }
        }
        AuroraGlassInset(cornerRadius = 18.dp, accent = accent, contentPadding = PaddingValues(horizontal = 12.dp, vertical = 9.dp)) {
            Text(
                detail.take(180).ifBlank { "Ready to connect." },
                color = AuroraPalette.TextPrimary.copy(alpha = 0.86f),
                fontSize = 11.5.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
        AuroraGlassSectionToggle(
            label = "Settings",
            expanded = showSettings,
            icon = Icons.Rounded.Tune,
            accent = accent,
            onClick = { showSettings = !showSettings }
        )
        AuroraExpandableSection(visible = showSettings) {
            AuroraGlassInset(accent = accent) {
                if (soar) {
                    OutlinedTextField(value = zone, onValueChange = { zone = it }, label = { Text("SoarDNS zone") }, singleLine = true, colors = auroraTextFieldColors(accent), shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = serverKey, onValueChange = { serverKey = it }, label = { Text("SoarDNS server public key") }, singleLine = true, colors = auroraTextFieldColors(accent), shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = soarResolvers, onValueChange = { soarResolvers = it }, label = { Text("DNS resolvers (one per line)") }, minLines = 2, maxLines = 5, colors = auroraTextFieldColors(accent), shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth())
                } else {
                    OutlinedTextField(value = dnsttDomain, onValueChange = { dnsttDomain = it }, label = { Text("DNSTT domain") }, singleLine = true, colors = auroraTextFieldColors(accent), shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = dnsttKey, onValueChange = { dnsttKey = it }, label = { Text("DNSTT public key (64 hex characters)") }, singleLine = true, colors = auroraTextFieldColors(accent), shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = dnsttResolver, onValueChange = { dnsttResolver = it }, label = { Text("DNS resolver") }, singleLine = true, colors = auroraTextFieldColors(accent), shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(user, { user = it }, label = { Text("SSH username") }, singleLine = true, colors = auroraTextFieldColors(accent), modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(password, { password = it }, label = { Text("SSH password") }, visualTransformation = androidx.compose.ui.text.input.PasswordVisualTransformation(), singleLine = true, colors = auroraTextFieldColors(accent), modifier = Modifier.fillMaxWidth())
                    Box {
                        AuroraGlassButton(
                            text = "Transport: ${dnsttTransport.uppercase()}",
                            icon = Icons.Rounded.SwapHoriz,
                            accent = accent,
                            modifier = Modifier.fillMaxWidth(),
                            onClick = { transportMenu = true }
                        )
                        DropdownMenu(expanded = transportMenu, onDismissRequest = { transportMenu = false }) {
                            listOf("udp", "doh", "dot").forEach { option ->
                                DropdownMenuItem(
                                    text = { Text(option.uppercase(), fontFamily = FontFamily.SansSerif) },
                                    onClick = {
                                        dnsttTransport = option
                                        transportMenu = false
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
        if (soar) {
            AuroraGlassSectionToggle("Advance Settings", showAdvanced, Icons.Rounded.Tune, accent = accent) {
                showAdvanced = !showAdvanced
            }
            AuroraExpandableSection(visible = showAdvanced) {
                AuroraGlassInset(accent = accent) {
                    Text("DNS transport · TCP/53", color = accent, fontWeight = FontWeight.Bold)
                    for (pair in SoarOptions.modes.chunked(2)) {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            for (mode in pair) {
                                AuroraChipItem(mode.replaceFirstChar { it.uppercase() }, tcpMode == mode, accent, Modifier.weight(1f)) {
                                    tcpMode = mode
                                }
                            }
                        }
                    }
                    Text(when (tcpMode) {
                        "on" -> "Start UDP and TCP together."
                        "only" -> "Use TCP only."
                        "off" -> "Use UDP without TCP fallback."
                        else -> "Try TCP if UDP receives no answer."
                    }, color = AuroraPalette.TextSecondary, fontSize = 12.sp)
                    SoarOptions.fields.forEachIndexed { index, field ->
                        val heading = when (index) {
                            0 -> "Query and response sizes"
                            3 -> "Timing and concurrency"
                            7 -> "Buffers and session"
                            else -> null
                        }
                        if (heading != null) Text(heading, color = accent, fontWeight = FontWeight.Bold)
                        val value = values[field.key].orEmpty()
                        val number = value.toIntOrNull()
                        OutlinedTextField(
                            value = value,
                            onValueChange = { input ->
                                if (input.length <= 5 && input.all { it.isDigit() }) values[field.key] = input
                            },
                            label = { Text(field.label) },
                            supportingText = {
                                Text("${field.range.first}–${field.range.last} · Default ${field.initial}" +
                                    if (field.key == "maxAnswer") " · 48-byte steps" else "", fontSize = 11.sp)
                            },
                            keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                                keyboardType = androidx.compose.ui.text.input.KeyboardType.Number
                            ),
                            isError = number == null || number !in field.range,
                            colors = auroraTextFieldColors(accent),
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                    Text("Changes are saved on Connect.", fontSize = 12.sp, color = AuroraPalette.TextSecondary)
                    AuroraGlassButton("Reset to defaults", onClick = {
                        tcpMode = "auto"
                        for (f in SoarOptions.fields) values[f.key] = f.initial.toString()
                    }, accent = accent, modifier = Modifier.fillMaxWidth())
                }
            }
        }
        AuroraGlassSectionToggle("Log", showLogs, Icons.Rounded.Terminal, accent = accent) {
            showLogs = !showLogs
        }
        AuroraExpandableSection(visible = showLogs) {
            CopyableLogBlock(logs = logs, onClear = { RKhVpnLogStore.clear(context); logs = "" }, emptyText = "No logs yet. Enter server details, then tap CONNECT.")
        }
        Text(
            "Tunnel path: Android VPN → SIMORGH tun2proxy → local ${if (soar) "SoarDNS" else "DNSTT"} SOCKS5",
            color = AuroraPalette.TextSecondary.copy(alpha = .72f),
            fontSize = 10.5.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun DesyncArgumentField(command: String, hint: String, value: String, accent: Color, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        shape = RoundedCornerShape(16.dp),
        label = { Text(command, color = accent, fontFamily = FontFamily.Monospace, fontSize = 12.sp) },
        placeholder = { Text(hint, color = AuroraPalette.TextSecondary.copy(alpha = .48f), fontFamily = FontFamily.SansSerif, fontSize = 11.sp) },
        supportingText = { Text(hint, color = AuroraPalette.TextSecondary.copy(alpha = .58f), fontSize = 10.sp, fontFamily = FontFamily.SansSerif) },
        colors = auroraTextFieldColors(accent)
    )
}

@Composable
private fun AuroraChipItem(
    text: String,
    selected: Boolean,
    accent: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = FilterChipDefaults.filterChipColors(
            containerColor = AuroraPalette.GlassControl.copy(alpha = 0.72f),
            labelColor = AuroraPalette.TextSecondary,
            selectedContainerColor = accent.copy(alpha = 0.30f),
            selectedLabelColor = AuroraPalette.TextPrimary
        ),
        border = FilterChipDefaults.filterChipBorder(
            enabled = true,
            selected = selected,
            borderColor = AuroraPalette.GlassBorderSoft,
            selectedBorderColor = accent.copy(alpha = 0.72f)
        ),
        label = {
            Text(
                text = text,
                color = if (selected) AuroraPalette.TextPrimary else AuroraPalette.TextSecondary,
                fontSize = 10.5.sp,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    )
}

@Composable
fun DesyncTransportCard(onStart: (String, String, String) -> Unit, onStop: () -> Unit) {
    val context = LocalContext.current
    val prefs = remember(context) { context.getSharedPreferences("desync_preferences", android.content.Context.MODE_PRIVATE) }
    val statePrefs = remember(context) {
        context.getSharedPreferences(
            "simorgh_desync_state",
            android.content.Context.MODE_PRIVATE or android.content.Context.MODE_MULTI_PROCESS
        )
    }
    var rawConfig by remember { mutableStateOf(prefs.getString("raw_config", "").orEmpty()) }
    var profile by remember { mutableStateOf(prefs.getString("profile", "Balanced").orEmpty()) }
    val savedCustomArgs = prefs.getString("custom_args", "").orEmpty()
    val matchedPreset = DESYNC_CUSTOM_PRESETS.firstOrNull { it.fields.toCommandString() == savedCustomArgs }
    var customFields by remember { mutableStateOf(matchedPreset?.fields ?: if (savedCustomArgs.isNotBlank()) parseDesyncCustomFields(savedCustomArgs) else DESYNC_CUSTOM_PRESETS.first().fields) }
    var selectedCustomPreset by remember {
        mutableStateOf(matchedPreset?.name ?: if (savedCustomArgs.isBlank()) DESYNC_CUSTOM_PRESETS.first().name else "Custom")
    }
    var status by remember { mutableStateOf(statePrefs.getString("status", "DISCONNECTED").orEmpty()) }
    var detail by remember { mutableStateOf(statePrefs.getString("detail", "Ready").orEmpty()) }
    var logs by remember { mutableStateOf("") }
    var showDiagnostics by remember { mutableStateOf(true) }
    var showLogs by remember { mutableStateOf(false) }
    val profiles = listOf("Off", "Light", "Balanced", "Severe", "Adaptive", "Custom")
    LaunchedEffect(Unit) {
        while (true) {
            status = statePrefs.getString("status", "DISCONNECTED").orEmpty()
            detail = statePrefs.getString("detail", "Ready").orEmpty()
            logs = RKhVpnLogStore.readText(context)
            delay(600L)
        }
    }
    val active = status in setOf("CONNECTING", "CONNECTED", "DISCONNECTING")
    val connected = status == "CONNECTED"
    val theme = independentTheme("desync")
    val accent = theme.accent

    AuroraGlassSurface(accent = accent, cornerRadius = 28.dp, contentPadding = PaddingValues(20.dp), verticalSpacing = 12.dp) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            AuroraCategoryHeader(
                icon = Icons.Rounded.Shield,
                title = "PingNG Desync",
                subtitle = "Native DPI Desync + Xray",
                accent = accent,
                modifier = Modifier.weight(1f)
            )
            AuroraStatusBadge(
                text = when {
                    connected -> "CONNECTED"
                    active -> "CONNECTING"
                    else -> profile.uppercase()
                },
                accent = if (connected) AuroraPalette.StatusConnected else accent,
                pulsing = active
            )
        }

        IndependentConnectOrb(
            active = active,
            connected = connected,
            color = accent,
            onClick = {
                if (active) onStop()
                else if (rawConfig.isNotBlank() && profile != "Off") onStart(rawConfig.trim(), profile, customFields.toCommandString())
                else {
                    detail = when {
                        rawConfig.isBlank() -> "Paste a supported Xray config before connecting."
                        else -> "Select a Desync profile before connecting."
                    }
                    statePrefs.edit().putString("detail", detail).apply()
                    RKhVpnLogStore.append(context, "DesyncUI", "Connect blocked • $detail")
                }
            }
        )

        AuroraGlassInset(cornerRadius = 18.dp, accent = accent, contentPadding = PaddingValues(horizontal = 12.dp, vertical = 9.dp)) {
            Text(
                detail.take(180).ifBlank { "Add a VMess, VLESS, Trojan, SS or full Xray config." },
                color = AuroraPalette.TextPrimary.copy(alpha = 0.86f),
                fontSize = 11.5.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }

        AuroraGlassSectionToggle(
            label = if (showDiagnostics) "Hide Desync Configuration" else "Desync Configuration",
            expanded = showDiagnostics,
            icon = Icons.Rounded.Tune,
            accent = accent,
            onClick = { showDiagnostics = !showDiagnostics }
        )

        AuroraExpandableSection(visible = showDiagnostics) {
            AuroraGlassInset(accent = accent, verticalSpacing = 10.dp) {
                AuroraCategoryHeader(
                    icon = Icons.Rounded.SettingsEthernet,
                    title = "Desync Profile",
                    subtitle = "Choose DPI circumvention aggressiveness",
                    accent = accent
                )
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    profiles.take(3).forEach { item ->
                        AuroraChipItem(text = item, selected = profile == item, accent = accent, modifier = Modifier.weight(1f)) {
                            profile = item
                        }
                    }
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    profiles.drop(3).forEach { item ->
                        AuroraChipItem(text = item, selected = profile == item, accent = accent, modifier = Modifier.weight(1f)) {
                            profile = item
                        }
                    }
                }

                OutlinedTextField(
                    value = rawConfig,
                    onValueChange = { rawConfig = it },
                    label = { Text("Xray Config (URI or full JSON)") },
                    colors = auroraTextFieldColors(accent),
                    shape = RoundedCornerShape(16.dp),
                    textStyle = TextStyle(color = AuroraPalette.TextPrimary, fontSize = 11.5.sp, fontFamily = FontFamily.Monospace),
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 4,
                    maxLines = 8
                )

                AuroraExpandableSection(visible = profile == "Custom") {
                    AuroraCategoryHeader(
                        icon = Icons.Rounded.Code,
                        title = "Custom Presets & PingNG Arguments",
                        subtitle = "Leave empty to omit an argument",
                        accent = accent
                    )
                    DESYNC_CUSTOM_PRESETS.chunked(2).forEach { row ->
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            row.forEach { preset ->
                                AuroraChipItem(
                                    text = preset.name,
                                    selected = selectedCustomPreset == preset.name,
                                    accent = accent,
                                    modifier = Modifier.weight(1f)
                                ) {
                                    selectedCustomPreset = preset.name
                                    customFields = preset.fields
                                }
                            }
                            if (row.size < 2) Spacer(Modifier.weight(1f))
                        }
                    }
                    DesyncArgumentField("--proto", "tls, http, udp", customFields.proto, accent) { customFields = customFields.copy(proto = it); selectedCustomPreset = "Custom" }
                    DesyncArgumentField("--auto", "torst,redirect,ssl_err,none", customFields.auto, accent) { customFields = customFields.copy(auto = it); selectedCustomPreset = "Custom" }
                    DesyncArgumentField("--cache-ttl", "seconds", customFields.cacheTtl, accent) { customFields = customFields.copy(cacheTtl = it); selectedCustomPreset = "Custom" }
                    DesyncArgumentField("--hosts", "file path or :host", customFields.hosts, accent) { customFields = customFields.copy(hosts = it); selectedCustomPreset = "Custom" }
                    DesyncArgumentField("--pf", "port or port-port", customFields.portFilter, accent) { customFields = customFields.copy(portFilter = it); selectedCustomPreset = "Custom" }
                    DesyncArgumentField("--split", "n, n+s, n+h or n+e", customFields.split, accent) { customFields = customFields.copy(split = it); selectedCustomPreset = "Custom" }
                    DesyncArgumentField("--split-range", "a-b, optionally +s, +h or +e", customFields.splitRange, accent) { customFields = customFields.copy(splitRange = it); selectedCustomPreset = "Custom" }
                    DesyncArgumentField("--disorder", "n, n+s, n+h or n+e", customFields.disorder, accent) { customFields = customFields.copy(disorder = it); selectedCustomPreset = "Custom" }
                    DesyncArgumentField("--oob", "n, n+s, n+h or n+e", customFields.oob, accent) { customFields = customFields.copy(oob = it); selectedCustomPreset = "Custom" }
                    DesyncArgumentField("--disoob", "n, n+s, n+h or n+e", customFields.disoob, accent) { customFields = customFields.copy(disoob = it); selectedCustomPreset = "Custom" }
                    DesyncArgumentField("--fake", "n, n+s, n+h or n+e", customFields.fake, accent) { customFields = customFields.copy(fake = it); selectedCustomPreset = "Custom" }
                    DesyncArgumentField("--ttl", "1-255", customFields.ttl, accent) { customFields = customFields.copy(ttl = it); selectedCustomPreset = "Custom" }
                    DesyncArgumentField("--ttl-range", "minimum-maximum (1-255)", customFields.ttlRange, accent) { customFields = customFields.copy(ttlRange = it); selectedCustomPreset = "Custom" }
                    DesyncArgumentField("--oob-ttl", "OOB packet TTL", customFields.oobTtl, accent) { customFields = customFields.copy(oobTtl = it); selectedCustomPreset = "Custom" }
                    DesyncArgumentField("--ip-opt", "file or :bytes", customFields.ipOpt, accent) { customFields = customFields.copy(ipOpt = it); selectedCustomPreset = "Custom" }
                    DesyncArgumentField("--fake-offset", "bytes", customFields.fakeOffset, accent) { customFields = customFields.copy(fakeOffset = it); selectedCustomPreset = "Custom" }
                    DesyncArgumentField("--fake-data", "file or :data", customFields.fakeData, accent) { customFields = customFields.copy(fakeData = it); selectedCustomPreset = "Custom" }
                    DesyncArgumentField("--tls-sni", "fake SNI hostname", customFields.tlsSni, accent) { customFields = customFields.copy(tlsSni = it); selectedCustomPreset = "Custom" }
                    DesyncArgumentField("--oob-data", "one escaped byte", customFields.oobData, accent) { customFields = customFields.copy(oobData = it); selectedCustomPreset = "Custom" }
                    DesyncArgumentField("--mod-http", "hcsmix, dcsmix, rmspace", customFields.modHttp, accent) { customFields = customFields.copy(modHttp = it); selectedCustomPreset = "Custom" }
                    DesyncArgumentField("--tlsrec", "n, n+s, n+h or n+e", customFields.tlsRecord, accent) { customFields = customFields.copy(tlsRecord = it); selectedCustomPreset = "Custom" }
                    DesyncArgumentField("--udp-fake", "count", customFields.udpFake, accent) { customFields = customFields.copy(udpFake = it); selectedCustomPreset = "Custom" }
                    DesyncArgumentField("--def-ttl", "outgoing TTL", customFields.defTtl, accent) { customFields = customFields.copy(defTtl = it); selectedCustomPreset = "Custom" }
                    DesyncArgumentField("--delay", "milliseconds", customFields.delay, accent) { customFields = customFields.copy(delay = it); selectedCustomPreset = "Custom" }
                    DesyncArgumentField("--delay-range", "minimum-maximum milliseconds", customFields.delayRange, accent) { customFields = customFields.copy(delayRange = it); selectedCustomPreset = "Custom" }
                    DesyncArgumentField("--conn-ip", "bind address", customFields.connIp, accent) { customFields = customFields.copy(connIp = it); selectedCustomPreset = "Custom" }
                    DesyncArgumentField("--buf-size", "bytes", customFields.bufferSize, accent) { customFields = customFields.copy(bufferSize = it); selectedCustomPreset = "Custom" }
                    DesyncArgumentField("--max-conn", "connection limit", customFields.maxConn, accent) { customFields = customFields.copy(maxConn = it); selectedCustomPreset = "Custom" }
                    DesyncArgumentField("--protect-path", "path", customFields.protectPath, accent) { customFields = customFields.copy(protectPath = it); selectedCustomPreset = "Custom" }

                    AuroraCategoryHeader(icon = Icons.Rounded.Flag, title = "Feature Flags", accent = accent)
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        AuroraChipItem("--no-domain", customFields.noDomain, accent, Modifier.weight(1f)) { customFields = customFields.copy(noDomain = !customFields.noDomain); selectedCustomPreset = "Custom" }
                        AuroraChipItem("--no-ipv6", customFields.noIpv6, accent, Modifier.weight(1f)) { customFields = customFields.copy(noIpv6 = !customFields.noIpv6); selectedCustomPreset = "Custom" }
                    }
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        AuroraChipItem("--no-udp", customFields.noUdp, accent, Modifier.weight(1f)) { customFields = customFields.copy(noUdp = !customFields.noUdp); selectedCustomPreset = "Custom" }
                        AuroraChipItem("--md5sig", customFields.md5sig, accent, Modifier.weight(1f)) { customFields = customFields.copy(md5sig = !customFields.md5sig); selectedCustomPreset = "Custom" }
                    }
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        AuroraChipItem("--drop-sack", customFields.dropSack, accent, Modifier.weight(1f)) { customFields = customFields.copy(dropSack = !customFields.dropSack); selectedCustomPreset = "Custom" }
                        AuroraChipItem("--not-wait-send", customFields.notWaitSend, accent, Modifier.weight(1f)) { customFields = customFields.copy(notWaitSend = !customFields.notWaitSend); selectedCustomPreset = "Custom" }
                    }
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        AuroraChipItem("--fake-jitter", customFields.fakeJitter, accent, Modifier.weight(1f)) { customFields = customFields.copy(fakeJitter = !customFields.fakeJitter); selectedCustomPreset = "Custom" }
                        Spacer(Modifier.weight(1f))
                    }
                }

                AuroraGlassButton(
                    text = "Save Config & Settings",
                    icon = Icons.Rounded.Save,
                    style = AuroraButtonStyle.Primary,
                    accent = accent,
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        val generatedArgs = customFields.toCommandString()
                        prefs.edit().putString("raw_config", rawConfig.trim()).putString("profile", profile).putString("custom_args", generatedArgs).apply()
                        RKhVpnLogStore.append(context, "DesyncUI", "Desync config/settings saved • profile=$profile • configChars=${rawConfig.length}")
                    }
                )
            }
            Text(
                "PingNG local SOCKS attaches between Xray and the remote server (VMess, VLESS, Trojan, SS & JSON).",
                color = AuroraPalette.TextSecondary.copy(alpha = .75f),
                fontSize = 10.5.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }

        AuroraGlassSectionToggle(
            label = if (showLogs) "Hide Desync Logs" else "Diagnostic Logs",
            expanded = showLogs,
            icon = Icons.Rounded.Terminal,
            accent = accent,
            onClick = { showLogs = !showLogs }
        )
        AuroraExpandableSection(visible = showLogs) {
            CopyableLogBlock(
                logs = logs,
                onClear = { RKhVpnLogStore.clear(context); logs = "" },
                emptyText = "No logs yet. Save a config and tap CONNECT."
            )
        }
    }
}

private object DnsPassword {
    private const val alias = "simorgh.dnstt.password.v1"
    private const val transformation = "AES/GCM/NoPadding"
    private fun key(): javax.crypto.SecretKey {
        val store = java.security.KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
        (store.getKey(alias, null) as? javax.crypto.SecretKey)?.let { return it }
        val spec = android.security.keystore.KeyGenParameterSpec.Builder(alias,
            android.security.keystore.KeyProperties.PURPOSE_ENCRYPT or android.security.keystore.KeyProperties.PURPOSE_DECRYPT)
            .setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build()
        return javax.crypto.KeyGenerator.getInstance("AES", "AndroidKeyStore").apply { init(spec) }.generateKey()
    }
    fun encrypt(password: String): String {
        val cipher = javax.crypto.Cipher.getInstance(transformation)
        cipher.init(javax.crypto.Cipher.ENCRYPT_MODE, key())
        check(cipher.iv.size == 12)
        return android.util.Base64.encodeToString(cipher.iv + cipher.doFinal(password.toByteArray()), android.util.Base64.NO_WRAP)
    }
    fun read(prefs: android.content.SharedPreferences): String {
        val encoded = prefs.getString("sshCipher", null) ?: return ""
        return runCatching {
            val data = android.util.Base64.decode(encoded, android.util.Base64.NO_WRAP)
            val cipher = javax.crypto.Cipher.getInstance(transformation)
            cipher.init(javax.crypto.Cipher.DECRYPT_MODE, key(), javax.crypto.spec.GCMParameterSpec(128, data, 0, 12))
            String(cipher.doFinal(data, 12, data.size - 12), Charsets.UTF_8)
        }.getOrDefault("")
    }
}
