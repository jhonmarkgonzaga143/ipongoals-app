package com.example.notifications

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.media.AudioAttributes
import android.media.RingtoneManager
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.example.MainActivity
import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.model.PesoFormatter
import com.example.data.model.SavingsGoal
import com.example.ui.i18n.stringsFor

object GoalNotificationHelper {

    const val EXTRA_NAVIGATE_ROUTE = "extra_navigate_route"
    const val EXTRA_GOAL_ID = "extra_goal_id"

    private const val CHANNEL_SOUND_VIBRATE = "ipon_goal_reached_sv"
    private const val CHANNEL_SOUND_ONLY = "ipon_goal_reached_s"
    private const val CHANNEL_VIBRATE_ONLY = "ipon_goal_reached_v"
    private const val CHANNEL_SILENT = "ipon_goal_reached_silent"

    fun hasNotificationPermission(context: Context): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
        } else {
            NotificationManagerCompat.from(context).areNotificationsEnabled()
        }
    }

    fun showGoalReachedNotification(
        context: Context,
        goal: SavingsGoal,
        soundEnabled: Boolean,
        vibrationEnabled: Boolean,
        language: AppLanguage = AppLanguage.ENGLISH
    ) {
        if (!hasNotificationPermission(context)) return

        val strings = stringsFor(language)
        val channelId = resolveChannelId(soundEnabled, vibrationEnabled)
        ensureChannelExists(context, channelId, soundEnabled, vibrationEnabled, strings.notifChannelName, strings.notifChannelDesc)

        val tapIntent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
            putExtra(EXTRA_NAVIGATE_ROUTE, "goals")
            putExtra(EXTRA_GOAL_ID, goal.id)
        }

        val pendingIntent = PendingIntent.getActivity(
            context,
            goal.id.toInt(),
            tapIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val title = strings.notifGoalTitle
        val shortBody = strings.notifGoalShortBody
        val expandedBody = strings.notifGoalExpandedBody(goal.name, PesoFormatter.format(goal.targetAmount))

        val builder = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle(title)
            .setContentText(shortBody)
            .setStyle(NotificationCompat.BigTextStyle().bigText(expandedBody))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)

        if (!soundEnabled) {
            builder.setSilent(true)
        }

        try {
            NotificationManagerCompat.from(context).notify(
                (10000 + goal.id).toInt(),
                builder.build()
            )
            if (vibrationEnabled) {
                triggerCelebrationVibration(context)
            }
        } catch (_: SecurityException) {
            // Permission revoked mid-flight; ignore safely
        }
    }

    fun triggerCelebrationVibration(context: Context) {
        try {
            val pattern = longArrayOf(0L, 120L, 70L, 160L)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                val vm = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
                vm?.defaultVibrator?.vibrate(VibrationEffect.createWaveform(pattern, -1))
            } else {
                @Suppress("DEPRECATION")
                val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    vibrator?.vibrate(VibrationEffect.createWaveform(pattern, -1))
                } else {
                    @Suppress("DEPRECATION")
                    vibrator?.vibrate(pattern, -1)
                }
            }
        } catch (_: Exception) {
        }
    }

    private fun resolveChannelId(soundEnabled: Boolean, vibrationEnabled: Boolean): String {
        return when {
            soundEnabled && vibrationEnabled -> CHANNEL_SOUND_VIBRATE
            soundEnabled && !vibrationEnabled -> CHANNEL_SOUND_ONLY
            !soundEnabled && vibrationEnabled -> CHANNEL_VIBRATE_ONLY
            else -> CHANNEL_SILENT
        }
    }

    private fun ensureChannelExists(
        context: Context,
        channelId: String,
        soundEnabled: Boolean,
        vibrationEnabled: Boolean,
        channelName: String,
        channelDesc: String
    ) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager ?: return
        if (manager.getNotificationChannel(channelId) != null) return

        val importance = if (soundEnabled) {
            NotificationManager.IMPORTANCE_HIGH
        } else {
            NotificationManager.IMPORTANCE_DEFAULT
        }
        val channel = NotificationChannel(
            channelId,
            channelName,
            importance
        ).apply {
            description = channelDesc
            enableVibration(vibrationEnabled)
            if (vibrationEnabled) {
                vibrationPattern = longArrayOf(0L, 120L, 70L, 160L)
            }
            if (soundEnabled) {
                val uri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
                setSound(
                    uri,
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_NOTIFICATION)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .build()
                )
            } else {
                setSound(null, null)
            }
        }
        manager.createNotificationChannel(channel)
    }
}
