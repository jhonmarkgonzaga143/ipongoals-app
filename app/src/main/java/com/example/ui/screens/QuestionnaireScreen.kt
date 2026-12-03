package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.DateHelper
import com.example.data.model.OnboardingAnswers
import com.example.data.model.PersonalizedPlan
import com.example.data.model.PesoFormatter
import com.example.ui.components.AnimatedLinearGameBar
import com.example.ui.components.CosmicBackground
import com.example.ui.components.GamePillButton
import com.example.ui.components.GlowingGameCard
import com.example.ui.components.GoalCategoryIconBadge
import com.example.ui.i18n.LocalStrings
import com.example.ui.theme.BorderGlowBlue
import com.example.ui.theme.BorderGlowViolet
import com.example.ui.theme.CardNavy
import com.example.ui.theme.CardNavyLight
import com.example.ui.theme.CyanBright
import com.example.ui.theme.EmeraldGreen
import com.example.ui.theme.GoldDeep
import com.example.ui.theme.GoldGlow
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.HotPink
import com.example.ui.theme.TextLavender
import com.example.ui.theme.TextWhite
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuestionnaireScreen(
    answers: OnboardingAnswers,
    generatedPlan: PersonalizedPlan?,
    onUpdateAnswers: ((OnboardingAnswers) -> OnboardingAnswers) -> Unit,
    onGeneratePlan: () -> Unit,
    onConfirmPlan: () -> Unit,
    onSkip: () -> Unit
) {
    var stepIndex by remember { mutableIntStateOf(0) } // 0..6 questions, 7 = personalized plan
    var customTargetText by remember { mutableStateOf(answers.targetAmount.toString()) }
    var useCustomTarget by remember { mutableStateOf(false) }
    var customDailyText by remember { mutableStateOf(answers.dailyComfortAmount.toString()) }
    var useCustomDaily by remember { mutableStateOf(false) }
    var showDatePicker by remember { mutableStateOf(false) }
    var validationError by remember { mutableStateOf<String?>(null) }
    val strings = LocalStrings.current

    BackHandler(enabled = stepIndex > 0) {
        validationError = null
        stepIndex--
    }

    if (showDatePicker) {
        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = System.currentTimeMillis() + 30L * 24L * 60L * 60L * 1000L
        )
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        val millis = datePickerState.selectedDateMillis
                        if (millis != null) {
                            val fmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)
                            val key = fmt.format(Date(millis))
                            val diff = DateHelper.daysBetween(DateHelper.todayKey(), key).coerceAtLeast(7)
                            onUpdateAnswers { it.copy(targetDays = diff, customDateKey = key) }
                        }
                        showDatePicker = false
                    }
                ) {
                    Text(strings.confirmDate, color = GoldPrimary)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text(strings.commonCancel, color = TextLavender)
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    CosmicBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .imePadding()
                .padding(horizontal = 20.dp, vertical = 12.dp)
                .widthIn(max = 560.dp)
                .align(Alignment.Center)
        ) {
            // Top bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (stepIndex > 0) {
                    IconButton(
                        onClick = {
                            validationError = null
                            stepIndex--
                        },
                        modifier = Modifier.testTag("questionnaire_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Previous question",
                            tint = TextWhite
                        )
                    }
                } else {
                    Spacer(modifier = Modifier.size(48.dp))
                }

                Text(
                    text = if (stepIndex < 7) strings.questionProgress(stepIndex + 1, 7) else strings.yourSavingsPlanHeader,
                    style = MaterialTheme.typography.titleMedium.copy(color = GoldGlow)
                )

                TextButton(
                    onClick = onSkip,
                    modifier = Modifier.testTag("questionnaire_skip_button")
                ) {
                    Text(strings.commonSkip, color = TextLavender)
                }
            }

            AnimatedLinearGameBar(
                progress = ((stepIndex + 1).toFloat() / 8f).coerceIn(0f, 1f),
                height = 10.dp,
                fillColors = listOf(HotPink, GoldPrimary, EmeraldGreen),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(18.dp))

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
            ) {
                if (stepIndex < 7) {
                    when (stepIndex) {
                        0 -> {
                            val keys = listOf(
                                "New phone",
                                "Gaming setup",
                                "Travel",
                                "Education",
                                "Emergency savings",
                                "Personal goal",
                                "Other"
                            )
                            QuestionOptionsBlock(
                                title = strings.q1Title,
                                subtitle = strings.q1Subtitle,
                                options = keys.map { it to strings.optionLabel(it) },
                                selectedKey = answers.mainReason,
                                onSelect = { choice ->
                                    onUpdateAnswers { it.copy(mainReason = choice) }
                                    validationError = null
                                }
                            )
                        }
                        1 -> {
                            val presets = listOf(500L, 1000L, 3000L, 5000L, 10000L)
                            val options = presets.map { it.toString() to PesoFormatter.format(it) } +
                                ("custom" to strings.customAmountOption)
                            val selectedKey = if (useCustomTarget) "custom" else answers.targetAmount.toString()
                            QuestionOptionsBlock(
                                title = strings.q2Title,
                                subtitle = strings.q2Subtitle,
                                options = options,
                                selectedKey = selectedKey,
                                onSelect = { choice ->
                                    validationError = null
                                    if (choice == "custom") {
                                        useCustomTarget = true
                                    } else {
                                        useCustomTarget = false
                                        val amount = choice.toLongOrNull()
                                        if (amount != null) {
                                            customTargetText = amount.toString()
                                            onUpdateAnswers { it.copy(targetAmount = amount) }
                                        }
                                    }
                                }
                            )
                            if (useCustomTarget) {
                                Spacer(modifier = Modifier.height(12.dp))
                                CustomPesoField(
                                    label = strings.customTargetFieldLabel,
                                    value = customTargetText,
                                    testTag = "custom_target_input",
                                    onValueChange = { raw ->
                                        val digits = raw.filter { it.isDigit() }
                                        customTargetText = digits
                                        val parsed = digits.toLongOrNull() ?: 0L
                                        onUpdateAnswers { it.copy(targetAmount = parsed) }
                                        validationError = null
                                    }
                                )
                            }
                        }
                        2 -> {
                            val presets = listOf(10L, 20L, 50L, 100L)
                            val options = presets.map { it.toString() to PesoFormatter.format(it) } +
                                ("custom" to strings.customAmountOption)
                            val selectedKey = if (useCustomDaily) "custom" else answers.dailyComfortAmount.toString()
                            QuestionOptionsBlock(
                                title = strings.q3Title,
                                subtitle = strings.q3Subtitle,
                                options = options,
                                selectedKey = selectedKey,
                                onSelect = { choice ->
                                    validationError = null
                                    if (choice == "custom") {
                                        useCustomDaily = true
                                    } else {
                                        useCustomDaily = false
                                        val amount = choice.toLongOrNull()
                                        if (amount != null) {
                                            customDailyText = amount.toString()
                                            onUpdateAnswers { it.copy(dailyComfortAmount = amount) }
                                        }
                                    }
                                }
                            )
                            if (useCustomDaily) {
                                Spacer(modifier = Modifier.height(12.dp))
                                CustomPesoField(
                                    label = strings.customDailyFieldLabel,
                                    value = customDailyText,
                                    testTag = "custom_daily_input",
                                    onValueChange = { raw ->
                                        val digits = raw.filter { it.isDigit() }
                                        customDailyText = digits
                                        val parsed = digits.toLongOrNull() ?: 0L
                                        onUpdateAnswers { it.copy(dailyComfortAmount = parsed) }
                                        validationError = null
                                    }
                                )
                            }
                        }
                        3 -> {
                            val keys = listOf("Daily", "Every weekday", "Weekly", "Flexible schedule")
                            QuestionOptionsBlock(
                                title = strings.q4Title,
                                subtitle = strings.q4Subtitle,
                                options = keys.map { it to strings.optionLabel(it) },
                                selectedKey = answers.frequency,
                                onSelect = { choice ->
                                    onUpdateAnswers { it.copy(frequency = choice) }
                                }
                            )
                        }
                        4 -> {
                            val keys = listOf("Beginner", "Sometimes save", "Regular saver")
                            QuestionOptionsBlock(
                                title = strings.q5Title,
                                subtitle = strings.q5Subtitle,
                                options = keys.map { it to strings.optionLabel(it) },
                                selectedKey = answers.experience,
                                onSelect = { choice ->
                                    onUpdateAnswers { it.copy(experience = choice) }
                                }
                            )
                        }
                        5 -> {
                            val keys = listOf(
                                "Unlocking achievements",
                                "Completing challenges",
                                "Reaching my goals",
                                "Maintaining streaks"
                            )
                            QuestionOptionsBlock(
                                title = strings.q6Title,
                                subtitle = strings.q6Subtitle,
                                options = keys.map { it to strings.optionLabel(it) },
                                selectedKey = answers.motivation,
                                onSelect = { choice ->
                                    onUpdateAnswers { it.copy(motivation = choice) }
                                }
                            )
                        }
                        6 -> {
                            val selectedKey = when {
                                answers.customDateKey != null -> "custom"
                                answers.targetDays == 30 -> "30"
                                answers.targetDays == 60 -> "60"
                                else -> "90"
                            }
                            QuestionOptionsBlock(
                                title = strings.q7Title,
                                subtitle = strings.q7Subtitle,
                                options = listOf(
                                    "30" to strings.daysOptionFormat(30),
                                    "60" to strings.daysOptionFormat(60),
                                    "90" to strings.daysOptionFormat(90),
                                    "custom" to strings.customDateOption
                                ),
                                selectedKey = selectedKey,
                                onSelect = { choice ->
                                    when (choice) {
                                        "30" -> onUpdateAnswers { it.copy(targetDays = 30, customDateKey = null) }
                                        "60" -> onUpdateAnswers { it.copy(targetDays = 60, customDateKey = null) }
                                        "90" -> onUpdateAnswers { it.copy(targetDays = 90, customDateKey = null) }
                                        else -> showDatePicker = true
                                    }
                                }
                            )
                            if (answers.customDateKey != null) {
                                Spacer(modifier = Modifier.height(10.dp))
                                GlowingGameCard(
                                    borderColor = CyanBright,
                                    onClick = { showDatePicker = true },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Filled.CalendarMonth,
                                            contentDescription = "Selected date",
                                            tint = CyanBright
                                        )
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Text(
                                            text = strings.targetDateLabel(DateHelper.formatDisplayDate(answers.customDateKey)),
                                            style = MaterialTheme.typography.titleMedium.copy(color = TextWhite)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    if (validationError != null) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = validationError!!,
                            style = MaterialTheme.typography.bodyMedium.copy(color = Color(0xFFFF8080))
                        )
                    }
                } else if (generatedPlan != null) {
                    PersonalizedPlanSummary(plan = generatedPlan, motivationKey = answers.motivation)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            if (stepIndex < 7) {
                GamePillButton(
                    text = if (stepIndex == 6) strings.buildMySavingsPlan else strings.continueText,
                    testTag = "questionnaire_continue_button",
                    onClick = {
                        if (stepIndex == 1 && answers.targetAmount < 50L) {
                            validationError = strings.errMinTarget50
                            return@GamePillButton
                        }
                        if (stepIndex == 2 && answers.dailyComfortAmount < 5L) {
                            validationError = strings.errMinDaily5
                            return@GamePillButton
                        }
                        validationError = null
                        if (stepIndex == 6) {
                            onGeneratePlan()
                        }
                        stepIndex++
                    },
                    height = 52.dp,
                    fontSize = 16.sp,
                    modifier = Modifier.fillMaxWidth()
                )
            } else {
                GamePillButton(
                    text = strings.launchMyIponGoals,
                    testTag = "confirm_plan_button",
                    onClick = onConfirmPlan,
                    gradientColors = listOf(GoldGlow, GoldPrimary, GoldDeep),
                    height = 54.dp,
                    fontSize = 16.sp,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
private fun QuestionOptionsBlock(
    title: String,
    subtitle: String,
    options: List<Pair<String, String>>,
    selectedKey: String,
    onSelect: (String) -> Unit
) {
    Text(
        text = title,
        style = MaterialTheme.typography.headlineLarge.copy(color = TextWhite)
    )
    Spacer(modifier = Modifier.height(6.dp))
    Text(
        text = subtitle,
        style = MaterialTheme.typography.bodyMedium.copy(color = TextLavender)
    )
    Spacer(modifier = Modifier.height(18.dp))

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        options.forEach { (key, label) ->
            val isSelected = key == selectedKey
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = if (isSelected) Color(0xFF392882) else CardNavy,
                border = BorderStroke(
                    width = if (isSelected) 2.dp else 1.dp,
                    color = if (isSelected) GoldPrimary else BorderGlowBlue.copy(alpha = 0.55f)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .clickable { onSelect(key) }
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 15.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.titleMedium.copy(
                            color = if (isSelected) GoldGlow else TextWhite,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                        )
                    )
                    if (isSelected) {
                        Icon(
                            imageVector = Icons.Filled.CheckCircle,
                            contentDescription = "Selected",
                            tint = GoldPrimary,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CustomPesoField(
    label: String,
    value: String,
    testTag: String,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        prefix = { Text("₱ ", color = GoldPrimary, fontWeight = FontWeight.Bold) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = GoldPrimary,
            unfocusedBorderColor = BorderGlowViolet,
            focusedLabelColor = GoldGlow,
            unfocusedLabelColor = TextLavender,
            focusedTextColor = TextWhite,
            unfocusedTextColor = TextWhite
        ),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag(testTag)
    )
}

@Composable
private fun PersonalizedPlanSummary(plan: PersonalizedPlan, motivationKey: String) {
    val strings = LocalStrings.current
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = Icons.Filled.AutoAwesome,
            contentDescription = null,
            tint = GoldPrimary,
            modifier = Modifier.size(26.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = strings.planTitle,
            style = MaterialTheme.typography.headlineLarge.copy(color = TextWhite)
        )
    }
    Spacer(modifier = Modifier.height(6.dp))
    Text(
        text = strings.planSubtitle,
        style = MaterialTheme.typography.bodyMedium.copy(color = TextLavender)
    )
    Spacer(modifier = Modifier.height(16.dp))

    GlowingGameCard(
        borderColor = GoldPrimary,
        gradientColors = listOf(Color(0xFF45238A), CardNavyLight),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            GoalCategoryIconBadge(category = plan.goalCategory, size = 56.dp)
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = strings.planPrimaryGoal,
                    style = MaterialTheme.typography.labelSmall.copy(color = GoldGlow)
                )
                Text(
                    text = strings.optionLabel(plan.goalName),
                    style = MaterialTheme.typography.headlineMedium.copy(color = TextWhite)
                )
                Text(
                    text = strings.planTargetPrefix(
                        PesoFormatter.format(plan.targetAmount),
                        DateHelper.formatDisplayDate(plan.targetDateKey)
                    ),
                    style = MaterialTheme.typography.bodyMedium.copy(color = TextLavender)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(Color.White.copy(alpha = 0.12f))
        )
        Spacer(modifier = Modifier.height(14.dp))

        PlanMetricRow(
            strings.planRecommendedPace,
            "${PesoFormatter.format(plan.recommendedDailyAmount)} (${strings.optionLabel(plan.frequencyLabel)})"
        )
        Spacer(modifier = Modifier.height(8.dp))
        PlanMetricRow(strings.planStartingChallenge, strings.challengeTitle(plan.recommendedChallengeTitle))
        Spacer(modifier = Modifier.height(8.dp))
        PlanMetricRow(strings.planEstimatedDays, strings.planDaysValue(plan.estimatedDays))
    }

    Spacer(modifier = Modifier.height(14.dp))

    GlowingGameCard(
        borderColor = CyanBright,
        gradientColors = listOf(CardNavyLight, CardNavy),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = strings.planMotivationTip,
            style = MaterialTheme.typography.titleMedium.copy(color = CyanBright)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = strings.planMotivationTip(motivationKey),
            style = MaterialTheme.typography.bodyLarge.copy(color = TextWhite)
        )
    }
}

@Composable
private fun PlanMetricRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium.copy(color = TextLavender)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium.copy(color = GoldGlow)
        )
    }
}
