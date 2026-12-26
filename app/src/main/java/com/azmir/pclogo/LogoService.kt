package com.azmir.pclogo

import android.app.Service
import android.content.Intent
import android.graphics.Color
import android.graphics.PixelFormat
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.widget.TextView

class LogoService : Service() {

    private var windowManager: WindowManager? = null
    private var logo: TextView? = null

    override fun onCreate() {
        super.onCreate()

        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager

        logo = TextView(this).apply {
            text = "🖥 PC"
            textSize = 20f
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.BLUE)
            setPadding(16, 10, 16, 10)
        }

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        )

        params.gravity = Gravity.TOP or Gravity.END
        params.x = 20
        params.y = 200

        windowManager?.addView(logo, params)
    }

    override fun onDestroy() {
        logo?.let { windowManager?.removeView(it) }
        logo = null
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
