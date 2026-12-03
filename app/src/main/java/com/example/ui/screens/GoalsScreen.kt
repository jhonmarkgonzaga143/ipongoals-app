package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.DateHelper
import com.example.data.model.GoalCategory
import com.example.data.model.PesoFormatter
import com.example.data.model.SavingsGoal
import com.example.ui.components.AnimatedLinearGameBar
import com.example.ui.components.CosmicBackground
import com.example.ui.components.GamePillButton
import com.example.ui.components.GlowingGameCard
import com.example.ui.components.GoalCategoryIconBadge
import com.example.ui.i18n.LocalStrings
import com.example.ui.theme.BorderGlowBlue
import com.example.ui.theme.CardNavy
import com.example.ui.theme.CardNavyLight
import com.example.ui.theme.CoralAlert
import com.example.ui.theme.CyanBright
import com.example.ui.theme.EmeraldDeep
import com.example.ui.theme.EmeraldGreen
import com.example.ui.theme.GoldGlow
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.TextLavender
import com.example.ui.theme.TextWhite
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun GoalsScreen(
    goals: List<SavingsGoal>,
    onSaveGoal: (id: Long?, name: String, category: GoalCategory, targetAmount: Long, targetDateKey: String) -> Unit,
    onMarkCompleted: (Long) -> Unit,
    onDeleteGoal: (Long) -> Unit,
    onAddSavingsToGoal: () -> Unit
) {
    val strings = LocalStrings.current
    var editingGoal by remember { mutableStateOf<SavingsGoal?>(null) }
    var showCreateDialog by remember { mutableStateOf(false) }
    var goalToDelete by remember { mutableStateOf<SavingsGoal?>(null) }

    if (showCreateDialog || editingGoal != null) {
        GoalEditorDialog(
            initialGoal = editingGoal,
            onDismiss = {
                showCreateDialog = false
                editingGoal = null
            },
            onConfirm = { name, category, target, dateKey ->
                onSaveGoal(editingGoal?.id, name, category, target, dateKey)
                showCreateDialog = false
                editingGoal = null
            }
        )
    }

    if (goalToDelete != null) {
        AlertDialog(
            onDismissRequest = { goalToDelete = null },
            containerColor = CardNavy,
            title = { Text(strings.deleteGoalTitle, color = TextWhite) },
            text = {
                Text(
                    strings.deleteGoalBody(goalToDelete?.name ?: ""),
                    color = TextLavender
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        goalToDelete?.let { onDeleteGoal(it.id) }
                        goalToDelete = null
                    }
                ) {
                    Text(strings.commonDelete, color = CoralAlert, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { goalToDelete = null }) {
                    Text(strings.commonCancel, color = TextLavender)
                }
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
                        text = strings.savingsGoalsTitle,
                        style = MaterialTheme.typography.headlineLarge.copy(color = TextWhite)
                    )
                    Text(
                        text = strings.goalsActiveCompletedFormat(
                            goals.count { !it.isCompleted },
                            goals.count { it.isCompleted }
                        ),
                        style = MaterialTheme.typography.bodyMedium.copy(color = TextLavender)
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                GamePillButton(
                    text = strings.newGoalButton,
                    testTag = "create_goal_button",
                    onClick = { showCreateDialog = true },
                    showPlayArrow = false,
                    height = 38.dp,
                    fontSize = 13.sp
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            if (goals.isEmpty()) {
                GlowingGameCard(
                    borderColor = BorderGlowBlue,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 20.dp)
                    ) {
                        GoalCategoryIconBadge(category = GoalCategory.PERSONAL, size = 64.dp)
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(strings.noGoalsTitle, style = MaterialTheme.typography.titleLarge, color = TextWhite)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            strings.noGoalsSubtitle,
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextLavender
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        GamePillButton(
                            text = strings.createFirstGoal,
                            onClick = { showCreateDialog = true },
                            showPlayArrow = false
                        )
                    }
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 110.dp)
                ) {
                    items(goals, key = { it.id }) { goal ->
                        GoalDetailCard(
                            goal = goal,
                            onEdit = { editingGoal = goal },
                            onDelete = { goalToDelete = goal },
                            onMarkCompleted = { onMarkCompleted(goal.id) },
                            onAddSavings = onAddSavingsToGoal
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun GoalDetailCard(
    goal: SavingsGoal,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    onMarkCompleted: () -> Unit,
    onAddSavings: () -> Unit
) {
    val strings = LocalStrings.current
    GlowingGameCard(
        borderColor = if (goal.isCompleted) EmeraldGreen else BorderGlowBlue,
        gradientColors = if (goal.isCompleted) listOf(Color(0xFF14453B), CardNavy) else listOf(CardNavyLight, CardNavy),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("goal_card_${goal.id}")
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            GoalCategoryIconBadge(category = goal.category, size = 50.dp)
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = goal.name,
                        style = MaterialTheme.typography.titleLarge.copy(color = TextWhite),
                        modifier = Modifier.weight(1f, fill = false)
                    )
                    if (goal.isCompleted) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.Filled.CheckCircle,
                            contentDescription = strings.goalReachedShort,
                            tint = EmeraldGreen,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                Text(
                    text = strings.targetPrefixFormat(
                        strings.goalCategoryLabel(goal.category),
                        DateHelper.formatDisplayDate(goal.targetDateKey)
                    ),
                    style = MaterialTheme.typography.bodyMedium.copy(color = TextLavender, fontSize = 12.sp)
                )
            }
            IconButton(onClick = onEdit, modifier = Modifier.testTag("edit_goal_${goal.id}")) {
                Icon(Icons.Filled.Edit, contentDescription = strings.editSavingsGoalTitle, tint = TextLavender, modifier = Modifier.size(20.dp))
            }
            IconButton(onClick = onDelete, modifier = Modifier.testTag("delete_goal_${goal.id}")) {
                Icon(Icons.Filled.Delete, contentDescription = strings.commonDelete, tint = CoralAlert, modifier = Modifier.size(20.dp))
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(strings.goalSavedShort, style = MaterialTheme.typography.labelSmall, color = TextLavender)
                Text(PesoFormatter.format(goal.currentAmount), style = MaterialTheme.typography.titleLarge, color = EmeraldGreen)
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(strings.remainingLabel, style = MaterialTheme.typography.labelSmall, color = TextLavender)
                Text(PesoFormatter.format(goal.remainingAmount), style = MaterialTheme.typography.titleLarge, color = GoldGlow)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(strings.targetLabel, style = MaterialTheme.typography.labelSmall, color = TextLavender)
                Text(PesoFormatter.format(goal.targetAmount), style = MaterialTheme.typography.titleLarge, color = TextWhite)
            }
        }

        Spacer(modifier = Modifier.height(10.dp))
        AnimatedLinearGameBar(
            progress = goal.progress,
            height = 12.dp,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = strings.percentFundedFormat(goal.percentage),
            style = MaterialTheme.typography.labelSmall.copy(color = GoldPrimary)
        )

        if (!goal.isCompleted) {
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                GamePillButton(
                    text = strings.addSavingsButton,
                    onClick = onAddSavings,
                    showPlayArrow = false,
                    height = 38.dp,
                    fontSize = 12.sp,
                    modifier = Modifier.weight(1f)
                )
                GamePillButton(
                    text = strings.markDoneButton,
                    onClick = onMarkCompleted,
                    gradientColors = listOf(EmeraldGreen, EmeraldDeep),
                    textColor = Color(0xFF042416),
                    showPlayArrow = false,
                    height = 38.dp,
                    fontSize = 12.sp,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun GoalEditorDialog(
    initialGoal: SavingsGoal?,
    onDismiss: () -> Unit,
    onConfirm: (name: String, category: GoalCategory, targetAmount: Long, targetDateKey: String) -> Unit
) {
    val strings = LocalStrings.current
    var name by remember { mutableStateOf(initialGoal?.name ?: "") }
    var category by remember { mutableStateOf(initialGoal?.category ?: GoalCategory.SMARTPHONE) }
    var targetText by remember { mutableStateOf((initialGoal?.targetAmount ?: 5000L).toString()) }
    var targetDateKey by remember {
        mutableStateOf(initialGoal?.targetDateKey ?: DateHelper.addDays(DateHelper.todayKey(), 60))
    }
    var showDatePicker by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }

    if (showDatePicker) {
        val state = rememberDatePickerState(
            initialSelectedDateMillis = System.currentTimeMillis() + 30L * 24L * 60L * 60L * 1000L
        )
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        state.selectedDateMillis?.let { millis ->
                            targetDateKey = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date(millis))
                        }
                        showDatePicker = false
                    }
                ) {
                    Text(strings.commonOk, color = GoldPrimary)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text(strings.commonCancel, color = TextLavender)
                }
            }
        ) {
            DatePicker(state = state)
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = CardNavy,
        title = {
            Text(
                if (initialGoal == null) strings.createSavingsGoalTitle else strings.editSavingsGoalTitle,
                color = TextWhite
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(strings.categoryPickerLabel, style = MaterialTheme.typography.labelSmall, color = TextLavender)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    GoalCategory.entries.forEach { cat ->
                        val selected = cat == category
                        val catLabel = strings.goalCategoryLabel(cat)
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (selected) Color(0xFF3E298C) else CardNavyLight,
                            border = BorderStroke(1.5.dp, if (selected) GoldPrimary else Color.Transparent),
                            modifier = Modifier.clickable {
                                category = cat
                                if (name.isBlank()) name = catLabel
                            }
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.padding(8.dp)
                            ) {
                                GoalCategoryIconBadge(category = cat, size = 34.dp)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(catLabel, style = MaterialTheme.typography.labelSmall, color = TextWhite)
                            }
                        }
                    }
                }

                OutlinedTextField(
                    value = name,
                    onValueChange = {
                        name = it
                        error = null
                    },
                    label = { Text(strings.goalNameField) },
                    placeholder = { Text(strings.goalCategoryLabel(category)) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = targetText,
                    onValueChange = {
                        targetText = it.filter { ch -> ch.isDigit() }.take(8)
                        error = null
                    },
                    label = { Text(strings.targetAmountField) },
                    prefix = { Text("₱ ") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = CardNavyLight,
                    border = BorderStroke(1.dp, BorderGlowBlue),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { showDatePicker = true }
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Filled.CalendarMonth, contentDescription = null, tint = CyanBright)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = strings.targetDateLabel(DateHelper.formatDisplayDate(targetDateKey)),
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextWhite
                        )
                    }
                }

                if (error != null) {
                    Text(error!!, color = Color(0xFFFF8080), style = MaterialTheme.typography.bodyMedium)
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val parsed = targetText.toLongOrNull() ?: 0L
                    if (parsed < 100L) {
                        error = strings.errMinGoal100
                    } else {
                        onConfirm(name.ifBlank { strings.goalCategoryLabel(category) }, category, parsed, targetDateKey)
                    }
                }
            ) {
                Text(strings.commonSave, color = GoldPrimary, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(strings.commonCancel, color = TextLavender)
            }
        }
    )
}
