package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material.icons.filled.TrackChanges
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AnalyticsSummary
import com.example.data.model.DateHelper
import com.example.data.model.PesoFormatter
import com.example.data.model.SavingsTransaction
import com.example.ui.components.AnimatedCircularSavingsRing
import com.example.ui.components.CosmicBackground
import com.example.ui.components.GlowingGameCard
import com.example.ui.i18n.LocalStrings
import com.example.ui.theme.BorderGlowBlue
import com.example.ui.theme.BorderGlowPink
import com.example.ui.theme.CardNavy
import com.example.ui.theme.CardNavyLight
import com.example.ui.theme.CoralAlert
import com.example.ui.theme.CyanBright
import com.example.ui.theme.EmeraldGreen
import com.example.ui.theme.FlameOrange
import com.example.ui.theme.GoldGlow
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.HotPink
import com.example.ui.theme.TextLavender
import com.example.ui.theme.TextWhite

@Composable
fun AnalyticsScreen(
    analytics: AnalyticsSummary,
    overallGoalProgress: Float,
    overallGoalPercentage: Int,
    transactions: List<SavingsTransaction>,
    onDeleteTransaction: (Long) -> Unit,
    onBack: () -> Unit
) {
    val strings = LocalStrings.current
    var txToDelete by remember { mutableStateOf<SavingsTransaction?>(null) }

    if (txToDelete != null) {
        AlertDialog(
            onDismissRequest = { txToDelete = null },
            containerColor = CardNavy,
            title = { Text(strings.deleteTxTitle, color = TextWhite) },
            text = {
                Text(
                    strings.deleteTxBody(
                        PesoFormatter.format(txToDelete?.amount ?: 0L),
                        DateHelper.formatDisplayDate(txToDelete?.dateKey ?: "")
                    ),
                    color = TextLavender
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        txToDelete?.let { onDeleteTransaction(it.id) }
                        txToDelete = null
                    }
                ) {
                    Text(strings.commonDelete, color = CoralAlert, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { txToDelete = null }) {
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
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
                .padding(bottom = 110.dp)
                .widthIn(max = 600.dp)
                .align(Alignment.TopCenter)
        ) {
            Spacer(modifier = Modifier.height(6.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack, modifier = Modifier.testTag("analytics_back_button")) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = strings.commonBack, tint = TextWhite)
                }
                Column {
                    Text(
                        text = strings.analyticsTitle,
                        style = MaterialTheme.typography.headlineMedium.copy(color = TextWhite)
                    )
                    Text(
                        text = strings.analyticsSubtitle,
                        style = MaterialTheme.typography.bodyMedium.copy(color = TextLavender)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Top KPI Cards
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                StatKpiCard(
                    title = strings.totalSavedLabel,
                    value = PesoFormatter.format(analytics.totalSaved),
                    accent = GoldPrimary,
                    modifier = Modifier.weight(1f)
                )
                StatKpiCard(
                    title = strings.thisWeekLabel,
                    value = PesoFormatter.format(analytics.weeklySaved),
                    accent = EmeraldGreen,
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                StatKpiCard(
                    title = strings.thisMonthLabel,
                    value = PesoFormatter.format(analytics.monthlySaved),
                    accent = CyanBright,
                    modifier = Modifier.weight(1f)
                )
                StatKpiCard(
                    title = strings.challengesDoneLabel,
                    value = analytics.completedChallengesCount.toString(),
                    accent = HotPink,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Streak & Goal Completion Statistics
            GlowingGameCard(
                borderColor = BorderGlowBlue,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AnimatedCircularSavingsRing(
                        progress = overallGoalProgress,
                        percentageText = "$overallGoalPercentage%",
                        size = 86.dp,
                        strokeWidth = 9.dp
                    )
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = strings.goalAndStreakStats,
                            style = MaterialTheme.typography.titleLarge.copy(color = TextWhite)
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.LocalFireDepartment, contentDescription = null, tint = FlameOrange, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = strings.currentAndBestStreak(analytics.currentStreak, analytics.longestStreak),
                                style = MaterialTheme.typography.bodyMedium.copy(color = GoldGlow)
                            )
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.TrackChanges, contentDescription = null, tint = EmeraldGreen, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = strings.completedActiveGoalsCount(analytics.completedGoalsCount, analytics.activeGoalsCount),
                                style = MaterialTheme.typography.bodyMedium.copy(color = TextLavender)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 7-Day Savings Bar Chart
            GlowingGameCard(
                borderColor = CyanBright.copy(alpha = 0.7f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = strings.last7DaysTitle,
                    style = MaterialTheme.typography.titleLarge.copy(color = TextWhite)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = strings.last7DaysSubtitle,
                    style = MaterialTheme.typography.bodyMedium.copy(color = TextLavender)
                )
                Spacer(modifier = Modifier.height(14.dp))
                SavingsBarChart(
                    data = analytics.last7DaysSeries,
                    barColors = listOf(CyanBright, EmeraldGreen)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 4-Week Savings Chart
            GlowingGameCard(
                borderColor = BorderGlowPink.copy(alpha = 0.7f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = strings.weeklyMomentumTitle,
                    style = MaterialTheme.typography.titleLarge.copy(color = TextWhite)
                )
                Spacer(modifier = Modifier.height(14.dp))
                SavingsBarChart(
                    data = analytics.weeklySeries,
                    barColors = listOf(HotPink, GoldPrimary)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Savings History
            Text(
                text = strings.savingsHistoryTitle,
                style = MaterialTheme.typography.titleLarge.copy(color = TextWhite)
            )
            Spacer(modifier = Modifier.height(8.dp))

            if (transactions.isEmpty()) {
                GlowingGameCard(
                    borderColor = BorderGlowBlue,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Savings, contentDescription = null, tint = GoldPrimary, modifier = Modifier.size(28.dp))
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = strings.emptyHistoryPrompt,
                            style = MaterialTheme.typography.bodyMedium.copy(color = TextLavender)
                        )
                    }
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    transactions.forEach { tx ->
                        GlowingGameCard(
                            borderColor = BorderGlowBlue.copy(alpha = 0.5f),
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(38.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(EmeraldGreen.copy(alpha = 0.18f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.EmojiEvents,
                                        contentDescription = null,
                                        tint = EmeraldGreen,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = PesoFormatter.format(tx.amount),
                                        style = MaterialTheme.typography.titleLarge.copy(color = GoldGlow)
                                    )
                                    Text(
                                        text = "${DateHelper.formatDisplayDate(tx.dateKey)} • ${tx.goalName ?: strings.transactionNote(tx.note)}",
                                        style = MaterialTheme.typography.bodyMedium.copy(color = TextLavender, fontSize = 12.sp)
                                    )
                                }
                                IconButton(onClick = { txToDelete = tx }) {
                                    Icon(
                                        imageVector = Icons.Filled.Delete,
                                        contentDescription = strings.commonDelete,
                                        tint = CoralAlert.copy(alpha = 0.85f),
                                        modifier = Modifier.size(20.dp)
                                    )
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
private fun StatKpiCard(
    title: String,
    value: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    GlowingGameCard(
        borderColor = accent.copy(alpha = 0.65f),
        gradientColors = listOf(CardNavyLight, CardNavy),
        contentPadding = PaddingValues(14.dp),
        modifier = modifier
    ) {
        Text(title, style = MaterialTheme.typography.labelSmall, color = TextLavender)
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.headlineMedium.copy(
                color = accent,
                fontWeight = FontWeight.ExtraBold
            )
        )
    }
}

@Composable
private fun SavingsBarChart(
    data: List<Pair<String, Long>>,
    barColors: List<Color>
) {
    val maxVal = (data.maxOfOrNull { it.second } ?: 0L).coerceAtLeast(100L)

    Column(modifier = Modifier.fillMaxWidth()) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(130.dp)
        ) {
            val count = data.size.coerceAtLeast(1)
            val slotWidth = size.width / count
            val barWidth = (slotWidth * 0.48f).coerceAtMost(48f)
            val chartHeight = size.height - 12f

            // Baseline
            drawLine(
                color = Color.White.copy(alpha = 0.15f),
                start = Offset(0f, chartHeight),
                end = Offset(size.width, chartHeight),
                strokeWidth = 2f
            )

            data.forEachIndexed { index, (_, amount) ->
                val ratio = (amount.toFloat() / maxVal.toFloat()).coerceIn(0f, 1f)
                val barHeight = (chartHeight * ratio).coerceAtLeast(if (amount > 0L) 14f else 6f)
                val left = index * slotWidth + (slotWidth - barWidth) / 2f
                val top = chartHeight - barHeight

                drawRoundRect(
                    brush = Brush.verticalGradient(
                        colors = if (amount > 0L) barColors else listOf(Color(0xFF333063), Color(0xFF23204A))
                    ),
                    topLeft = Offset(left, top),
                    size = Size(barWidth, barHeight),
                    cornerRadius = CornerRadius(10f, 10f)
                )
            }
        }

        Spacer(modifier = Modifier.height(6.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            data.forEach { (label, amount) ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = if (amount > 0L) PesoFormatter.format(amount) else "₱0",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = if (amount > 0L) GoldGlow else TextLavender.copy(alpha = 0.6f),
                            fontSize = 9.sp
                        ),
                        maxLines = 1
                    )
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = TextLavender,
                            fontSize = 10.sp
                        ),
                        maxLines = 1
                    )
                }
            }
        }
    }
}
