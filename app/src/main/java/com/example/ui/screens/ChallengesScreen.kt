package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.ChallengeDifficulty
import com.example.data.model.ChallengeStatus
import com.example.data.model.PesoFormatter
import com.example.data.model.SavingsChallenge
import com.example.ui.components.AnimatedLinearGameBar
import com.example.ui.components.CosmicBackground
import com.example.ui.components.GamePillButton
import com.example.ui.components.GlowingGameCard
import com.example.ui.components.SmallChevronPill
import com.example.ui.i18n.LocalStrings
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
import com.example.ui.theme.TextLavender
import com.example.ui.theme.TextWhite

@Composable
fun ChallengesScreen(
    challenges: List<SavingsChallenge>,
    onOpenChallenge: (Long) -> Unit,
    onStartChallenge: (Long) -> Unit,
    onCreateCustomChallenge: (title: String, days: Int, dailyTarget: Long) -> Unit
) {
    val strings = LocalStrings.current
    var showCustomDialog by remember { mutableStateOf(false) }

    if (showCustomDialog) {
        CreateCustomChallengeDialog(
            onDismiss = { showCustomDialog = false },
            onCreate = { title, days, daily ->
                onCreateCustomChallenge(title, days, daily)
                showCustomDialog = false
            }
        )
    }

    CosmicBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 16.dp)
                .widthIn(max = 600.dp)
                .align(Alignment.TopCenter)
        ) {
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = strings.challengesTitle,
                        style = MaterialTheme.typography.headlineLarge.copy(color = TextWhite)
                    )
                    Text(
                        text = strings.challengesSubtitle,
                        style = MaterialTheme.typography.bodyMedium.copy(color = TextLavender)
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                GamePillButton(
                    text = strings.customButton,
                    testTag = "create_custom_challenge_button",
                    onClick = { showCustomDialog = true },
                    gradientColors = listOf(HotPink, BannerPurple),
                    textColor = TextWhite,
                    showPlayArrow = false,
                    height = 38.dp,
                    fontSize = 12.sp
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 110.dp)
            ) {
                items(challenges, key = { it.id }) { challenge ->
                    ChallengeSummaryCard(
                        challenge = challenge,
                        onOpen = { onOpenChallenge(challenge.id) },
                        onStart = { onStartChallenge(challenge.id) }
                    )
                }

                item {
                    GlowingGameCard(
                        borderColor = CyanBright.copy(alpha = 0.7f),
                        onClick = { showCustomDialog = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("custom_challenge_card")
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(CircleShape)
                                    .background(Brush.linearGradient(listOf(CyanBright, CyanDeep))),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Add,
                                    contentDescription = strings.customChallengeCardTitle,
                                    tint = TextWhite
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = strings.customChallengeCardTitle,
                                    style = MaterialTheme.typography.titleLarge.copy(color = TextWhite)
                                )
                                Text(
                                    text = strings.customChallengeCardSubtitle,
                                    style = MaterialTheme.typography.bodyMedium.copy(color = TextLavender)
                                )
                            }
                            SmallChevronPill(onClick = { showCustomDialog = true })
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ChallengeSummaryCard(
    challenge: SavingsChallenge,
    onOpen: () -> Unit,
    onStart: () -> Unit
) {
    val strings = LocalStrings.current
    val isActive = challenge.status == ChallengeStatus.ACTIVE
    val isDone = challenge.status == ChallengeStatus.COMPLETED
    val borderColor = when {
        isDone -> EmeraldGreen
        isActive -> BorderGlowPink
        else -> BorderGlowBlue
    }
    val difficultyColor = when (challenge.difficulty) {
        ChallengeDifficulty.EASY -> EmeraldGreen
        ChallengeDifficulty.NORMAL -> CyanBright
        ChallengeDifficulty.MEDIUM -> GoldPrimary
        ChallengeDifficulty.HARD -> HotPink
        ChallengeDifficulty.CUSTOM -> Color(0xFFA78BFA)
    }

    GlowingGameCard(
        borderColor = borderColor,
        gradientColors = if (isActive) listOf(Color(0xFF562196), CardNavy) else listOf(CardNavyLight, CardNavy),
        onClick = onOpen,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("challenge_card_${challenge.id}")
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(difficultyColor.copy(alpha = 0.2f))
                        .border(1.dp, difficultyColor, RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.EmojiEvents,
                        contentDescription = null,
                        tint = difficultyColor,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = strings.challengeTitle(challenge.title),
                        style = MaterialTheme.typography.titleLarge.copy(color = TextWhite)
                    )
                    Text(
                        text = strings.challengeMetaFormat(
                            challenge.durationDays,
                            PesoFormatter.format(challenge.dailyTarget),
                            PesoFormatter.format(challenge.totalTarget)
                        ),
                        style = MaterialTheme.typography.bodyMedium.copy(color = TextLavender)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            StatusChip(strings.difficultyLabel(challenge.difficulty), difficultyColor)
            StatusChip("+${challenge.rewardXp} XP • ${strings.challengeBadge(challenge.rewardBadgeTitle)}", GoldPrimary)
            StatusChip(
                text = strings.challengeStatusLabel(challenge.status),
                color = when (challenge.status) {
                    ChallengeStatus.ACTIVE -> HotPink
                    ChallengeStatus.COMPLETED -> EmeraldGreen
                    ChallengeStatus.PAUSED -> GoldDeep
                    ChallengeStatus.NOT_STARTED -> TextLavender
                }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                AnimatedLinearGameBar(
                    progress = challenge.progress,
                    height = 10.dp,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = strings.challengeDaysPercent(
                        challenge.daysCompletedCount,
                        challenge.durationDays,
                        challenge.percentage
                    ),
                    style = MaterialTheme.typography.labelSmall.copy(color = GoldGlow)
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            GamePillButton(
                text = if (challenge.status == ChallengeStatus.NOT_STARTED) strings.commonStart else strings.commonOpen,
                onClick = if (challenge.status == ChallengeStatus.NOT_STARTED) {
                    {
                        onStart()
                        onOpen()
                    }
                } else onOpen,
                gradientColors = if (isActive) {
                    listOf(GoldGlow, GoldPrimary, GoldDeep)
                } else {
                    listOf(CyanBright, CyanDeep)
                },
                textColor = if (isActive) Color(0xFF2D1600) else TextWhite,
                height = 36.dp,
                fontSize = 12.sp
            )
        }
    }
}

@Composable
fun ChallengeDetailScreen(
    challenge: SavingsChallenge?,
    onBack: () -> Unit,
    onStartOrResume: (Long) -> Unit,
    onPause: (Long) -> Unit,
    onCompleteDay: (Long, Int) -> Unit,
    onClaimReward: (Long) -> Unit
) {
    val strings = LocalStrings.current
    CosmicBackground {
        if (challenge == null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .padding(20.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(strings.challengeNotFound, style = MaterialTheme.typography.titleLarge, color = TextWhite)
                Spacer(modifier = Modifier.height(12.dp))
                GamePillButton(text = strings.goBack, onClick = onBack, showPlayArrow = false)
            }
            return@CosmicBackground
        }

        val nextDayToComplete = (1..challenge.durationDays).firstOrNull { it !in challenge.completedDays }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
                .padding(bottom = 110.dp)
                .widthIn(max = 600.dp)
                .align(Alignment.TopCenter)
        ) {
            Spacer(modifier = Modifier.height(6.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack, modifier = Modifier.testTag("challenge_detail_back")) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = strings.commonBack,
                        tint = TextWhite
                    )
                }
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = strings.challengeTitle(challenge.title),
                    style = MaterialTheme.typography.headlineMedium.copy(color = TextWhite),
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Hero Summary Card
            GlowingGameCard(
                borderColor = BorderGlowPink,
                gradientColors = listOf(Color(0xFF6B24A8), Color(0xFF311663)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(strings.dailyTargetLabel, style = MaterialTheme.typography.labelSmall, color = TextLavender)
                        Text(
                            PesoFormatter.format(challenge.dailyTarget),
                            style = MaterialTheme.typography.headlineMedium,
                            color = GoldGlow
                        )
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(strings.accumulatedLabel, style = MaterialTheme.typography.labelSmall, color = TextLavender)
                        Text(
                            PesoFormatter.format(challenge.accumulatedAmount),
                            style = MaterialTheme.typography.headlineMedium,
                            color = EmeraldGreen
                        )
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text(strings.rewardLabel, style = MaterialTheme.typography.labelSmall, color = TextLavender)
                        Text(
                            "+${challenge.rewardXp} XP",
                            style = MaterialTheme.typography.headlineMedium,
                            color = CyanBright
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))
                AnimatedLinearGameBar(
                    progress = challenge.progress,
                    height = 12.dp,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = strings.completedUpcomingFormat(challenge.daysCompletedCount, challenge.daysRemaining),
                        style = MaterialTheme.typography.labelSmall,
                        color = TextWhite
                    )
                    Text(
                        text = "${challenge.percentage}%",
                        style = MaterialTheme.typography.labelSmall,
                        color = GoldPrimary
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (challenge.status != ChallengeStatus.ACTIVE && challenge.status != ChallengeStatus.COMPLETED) {
                        GamePillButton(
                            text = if (challenge.status == ChallengeStatus.PAUSED) strings.resumeButton else strings.startChallengeButton,
                            testTag = "challenge_start_resume_button",
                            onClick = { onStartOrResume(challenge.id) },
                            height = 42.dp,
                            modifier = Modifier.weight(1f)
                        )
                    } else if (challenge.status == ChallengeStatus.ACTIVE) {
                        Surface(
                            onClick = { onPause(challenge.id) },
                            shape = RoundedCornerShape(50),
                            color = Color.White.copy(alpha = 0.14f),
                            border = BorderStroke(1.dp, TextLavender.copy(alpha = 0.4f)),
                            modifier = Modifier
                                .weight(1f)
                                .height(42.dp)
                                .testTag("challenge_pause_button")
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(Icons.Filled.Pause, contentDescription = strings.pauseButton, tint = TextWhite, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(strings.pauseButton, style = MaterialTheme.typography.labelLarge, color = TextWhite)
                            }
                        }
                    }

                    val canClaim = challenge.daysCompletedCount >= challenge.durationDays && !challenge.rewardClaimed
                    GamePillButton(
                        text = when {
                            challenge.rewardClaimed -> strings.rewardClaimedButton
                            canClaim -> strings.claimRewardExclaim
                            else -> strings.claimXpFormat(challenge.rewardXp)
                        },
                        testTag = "challenge_claim_reward_button",
                        onClick = { onClaimReward(challenge.id) },
                        enabled = canClaim,
                        gradientColors = listOf(EmeraldGreen, EmeraldDeep),
                        textColor = Color(0xFF042416),
                        showPlayArrow = false,
                        height = 42.dp,
                        modifier = Modifier.weight(1.2f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Daily Task Action Card
            if (nextDayToComplete != null && challenge.status != ChallengeStatus.COMPLETED) {
                GlowingGameCard(
                    borderColor = if (challenge.completedToday) EmeraldGreen else GoldPrimary,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (challenge.completedToday) strings.todaysTaskCompleted else strings.dayTaskFormat(nextDayToComplete),
                                style = MaterialTheme.typography.titleLarge.copy(
                                    color = if (challenge.completedToday) EmeraldGreen else GoldGlow
                                )
                            )
                            Text(
                                text = if (challenge.completedToday) {
                                    strings.alreadyCompletedChallengeToday
                                } else {
                                    strings.logManuallyForDayFormat(PesoFormatter.format(challenge.dailyTarget), nextDayToComplete)
                                },
                                style = MaterialTheme.typography.bodyMedium.copy(color = TextLavender)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        GamePillButton(
                            text = if (challenge.completedToday) strings.doneButton else strings.completeButton,
                            testTag = "complete_challenge_day_button",
                            enabled = !challenge.completedToday && challenge.status != ChallengeStatus.PAUSED,
                            onClick = { onCompleteDay(challenge.id, nextDayToComplete) },
                            showPlayArrow = false,
                            height = 40.dp,
                            fontSize = 13.sp
                        )
                    }
                }
                Spacer(modifier = Modifier.height(14.dp))
            }

            // 30-Day Calendar Grid
            GlowingGameCard(
                borderColor = BorderGlowBlue,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = strings.dayCalendarTitle(challenge.durationDays),
                    style = MaterialTheme.typography.titleLarge.copy(color = TextWhite)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = strings.dayCalendarHint,
                    style = MaterialTheme.typography.bodyMedium.copy(color = TextLavender)
                )
                Spacer(modifier = Modifier.height(12.dp))

                val columns = 5
                val rows = (challenge.durationDays + columns - 1) / columns
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    for (r in 0 until rows) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            for (c in 0 until columns) {
                                val dayNum = r * columns + c + 1
                                if (dayNum <= challenge.durationDays) {
                                    val isCompleted = dayNum in challenge.completedDays
                                    val isNext = dayNum == nextDayToComplete && !challenge.completedToday && challenge.status != ChallengeStatus.PAUSED
                                    val bg = when {
                                        isCompleted -> Brush.verticalGradient(listOf(EmeraldGreen, EmeraldDeep))
                                        isNext -> Brush.verticalGradient(listOf(GoldGlow, GoldPrimary))
                                        else -> Brush.verticalGradient(listOf(CardNavyLight, CardNavy))
                                    }
                                    val border = when {
                                        isCompleted -> EmeraldGreen
                                        isNext -> Color.White
                                        else -> BorderGlowBlue.copy(alpha = 0.45f)
                                    }
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .aspectRatio(1f)
                                            .clip(RoundedCornerShape(12.dp))
                                            .background(bg)
                                            .border(1.5.dp, border, RoundedCornerShape(12.dp))
                                            .clickable(enabled = isNext) {
                                                onCompleteDay(challenge.id, dayNum)
                                            }
                                            .testTag("challenge_day_$dayNum"),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                            if (isCompleted) {
                                                Icon(
                                                    imageVector = Icons.Filled.Check,
                                                    contentDescription = strings.dayTaskFormat(dayNum),
                                                    tint = Color(0xFF042416),
                                                    modifier = Modifier.size(18.dp)
                                                )
                                            } else if (isNext) {
                                                Icon(
                                                    imageVector = Icons.Filled.Star,
                                                    contentDescription = strings.dayTaskFormat(dayNum),
                                                    tint = Color(0xFF2D1600),
                                                    modifier = Modifier.size(16.dp)
                                                )
                                            } else {
                                                Icon(
                                                    imageVector = Icons.Filled.Lock,
                                                    contentDescription = strings.dayTaskFormat(dayNum),
                                                    tint = TextLavender.copy(alpha = 0.5f),
                                                    modifier = Modifier.size(12.dp)
                                                )
                                            }
                                            Text(
                                                text = strings.dayChipFormat(dayNum),
                                                style = MaterialTheme.typography.labelSmall.copy(
                                                    color = when {
                                                        isCompleted -> Color(0xFF042416)
                                                        isNext -> Color(0xFF2D1600)
                                                        else -> TextLavender
                                                    },
                                                    fontWeight = FontWeight.Bold,
                                                    fontSize = 11.sp
                                                )
                                            )
                                        }
                                    }
                                } else {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StatusChip(text: String, color: Color) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(color.copy(alpha = 0.16f))
            .border(1.dp, color.copy(alpha = 0.65f), RoundedCornerShape(50))
            .padding(horizontal = 8.dp, vertical = 3.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall.copy(
                color = color,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold
            )
        )
    }
}

@Composable
private fun CreateCustomChallengeDialog(
    onDismiss: () -> Unit,
    onCreate: (title: String, days: Int, dailyTarget: Long) -> Unit
) {
    val strings = LocalStrings.current
    var title by remember { mutableStateOf(strings.customChallengeDefaultName) }
    var daysText by remember { mutableStateOf("30") }
    var dailyText by remember { mutableStateOf("50") }
    var error by remember { mutableStateOf<String?>(null) }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = CardNavy,
        title = { Text(strings.customChallengeDialogTitle, color = TextWhite) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text(strings.challengeTitleField) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = dailyText,
                    onValueChange = { dailyText = it.filter { ch -> ch.isDigit() } },
                    label = { Text(strings.dailyTargetField) },
                    prefix = { Text("₱ ") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = daysText,
                    onValueChange = { daysText = it.filter { ch -> ch.isDigit() } },
                    label = { Text(strings.durationField) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                if (error != null) {
                    Text(error!!, color = Color(0xFFFF8080), style = MaterialTheme.typography.bodyMedium)
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val daily = dailyText.toLongOrNull() ?: 0L
                    val days = daysText.toIntOrNull() ?: 0
                    if (daily < 10L) {
                        error = strings.errMinDaily10
                    } else if (days !in 7..90) {
                        error = strings.errDurationRange
                    } else {
                        onCreate(title, days, daily)
                    }
                }
            ) {
                Text(strings.commonStart, color = GoldPrimary, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(strings.commonCancel, color = TextLavender)
            }
        }
    )
}
