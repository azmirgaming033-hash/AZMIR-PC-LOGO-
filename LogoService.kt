package com.azmir.pclogo

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.graphics.Color
import android.graphics.PixelFormat
import android.os.Build
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.widget.TextView

class LogoService : Service() {

    private var windowManager: WindowManager? = null
    private var logoView: TextView? = null

    override fun onCreate() {
        super.onCreate()
        startAsForegroundService()
        showFloatingLogo()
    }

    private fun startAsForegroundService() {
        val channelId = "azmir_pc_logo_channel"

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "AZMIR PC LOGO",
                NotificationManager.IMPORTANCE_LOW
            )
            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }

        val notification: Notification =
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                Notification.Builder(this, channelId)
                    .setContentTitle("AZMIR PC LOGO")
                    .setContentText("Floating PC logo is running")
                    .setSmallIcon(android.R.drawable.ic_menu_view)
                    .build()
            } else {
                @Suppress("DEPRECATION")
                Notification.Builder(this)
                    .setContentTitle("AZMIR PC LOGO")
                    .setContentText("Floating PC logo is running")
                    .setSmallIcon(android.R.drawable.ic_menu_view)
                    .build()
            }

        startForeground(1, notification)
    }

    private fun showFloatingLogo() {
        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager

        logoView = TextView(this).apply {
            text = "🖥 PC"
            textSize = 18f
            setTextColor(Color.WHITE)
            setPadding(18, 12, 18, 12)
            setBackgroundColor(Color.rgb(40, 104, 239))
        }

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.END
            x = 20
            y = 180
        }

        try {
            windowManager?.addView(logoView, params)
        } catch (_: Exception) {
            stopSelf()
        }
    }

    override fun onDestroy() {
        try {
            logoView?.let { windowManager?.removeView(it) }
        } catch (_: Exception) {
        }
        logoView = null
        windowManager = null
        stopForeground(true)
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
