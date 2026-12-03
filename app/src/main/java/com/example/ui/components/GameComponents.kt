package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.DirectionsBike
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.FlightTakeoff
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Smartphone
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.filled.TrackChanges
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.AvatarOption
import com.example.data.model.GoalCategory
import com.example.ui.theme.BannerMagenta
import com.example.ui.theme.BannerPurple
import com.example.ui.theme.BorderGlowBlue
import com.example.ui.theme.BorderGlowPink
import com.example.ui.theme.CardNavy
import com.example.ui.theme.CardNavyLight
import com.example.ui.theme.CyanBright
import com.example.ui.theme.CyanDeep
import com.example.ui.theme.EmeraldDeep
import com.example.ui.theme.EmeraldGreen
import com.example.ui.theme.GoldDeep
import com.example.ui.theme.GoldGlow
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.HotPink
import com.example.ui.i18n.LocalStrings
import com.example.ui.theme.LocalIponColors
import com.example.ui.theme.NavBarBg
import com.example.ui.theme.TextLavender
import com.example.ui.theme.TextWhite
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun CosmicBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val iponColors = LocalIponColors.current
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(iponColors.bgTop, iponColors.bgBottom)
                )
            ),
        content = content
    )
}

@Composable
fun PhilippineFlagBadge(modifier: Modifier = Modifier) {
    Canvas(
        modifier = modifier
            .size(width = 28.dp, height = 18.dp)
            .clip(RoundedCornerShape(4.dp))
            .border(1.dp, Color.White.copy(alpha = 0.6f), RoundedCornerShape(4.dp))
    ) {
        val w = size.width
        val h = size.height
        // Blue top half, Red bottom half
        drawRect(color = Color(0xFF0038A8), topLeft = Offset.Zero, size = Size(w, h / 2f))
        drawRect(color = Color(0xFFCE1126), topLeft = Offset(0f, h / 2f), size = Size(w, h / 2f))
        // White triangle on left
        val path = androidx.compose.ui.graphics.Path().apply {
            moveTo(0f, 0f)
            lineTo(w * 0.45f, h / 2f)
            lineTo(0f, h)
            close()
        }
        drawPath(path = path, color = Color.White)
        // Golden sun dot
        drawCircle(color = Color(0xFFFCD116), radius = h * 0.14f, center = Offset(w * 0.17f, h / 2f))
    }
}

@Composable
fun IponGoalsLogoBadge(
    modifier: Modifier = Modifier,
    compact: Boolean = false,
    showFlag: Boolean = false
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            if (showFlag) {
                PhilippineFlagBadge()
                Spacer(modifier = Modifier.width(6.dp))
            }
            // Gold Peso Coin emblem + upward cyan-green arrow
            Box(
                modifier = Modifier
                    .size(if (compact) 28.dp else 44.dp)
                    .shadow(8.dp, CircleShape, ambientColor = GoldPrimary, spotColor = GoldPrimary)
                    .clip(CircleShape)
                    .background(
                        Brush.radialGradient(listOf(GoldGlow, GoldPrimary, GoldDeep))
                    )
                    .border(2.dp, Color(0xFFFFF5C0), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "₱",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontSize = if (compact) 16.sp else 24.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF5A3200)
                    )
                )
            }
            Spacer(modifier = Modifier.width(5.dp))
            Box(
                modifier = Modifier
                    .background(
                        Brush.horizontalGradient(listOf(CyanBright, EmeraldGreen)),
                        RoundedCornerShape(10.dp)
                    )
                    .padding(horizontal = 5.dp, vertical = 2.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.TrendingUp,
                    contentDescription = "Growth",
                    tint = Color(0xFF042416),
                    modifier = Modifier.size(if (compact) 13.dp else 18.dp)
                )
            }
        }
        Spacer(modifier = Modifier.height(1.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "Ipon",
                style = MaterialTheme.typography.displayMedium.copy(
                    fontSize = if (compact) 23.sp else 36.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = TextWhite
                )
            )
            Text(
                text = "Goals",
                style = MaterialTheme.typography.displayMedium.copy(
                    fontSize = if (compact) 23.sp else 36.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = GoldPrimary
                )
            )
        }
        Text(
            text = LocalStrings.current.tagline,
            style = MaterialTheme.typography.labelLarge.copy(
                fontSize = if (compact) 11.sp else 14.sp,
                color = GoldGlow,
                letterSpacing = 0.5.sp
            )
        )
    }
}

@Composable
fun CoolPiggyMascotBadge(
    size: Dp = 94.dp,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 6.dp)
                .shadow(14.dp, RoundedCornerShape(22.dp), ambientColor = HotPink, spotColor = GoldPrimary)
                .clip(RoundedCornerShape(22.dp))
                .border(2.dp, GoldPrimary.copy(alpha = 0.85f), RoundedCornerShape(22.dp))
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_piggy_mascot_1796312920907),
                contentDescription = "Cool Piggy Mascot",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }
        // Golden Crown emblem at top
        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .clip(RoundedCornerShape(50))
                .background(Brush.horizontalGradient(listOf(GoldGlow, GoldPrimary)))
                .border(1.dp, Color.White, RoundedCornerShape(50))
                .padding(horizontal = 8.dp, vertical = 2.dp)
        ) {
            Text(
                text = "👑 BOSS",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = 9.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF3E1F00)
                )
            )
        }
    }
}

@Composable
fun StreakCheckCalendarGraphic(
    streakDays: Int,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(Color(0xFFFFF8EE))
            .border(1.5.dp, Color(0xFFFFE0B2), RoundedCornerShape(14.dp))
            .padding(bottom = 5.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Red calendar header with rings
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(14.dp)
                .background(Brush.horizontalGradient(listOf(Color(0xFFEF4444), Color(0xFFDC2626))))
        )
        Spacer(modifier = Modifier.height(4.dp))
        val checksShown = streakDays.coerceIn(1, 12)
        for (r in 0 until 3) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(3.dp),
                modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.5.dp)
            ) {
                for (c in 0 until 4) {
                    val idx = r * 4 + c + 1
                    val filled = idx <= checksShown
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(
                                if (idx == checksShown) GoldPrimary
                                else if (filled) EmeraldGreen
                                else Color(0xFFE5E7EB)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        if (filled) {
                            Text(
                                text = if (idx == checksShown) "★" else "✓",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontSize = 8.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = if (idx == checksShown) Color(0xFF422006) else Color.White
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun GlowingGameCard(
    modifier: Modifier = Modifier,
    borderColor: Color = BorderGlowBlue,
    gradientColors: List<Color> = listOf(CardNavyLight, CardNavy),
    cornerRadius: Dp = 22.dp,
    contentPadding: PaddingValues = PaddingValues(16.dp),
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val shape = RoundedCornerShape(cornerRadius)
    val clickableModifier = if (onClick != null) {
        Modifier.clickable(onClick = onClick)
    } else {
        Modifier
    }
    Box(
        modifier = modifier
            .shadow(10.dp, shape, ambientColor = borderColor.copy(alpha = 0.4f), spotColor = borderColor.copy(alpha = 0.5f))
            .clip(shape)
            .background(Brush.verticalGradient(gradientColors))
            .border(1.5.dp, borderColor.copy(alpha = 0.75f), shape)
            .then(clickableModifier)
            .padding(contentPadding)
    ) {
        Column(content = content)
    }
}

@Composable
fun GamePillButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String = "",
    gradientColors: List<Color> = listOf(GoldGlow, GoldPrimary, GoldDeep),
    textColor: Color = Color(0xFF2D1600),
    showPlayArrow: Boolean = true,
    enabled: Boolean = true,
    height: Dp = 44.dp,
    fontSize: TextUnit = 14.sp
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.95f else 1f,
        animationSpec = spring(dampingRatio = 0.6f),
        label = "btn_scale"
    )
    val shape = RoundedCornerShape(50)
    val effectiveColors = if (enabled) gradientColors else listOf(Color(0xFF474473), Color(0xFF333056))
    val effectiveTextColor = if (enabled) textColor else TextLavender.copy(alpha = 0.6f)

    Surface(
        onClick = onClick,
        enabled = enabled,
        interactionSource = interactionSource,
        shape = shape,
        color = Color.Transparent,
        border = BorderStroke(1.5.dp, Color.White.copy(alpha = if (enabled) 0.45f else 0.15f)),
        shadowElevation = if (enabled) 8.dp else 0.dp,
        modifier = modifier
            .scale(scale)
            .height(height)
            .minimumInteractiveComponentSize()
            .then(if (testTag.isNotEmpty()) Modifier.testTag(testTag) else Modifier)
            .clip(shape)
            .background(Brush.verticalGradient(effectiveColors))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge.copy(
                    fontSize = fontSize,
                    fontWeight = FontWeight.Bold,
                    color = effectiveTextColor
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if (showPlayArrow) {
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    imageVector = Icons.Filled.PlayArrow,
                    contentDescription = null,
                    tint = effectiveTextColor,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@Composable
fun AnimatedCircularSavingsRing(
    progress: Float,
    percentageText: String,
    modifier: Modifier = Modifier,
    size: Dp = 108.dp,
    strokeWidth: Dp = 11.dp
) {
    val animatedProgress by animateFloatAsState(
        targetValue = progress.coerceIn(0f, 1f),
        animationSpec = tween(durationMillis = 850, easing = FastOutSlowInEasing),
        label = "ring_progress"
    )

    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokePx = strokeWidth.toPx()
            val inset = strokePx / 2f
            val arcSize = Size(this.size.width - strokePx, this.size.height - strokePx)
            // Track
            drawArc(
                color = Color(0xFF2B2868),
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = strokePx, cap = StrokeCap.Round)
            )
            // Active glowing gradient arc
            if (animatedProgress > 0.005f) {
                drawArc(
                    brush = Brush.sweepGradient(
                        colors = listOf(CyanBright, EmeraldGreen, Color(0xFF84FF6B), CyanBright)
                    ),
                    startAngle = -90f,
                    sweepAngle = 360f * animatedProgress,
                    useCenter = false,
                    topLeft = Offset(inset, inset),
                    size = arcSize,
                    style = Stroke(width = strokePx, cap = StrokeCap.Round)
                )
            }
        }
        Text(
            text = percentageText,
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.ExtraBold,
                color = TextWhite
            )
        )
    }
}

@Composable
fun AnimatedLinearGameBar(
    progress: Float,
    modifier: Modifier = Modifier,
    height: Dp = 12.dp,
    trackColor: Color = Color(0xFF2C2768),
    fillColors: List<Color> = listOf(EmeraldGreen, Color(0xFF8CFF4B))
) {
    val animatedProgress by animateFloatAsState(
        targetValue = progress.coerceIn(0f, 1f),
        animationSpec = tween(700, easing = FastOutSlowInEasing),
        label = "bar_progress"
    )

    Box(
        modifier = modifier
            .height(height)
            .clip(RoundedCornerShape(50))
            .background(trackColor)
            .border(1.dp, Color.White.copy(alpha = 0.14f), RoundedCornerShape(50))
    ) {
        if (animatedProgress > 0f) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(animatedProgress.coerceAtLeast(0.03f))
                    .height(height)
                    .clip(RoundedCornerShape(50))
                    .background(Brush.horizontalGradient(fillColors))
            )
        }
    }
}

@Composable
fun AvatarBadge(
    avatarOption: AvatarOption,
    size: Dp = 64.dp,
    modifier: Modifier = Modifier
) {
    val ringBrush = Brush.linearGradient(listOf(GoldGlow, GoldPrimary, CyanBright))
    Box(
        modifier = modifier
            .size(size)
            .shadow(10.dp, CircleShape, ambientColor = GoldPrimary, spotColor = GoldPrimary)
            .clip(CircleShape)
            .background(Color(0xFF1A1A4E))
            .border(3.dp, ringBrush, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        when (avatarOption) {
            AvatarOption.CROWN_SAVER -> {
                Image(
                    painter = painterResource(id = R.drawable.img_avatar_saver_1796312920792),
                    contentDescription = avatarOption.label,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }
            AvatarOption.PIGGY_HERO -> {
                Image(
                    painter = painterResource(id = R.drawable.img_piggy_mascot_1796312920907),
                    contentDescription = avatarOption.label,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }
            AvatarOption.COIN_WIZARD -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Brush.radialGradient(listOf(BannerPurple, CardNavy))),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "₱",
                        style = MaterialTheme.typography.headlineLarge.copy(
                            color = GoldPrimary,
                            fontWeight = FontWeight.ExtraBold
                        )
                    )
                }
            }
            AvatarOption.STAR_CHASER -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Brush.radialGradient(listOf(BannerMagenta, CardNavy))),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.EmojiEvents,
                        contentDescription = avatarOption.label,
                        tint = GoldGlow,
                        modifier = Modifier.size(size * 0.55f)
                    )
                }
            }
        }
    }
}

@Composable
fun GoalCategoryIconBadge(
    category: GoalCategory,
    size: Dp = 44.dp,
    modifier: Modifier = Modifier
) {
    val (bgColors, icon, tint) = when (category) {
        GoalCategory.SMARTPHONE -> Triple(
            listOf(Color(0xFF3B82F6), Color(0xFF1D4ED8)),
            Icons.Filled.Smartphone,
            TextWhite
        )
        GoalCategory.GAMING_SETUP -> Triple(
            listOf(Color(0xFF8B5CF6), Color(0xFF4C1D95)),
            Icons.Filled.SportsEsports,
            CyanBright
        )
        GoalCategory.TRAVEL -> Triple(
            listOf(Color(0xFF06B6D4), Color(0xFF0369A1)),
            Icons.Filled.FlightTakeoff,
            TextWhite
        )
        GoalCategory.EDUCATION -> Triple(
            listOf(Color(0xFFF59E0B), Color(0xFFB45309)),
            Icons.Filled.School,
            TextWhite
        )
        GoalCategory.BICYCLE -> Triple(
            listOf(Color(0xFF10B981), Color(0xFF047857)),
            Icons.Filled.DirectionsBike,
            TextWhite
        )
        GoalCategory.PERSONAL -> Triple(
            listOf(Color(0xFFEC4899), Color(0xFF9D174D)),
            Icons.Filled.Savings,
            GoldGlow
        )
    }

    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(14.dp))
            .background(Brush.linearGradient(bgColors))
            .border(1.dp, Color.White.copy(alpha = 0.35f), RoundedCornerShape(14.dp)),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = category.label,
            tint = tint,
            modifier = Modifier.size(size * 0.58f)
        )
    }
}

@Composable
fun FloatingCoinsOverlay(
    modifier: Modifier = Modifier,
    coinCount: Int = 6
) {
    val infinite = rememberInfiniteTransition(label = "floating_coins")
    val phase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 6.283f,
        animationSpec = infiniteRepeatable(
            animation = tween(3800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "coin_phase"
    )

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        for (i in 0 until coinCount) {
            val fracX = ((i + 0.5f) / coinCount.toFloat())
            val x = w * fracX + sin(phase + i * 1.1f) * 18f
            val baseY = h * (0.15f + (i % 3) * 0.25f)
            val y = baseY + cos(phase * 1.3f + i) * 14f
            val r = 13f + (i % 3) * 4f
            drawCircle(
                color = GoldPrimary.copy(alpha = 0.22f),
                radius = r * 1.5f,
                center = Offset(x, y)
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(GoldGlow, GoldPrimary, GoldDeep),
                    center = Offset(x - r * 0.25f, y - r * 0.25f),
                    radius = r * 1.3f
                ),
                radius = r,
                center = Offset(x, y)
            )
            drawCircle(
                color = Color(0xFFFFF7CC),
                radius = r * 0.72f,
                center = Offset(x, y),
                style = Stroke(width = 1.8f)
            )
        }
    }
}

@Composable
fun ConfettiCelebrationOverlay(
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "confetti")
    val progress by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(2600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "confetti_fall"
    )

    val colors = remember {
        listOf(GoldPrimary, CyanBright, HotPink, EmeraldGreen, GoldGlow, Color(0xFFA78BFA))
    }

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val count = 28
        for (i in 0 until count) {
            val seedX = ((i * 73) % 100) / 100f
            val speed = 0.7f + (i % 5) * 0.16f
            val yFrac = ((progress * speed + (i * 0.13f)) % 1f)
            val x = w * seedX + sin(yFrac * 10f + i) * 16f
            val y = h * yFrac
            val color = colors[i % colors.size]
            drawRoundRect(
                color = color.copy(alpha = 0.85f),
                topLeft = Offset(x, y),
                size = Size(10f + (i % 4) * 3f, 6f + (i % 3) * 3f),
                cornerRadius = CornerRadius(3f, 3f)
            )
        }
    }
}

enum class BottomNavDestination(val route: String, val label: String, val icon: ImageVector) {
    HOME("home", "Home", Icons.Filled.Home),
    CHALLENGES("challenges", "Challenges", Icons.Filled.EmojiEvents),
    SAVE("daily_save", "Save", Icons.Filled.Savings),
    GOALS("goals", "Goals", Icons.Filled.TrackChanges),
    MORE("more", "More", Icons.Filled.GridView)
}

@Composable
fun IponBottomNavBar(
    currentRoute: String,
    onNavigate: (BottomNavDestination) -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = LocalStrings.current
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(
                    listOf(Color.Transparent, NavBarBg.copy(alpha = 0.96f), NavBarBg)
                )
            )
            .navigationBarsPadding()
            .padding(horizontal = 8.dp, vertical = 6.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(66.dp)
                .clip(RoundedCornerShape(22.dp))
                .background(NavBarBg)
                .border(1.dp, BorderGlowBlue.copy(alpha = 0.55f), RoundedCornerShape(22.dp))
                .padding(horizontal = 4.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BottomNavDestination.entries.forEach { dest ->
                val isSelected = currentRoute == dest.route ||
                    (dest == BottomNavDestination.CHALLENGES && currentRoute.startsWith("challenge_detail")) ||
                    (dest == BottomNavDestination.MORE && (currentRoute == "analytics" || currentRoute == "achievements" || currentRoute == "profile"))

                if (dest == BottomNavDestination.SAVE) {
                    // Center elevated glowing Piggy Save button
                    Box(
                        modifier = Modifier
                            .offset(y = (-8).dp)
                            .size(58.dp)
                            .shadow(14.dp, CircleShape, ambientColor = GoldPrimary, spotColor = HotPink)
                            .clip(CircleShape)
                            .background(
                                Brush.radialGradient(
                                    colors = listOf(Color(0xFFFF8EC7), HotPink, Color(0xFF8B1A6B))
                                )
                            )
                            .border(2.5.dp, GoldPrimary, CircleShape)
                            .clickable { onNavigate(dest) }
                            .testTag("nav_save_piggy"),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                imageVector = Icons.Filled.Savings,
                                contentDescription = "Save Now",
                                tint = TextWhite,
                                modifier = Modifier.size(26.dp)
                            )
                            Text(
                                text = "₱",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = GoldGlow
                                )
                            )
                        }
                    }
                } else {
                    val activeGradient = if (isSelected) {
                        Brush.verticalGradient(listOf(GoldGlow, GoldPrimary, GoldDeep))
                    } else null
                    val destLabel = when (dest) {
                        BottomNavDestination.HOME -> strings.navHome
                        BottomNavDestination.CHALLENGES -> strings.navChallenges
                        BottomNavDestination.SAVE -> strings.navSave
                        BottomNavDestination.GOALS -> strings.navGoals
                        BottomNavDestination.MORE -> strings.navMore
                    }
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(54.dp)
                            .padding(horizontal = 2.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .then(
                                if (activeGradient != null) Modifier.background(activeGradient) else Modifier
                            )
                            .clickable { onNavigate(dest) }
                            .testTag("nav_${dest.route}"),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = dest.icon,
                                contentDescription = destLabel,
                                tint = if (isSelected) Color(0xFF2B1700) else TextLavender,
                                modifier = Modifier.size(22.dp)
                            )
                            Text(
                                text = destLabel,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontSize = 11.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                    color = if (isSelected) Color(0xFF2B1700) else TextLavender
                                ),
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

@Composable
fun SmallChevronPill(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    color: Color = BannerPurple
) {
    Box(
        modifier = modifier
            .size(28.dp)
            .clip(CircleShape)
            .background(color)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = "Open",
            tint = TextWhite,
            modifier = Modifier.size(18.dp)
        )
    }
}
