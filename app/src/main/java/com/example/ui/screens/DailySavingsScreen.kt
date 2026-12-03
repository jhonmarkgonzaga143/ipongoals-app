package com.example.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.PesoFormatter
import com.example.data.model.SaveCelebrationResult
import com.example.data.model.SavingsChallenge
import com.example.data.model.SavingsGoal
import com.example.ui.components.AnimatedLinearGameBar
import com.example.ui.components.ConfettiCelebrationOverlay
import com.example.ui.components.CosmicBackground
import com.example.ui.components.FloatingCoinsOverlay
import com.example.ui.components.GamePillButton
import com.example.ui.components.GlowingGameCard
import com.example.ui.i18n.LocalStrings
import com.example.ui.theme.BorderGlowBlue
import com.example.ui.theme.BorderGlowPink
import com.example.ui.theme.CardNavy
import com.example.ui.theme.CardNavyLight
import com.example.ui.theme.CyanBright
import com.example.ui.theme.CyanDeep
import com.example.ui.theme.EmeraldDeep
import com.example.ui.theme.EmeraldGreen
import com.example.ui.theme.FlameOrange
import com.example.ui.theme.GoldDeep
import com.example.ui.theme.GoldGlow
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.TextLavender
import com.example.ui.theme.TextWhite

@Composable
fun DailySavingsScreen(
    activeChallenge: SavingsChallenge?,
    goals: List<SavingsGoal>,
    currentStreak: Int,
    lastCelebration: SaveCelebrationResult?,
    onConfirmSavings: (amount: Long, goalId: Long?, challengeId: Long?, note: String, onDone: () -> Unit) -> Unit,
    onClearCelebration: () -> Unit,
    onBackToHome: () -> Unit
) {
    val strings = LocalStrings.current
    var showSuccess by remember(lastCelebration) { mutableStateOf(lastCelebration != null) }

    if (showSuccess && lastCelebration != null) {
        SavingsSuccessCelebrationView(
            result = lastCelebration,
            onLogAnother = {
                onClearCelebration()
                showSuccess = false
            },
            onBackHome = {
                onClearCelebration()
                onBackToHome()
            }
        )
        return
    }

    val defaultAmount = (activeChallenge?.dailyTarget ?: 50L).toString()
    var amountText by remember { mutableStateOf(defaultAmount) }
    var noteText by remember { mutableStateOf("") }
    var selectedGoalId by remember(goals) {
        mutableStateOf(goals.firstOrNull { !it.isCompleted }?.id ?: goals.firstOrNull()?.id)
    }
    var validationError by remember { mutableStateOf<String?>(null) }

    val infinite = rememberInfiniteTransition(label = "piggy_bounce")
    val mascotScale by infinite.animateFloat(
        initialValue = 0.97f,
        targetValue = 1.03f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "piggy_scale"
    )

    CosmicBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
                .padding(bottom = 110.dp)
                .widthIn(max = 600.dp)
                .align(Alignment.TopCenter)
        ) {
            Spacer(modifier = Modifier.height(6.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBackToHome, modifier = Modifier.testTag("daily_save_back")) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = strings.commonBack,
                        tint = TextWhite
                    )
                }
                Text(
                    text = strings.logDailySavingsTitle,
                    style = MaterialTheme.typography.headlineMedium.copy(color = TextWhite)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Animated Piggy Mascot
            Box(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .size(144.dp)
                    .scale(mascotScale)
                    .clip(CircleShape)
                    .border(3.dp, GoldPrimary, CircleShape)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_piggy_mascot_1796312920907),
                    contentDescription = "IponGoals Piggy Bank",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Streak & Challenge summary row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                GlowingGameCard(
                    borderColor = FlameOrange,
                    contentPadding = PaddingValues(12.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.LocalFireDepartment, contentDescription = null, tint = FlameOrange)
                        Spacer(modifier = Modifier.width(6.dp))
                        Column {
                            Text(strings.currentStreakLabel, style = MaterialTheme.typography.labelSmall, color = TextLavender)
                            Text(
                                "$currentStreak ${if (currentStreak == 1) strings.daySingular else strings.dayPlural}",
                                style = MaterialTheme.typography.titleLarge,
                                color = GoldGlow
                            )
                        }
                    }
                }

                GlowingGameCard(
                    borderColor = BorderGlowPink,
                    contentPadding = PaddingValues(12.dp),
                    modifier = Modifier.weight(1.2f)
                ) {
                    Text(
                        text = activeChallenge?.let { strings.challengeTitle(it.title) } ?: strings.noActiveChallenge,
                        style = MaterialTheme.typography.labelSmall,
                        color = GoldGlow,
                        maxLines = 1
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    if (activeChallenge != null) {
                        AnimatedLinearGameBar(
                            progress = activeChallenge.progress,
                            height = 8.dp,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(3.dp))
                        Text(
                            text = strings.daysProgressFormat(activeChallenge.daysCompletedCount, activeChallenge.durationDays),
                            style = MaterialTheme.typography.labelSmall,
                            color = TextWhite
                        )
                    } else {
                        Text(strings.startChallengeAnytime, style = MaterialTheme.typography.bodyMedium, color = TextLavender)
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Amount Input & Quick Chips
            GlowingGameCard(
                borderColor = GoldPrimary,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = strings.howMuchSavedTitle,
                    style = MaterialTheme.typography.titleLarge.copy(color = TextWhite)
                )
                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = amountText,
                    onValueChange = { raw ->
                        amountText = raw.filter { it.isDigit() }.take(7)
                        validationError = null
                    },
                    label = { Text(strings.amountPesoLabel) },
                    prefix = {
                        Text(
                            "₱ ",
                            style = MaterialTheme.typography.headlineMedium.copy(color = GoldPrimary)
                        )
                    },
                    textStyle = MaterialTheme.typography.headlineMedium.copy(color = TextWhite),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = GoldPrimary,
                        unfocusedBorderColor = BorderGlowBlue,
                        focusedLabelColor = GoldGlow,
                        unfocusedLabelColor = TextLavender
                    ),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("daily_save_amount_input")
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf(10L, 20L, 50L, 100L, 200L, 500L).forEach { preset ->
                        val isSelected = amountText == preset.toString()
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = if (isSelected) GoldPrimary else CardNavyLight,
                            border = BorderStroke(1.dp, if (isSelected) GoldGlow else BorderGlowBlue),
                            modifier = Modifier
                                .clickable {
                                    amountText = preset.toString()
                                    validationError = null
                                }
                                .testTag("quick_amount_$preset")
                        ) {
                            Text(
                                text = PesoFormatter.format(preset),
                                style = MaterialTheme.typography.labelLarge.copy(
                                    color = if (isSelected) Color(0xFF2B1700) else TextWhite
                                ),
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                            )
                        }
                    }
                }

                if (goals.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = strings.applyToGoalLabel,
                        style = MaterialTheme.typography.titleMedium.copy(color = TextLavender)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        goals.forEach { goal ->
                            val selected = selectedGoalId == goal.id
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (selected) Color(0xFF3E298C) else CardNavy,
                                border = BorderStroke(1.5.dp, if (selected) CyanBright else BorderGlowBlue.copy(alpha = 0.5f)),
                                modifier = Modifier.clickable { selectedGoalId = goal.id }
                            ) {
                                Text(
                                    text = goal.name,
                                    style = MaterialTheme.typography.labelLarge.copy(
                                        color = if (selected) CyanBright else TextWhite
                                    ),
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = noteText,
                    onValueChange = { if (it.length <= 60) noteText = it },
                    label = { Text(strings.optionalNoteLabel) },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                )

                if (validationError != null) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = validationError!!,
                        style = MaterialTheme.typography.bodyMedium.copy(color = Color(0xFFFF8080))
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                GamePillButton(
                    text = strings.confirmSavingsButton,
                    testTag = "confirm_savings_button",
                    onClick = {
                        val parsed = amountText.toLongOrNull() ?: 0L
                        if (parsed <= 0L) {
                            validationError = strings.errAmountGreaterZero
                            return@GamePillButton
                        }
                        onConfirmSavings(parsed, selectedGoalId, activeChallenge?.id, noteText) {
                            showSuccess = true
                        }
                    },
                    gradientColors = listOf(GoldGlow, GoldPrimary, GoldDeep),
                    height = 52.dp,
                    fontSize = 16.sp,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(CardNavy.copy(alpha = 0.7f))
                    .padding(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Info,
                    contentDescription = null,
                    tint = CyanBright,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = strings.manualTrackerDisclaimer,
                    style = MaterialTheme.typography.bodyMedium.copy(color = TextLavender, fontSize = 12.sp)
                )
            }
        }
    }
}

@Composable
private fun SavingsSuccessCelebrationView(
    result: SaveCelebrationResult,
    onLogAnother: () -> Unit,
    onBackHome: () -> Unit
) {
    val strings = LocalStrings.current
    CosmicBackground {
        FloatingCoinsOverlay(modifier = Modifier.fillMaxSize(), coinCount = 8)
        ConfettiCelebrationOverlay(modifier = Modifier.fillMaxSize())

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 22.dp, vertical = 20.dp)
                .widthIn(max = 560.dp)
                .align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(110.dp)
                    .clip(CircleShape)
                    .background(Brush.radialGradient(listOf(EmeraldGreen, EmeraldDeep)))
                    .border(3.dp, GoldGlow, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.CheckCircle,
                    contentDescription = strings.doneButton,
                    tint = TextWhite,
                    modifier = Modifier.size(64.dp)
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = strings.celebrationSuccessFormat(PesoFormatter.format(result.amountSaved)),
                style = MaterialTheme.typography.displayMedium.copy(
                    color = TextWhite,
                    fontWeight = FontWeight.ExtraBold
                ),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))

            if (result.goalReached != null) {
                GlowingGameCard(
                    borderColor = EmeraldGreen,
                    gradientColors = listOf(Color(0xFF14533B), Color(0xFF1E296B)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = strings.goalReachedTitle,
                        style = MaterialTheme.typography.headlineMedium.copy(
                            color = GoldGlow,
                            fontWeight = FontWeight.ExtraBold
                        )
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = strings.celebrationGoalReachedBody(
                            PesoFormatter.format(result.goalReached.targetAmount),
                            result.goalReached.name
                        ),
                        style = MaterialTheme.typography.bodyLarge.copy(color = TextWhite)
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
            }

            GlowingGameCard(
                borderColor = GoldPrimary,
                gradientColors = listOf(Color(0xFF45238A), CardNavy),
                modifier = Modifier.fillMaxWidth()
            ) {
                CelebrationMetricRow(strings.updatedTotalSavings, PesoFormatter.format(result.newTotalSavings), GoldGlow)
                Spacer(modifier = Modifier.height(10.dp))
                CelebrationMetricRow(strings.xpEarnedLabel, "+${result.xpEarned} XP", CyanBright)
                Spacer(modifier = Modifier.height(10.dp))
                CelebrationMetricRow(
                    strings.dailyStreak,
                    "${result.newStreak} ${if (result.newStreak == 1) strings.daySingular else strings.dayPlural}",
                    FlameOrange
                )
                if (result.goalName != null) {
                    Spacer(modifier = Modifier.height(10.dp))
                    CelebrationMetricRow(strings.goalUpdatedLabel, result.goalName, EmeraldGreen)
                }
            }

            if (result.leveledUpTo != null) {
                Spacer(modifier = Modifier.height(12.dp))
                GlowingGameCard(
                    borderColor = CyanBright,
                    gradientColors = listOf(Color(0xFF1A4B7C), CardNavy),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = strings.levelUpTitle(result.leveledUpTo.level),
                        style = MaterialTheme.typography.titleLarge.copy(color = GoldGlow)
                    )
                    Text(
                        text = strings.newRankFormat(strings.levelTitle(result.leveledUpTo.level, result.leveledUpTo.title)),
                        style = MaterialTheme.typography.bodyLarge.copy(color = TextWhite)
                    )
                }
            }

            if (result.unlockedAchievements.isNotEmpty()) {
                Spacer(modifier = Modifier.height(12.dp))
                GlowingGameCard(
                    borderColor = BorderGlowPink,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = strings.achievementUnlockedTitle,
                        style = MaterialTheme.typography.titleLarge.copy(color = GoldPrimary)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    result.unlockedAchievements.forEach { ach ->
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 3.dp)) {
                            Icon(Icons.Filled.EmojiEvents, contentDescription = null, tint = GoldGlow, modifier = Modifier.size(20.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "${strings.achievementTitle(ach.id, ach.title)} (+${ach.xpReward} XP)",
                                style = MaterialTheme.typography.titleMedium.copy(color = TextWhite)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            GamePillButton(
                text = strings.backToDashboard,
                testTag = "celebration_done_button",
                onClick = onBackHome,
                height = 52.dp,
                fontSize = 16.sp,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(10.dp))
            GamePillButton(
                text = strings.logAnotherSaving,
                onClick = onLogAnother,
                gradientColors = listOf(CyanBright, CyanDeep),
                textColor = TextWhite,
                showPlayArrow = false,
                height = 46.dp,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun CelebrationMetricRow(label: String, value: String, valueColor: Color) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, style = MaterialTheme.typography.bodyLarge, color = TextLavender)
        Text(value, style = MaterialTheme.typography.titleLarge, color = valueColor)
    }
}
