package nit2x.paba.backgroundservices

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build

object NotificationHelper {

    const val CHANNEL_ID_SERVICE_RUNNING = "tracker_service_running"
    const val CHANNEL_ID_JUMP_DETECTED = "tracker_jump_detected"

    fun createNotificationChannels(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

            val runningChannel = NotificationChannel(
                CHANNEL_ID_SERVICE_RUNNING,
                "Layanan Berjalan",
                NotificationManager.IMPORTANCE_LOW
            )

            val jumpChannel = NotificationChannel(
                CHANNEL_ID_JUMP_DETECTED,
                "Lompatan Terdeteksi",
                NotificationManager.IMPORTANCE_HIGH
            )

            notificationManager.createNotificationChannel(runningChannel)
            notificationManager.createNotificationChannel(jumpChannel)
        }
    }
}