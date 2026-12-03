package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.TrackChanges
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AchievementItem
import com.example.data.model.LevelSystem
import com.example.data.model.UserProfileState
import com.example.ui.components.AnimatedLinearGameBar
import com.example.ui.components.AvatarBadge
import com.example.ui.components.CosmicBackground
import com.example.ui.components.GlowingGameCard
import com.example.ui.i18n.LocalStrings
import com.example.ui.theme.BorderGlowBlue
import com.example.ui.theme.BorderGlowPink
import com.example.ui.theme.CardNavy
import com.example.ui.theme.CardNavyLight
import com.example.ui.theme.CyanBright
import com.example.ui.theme.EmeraldGreen
import com.example.ui.theme.FlameOrange
import com.example.ui.theme.GoldDeep
import com.example.ui.theme.GoldGlow
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.HotPink
import com.example.ui.theme.TextLavender
import com.example.ui.theme.TextWhite

@Composable
fun AchievementsScreen(
    profile: UserProfileState,
    achievements: List<AchievementItem>,
    onBack: () -> Unit
) {
    val strings = LocalStrings.current
    val levelInfo = profile.levelInfo
    val unlockedCount = achievements.count { it.isUnlocked }
    val ladder = LevelSystem.getLevelLadder()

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
                IconButton(onClick = onBack, modifier = Modifier.testTag("achievements_back_button")) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = strings.commonBack, tint = TextWhite)
                }
                Column {
                    Text(
                        text = strings.achievementsTitle,
                        style = MaterialTheme.typography.headlineMedium.copy(color = TextWhite)
                    )
                    Text(
                        text = strings.badgesUnlockedFormat(unlockedCount, achievements.size),
                        style = MaterialTheme.typography.bodyMedium.copy(color = GoldGlow)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Player Level Card
            GlowingGameCard(
                borderColor = GoldPrimary,
                gradientColors = listOf(Color(0xFF4C2294), CardNavy),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    AvatarBadge(avatarOption = profile.avatarOption, size = 64.dp)
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = strings.levelTitleFormat(
                                levelInfo.level,
                                strings.levelTitle(levelInfo.level, levelInfo.title)
                            ),
                            style = MaterialTheme.typography.titleLarge.copy(color = GoldGlow)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = strings.totalXpFormat(levelInfo.totalXp),
                            style = MaterialTheme.typography.bodyMedium.copy(color = TextLavender)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        AnimatedLinearGameBar(
                            progress = levelInfo.progress,
                            height = 10.dp,
                            fillColors = listOf(GoldGlow, GoldPrimary),
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = strings.xpToNextLevelFormat(
                                levelInfo.xpIntoLevel,
                                levelInfo.xpForNextLevel,
                                levelInfo.level + 1
                            ),
                            style = MaterialTheme.typography.labelSmall.copy(color = TextWhite)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = strings.achievementBadgesHeader,
                style = MaterialTheme.typography.titleLarge.copy(color = TextWhite)
            )
            Spacer(modifier = Modifier.height(10.dp))

            // 2-column badge grid
            val rows = achievements.chunked(2)
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                rows.forEach { pair ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        pair.forEach { item ->
                            AchievementBadgeCard(
                                item = item,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        if (pair.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Player Level Progression Ladder
            GlowingGameCard(
                borderColor = BorderGlowBlue,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = strings.playerLevelRanksHeader,
                    style = MaterialTheme.typography.titleLarge.copy(color = TextWhite)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = strings.playerLevelRanksSubtitle,
                    style = MaterialTheme.typography.bodyMedium.copy(color = TextLavender)
                )
                Spacer(modifier = Modifier.height(12.dp))

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    ladder.forEach { (lv, title) ->
                        val reached = levelInfo.level >= lv
                        val isCurrent = levelInfo.level == lv
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    if (isCurrent) Color(0xFF42278D) else CardNavyLight.copy(alpha = if (reached) 0.9f else 0.45f)
                                )
                                .border(
                                    width = if (isCurrent) 1.5.dp else 1.dp,
                                    color = if (isCurrent) GoldPrimary else Color.Transparent,
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(28.dp)
                                        .clip(CircleShape)
                                        .background(if (reached) GoldPrimary else CardNavy),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = lv.toString(),
                                        style = MaterialTheme.typography.labelLarge.copy(
                                            color = if (reached) Color(0xFF2B1700) else TextLavender
                                        )
                                    )
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = strings.levelTitle(lv, title),
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        color = if (reached) TextWhite else TextLavender.copy(alpha = 0.7f)
                                    )
                                )
                            }
                            if (reached) {
                                Icon(
                                    imageVector = Icons.Filled.CheckCircle,
                                    contentDescription = "Unlocked",
                                    tint = EmeraldGreen,
                                    modifier = Modifier.size(18.dp)
                                )
                            } else {
                                Icon(
                                    imageVector = Icons.Filled.Lock,
                                    contentDescription = "Locked",
                                    tint = TextLavender.copy(alpha = 0.5f),
                                    modifier = Modifier.size(16.dp)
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
private fun AchievementBadgeCard(
    item: AchievementItem,
    modifier: Modifier = Modifier
) {
    val strings = LocalStrings.current
    val unlocked = item.isUnlocked
    val (icon, accent) = achievementVisual(item.definition.badgeKey)
    val localizedTitle = strings.achievementTitle(item.definition.id, item.definition.title)
    val localizedDesc = strings.achievementDescription(item.definition.id, item.definition.description)

    GlowingGameCard(
        borderColor = if (unlocked) accent else BorderGlowBlue.copy(alpha = 0.4f),
        gradientColors = if (unlocked) listOf(Color(0xFF3E2280), CardNavy) else listOf(CardNavy, Color(0xFF131136)),
        contentPadding = PaddingValues(12.dp),
        modifier = modifier
            .alpha(if (unlocked) 1f else 0.72f)
            .testTag("achievement_${item.definition.id}")
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .clip(CircleShape)
                    .background(
                        if (unlocked) {
                            Brush.radialGradient(listOf(accent.copy(alpha = 0.4f), accent.copy(alpha = 0.15f)))
                        } else {
                            Brush.radialGradient(listOf(CardNavyLight, CardNavy))
                        }
                    )
                    .border(2.dp, if (unlocked) accent else TextLavender.copy(alpha = 0.3f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (unlocked) icon else Icons.Filled.Lock,
                    contentDescription = localizedTitle,
                    tint = if (unlocked) accent else TextLavender.copy(alpha = 0.6f),
                    modifier = Modifier.size(28.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = localizedTitle,
                style = MaterialTheme.typography.titleMedium.copy(
                    color = if (unlocked) TextWhite else TextLavender,
                    fontSize = 14.sp
                ),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = localizedDesc,
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = TextLavender.copy(alpha = 0.85f),
                    fontSize = 11.sp,
                    lineHeight = 14.sp
                ),
                textAlign = TextAlign.Center,
                minLines = 2
            )
            Spacer(modifier = Modifier.height(8.dp))
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(if (unlocked) EmeraldGreen.copy(alpha = 0.2f) else GoldPrimary.copy(alpha = 0.15f))
                    .padding(horizontal = 10.dp, vertical = 3.dp)
            ) {
                Text(
                    text = if (unlocked) strings.unlockedXpFormat(item.definition.xpReward) else "+${item.definition.xpReward} XP",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = if (unlocked) EmeraldGreen else GoldGlow,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
            }
        }
    }
}

private fun achievementVisual(key: String): Pair<ImageVector, Color> = when (key) {
    "coin" -> Icons.Filled.MonetizationOn to GoldPrimary
    "flame" -> Icons.Filled.LocalFireDepartment to FlameOrange
    "fire" -> Icons.Filled.LocalFireDepartment to HotPink
    "crown" -> Icons.Filled.WorkspacePremium to GoldGlow
    "wallet" -> Icons.Filled.AccountBalanceWallet to EmeraldGreen
    "trophy" -> Icons.Filled.EmojiEvents to CyanBright
    "target" -> Icons.Filled.TrackChanges to BorderGlowPink
    else -> Icons.Filled.MilitaryTech to GoldDeep
}
