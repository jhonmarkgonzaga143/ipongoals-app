package com.example.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.components.AnimatedLinearGameBar
import com.example.ui.components.CosmicBackground
import com.example.ui.components.FloatingCoinsOverlay
import com.example.ui.i18n.LocalStrings
import com.example.ui.theme.CyanBright
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.EmeraldGreen
import com.example.ui.theme.GoldGlow
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.BannerPurple
import com.example.ui.theme.TextLavender
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    isReady: Boolean,
    onboardingCompleted: Boolean,
    questionnaireCompleted: Boolean,
    onNavigateNext: (destination: String) -> Unit
) {
    val infinite = rememberInfiniteTransition(label = "splash_anim")
    val mascotScale by infinite.animateFloat(
        initialValue = 0.97f,
        targetValue = 1.03f,
        animationSpec = infiniteRepeatable(
            animation = tween(1150, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "mascot_pulse"
    )
    var loadProgress by remember { mutableFloatStateOf(0.15f) }

    LaunchedEffect(isReady) {
        loadProgress = 0.45f
        delay(550)
        loadProgress = 0.8f
        delay(750)
        loadProgress = 1f
        if (isReady) {
            delay(350)
            val target = when {
                questionnaireCompleted -> "home"
                onboardingCompleted -> "questionnaire"
                else -> "onboarding"
            }
            onNavigateNext(target)
        }
    }

    CosmicBackground {
        Image(
            painter = painterResource(id = R.drawable.img_twilight_city_1796312920442),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .alpha(0.32f)
        )
        FloatingCoinsOverlay(
            modifier = Modifier.fillMaxSize(),
            coinCount = 8
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            val badgeShape = RoundedCornerShape(40.dp)
            Box(
                modifier = Modifier
                    .size(188.dp)
                    .scale(mascotScale)
                    .shadow(
                        elevation = 24.dp,
                        shape = badgeShape,
                        ambientColor = CyanBright,
                        spotColor = BannerPurple
                    )
                    .clip(badgeShape)
                    .border(
                        width = 2.5.dp,
                        brush = Brush.linearGradient(
                            colors = listOf(CyanBright, ElectricBlue, GoldGlow)
                        ),
                        shape = badgeShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_ipongoals_master),
                    contentDescription = "IponGoals Official Emblem",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            val strings = LocalStrings.current
            Text(
                text = strings.tagline,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = GoldPrimary
            )

            Spacer(modifier = Modifier.height(26.dp))

            AnimatedLinearGameBar(
                progress = loadProgress,
                height = 12.dp,
                fillColors = listOf(GoldPrimary, EmeraldGreen, CyanBright),
                modifier = Modifier
                    .widthIn(max = 260.dp)
                    .fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = strings.splashPreparing,
                style = MaterialTheme.typography.bodyMedium,
                color = TextLavender
            )
        }
    }
}
