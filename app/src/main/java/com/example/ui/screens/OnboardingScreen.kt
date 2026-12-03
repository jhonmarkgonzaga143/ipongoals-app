package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.components.AnimatedCircularSavingsRing
import com.example.ui.components.CosmicBackground
import com.example.ui.components.FloatingCoinsOverlay
import com.example.ui.components.GamePillButton
import com.example.ui.components.GlowingGameCard
import com.example.ui.components.IponGoalsLogoBadge
import com.example.ui.i18n.LocalStrings
import com.example.ui.theme.BannerMagenta
import com.example.ui.theme.BannerPurple
import com.example.ui.theme.BorderGlowPink
import com.example.ui.theme.BorderGlowViolet
import com.example.ui.theme.CardNavy
import com.example.ui.theme.CardNavyLight
import com.example.ui.theme.CyanBright
import com.example.ui.theme.CyanDeep
import com.example.ui.theme.GoldDeep
import com.example.ui.theme.GoldGlow
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.TextLavender
import com.example.ui.theme.TextWhite
import kotlinx.coroutines.launch

@Composable
fun OnboardingScreen(
    onFinished: () -> Unit
) {
    val strings = LocalStrings.current
    val pagerState = rememberPagerState(pageCount = { 3 })
    val scope = rememberCoroutineScope()

    CosmicBackground {
        Image(
            painter = painterResource(id = R.drawable.img_twilight_city_1796312920442),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .alpha(0.24f)
        )
        FloatingCoinsOverlay(modifier = Modifier.fillMaxSize(), coinCount = 5)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp, vertical = 12.dp)
                .widthIn(max = 560.dp)
                .align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IponGoalsLogoBadge(compact = true)
                TextButton(
                    onClick = onFinished,
                    modifier = Modifier.testTag("onboarding_skip_button")
                ) {
                    Text(
                        text = strings.commonSkip,
                        style = MaterialTheme.typography.labelLarge.copy(color = GoldGlow)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            HorizontalPager(
                state = pagerState,
                modifier = Modifier.weight(1f)
            ) { page ->
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    when (page) {
                        0 -> OnboardingPageStartSaving()
                        1 -> OnboardingPageChallenges()
                        else -> OnboardingPageReachGoals()
                    }
                }
            }

            // Pager dots
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(vertical = 16.dp)
            ) {
                repeat(3) { index ->
                    val active = pagerState.currentPage == index
                    Box(
                        modifier = Modifier
                            .height(10.dp)
                            .width(if (active) 28.dp else 10.dp)
                            .clip(RoundedCornerShape(50))
                            .background(if (active) GoldPrimary else TextLavender.copy(alpha = 0.35f))
                    )
                }
            }

            val isLastPage = pagerState.currentPage == 2
            GamePillButton(
                text = if (isLastPage) strings.onboardingGetStarted else strings.commonNext,
                testTag = if (isLastPage) "onboarding_get_started_button" else "onboarding_next_button",
                onClick = {
                    if (isLastPage) {
                        onFinished()
                    } else {
                        scope.launch {
                            pagerState.animateScrollToPage(pagerState.currentPage + 1)
                        }
                    }
                },
                gradientColors = if (isLastPage) {
                    listOf(GoldGlow, GoldPrimary, GoldDeep)
                } else {
                    listOf(CyanBright, CyanDeep)
                },
                textColor = if (isLastPage) Color(0xFF2D1600) else TextWhite,
                height = 52.dp,
                fontSize = 16.sp,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
private fun OnboardingPageStartSaving() {
    GlowingGameCard(
        borderColor = BorderGlowPink,
        gradientColors = listOf(Color(0xFF3E1D7A), CardNavy),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(190.dp)
                    .clip(CircleShape)
                    .border(3.dp, GoldPrimary, CircleShape)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_piggy_mascot_1796312920907),
                    contentDescription = "Piggy bank illustration",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }
            Spacer(modifier = Modifier.height(22.dp))
            val strings = LocalStrings.current
            Text(
                text = strings.onboardingPage1Title,
                style = MaterialTheme.typography.displayMedium.copy(color = TextWhite),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = strings.onboardingPage1Body,
                style = MaterialTheme.typography.bodyLarge.copy(color = TextLavender),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun OnboardingPageChallenges() {
    val strings = LocalStrings.current
    GlowingGameCard(
        borderColor = BorderGlowViolet,
        gradientColors = listOf(BannerPurple.copy(alpha = 0.45f), CardNavy),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(Brush.horizontalGradient(listOf(BannerMagenta, BannerPurple)))
                    .padding(18.dp),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RewardBadgeTile(Icons.Filled.EmojiEvents, strings.onboardingBadge30Day, GoldPrimary)
                    RewardBadgeTile(Icons.Filled.LocalFireDepartment, strings.onboardingBadgeStreaks, Color(0xFFFF7A18))
                    RewardBadgeTile(Icons.Filled.Star, strings.onboardingBadgeLevelUp, CyanBright)
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = strings.onboardingPage2Title,
                style = MaterialTheme.typography.displayMedium.copy(color = TextWhite),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = strings.onboardingPage2Body,
                style = MaterialTheme.typography.bodyLarge.copy(color = TextLavender),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun OnboardingPageReachGoals() {
    val strings = LocalStrings.current
    GlowingGameCard(
        borderColor = CyanBright,
        gradientColors = listOf(CardNavyLight, CardNavy),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            AnimatedCircularSavingsRing(
                progress = 0.78f,
                percentageText = "78%",
                size = 160.dp,
                strokeWidth = 15.dp
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = strings.onboardingPage3Title,
                style = MaterialTheme.typography.displayMedium.copy(color = TextWhite),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = strings.onboardingPage3Body,
                style = MaterialTheme.typography.bodyLarge.copy(color = TextLavender),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun RewardBadgeTile(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    tint: Color
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(Color.Black.copy(alpha = 0.28f))
            .border(1.dp, tint.copy(alpha = 0.6f), RoundedCornerShape(16.dp))
            .padding(horizontal = 12.dp, vertical = 14.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = tint,
            modifier = Modifier.size(34.dp)
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(color = TextWhite),
            textAlign = TextAlign.Center
        )
    }
}
