package com.example.ui.screens

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Vibration
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.AchievementItem
import com.example.data.model.AnalyticsSummary
import com.example.data.model.AppLanguage
import com.example.data.model.AvatarOption
import com.example.data.model.PesoFormatter
import com.example.data.model.UserProfileState
import com.example.notifications.GoalNotificationHelper
import com.example.ui.components.AnimatedLinearGameBar
import com.example.ui.components.AvatarBadge
import com.example.ui.components.CosmicBackground
import com.example.ui.components.GlowingGameCard
import com.example.ui.components.SmallChevronPill
import com.example.ui.i18n.LocalStrings
import com.example.ui.theme.AppThemePreset
import com.example.ui.theme.BannerPurple
import com.example.ui.theme.BorderGlowBlue
import com.example.ui.theme.BorderGlowPink
import com.example.ui.theme.CardNavy
import com.example.ui.theme.CardNavyLight
import com.example.ui.theme.CoralAlert
import com.example.ui.theme.CyanBright
import com.example.ui.theme.GoldGlow
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.HotPink
import com.example.ui.theme.TextLavender
import com.example.ui.theme.TextWhite

@Composable
fun MoreHubScreen(
    profile: UserProfileState,
    analytics: AnalyticsSummary,
    achievements: List<AchievementItem>,
    onOpenAnalytics: () -> Unit,
    onOpenAchievements: () -> Unit,
    onOpenProfileSettings: () -> Unit
) {
    val strings = LocalStrings.current
    val levelInfo = profile.levelInfo
    val levelTitle = strings.levelTitle(levelInfo.level, levelInfo.title)
    val unlockedCount = achievements.count { it.isUnlocked }
    var showAboutDialog by remember { mutableStateOf(false) }

    if (showAboutDialog) {
        AboutIponGoalsDialog(onDismiss = { showAboutDialog = false })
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
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = strings.moreProgressTitle,
                style = MaterialTheme.typography.headlineLarge.copy(color = TextWhite)
            )
            Text(
                text = strings.moreProgressSubtitle,
                style = MaterialTheme.typography.bodyMedium.copy(color = TextLavender)
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Quick Profile Snapshot
            GlowingGameCard(
                borderColor = GoldPrimary,
                gradientColors = listOf(Color(0xFF47238D), CardNavy),
                onClick = onOpenProfileSettings,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    AvatarBadge(avatarOption = profile.avatarOption, size = 62.dp)
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(profile.username, style = MaterialTheme.typography.titleLarge, color = TextWhite)
                        Text(
                            strings.levelTitleFormat(levelInfo.level, levelTitle),
                            style = MaterialTheme.typography.bodyMedium,
                            color = GoldGlow
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        AnimatedLinearGameBar(progress = levelInfo.progress, height = 8.dp, modifier = Modifier.fillMaxWidth())
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    SmallChevronPill(onClick = onOpenProfileSettings)
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            HubNavCard(
                title = strings.analyticsTitle,
                subtitle = strings.analyticsHubSubtitle(PesoFormatter.format(analytics.totalSaved), analytics.currentStreak),
                icon = Icons.Filled.BarChart,
                accent = CyanBright,
                testTag = "more_analytics_card",
                onClick = onOpenAnalytics
            )

            Spacer(modifier = Modifier.height(12.dp))

            HubNavCard(
                title = strings.achievementsTitle,
                subtitle = strings.achievementsHubSubtitle(unlockedCount, achievements.size, levelInfo.totalXp),
                icon = Icons.Filled.EmojiEvents,
                accent = GoldPrimary,
                testTag = "more_achievements_card",
                onClick = onOpenAchievements
            )

            Spacer(modifier = Modifier.height(12.dp))

            HubNavCard(
                title = strings.profileSettingsTitle,
                subtitle = strings.profileHubSubtitle(
                    strings.themeLabel(profile.themePreset),
                    profile.language.nativeName
                ),
                icon = Icons.Filled.Person,
                accent = HotPink,
                testTag = "more_profile_card",
                onClick = onOpenProfileSettings
            )

            Spacer(modifier = Modifier.height(12.dp))

            HubNavCard(
                title = strings.aboutIponGoalsTitle,
                subtitle = strings.developerCreditText,
                icon = Icons.Filled.Info,
                accent = GoldGlow,
                testTag = "more_about_card",
                onClick = { showAboutDialog = true }
            )
        }
    }
}

@Composable
private fun HubNavCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    accent: Color,
    testTag: String,
    onClick: () -> Unit
) {
    GlowingGameCard(
        borderColor = accent.copy(alpha = 0.7f),
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .testTag(testTag)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(accent.copy(alpha = 0.18f))
                    .border(1.dp, accent, RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = title, tint = accent, modifier = Modifier.size(26.dp))
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleLarge, color = TextWhite)
                Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = TextLavender)
            }
            SmallChevronPill(onClick = onClick, color = BannerPurple)
        }
    }
}

@Composable
fun ProfileSettingsScreen(
    profile: UserProfileState,
    analytics: AnalyticsSummary,
    unlockedAchievementsCount: Int,
    onUpdateUsername: (String) -> Unit,
    onUpdateAvatar: (AvatarOption) -> Unit,
    onUpdateTheme: (AppThemePreset) -> Unit,
    onUpdateLanguage: (AppLanguage) -> Unit,
    onUpdateSettings: (notifications: Boolean?, reminder: Boolean?, reminderTime: String?, sound: Boolean?, vibration: Boolean?) -> Unit,
    onResetAppData: () -> Unit,
    onBack: () -> Unit
) {
    val strings = LocalStrings.current
    val context = LocalContext.current
    var hasSystemNotifPermission by remember {
        mutableStateOf(GoalNotificationHelper.hasNotificationPermission(context))
    }
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasSystemNotifPermission = granted
        if (granted) {
            onUpdateSettings(true, null, null, null, null)
        }
    }

    var showEditNameDialog by remember { mutableStateOf(false) }
    var nameDraft by remember(profile.username) { mutableStateOf(profile.username) }
    var showPrivacyDialog by remember { mutableStateOf(false) }
    var showAboutDialog by remember { mutableStateOf(false) }
    var resetStep by remember { mutableStateOf(0) } // 0=none, 1=first confirm, 2=final confirm

    val levelInfo = profile.levelInfo
    val levelTitle = strings.levelTitle(levelInfo.level, levelInfo.title)

    if (showEditNameDialog) {
        AlertDialog(
            onDismissRequest = { showEditNameDialog = false },
            containerColor = CardNavy,
            title = { Text(strings.editProfileNameTitle, color = TextWhite) },
            text = {
                OutlinedTextField(
                    value = nameDraft,
                    onValueChange = { if (it.length <= 20) nameDraft = it },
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

    if (showPrivacyDialog) {
        AlertDialog(
            onDismissRequest = { showPrivacyDialog = false },
            containerColor = CardNavy,
            title = { Text(strings.privacyInfoTitle, color = TextWhite) },
            text = {
                Text(
                    strings.privacyInfoBody,
                    color = TextLavender
                )
            },
            confirmButton = {
                TextButton(onClick = { showPrivacyDialog = false }) {
                    Text(strings.gotItButton, color = GoldPrimary)
                }
            }
        )
    }

    if (showAboutDialog) {
        AboutIponGoalsDialog(onDismiss = { showAboutDialog = false })
    }

    if (resetStep == 1) {
        AlertDialog(
            onDismissRequest = { resetStep = 0 },
            containerColor = CardNavy,
            title = { Text(strings.resetDataTitle, color = CoralAlert) },
            text = {
                Text(
                    strings.resetDataBody,
                    color = TextLavender
                )
            },
            confirmButton = {
                TextButton(onClick = { resetStep = 2 }) {
                    Text(strings.continueButton, color = CoralAlert, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { resetStep = 0 }) {
                    Text(strings.commonCancel, color = TextLavender)
                }
            }
        )
    }

    if (resetStep == 2) {
        AlertDialog(
            onDismissRequest = { resetStep = 0 },
            containerColor = CardNavy,
            title = { Text(strings.finalConfirmTitle, color = CoralAlert) },
            text = {
                Text(
                    strings.finalConfirmBody,
                    color = TextWhite
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        resetStep = 0
                        onResetAppData()
                    }
                ) {
                    Text(strings.eraseEverythingButton, color = CoralAlert, fontWeight = FontWeight.ExtraBold)
                }
            },
            dismissButton = {
                TextButton(onClick = { resetStep = 0 }) {
                    Text(strings.keepMyDataButton, color = GoldPrimary)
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
                IconButton(onClick = onBack, modifier = Modifier.testTag("profile_back_button")) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = strings.commonBack, tint = TextWhite)
                }
                Text(
                    text = strings.profileSettingsTitle,
                    style = MaterialTheme.typography.headlineMedium.copy(color = TextWhite)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Profile Card
            GlowingGameCard(
                borderColor = GoldPrimary,
                gradientColors = listOf(Color(0xFF47238D), CardNavy),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AvatarBadge(avatarOption = profile.avatarOption, size = 72.dp)
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.clickable { showEditNameDialog = true }
                        ) {
                            Text(profile.username, style = MaterialTheme.typography.headlineMedium, color = TextWhite)
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(Icons.Filled.Edit, contentDescription = strings.editProfileNameTitle, tint = GoldGlow, modifier = Modifier.size(18.dp))
                        }
                        Text(
                            strings.levelTitleFormat(levelInfo.level, levelTitle),
                            style = MaterialTheme.typography.titleMedium,
                            color = GoldGlow
                        )
                        Text(
                            strings.profileSummaryStats(
                                levelInfo.totalXp,
                                unlockedAchievementsCount,
                                PesoFormatter.format(analytics.totalSaved)
                            ),
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextLavender
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))
                Text(strings.chooseAvatarLabel, style = MaterialTheme.typography.labelSmall, color = TextLavender)
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    AvatarOption.entries.forEach { option ->
                        val selected = option == profile.avatarOption
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .clip(RoundedCornerShape(14.dp))
                                .background(if (selected) Color(0xFF3E298C) else Color.Transparent)
                                .border(
                                    width = if (selected) 1.5.dp else 1.dp,
                                    color = if (selected) GoldPrimary else Color.Transparent,
                                    shape = RoundedCornerShape(14.dp)
                                )
                                .clickable { onUpdateAvatar(option) }
                                .padding(8.dp)
                        ) {
                            AvatarBadge(avatarOption = option, size = 46.dp)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(strings.avatarLabel(option), style = MaterialTheme.typography.labelSmall, color = TextWhite)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Language Selector Card (Filipino & English)
            GlowingGameCard(
                borderColor = BorderGlowBlue,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Language, contentDescription = null, tint = CyanBright)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(strings.languageSectionTitle, style = MaterialTheme.typography.titleLarge, color = TextWhite)
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = strings.languageSectionSubtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextLavender,
                    fontSize = 12.sp
                )
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    LanguageOptionTile(
                        label = strings.languageFilipinoLabel,
                        flagDrawableRes = R.drawable.ic_flag_ph,
                        selected = profile.language == AppLanguage.FILIPINO,
                        testTag = "language_filipino",
                        onClick = { onUpdateLanguage(AppLanguage.FILIPINO) },
                        modifier = Modifier.weight(1f)
                    )
                    LanguageOptionTile(
                        label = strings.languageEnglishLabel,
                        flagDrawableRes = R.drawable.ic_flag_uk,
                        selected = profile.language == AppLanguage.ENGLISH,
                        testTag = "language_english",
                        onClick = { onUpdateLanguage(AppLanguage.ENGLISH) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Theme Picker
            GlowingGameCard(
                borderColor = BorderGlowBlue,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Palette, contentDescription = null, tint = CyanBright)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(strings.changeThemeTitle, style = MaterialTheme.typography.titleLarge, color = TextWhite)
                }
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    AppThemePreset.entries.forEach { preset ->
                        val selected = preset == profile.themePreset
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = if (selected) preset.cardAccent else CardNavyLight,
                            border = BorderStroke(
                                width = if (selected) 2.dp else 1.dp,
                                color = if (selected) GoldPrimary else preset.borderGlow.copy(alpha = 0.5f)
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .clickable { onUpdateTheme(preset) }
                                .testTag("theme_${preset.name}")
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(22.dp)
                                        .clip(CircleShape)
                                        .background(Brush.linearGradient(listOf(preset.bgTop, preset.borderGlow)))
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = strings.themeLabel(preset),
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = TextWhite,
                                        fontSize = 11.sp
                                    )
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Preferences Card
            GlowingGameCard(
                borderColor = BorderGlowBlue,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(strings.preferencesTitle, style = MaterialTheme.typography.titleLarge, color = TextWhite)
                Spacer(modifier = Modifier.height(10.dp))

                SettingsSwitchRow(
                    icon = Icons.Filled.Notifications,
                    title = strings.notificationsPrefTitle,
                    subtitle = if (hasSystemNotifPermission) {
                        strings.notificationsPrefEnabledSub
                    } else {
                        strings.notificationsPrefPermSub
                    },
                    checked = profile.notificationsEnabled && hasSystemNotifPermission,
                    onCheckedChange = { enabled ->
                        if (enabled && !hasSystemNotifPermission && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                            permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                        } else {
                            onUpdateSettings(enabled, null, null, null, null)
                        }
                    }
                )
                SettingsSwitchRow(
                    icon = Icons.Filled.Schedule,
                    title = strings.dailyReminderTitle,
                    subtitle = strings.remindMeAtFormat(profile.dailyReminderTime),
                    checked = profile.dailyReminderEnabled,
                    onCheckedChange = { onUpdateSettings(null, it, null, null, null) }
                )
                if (profile.dailyReminderEnabled) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 8.dp)
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf("8:00 AM", "12:00 PM", "6:00 PM", "8:00 PM", "9:30 PM").forEach { time ->
                            val selected = profile.dailyReminderTime == time
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = if (selected) GoldPrimary else CardNavyLight,
                                modifier = Modifier.clickable {
                                    onUpdateSettings(null, null, time, null, null)
                                }
                            ) {
                                Text(
                                    text = time,
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = if (selected) Color(0xFF2B1700) else TextWhite
                                    ),
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }
                SettingsSwitchRow(
                    icon = Icons.Filled.VolumeUp,
                    title = strings.soundEffectsTitle,
                    subtitle = strings.soundEffectsSub,
                    checked = profile.soundEffectsEnabled,
                    onCheckedChange = { onUpdateSettings(null, null, null, it, null) }
                )
                SettingsSwitchRow(
                    icon = Icons.Filled.Vibration,
                    title = strings.vibrationTitle,
                    subtitle = strings.vibrationSub,
                    checked = profile.vibrationEnabled,
                    onCheckedChange = { onUpdateSettings(null, null, null, null, it) }
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Info & Destructive Actions
            GlowingGameCard(
                borderColor = BorderGlowPink.copy(alpha = 0.5f),
                modifier = Modifier.fillMaxWidth()
            ) {
                SettingsActionRow(
                    icon = Icons.Filled.PrivacyTip,
                    title = strings.privacyInfoTitle,
                    tint = CyanBright,
                    onClick = { showPrivacyDialog = true }
                )
                SettingsActionRow(
                    icon = Icons.Filled.Info,
                    title = strings.aboutIponGoalsTitle,
                    tint = GoldGlow,
                    onClick = { showAboutDialog = true }
                )
                SettingsActionRow(
                    icon = Icons.Filled.DeleteForever,
                    title = strings.resetApplicationDataAction,
                    tint = CoralAlert,
                    testTag = "reset_app_data_button",
                    onClick = { resetStep = 1 }
                )
            }
        }
    }
}

@Composable
private fun LanguageOptionTile(
    label: String,
    flagDrawableRes: Int,
    selected: Boolean,
    testTag: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = if (selected) Color(0xFF3E298C) else CardNavyLight,
        border = BorderStroke(
            width = if (selected) 2.dp else 1.dp,
            color = if (selected) GoldPrimary else BorderGlowBlue.copy(alpha = 0.45f)
        ),
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .testTag(testTag)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(id = flagDrawableRes),
                    contentDescription = label,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(width = 36.dp, height = 22.dp)
                        .clip(RoundedCornerShape(5.dp))
                        .border(1.dp, Color.White.copy(alpha = 0.5f), RoundedCornerShape(5.dp))
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = label,
                    style = MaterialTheme.typography.titleMedium.copy(
                        color = if (selected) GoldGlow else TextWhite,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                    )
                )
            }
            if (selected) {
                Icon(
                    imageVector = Icons.Filled.CheckCircle,
                    contentDescription = label,
                    tint = GoldPrimary,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
private fun SettingsSwitchRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = GoldGlow, modifier = Modifier.size(22.dp))
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleMedium, color = TextWhite)
            Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = TextLavender, fontSize = 12.sp)
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color(0xFF2B1700),
                checkedTrackColor = GoldPrimary,
                uncheckedThumbColor = TextLavender,
                uncheckedTrackColor = CardNavyLight
            )
        )
    }
}

@Composable
private fun SettingsActionRow(
    icon: ImageVector,
    title: String,
    tint: Color,
    testTag: String = "",
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .then(if (testTag.isNotEmpty()) Modifier.testTag(testTag) else Modifier)
            .padding(vertical = 12.dp, horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(22.dp))
        Spacer(modifier = Modifier.width(12.dp))
        Text(title, style = MaterialTheme.typography.titleMedium.copy(color = tint))
    }
}

@Composable
fun AboutIponGoalsDialog(onDismiss: () -> Unit) {
    val strings = LocalStrings.current
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = CardNavy,
        title = { Text(strings.aboutIponGoalsTitle, color = TextWhite) },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                Text(
                    text = strings.aboutIponGoalsBody,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextLavender
                )
                Spacer(modifier = Modifier.height(14.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(CardNavyLight)
                        .border(1.dp, GoldPrimary.copy(alpha = 0.6f), RoundedCornerShape(12.dp))
                        .padding(12.dp)
                ) {
                    Text(
                        text = strings.developerCreditText,
                        style = MaterialTheme.typography.titleMedium.copy(
                            color = GoldGlow,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text(strings.commonClose, color = GoldPrimary)
            }
        }
    )
}
