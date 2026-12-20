package com.rkh.vpn.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.PowerSettingsNew
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text as MaterialText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

internal object AuroraPalette {
    val night = androidx.compose.runtime.mutableStateOf(true)
    val DeepVoid: Color get() = if (night.value) Color(0xFF060A14) else Color(0xFFF1F6FC)
    val DeepIndigo: Color get() = if (night.value) Color(0xFF0B1326) else Color(0xFFE6EFFA)
    val DeepMidnight: Color get() = if (night.value) Color(0xFF070C18) else Color(0xFFF7FAFE)

    val GlassSurface: Color get() = if (night.value) Color(0xBA101B33) else Color(0xEEFFFFFF)
    val GlassSurfaceHighlight: Color get() = if (night.value) Color(0xD11A2B4C) else Color(0xF5FFFFFF)
    val GlassDialog: Color get() = if (night.value) Color(0xF00E182D) else Color(0xFAF9FCFF)
    val GlassInset: Color get() = if (night.value) Color(0x990B1528) else Color(0xDDE3EDF7)
    val GlassControl: Color get() = if (night.value) Color(0xB3192844) else Color(0xEEF0F5FB)
    val GlassBorderBright: Color get() = if (night.value) Color(0x52FFFFFF) else Color(0xBFFFFFFF)
    val GlassBorderSoft: Color get() = if (night.value) Color(0x2EA8D4FF) else Color(0x4553708B)

    val AuroraCyan: Color get() = if (night.value) Color(0xFF38BDF8) else Color(0xFF03648A)
    val AuroraMint: Color get() = if (night.value) Color(0xFF2DD4BF) else Color(0xFF00776D)
    val AuroraViolet: Color get() = if (night.value) Color(0xFFA78BFA) else Color(0xFF6346AE)
    val AuroraEmerald: Color get() = if (night.value) Color(0xFF34D399) else Color(0xFF04734D)
    val AuroraAmber: Color get() = if (night.value) Color(0xFFFB923C) else Color(0xFF9A450B)
    val AuroraRose: Color get() = if (night.value) Color(0xFFF472B6) else Color(0xFFA32961)
    val AuroraAqua: Color get() = if (night.value) Color(0xFF22D3EE) else Color(0xFF006C80)

    val StatusConnected: Color get() = if (night.value) Color(0xFF10B981) else Color(0xFF04764D)
    val StatusWarning: Color get() = if (night.value) Color(0xFFF59E0B) else Color(0xFF935000)
    val StatusDanger: Color get() = if (night.value) Color(0xFFEF4444) else Color(0xFFB12334)

    val TextPrimary: Color get() = if (night.value) Color(0xFFF8FAFC) else Color(0xFF112640)
    val TextSecondary: Color get() = if (night.value) Color(0xFFAEC0D8) else Color(0xFF425974)
}

internal enum class AuroraButtonStyle { Primary, Glass, Danger }

@Composable
internal fun AuroraMeshBackground(
    accent: Color = LocalSectionAccent.current,
    modifier: Modifier = Modifier
) {
    val animatedAccent by animateColorAsState(
        targetValue = accent,
        animationSpec = tween(durationMillis = 680, easing = FastOutSlowInEasing),
        label = "auroraAccent"
    )
    val transition = rememberInfiniteTransition(label = "auroraMeshTransition")
    val phaseA by transition.animateFloat(
        initialValue = 0f,
        targetValue = (2.0 * PI).toFloat(),
        animationSpec = infiniteRepeatable(tween(15000, easing = LinearEasing), RepeatMode.Restart),
        label = "auroraPhaseA"
    )
    val phaseB by transition.animateFloat(
        initialValue = 0f,
        targetValue = (2.0 * PI).toFloat(),
        animationSpec = infiniteRepeatable(tween(21000, easing = LinearEasing), RepeatMode.Restart),
        label = "auroraPhaseB"
    )
    val breathe by transition.animateFloat(
        initialValue = 0.88f,
        targetValue = 1.12f,
        animationSpec = infiniteRepeatable(tween(6800, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "auroraBreathe"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(AuroraPalette.DeepVoid, AuroraPalette.DeepIndigo, AuroraPalette.DeepMidnight)
            )
        )

        val w = size.width
        val h = size.height

        val c1 = Offset(
            x = w * (0.78f + 0.14f * cos(phaseA)),
            y = h * (0.14f + 0.08f * sin(phaseA))
        )
        val r1 = w * 0.88f * breathe
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    animatedAccent.copy(alpha = 0.36f),
                    animatedAccent.copy(alpha = 0.13f),
                    Color.Transparent
                ),
                center = c1,
                radius = r1
            ),
            radius = r1,
            center = c1
        )

        val c2 = Offset(
            x = w * (0.16f + 0.13f * sin(phaseB)),
            y = h * (0.44f + 0.09f * cos(phaseA))
        )
        val r2 = w * 0.80f
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    AuroraPalette.AuroraMint.copy(alpha = 0.24f),
                    AuroraPalette.AuroraCyan.copy(alpha = 0.08f),
                    Color.Transparent
                ),
                center = c2,
                radius = r2
            ),
            radius = r2,
            center = c2
        )

        val c3 = Offset(
            x = w * (0.74f + 0.15f * cos(phaseB)),
            y = h * (0.85f + 0.08f * sin(phaseB))
        )
        val r3 = w * 0.84f * breathe
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    AuroraPalette.AuroraViolet.copy(alpha = 0.26f),
                    AuroraPalette.AuroraRose.copy(alpha = 0.08f),
                    Color.Transparent
                ),
                center = c3,
                radius = r3
            ),
            radius = r3,
            center = c3
        )
    }
}

@Composable
internal fun AuroraGlassSurface(
    modifier: Modifier = Modifier,
    accent: Color = LocalSectionAccent.current,
    cornerRadius: Dp = 28.dp,
    contentPadding: PaddingValues = PaddingValues(20.dp),
    verticalSpacing: Dp = 9.dp,
    content: @Composable ColumnScope.() -> Unit
) {
    val shape = RoundedCornerShape(cornerRadius)
    val glassFill = Brush.verticalGradient(
        colors = listOf(
            AuroraPalette.GlassSurfaceHighlight.copy(alpha = 0.78f),
            AuroraPalette.GlassSurface.copy(alpha = 0.70f),
            AuroraPalette.GlassInset
        )
    )
    val glassBorder = Brush.linearGradient(
        colors = listOf(
            AuroraPalette.GlassBorderBright,
            accent.copy(alpha = 0.40f),
            AuroraPalette.GlassBorderSoft
        )
    )
    Box(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 14.dp,
                shape = shape,
                ambientColor = accent.copy(alpha = 0.18f),
                spotColor = Color.Black.copy(alpha = 0.45f)
            )
            .clip(shape)
            .background(glassFill)
            .border(1.1.dp, glassBorder, shape)
    ) {
        CompositionLocalProvider(LocalContentColor provides AuroraPalette.TextPrimary) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(contentPadding),
                verticalArrangement = Arrangement.spacedBy(verticalSpacing),
                content = content
            )
        }
    }
}

@Composable
internal fun AuroraGlassInset(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 22.dp,
    accent: Color = LocalSectionAccent.current,
    contentPadding: PaddingValues = PaddingValues(12.dp),
    verticalSpacing: Dp = 8.dp,
    content: @Composable ColumnScope.() -> Unit
) {
    val shape = RoundedCornerShape(cornerRadius)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(
                Brush.verticalGradient(
                    listOf(
                        AuroraPalette.GlassInset.copy(alpha = 0.88f),
                        AuroraPalette.GlassInset
                    )
                )
            )
            .border(
                1.dp,
                Brush.linearGradient(
                    listOf(
                        Color.White.copy(alpha = 0.16f),
                        accent.copy(alpha = 0.24f),
                        AuroraPalette.GlassBorderSoft
                    )
                ),
                shape
            )
            .padding(contentPadding),
        verticalArrangement = Arrangement.spacedBy(verticalSpacing),
        content = content
    )
}

@Composable
internal fun AuroraCategoryHeader(
    icon: ImageVector,
    title: String,
    subtitle: String = "",
    accent: Color = LocalSectionAccent.current,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 2.dp, vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Box(
            modifier = Modifier
                .size(32.dp)
                .clip(RoundedCornerShape(11.dp))
                .background(
                    Brush.linearGradient(
                        listOf(accent.copy(alpha = 0.34f), accent.copy(alpha = 0.12f))
                    )
                )
                .border(1.dp, accent.copy(alpha = 0.48f), RoundedCornerShape(11.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = accent,
                modifier = Modifier.size(17.dp)
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            MaterialText(
                text = title,
                color = AuroraPalette.TextPrimary,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.SansSerif,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if (subtitle.isNotBlank()) {
                MaterialText(
                    text = subtitle,
                    color = AuroraPalette.TextSecondary.copy(alpha = 0.82f),
                    fontSize = 10.sp,
                    fontFamily = FontFamily.SansSerif,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
internal fun AuroraStatusBadge(
    text: String,
    accent: Color = LocalSectionAccent.current,
    icon: ImageVector? = null,
    pulsing: Boolean = false,
    modifier: Modifier = Modifier
) {
    val transition = rememberInfiniteTransition(label = "statusBadgePulse")
    val dotAlpha by transition.animateFloat(
        initialValue = 0.45f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(900), RepeatMode.Reverse),
        label = "statusBadgeDotAlpha"
    )
    val shape = RoundedCornerShape(999.dp)
    Row(
        modifier = modifier
            .clip(shape)
            .background(
                Brush.horizontalGradient(
                    listOf(accent.copy(alpha = 0.22f), AuroraPalette.GlassControl.copy(alpha = 0.78f))
                )
            )
            .border(1.dp, accent.copy(alpha = 0.44f), shape)
            .padding(horizontal = 11.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = accent,
                modifier = Modifier.size(13.dp)
            )
        } else if (pulsing) {
            Box(
                modifier = Modifier
                    .size(7.dp)
                    .clip(CircleShape)
                    .background(accent.copy(alpha = dotAlpha))
            )
        }
        MaterialText(
            text = text,
            color = AuroraPalette.TextPrimary.copy(alpha = 0.94f),
            fontSize = 10.5.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.SansSerif,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
internal fun AuroraGlassButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    enabled: Boolean = true,
    style: AuroraButtonStyle = AuroraButtonStyle.Glass,
    accent: Color = LocalSectionAccent.current,
    height: Dp = 44.dp
) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed && enabled) 0.965f else 1f,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "auroraBtnScale"
    )
    val shape = RoundedCornerShape(18.dp)
    val container = when (style) {
        AuroraButtonStyle.Primary -> accent.copy(alpha = 0.34f)
        AuroraButtonStyle.Danger -> AuroraPalette.StatusDanger.copy(alpha = 0.30f)
        AuroraButtonStyle.Glass -> AuroraPalette.GlassControl
    }
    val borderColor = when (style) {
        AuroraButtonStyle.Primary -> accent.copy(alpha = 0.68f)
        AuroraButtonStyle.Danger -> AuroraPalette.StatusDanger.copy(alpha = 0.60f)
        AuroraButtonStyle.Glass -> AuroraPalette.GlassBorderSoft
    }

    Button(
        onClick = onClick,
        enabled = enabled,
        interactionSource = interaction,
        modifier = modifier
            .height(height)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            },
        shape = shape,
        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 0.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = container,
            contentColor = AuroraPalette.TextPrimary,
            disabledContainerColor = AuroraPalette.GlassInset.copy(alpha = 0.52f),
            disabledContentColor = AuroraPalette.TextSecondary.copy(alpha = 0.52f)
        ),
        border = BorderStroke(1.dp, if (enabled) borderColor else AuroraPalette.GlassBorderSoft.copy(alpha = 0.14f))
    ) {
        if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(16.dp)
            )
            Spacer(Modifier.width(7.dp))
        }
        MaterialText(
            text = text,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            fontFamily = FontFamily.SansSerif,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
internal fun AuroraGlassSectionToggle(
    label: String,
    expanded: Boolean,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    accent: Color = LocalSectionAccent.current,
    onClick: () -> Unit
) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.975f else 1f,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "toggleScale"
    )
    val chevronRotation by animateFloatAsState(
        targetValue = if (expanded) 180f else 0f,
        animationSpec = tween(260, easing = FastOutSlowInEasing),
        label = "chevronRotation"
    )
    val shape = RoundedCornerShape(18.dp)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clip(shape)
            .background(
                if (expanded) accent.copy(alpha = 0.24f) else AuroraPalette.GlassControl
            )
            .border(
                1.dp,
                if (expanded) accent.copy(alpha = 0.58f) else AuroraPalette.GlassBorderSoft,
                shape
            )
            .clickable(interactionSource = interaction, indication = null, onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 11.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = if (expanded) accent else AuroraPalette.TextSecondary,
            modifier = Modifier.size(18.dp)
        )
        MaterialText(
            text = label,
            color = AuroraPalette.TextPrimary,
            fontSize = 12.5.sp,
            fontWeight = FontWeight.SemiBold,
            fontFamily = FontFamily.SansSerif,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f)
        )
        Icon(
            imageVector = Icons.Rounded.ExpandMore,
            contentDescription = null,
            tint = if (expanded) accent else AuroraPalette.TextSecondary,
            modifier = Modifier
                .size(20.dp)
                .graphicsLayer { rotationZ = chevronRotation }
        )
    }
}

@Composable
internal fun AuroraExpandableSection(
    visible: Boolean,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    AnimatedVisibility(
        visible = visible,
        modifier = modifier,
        enter = fadeIn(tween(240)) + expandVertically(tween(280, easing = FastOutSlowInEasing)),
        exit = fadeOut(tween(180)) + shrinkVertically(tween(220, easing = FastOutSlowInEasing))
    ) {
        Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            content()
        }
    }
}

@Composable
internal fun auroraTextFieldColors(accent: Color = LocalSectionAccent.current) =
    OutlinedTextFieldDefaults.colors(
        focusedTextColor = AuroraPalette.TextPrimary,
        unfocusedTextColor = AuroraPalette.TextPrimary,
        disabledTextColor = AuroraPalette.TextSecondary.copy(alpha = 0.72f),
        focusedContainerColor = AuroraPalette.GlassInset.copy(alpha = 0.72f),
        unfocusedContainerColor = AuroraPalette.GlassInset.copy(alpha = 0.56f),
        disabledContainerColor = AuroraPalette.GlassInset.copy(alpha = 0.36f),
        focusedLabelColor = accent,
        unfocusedLabelColor = AuroraPalette.TextSecondary,
        focusedBorderColor = accent.copy(alpha = 0.82f),
        unfocusedBorderColor = AuroraPalette.GlassBorderSoft,
        cursorColor = accent
    )

@Composable
internal fun AuroraConnectOrb(
    active: Boolean,
    connected: Boolean,
    label: String,
    accent: Color,
    enabled: Boolean = true,
    onClick: () -> Unit
) {
    val orbColor by animateColorAsState(
        targetValue = when {
            connected -> AuroraPalette.StatusConnected
            active -> AuroraPalette.StatusWarning
            else -> accent
        },
        animationSpec = tween(420, easing = FastOutSlowInEasing),
        label = "auroraOrbColor"
    )
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed && enabled) 0.92f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "auroraOrbPress"
    )
    val coreSize by animateDpAsState(
        targetValue = if (active) 114.dp else 122.dp,
        animationSpec = spring(stiffness = Spring.StiffnessLow),
        label = "auroraOrbSize"
    )

    val transition = rememberInfiniteTransition(label = "auroraOrbLoop")
    val spinFast by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            tween(if (active) 1450 else 4400, easing = LinearEasing),
            RepeatMode.Restart
        ),
        label = "auroraOrbSpinFast"
    )
    val spinSlow by transition.animateFloat(
        initialValue = 360f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            tween(if (active) 2500 else 7400, easing = LinearEasing),
            RepeatMode.Restart
        ),
        label = "auroraOrbSpinSlow"
    )
    val pulse by transition.animateFloat(
        initialValue = 0.86f,
        targetValue = 1.06f,
        animationSpec = infiniteRepeatable(tween(1600, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "auroraOrbPulse"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(164.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(150.dp)) {
            val radius = size.minDimension / 2f
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        orbColor.copy(alpha = if (active) 0.36f else 0.22f),
                        Color.Transparent
                    ),
                    radius = radius * pulse
                ),
                radius = radius * pulse
            )
            drawCircle(
                color = Color.White.copy(alpha = 0.10f),
                radius = radius - 6.dp.toPx(),
                style = Stroke(width = 1.5.dp.toPx())
            )
            rotate(spinFast) {
                drawArc(
                    brush = Brush.sweepGradient(
                        listOf(Color.Transparent, orbColor.copy(alpha = 0.92f), Color.White.copy(alpha = 0.95f))
                    ),
                    startAngle = -90f,
                    sweepAngle = if (active) 152f else 98f,
                    useCenter = false,
                    topLeft = Offset(6.dp.toPx(), 6.dp.toPx()),
                    size = Size(size.width - 12.dp.toPx(), size.height - 12.dp.toPx()),
                    style = Stroke(width = 4.2.dp.toPx(), cap = StrokeCap.Round)
                )
            }
            rotate(spinSlow) {
                drawArc(
                    color = orbColor.copy(alpha = 0.50f),
                    startAngle = 45f,
                    sweepAngle = 74f,
                    useCenter = false,
                    topLeft = Offset(13.dp.toPx(), 13.dp.toPx()),
                    size = Size(size.width - 26.dp.toPx(), size.height - 26.dp.toPx()),
                    style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round)
                )
            }
        }

        Box(
            modifier = Modifier
                .size(coreSize)
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                    alpha = if (enabled) 1f else 0.58f
                }
                .shadow(
                    elevation = 18.dp,
                    shape = CircleShape,
                    ambientColor = orbColor.copy(alpha = 0.45f),
                    spotColor = orbColor.copy(alpha = 0.55f)
                )
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        listOf(
                            Color.White.copy(alpha = 0.30f),
                            orbColor.copy(alpha = if (active) 0.64f else 0.46f),
                            AuroraPalette.GlassInset
                        )
                    )
                )
                .border(
                    1.5.dp,
                    Brush.linearGradient(
                        listOf(
                            Color.White.copy(alpha = 0.72f),
                            orbColor.copy(alpha = 0.74f),
                            Color.White.copy(alpha = 0.22f)
                        )
                    ),
                    CircleShape
                )
                .clickable(enabled = enabled, interactionSource = interaction, indication = null) {
                    runCatching { onClick() }
                },
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(coreSize - 18.dp)
                    .clip(CircleShape)
                    .background(Color.Black.copy(alpha = 0.14f))
                    .border(1.dp, Color.White.copy(alpha = 0.22f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = if (active) Icons.Rounded.Stop else Icons.Rounded.PowerSettingsNew,
                        contentDescription = label,
                        tint = Color.White,
                        modifier = Modifier.size(36.dp)
                    )
                    Spacer(Modifier.height(4.dp))
                    MaterialText(
                        text = label,
                        color = Color.White,
                        fontSize = if (label.length > 11) 8.sp else 9.5.sp,
                        fontWeight = FontWeight.ExtraBold,
                        fontFamily = FontFamily.SansSerif,
                        letterSpacing = 0.35.sp,
                        textAlign = TextAlign.Center,
                        maxLines = 1
                    )
                }
            }
        }
    }
}
