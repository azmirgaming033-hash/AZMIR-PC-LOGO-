package com.azmir.pclogo

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.provider.Settings
import android.net.Uri
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 50, 32, 32)
        }

        val title = TextView(this).apply {
            text = "AZMIR PC LOGO"
            textSize = 26f
        }

        val keyInput = EditText(this).apply {
            hint = "Enter Login Key"
        }

        val loginButton = Button(this).apply {
            text = "LOGIN"
        }

        val toggleButton = Button(this).apply {
            text = "PC LOGO ON"
        }

        layout.addView(title)
        layout.addView(keyInput)
        layout.addView(loginButton)
        layout.addView(toggleButton)

        setContentView(layout)

        loginButton.setOnClickListener {
            if (keyInput.text.toString() == "AE1122") {
                Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show()
                toggleButton.isEnabled = true
            } else {
                Toast.makeText(this, "Wrong Key", Toast.LENGTH_SHORT).show()
            }
        }

        toggleButton.isEnabled = false

        toggleButton.setOnClickListener {
            if (!Settings.canDrawOverlays(this)) {
                val intent = Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName")
                )
                startActivity(intent)
            } else {
                startService(Intent(this, LogoService::class.java))
                Toast.makeText(this, "PC LOGO ON", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
