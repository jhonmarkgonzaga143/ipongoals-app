package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.TrackChanges
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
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
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.ChallengeStatus
import com.example.data.model.PesoFormatter
import com.example.data.model.SavingsChallenge
import com.example.data.model.SavingsGoal
import com.example.ui.components.AnimatedCircularSavingsRing
import com.example.ui.components.AnimatedLinearGameBar
import com.example.ui.components.AvatarBadge
import com.example.ui.components.CoolPiggyMascotBadge
import com.example.ui.components.CosmicBackground
import com.example.ui.components.GamePillButton
import com.example.ui.components.GlowingGameCard
import com.example.ui.components.GoalCategoryIconBadge
import com.example.ui.components.IponGoalsLogoBadge
import com.example.ui.components.SmallChevronPill
import com.example.ui.components.StreakCheckCalendarGraphic
import com.example.ui.i18n.LocalStrings
import com.example.ui.theme.BannerMagenta
import com.example.ui.theme.BannerPurple
import com.example.ui.theme.BorderGlowBlue
import com.example.ui.theme.BorderGlowPink
import com.example.ui.theme.BorderGlowViolet
import com.example.ui.theme.CardNavy
import com.example.ui.theme.CardNavyLight
import com.example.ui.theme.CoralAlert
import com.example.ui.theme.CyanBright
import com.example.ui.theme.CyanDeep
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.EmeraldDeep
import com.example.ui.theme.EmeraldGreen
import com.example.ui.theme.FlameOrange
import com.example.ui.theme.GoldDeep
import com.example.ui.theme.GoldGlow
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.HotPink
import com.example.ui.theme.StreakDeepOrange
import com.example.ui.theme.TextLavender
import com.example.ui.theme.TextWhite
import com.example.ui.viewmodel.IponUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeDashboardScreen(
    uiState: IponUiState,
    onOpenDailySave: () -> Unit,
    onOpenChallenge: (Long) -> Unit,
    onClaimChallengeReward: (Long) -> Unit,
    onOpenChallengesList: () -> Unit,
    onOpenGoals: () -> Unit,
    onOpenAnalytics: () -> Unit,
    onOpenAchievements: () -> Unit,
    onOpenProfile: () -> Unit,
    onUpdateUsername: (String) -> Unit,
    onMarkNotificationsRead: () -> Unit,
    onDismissGoalBanner: (Long) -> Unit
) {
    val strings = LocalStrings.current
    var showNotificationsSheet by remember { mutableStateOf(false) }
    var showQuickMenuSheet by remember { mutableStateOf(false) }
    var showEditNameDialog by remember { mutableStateOf(false) }
    var nameDraft by remember(uiState.profile.username) { mutableStateOf(uiState.profile.username) }

    val levelInfo = uiState.profile.levelInfo
    val activeChallenge = uiState.activeChallenge
    val reachedGoal = uiState.reachedBannerGoal

    if (showEditNameDialog) {
        AlertDialog(
            onDismissRequest = { showEditNameDialog = false },
            containerColor = CardNavy,
            title = { Text(strings.editDisplayName, color = TextWhite) },
            text = {
                OutlinedTextField(
                    value = nameDraft,
                    onValueChange = { if (it.length <= 24) nameDraft = it },
                    label = { Text(strings.usernameLabel) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onUpdateUsername(nameDraft)
                        showEditNameDialog = false
                    }
                ) {
                    Text(strings.commonSave, color = GoldPrimary, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showEditNameDialog = false }) {
                    Text(strings.commonCancel, color = TextLavender)
                }
            }
        )
    }

    if (showNotificationsSheet) {
        ModalBottomSheet(
            onDismissRequest = { showNotificationsSheet = false },
            containerColor = CardNavy
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = strings.notificationsTitle,
                        style = MaterialTheme.typography.headlineMedium.copy(color = TextWhite)
                    )
                    TextButton(onClick = onMarkNotificationsRead) {
                        Text(strings.markAllRead, color = GoldPrimary)
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                uiState.notifications.forEach { item ->
                    GlowingGameCard(
                        borderColor = if (item.isRead) BorderGlowBlue.copy(alpha = 0.4f) else GoldPrimary,
                        contentPadding = PaddingValues(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {
                        Text(
                            text = item.title,
                            style = MaterialTheme.typography.titleMedium.copy(color = GoldGlow)
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = item.message,
                            style = MaterialTheme.typography.bodyMedium.copy(color = TextLavender)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }

    if (showQuickMenuSheet) {
        ModalBottomSheet(
            onDismissRequest = { showQuickMenuSheet = false },
            containerColor = CardNavy
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = strings.quickMenuTitle,
                    style = MaterialTheme.typography.headlineMedium.copy(color = GoldGlow)
                )
                QuickMenuRow(strings.quickMenuChallenges) {
                    showQuickMenuSheet = false
                    onOpenChallengesList()
                }
                QuickMenuRow(strings.quickMenuGoals) {
                    showQuickMenuSheet = false
                    onOpenGoals()
                }
                QuickMenuRow(strings.quickMenuAnalytics) {
                    showQuickMenuSheet = false
                    onOpenAnalytics()
                }
                QuickMenuRow(strings.quickMenuAchievements) {
                    showQuickMenuSheet = false
                    onOpenAchievements()
                }
                QuickMenuRow(strings.quickMenuProfile) {
                    showQuickMenuSheet = false
                    onOpenProfile()
                }
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }

    CosmicBackground {
        // Twilight city atmospheric backdrop at the top
        Image(
            painter = painterResource(id = R.drawable.img_twilight_city_1796312920442),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
                .alpha(0.58f)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 12.dp)
                .padding(bottom = 106.dp)
                .widthIn(max = 600.dp)
                .align(Alignment.TopCenter)
        ) {
            // Top bar: Hamburger | Goal Reached Toast Banner (when goal reached) | Notification Bell
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    onClick = { showQuickMenuSheet = true },
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFF2D2378).copy(alpha = 0.85f),
                    border = BorderStroke(1.5.dp, BorderGlowBlue.copy(alpha = 0.7f)),
                    modifier = Modifier
                        .size(44.dp)
                        .testTag("home_menu_button")
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Filled.Menu,
                            contentDescription = "Open menu",
                            tint = TextWhite,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(8.dp))

                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                    androidx.compose.animation.AnimatedVisibility(
                        visible = reachedGoal != null,
                        enter = fadeIn() + slideInVertically { -it / 2 },
                        exit = fadeOut() + slideOutVertically { -it / 2 }
                    ) {
                        if (reachedGoal != null) {
                            GoalReachedTopBanner(
                                goal = reachedGoal,
                                onTap = onOpenGoals,
                                onDismiss = { onDismissGoalBanner(reachedGoal.id) }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.width(8.dp))

                Box {
                    IconButton(
                        onClick = {
                            onMarkNotificationsRead()
                            showNotificationsSheet = true
                        },
                        modifier = Modifier.testTag("home_notifications_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Notifications,
                            contentDescription = strings.notificationsTitle,
                            tint = TextWhite,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                    if (uiState.unreadNotificationCount > 0) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .offset(x = (-3).dp, y = 4.dp)
                                .size(20.dp)
                                .clip(CircleShape)
                                .background(CoralAlert)
                                .border(1.5.dp, TextWhite, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = uiState.unreadNotificationCount.toString(),
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = TextWhite,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Split Brand + Profile Pill Header (matches reference layout)
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                IponGoalsLogoBadge(
                    compact = true,
                    showFlag = true,
                    modifier = Modifier.weight(0.95f)
                )

                HeaderProfilePillCard(
                    username = uiState.profile.username,
                    avatarOption = uiState.profile.avatarOption,
                    level = levelInfo.level,
                    totalXp = levelInfo.totalXp,
                    xpProgress = levelInfo.progress,
                    onAvatarClick = onOpenProfile,
                    onEditNameClick = { showEditNameDialog = true },
                    modifier = Modifier.weight(1.25f)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Combined Hero Card: Piggy Boss Mascot + Total Savings + Goal Progress Ring
            TotalSavingsAndGoalProgressHeroCard(
                totalSaved = uiState.analytics.totalSaved,
                weeklySaved = uiState.analytics.weeklySaved,
                progress = uiState.overallSavingsProgress,
                percentage = uiState.overallSavingsPercentage,
                hasGoals = uiState.goals.isNotEmpty(),
                onViewProgress = onOpenAnalytics,
                onSaveNow = onOpenDailySave
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Middle 2-Column Row: Redesigned 30-Day Challenge & Fiery Daily Streak
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(IntrinsicSize.Max),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                RedesignedChallengeCard(
                    challenge = activeChallenge,
                    onViewChallenge = {
                        if (activeChallenge != null) onOpenChallenge(activeChallenge.id)
                        else onOpenChallengesList()
                    },
                    onClaimReward = {
                        if (activeChallenge != null) onClaimChallengeReward(activeChallenge.id)
                    },
                    modifier = Modifier
                        .weight(1.06f)
                        .fillMaxHeight()
                )

                RedesignedDailyStreakCard(
                    streakDays = uiState.profile.currentStreak,
                    savedToday = uiState.profile.savedToday,
                    onSaveNow = onOpenDailySave,
                    modifier = Modifier
                        .weight(0.94f)
                        .fillMaxHeight()
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Redesigned Savings Goals Card
            RedesignedSavingsGoalsSection(
                goals = uiState.goals,
                onManageGoals = onOpenGoals
            )
        }
    }
}

@Composable
private fun GoalReachedTopBanner(
    goal: SavingsGoal,
    onTap: () -> Unit,
    onDismiss: () -> Unit
) {
    val strings = LocalStrings.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(10.dp, RoundedCornerShape(16.dp), ambientColor = CyanBright, spotColor = CyanBright)
            .clip(RoundedCornerShape(16.dp))
            .background(
                Brush.horizontalGradient(listOf(Color(0xFF1F2A6B), Color(0xFF28206E)))
            )
            .border(1.5.dp, BorderGlowBlue, RoundedCornerShape(16.dp))
            .clickable(onClick = onTap)
            .padding(horizontal = 10.dp, vertical = 7.dp)
            .testTag("goal_reached_banner"),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(30.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Brush.linearGradient(listOf(CoralAlert, GoldPrimary))),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Filled.CardGiftcard,
                contentDescription = strings.goalReachedTitle,
                tint = TextWhite,
                modifier = Modifier.size(18.dp)
            )
        }
        Spacer(modifier = Modifier.width(8.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = strings.goalReachedTitle,
                style = MaterialTheme.typography.titleMedium.copy(
                    color = GoldGlow,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.ExtraBold
                ),
                maxLines = 1
            )
            Text(
                text = strings.goalReachedBannerBody(PesoFormatter.format(goal.targetAmount), goal.name),
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = TextWhite,
                    fontSize = 10.sp,
                    lineHeight = 13.sp
                ),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
        IconButton(
            onClick = onDismiss,
            modifier = Modifier.size(28.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.Close,
                contentDescription = strings.commonClose,
                tint = TextLavender,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}

@Composable
private fun HeaderProfilePillCard(
    username: String,
    avatarOption: com.example.data.model.AvatarOption,
    level: Int,
    totalXp: Int,
    xpProgress: Float,
    onAvatarClick: () -> Unit,
    onEditNameClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    GlowingGameCard(
        borderColor = BorderGlowBlue,
        gradientColors = listOf(Color(0xFF2B2E8A), Color(0xFF1A1B58)),
        cornerRadius = 20.dp,
        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AvatarBadge(
                avatarOption = avatarOption,
                size = 52.dp,
                modifier = Modifier
                    .clickable(onClick = onAvatarClick)
                    .testTag("home_avatar_button")
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "👑 Lv.$level",
                        style = MaterialTheme.typography.titleMedium.copy(
                            color = GoldGlow,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.clickable(onClick = onEditNameClick)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Edit,
                        contentDescription = "Edit username",
                        tint = TextLavender,
                        modifier = Modifier.size(11.dp)
                    )
                    Spacer(modifier = Modifier.width(3.dp))
                    Text(
                        text = username,
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = TextWhite,
                            fontSize = 11.sp
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Spacer(modifier = Modifier.height(3.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = null,
                        tint = GoldPrimary,
                        modifier = Modifier.size(12.dp)
                    )
                    Spacer(modifier = Modifier.width(3.dp))
                    Text(
                        text = "${PesoFormatter.formatNumber(totalXp.toLong())} XP",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = GoldGlow,
                            fontSize = 10.sp
                        )
                    )
                }
                Spacer(modifier = Modifier.height(3.dp))
                AnimatedLinearGameBar(
                    progress = xpProgress,
                    height = 6.dp,
                    fillColors = listOf(GoldGlow, GoldPrimary),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
private fun TotalSavingsAndGoalProgressHeroCard(
    totalSaved: Long,
    weeklySaved: Long,
    progress: Float,
    percentage: Int,
    hasGoals: Boolean,
    onViewProgress: () -> Unit,
    onSaveNow: () -> Unit
) {
    val strings = LocalStrings.current
    val goalReached = hasGoals && percentage >= 100

    GlowingGameCard(
        borderColor = BorderGlowBlue,
        gradientColors = listOf(Color(0xFF4C249E), Color(0xFF1D246E)),
        cornerRadius = 24.dp,
        contentPadding = PaddingValues(12.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CoolPiggyMascotBadge(
                size = 86.dp,
                modifier = Modifier.clickable(onClick = onSaveNow)
            )

            Spacer(modifier = Modifier.width(10.dp))

            // Center Total Savings Display
            Column(modifier = Modifier.weight(1.1f)) {
                Text(
                    text = strings.totalSavings,
                    style = MaterialTheme.typography.titleMedium.copy(
                        color = TextLavender,
                        fontSize = 13.sp
                    )
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = PesoFormatter.format(totalSaved),
                    style = MaterialTheme.typography.displayMedium.copy(
                        color = GoldPrimary,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 28.sp
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.TrendingUp,
                        contentDescription = null,
                        tint = EmeraldGreen,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = strings.thisWeekFormat(PesoFormatter.format(weeklySaved)),
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = EmeraldGreen,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Right Goal Progress Ring Inset
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .weight(0.95f)
                    .clip(RoundedCornerShape(18.dp))
                    .background(Color(0xFF161A52).copy(alpha = 0.85f))
                    .border(1.dp, BorderGlowBlue.copy(alpha = 0.7f), RoundedCornerShape(18.dp))
                    .clickable(onClick = onViewProgress)
                    .padding(horizontal = 8.dp, vertical = 8.dp)
                    .testTag("home_view_details_button")
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.TrackChanges,
                        contentDescription = null,
                        tint = CoralAlert,
                        modifier = Modifier.size(13.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = strings.goalProgress,
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = TextWhite,
                            fontSize = 10.sp
                        ),
                        maxLines = 1
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                AnimatedCircularSavingsRing(
                    progress = progress,
                    percentageText = "$percentage%",
                    size = 64.dp,
                    strokeWidth = 7.dp
                )
                Spacer(modifier = Modifier.height(6.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(50))
                        .background(
                            Brush.horizontalGradient(
                                if (goalReached) listOf(EmeraldGreen, EmeraldDeep)
                                else listOf(CyanBright, ElectricBlue)
                            )
                        )
                        .padding(vertical = 4.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (goalReached) strings.goalReachedBadge else strings.viewDetails,
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = if (goalReached) Color(0xFF032110) else TextWhite,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 10.sp
                        ),
                        maxLines = 1
                    )
                }
            }
        }
    }
}

@Composable
private fun RedesignedChallengeCard(
    challenge: SavingsChallenge?,
    onViewChallenge: () -> Unit,
    onClaimReward: () -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = LocalStrings.current
    val dailyText = PesoFormatter.format(challenge?.dailyTarget ?: 50L)
    val duration = challenge?.durationDays ?: 30
    val completed = challenge?.daysCompletedCount ?: 0
    val progress = challenge?.progress ?: 0f
    val canClaim = challenge != null && completed >= duration && !challenge.rewardClaimed

    GlowingGameCard(
        borderColor = BorderGlowPink,
        gradientColors = listOf(Color(0xFF7B21B5), Color(0xFF391670)),
        cornerRadius = 22.dp,
        contentPadding = PaddingValues(12.dp),
        modifier = modifier
    ) {
        // Top pill row: 30-Day Challenge + Hot!
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(50))
                    .background(Brush.horizontalGradient(listOf(BannerMagenta, BannerPurple)))
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Filled.CalendarToday,
                    contentDescription = null,
                    tint = TextWhite,
                    modifier = Modifier.size(12.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = challenge?.let { strings.challengeTitle(it.title) } ?: strings.challengeDefaultTitle,
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = TextWhite,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(modifier = Modifier.width(4.dp))
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(Brush.horizontalGradient(listOf(CoralAlert, FlameOrange)))
                    .padding(horizontal = 6.dp, vertical = 3.dp)
            ) {
                Text(
                    text = strings.hotBadge,
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = TextWhite,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = strings.saveDailyForDays(dailyText, duration),
                    style = MaterialTheme.typography.titleMedium.copy(
                        color = TextWhite,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 15.sp,
                        lineHeight = 19.sp
                    )
                )
                Spacer(modifier = Modifier.height(8.dp))
                AnimatedLinearGameBar(
                    progress = progress,
                    height = 9.dp,
                    fillColors = listOf(EmeraldGreen, Color(0xFF94FF5E)),
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = strings.daysProgressFormat(completed, duration),
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = GoldGlow,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
            }

            Spacer(modifier = Modifier.width(6.dp))

            // Golden Trophy emblem
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(CircleShape)
                    .background(Brush.radialGradient(listOf(GoldPrimary.copy(alpha = 0.35f), Color.Transparent)))
                    .border(1.5.dp, GoldPrimary.copy(alpha = 0.65f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.EmojiEvents,
                    contentDescription = strings.challengesTitle,
                    tint = GoldPrimary,
                    modifier = Modifier.size(32.dp)
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))
        Spacer(modifier = Modifier.height(10.dp))

        GamePillButton(
            text = if (canClaim) strings.claimReward else strings.viewChallenge,
            testTag = "home_view_challenge_button",
            onClick = if (canClaim) onClaimReward else onViewChallenge,
            height = 38.dp,
            fontSize = 12.sp,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun RedesignedDailyStreakCard(
    streakDays: Int,
    savedToday: Boolean,
    onSaveNow: () -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = LocalStrings.current
    GlowingGameCard(
        borderColor = GoldGlow,
        gradientColors = listOf(Color(0xFFFFA726), StreakDeepOrange),
        cornerRadius = 22.dp,
        contentPadding = PaddingValues(12.dp),
        onClick = onSaveNow,
        modifier = modifier.testTag("home_save_now_button")
    ) {
        // Header badge
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .background(Color(0xFF7C2D12).copy(alpha = 0.65f))
                .padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.LocalFireDepartment,
                contentDescription = null,
                tint = GoldGlow,
                modifier = Modifier.size(15.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = strings.dailyStreak,
                style = MaterialTheme.typography.labelLarge.copy(
                    color = TextWhite,
                    fontSize = 12.sp
                ),
                maxLines = 1
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = streakDays.toString(),
                    style = MaterialTheme.typography.displayLarge.copy(
                        color = TextWhite,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 36.sp,
                        lineHeight = 36.sp
                    )
                )
                Text(
                    text = if (streakDays == 1) strings.daySingular else strings.dayPlural,
                    style = MaterialTheme.typography.titleMedium.copy(
                        color = Color(0xFFFFF8E1),
                        fontSize = 15.sp
                    )
                )
            }

            StreakCheckCalendarGraphic(streakDays = streakDays)
        }

        Spacer(modifier = Modifier.weight(1f))
        Spacer(modifier = Modifier.height(10.dp))

        // Bottom pill button: Keep it up! / Save Now!
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(50))
                .background(Color(0xFF7C2D12).copy(alpha = 0.72f))
                .border(1.dp, GoldGlow.copy(alpha = 0.55f), RoundedCornerShape(50))
                .padding(horizontal = 10.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Filled.Star,
                contentDescription = null,
                tint = GoldPrimary,
                modifier = Modifier.size(15.dp)
            )
            Spacer(modifier = Modifier.width(5.dp))
            Text(
                text = if (savedToday) strings.savedToday else strings.keepItUp,
                style = MaterialTheme.typography.labelLarge.copy(
                    color = TextWhite,
                    fontSize = 12.sp
                )
            )
        }
    }
}

@Composable
private fun RedesignedSavingsGoalsSection(
    goals: List<SavingsGoal>,
    onManageGoals: () -> Unit
) {
    val strings = LocalStrings.current
    GlowingGameCard(
        borderColor = BorderGlowBlue,
        gradientColors = listOf(Color(0xFF213C9B), Color(0xFF151954)),
        cornerRadius = 22.dp,
        contentPadding = PaddingValues(12.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.TrackChanges,
                    contentDescription = null,
                    tint = CoralAlert,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = strings.savingsGoalsTitle,
                    style = MaterialTheme.typography.titleLarge.copy(
                        color = TextWhite,
                        fontSize = 17.sp
                    )
                )
            }

            GamePillButton(
                text = strings.manageGoals,
                testTag = "home_manage_goals_button",
                onClick = onManageGoals,
                gradientColors = listOf(ElectricBlue, BannerPurple),
                textColor = TextWhite,
                height = 34.dp,
                fontSize = 11.sp
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        if (goals.isEmpty()) {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = Color(0xFF2B357A),
                border = BorderStroke(1.dp, BorderGlowBlue.copy(alpha = 0.6f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onManageGoals)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.Add,
                        contentDescription = null,
                        tint = GoldPrimary
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = strings.emptyGoalsHomePrompt,
                        style = MaterialTheme.typography.titleMedium.copy(color = TextWhite)
                    )
                }
            }
        } else {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(goals, key = { it.id }) { goal ->
                    Box(
                        modifier = Modifier
                            .width(305.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .background(
                                Brush.horizontalGradient(
                                    listOf(Color(0xFFDBEAFE), Color(0xFF2B317A))
                                )
                            )
                            .border(1.5.dp, BorderGlowBlue.copy(alpha = 0.8f), RoundedCornerShape(18.dp))
                            .clickable(onClick = onManageGoals)
                            .padding(12.dp)
                            .testTag("home_goal_card_${goal.id}")
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            GoalCategoryIconBadge(category = goal.category, size = 48.dp)
                            Spacer(modifier = Modifier.width(10.dp))
                            Column(modifier = Modifier.weight(1.3f)) {
                                Text(
                                    text = goal.name,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        color = Color(0xFF0F172A),
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = 15.sp
                                    ),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = PesoFormatter.format(goal.targetAmount),
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        color = Color(0xFF1E293B),
                                        fontSize = 14.sp
                                    )
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Box {
                                    AnimatedLinearGameBar(
                                        progress = goal.progress,
                                        height = 14.dp,
                                        trackColor = Color(0xFF3E4B8C),
                                        fillColors = listOf(EmeraldGreen, Color(0xFF8CFF57)),
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                    Text(
                                        text = "${goal.percentage}%",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = TextWhite,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.ExtraBold
                                        ),
                                        modifier = Modifier.align(Alignment.Center)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    text = if (goal.isCompleted) strings.goalReachedShort else strings.goalSavedShort,
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = if (goal.isCompleted) GoldGlow else TextWhite,
                                        fontSize = 11.sp
                                    )
                                )
                                Text(
                                    text = PesoFormatter.format(goal.currentAmount),
                                    style = MaterialTheme.typography.titleLarge.copy(
                                        color = EmeraldGreen,
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = 18.sp
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun QuickMenuRow(title: String, onClick: () -> Unit) {
    GlowingGameCard(
        borderColor = BorderGlowBlue,
        onClick = onClick,
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(color = TextWhite)
            )
            SmallChevronPill(onClick = onClick)
        }
    }
}
