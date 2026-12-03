package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.CobaltNightGlow
import com.example.ui.theme.ElectricCyanGlow
import com.example.ui.theme.ElectricPulseBlue
import com.example.ui.theme.GlassCardElevated
import com.example.ui.theme.GlassCardSurface
import com.example.ui.theme.GlassHighlightBorder
import com.example.ui.theme.GlassRecessShadow
import com.example.ui.theme.MutedSlateText
import com.example.ui.theme.ObsidianCanvas
import com.example.ui.theme.SoftCreamText
import com.example.ui.theme.VitalityAmber
import com.example.ui.theme.WarmBronzeGlow
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun AtmosphericSportBackground(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianCanvas)
            .drawWithCache {
                val warmCenter = Offset(size.width * 0.88f, size.height * 0.12f)
                val warmRadius = size.width * 0.85f
                val warmBrush = Brush.radialGradient(
                    colors = listOf(WarmBronzeGlow.copy(alpha = 0.62f), Color.Transparent),
                    center = warmCenter,
                    radius = warmRadius
                )
                val coolCenter = Offset(size.width * 0.12f, size.height * 0.52f)
                val coolRadius = size.width * 0.9f
                val coolBrush = Brush.radialGradient(
                    colors = listOf(CobaltNightGlow.copy(alpha = 0.68f), Color.Transparent),
                    center = coolCenter,
                    radius = coolRadius
                )
                onDrawBehind {
                    drawCircle(brush = warmBrush, center = warmCenter, radius = warmRadius)
                    drawCircle(brush = coolBrush, center = coolCenter, radius = coolRadius)
                }
            }
    ) {
        content()
    }
}

@Composable
fun GlassNeumorphicCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 24.dp,
    elevated: Boolean = false,
    accentGlow: Color? = null,
    contentPadding: PaddingValues = PaddingValues(18.dp),
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val shape = remember(cornerRadius) { RoundedCornerShape(cornerRadius) }
    val baseBg = if (elevated) GlassCardElevated else GlassCardSurface
    val borderBrush = remember(accentGlow) {
        Brush.linearGradient(
            colors = listOf(
                accentGlow?.copy(alpha = 0.58f) ?: GlassHighlightBorder,
                Color.White.copy(alpha = 0.08f),
                GlassRecessShadow
            )
        )
    }

    Surface(
        modifier = modifier
            .clip(shape)
            .then(
                if (onClick != null) {
                    Modifier.clickable(onClick = onClick)
                } else {
                    Modifier
                }
            )
            .border(width = 1.dp, brush = borderBrush, shape = shape),
        shape = shape,
        color = baseBg,
        tonalElevation = 0.dp,
        shadowElevation = 0.dp
    ) {
        Column(
            modifier = Modifier.padding(contentPadding),
            content = content
        )
    }
}

@Composable
fun SportyTogglePill(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
    accentColor: Color = ElectricPulseBlue
) {
    val shape = remember { RoundedCornerShape(50) }
    val bgColor = if (selected) accentColor else GlassCardSurface
    val contentColor = if (selected) SoftCreamText else MutedSlateText
    val borderColor = if (selected) ElectricCyanGlow.copy(alpha = 0.8f) else GlassHighlightBorder

    Surface(
        onClick = onClick,
        modifier = modifier.minimumInteractiveComponentSize(),
        shape = shape,
        color = bgColor,
        border = BorderStroke(1.dp, borderColor),
        shadowElevation = 0.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            if (leadingIcon != null) {
                Icon(
                    imageVector = leadingIcon,
                    contentDescription = null,
                    tint = contentColor,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = contentColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun NeumorphicStepperButton(
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val borderBrush = remember {
        Brush.linearGradient(listOf(GlassHighlightBorder, GlassRecessShadow))
    }
    Surface(
        onClick = onClick,
        modifier = modifier
            .minimumInteractiveComponentSize()
            .size(48.dp)
            .border(1.dp, borderBrush, CircleShape),
        shape = CircleShape,
        color = GlassCardElevated,
        shadowElevation = 0.dp
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = SoftCreamText,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
fun CircularSportGoalDial(
    completedMinutes: Int,
    targetMinutes: Int,
    modifier: Modifier = Modifier,
    dialSize: Dp = 178.dp
) {
    val safeTarget = targetMinutes.coerceAtLeast(1)
    val rawProgress = (completedMinutes.toFloat() / safeTarget.toFloat()).coerceIn(0f, 1f)
    val animatedProgress by animateFloatAsState(
        targetValue = rawProgress,
        animationSpec = spring(stiffness = 220f),
        label = "goalDialProgress"
    )

    Box(
        modifier = modifier.size(dialSize),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .drawWithCache {
                    val strokePx = 14.dp.toPx()
                    val inset = strokePx / 2f + 6.dp.toPx()
                    val arcSize = Size(size.width - inset * 2f, size.height - inset * 2f)
                    val topLeft = Offset(inset, inset)
                    val trackColor = Color.White.copy(alpha = 0.08f)
                    val arcStroke = Stroke(width = strokePx, cap = StrokeCap.Round)
                    val sweepBrush = Brush.sweepGradient(
                        colors = listOf(
                            ElectricPulseBlue,
                            ElectricCyanGlow,
                            VitalityAmber,
                            ElectricPulseBlue
                        )
                    )
                    val glowRadius = 11.dp.toPx()
                    val knobRadius = 5.5.dp.toPx()
                    val glowColor = ElectricCyanGlow.copy(alpha = 0.35f)

                    onDrawBehind {
                        val startAngle = 140f
                        val totalSweep = 260f

                        drawArc(
                            color = trackColor,
                            startAngle = startAngle,
                            sweepAngle = totalSweep,
                            useCenter = false,
                            topLeft = topLeft,
                            size = arcSize,
                            style = arcStroke
                        )

                        val activeSweep = totalSweep * animatedProgress
                        if (activeSweep > 1f) {
                            drawArc(
                                brush = sweepBrush,
                                startAngle = startAngle,
                                sweepAngle = activeSweep,
                                useCenter = false,
                                topLeft = topLeft,
                                size = arcSize,
                                style = arcStroke
                            )
                        }

                        val angleRad = (startAngle + activeSweep) * (PI / 180.0)
                        val radius = arcSize.width / 2f
                        val cx = size.width / 2f + (radius * cos(angleRad)).toFloat()
                        val cy = size.height / 2f + (radius * sin(angleRad)).toFloat()
                        val center = Offset(cx, cy)
                        drawCircle(color = glowColor, radius = glowRadius, center = center)
                        drawCircle(color = SoftCreamText, radius = knobRadius, center = center)
                    }
                }
        )

        Surface(
            modifier = Modifier.size(dialSize * 0.62f),
            shape = CircleShape,
            color = GlassCardElevated,
            border = BorderStroke(1.dp, GlassHighlightBorder),
            shadowElevation = 0.dp
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Aktif Hari Ini",
                    style = MaterialTheme.typography.labelSmall,
                    color = MutedSlateText
                )
                Text(
                    text = "$completedMinutes",
                    style = MaterialTheme.typography.displayMedium,
                    color = SoftCreamText,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "/ $safeTarget mnt",
                    style = MaterialTheme.typography.labelMedium,
                    color = ElectricCyanGlow
                )
            }
        }
    }
}

@Immutable
data class FloatingNavItem(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

@Composable
fun FloatingGlassBottomBar(
    items: List<FloatingNavItem>,
    currentRoute: String,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val barShape = remember { RoundedCornerShape(32.dp) }
    val barBorder = remember {
        Brush.linearGradient(listOf(GlassHighlightBorder, GlassRecessShadow))
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .windowInsetsPadding(WindowInsets.navigationBars)
            .padding(horizontal = 20.dp, vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            modifier = Modifier
                .widthIn(max = 520.dp)
                .fillMaxWidth()
                .border(1.dp, barBorder, barShape),
            shape = barShape,
            color = GlassCardElevated.copy(alpha = 0.96f),
            shadowElevation = 0.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                items.forEach { item ->
                    val selected = currentRoute == item.route
                    val pillColor by animateColorAsState(
                        targetValue = if (selected) ElectricPulseBlue.copy(alpha = 0.24f) else Color.Transparent,
                        animationSpec = spring(),
                        label = "navPill"
                    )
                    val iconTint by animateColorAsState(
                        targetValue = if (selected) ElectricCyanGlow else MutedSlateText,
                        animationSpec = spring(),
                        label = "navTint"
                    )

                    Surface(
                        onClick = { onNavigate(item.route) },
                        modifier = Modifier
                            .weight(1f)
                            .minimumInteractiveComponentSize()
                            .height(52.dp)
                            .testTag(item.testTag),
                        shape = RoundedCornerShape(26.dp),
                        color = pillColor,
                        border = if (selected) BorderStroke(1.dp, ElectricPulseBlue.copy(alpha = 0.65f)) else null,
                        shadowElevation = 0.dp
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(horizontal = 8.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                contentDescription = item.label,
                                tint = iconTint,
                                modifier = Modifier.size(21.dp)
                            )
                            if (selected) {
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = item.label,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = SoftCreamText,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

fun formatRupiah(amount: Int): String {
    val str = amount.toString()
    val sb = StringBuilder()
    var count = 0
    for (i in str.length - 1 downTo 0) {
        sb.append(str[i])
        count++
        if (count % 3 == 0 && i != 0) {
            sb.append('.')
        }
    }
    return "Rp${sb.reverse()}"
}
