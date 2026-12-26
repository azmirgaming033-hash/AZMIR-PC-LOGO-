package com.azmir.pclogo

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    companion object {
        private const val LOGIN_KEY = "AE1122"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showLogin()
    }

    private fun baseLayout(): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 28, 28, 28)
            setBackgroundColor(Color.rgb(8, 11, 32))
        }
    }

    private fun addTitle(layout: LinearLayout, value: String) {
        layout.addView(TextView(this).apply {
            text = value
            textSize = 25f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            setPadding(0, 0, 0, 24)
        })
    }

    private fun addButton(layout: LinearLayout, label: String, action: () -> Unit) {
        layout.addView(Button(this).apply {
            text = label
            isAllCaps = false
            setOnClickListener { action() }
        })
    }

    private fun showLogin() {
        val layout = baseLayout()
        addTitle(layout, "AZMIR PC LOGO")

        val input = EditText(this).apply {
            hint = "Enter Login Key"
            setSingleLine(true)
            setTextColor(Color.WHITE)
            setHintTextColor(Color.LTGRAY)
        }
        layout.addView(input)

        addButton(layout, "LOGIN") {
            if (input.text.toString().trim() == LOGIN_KEY) {
                showDashboard()
            } else {
                Toast.makeText(this, "Invalid Login Key", Toast.LENGTH_SHORT).show()
            }
        }

        setContentView(layout)
    }

    private fun showDashboard() {
        val layout = baseLayout()
        addTitle(layout, "AZMIR PC LOGO\nVERSION 4.0 FREE")

        val rootStatus = TextView(this).apply {
            text = "Root status: Not checked / Not required"
            textSize = 15f
            gravity = Gravity.CENTER
            setTextColor(Color.LTGRAY)
            setPadding(0, 0, 0, 12)
        }
        layout.addView(rootStatus)

        addButton(layout, "CHECK ROOT STATUS") {
            val detected = listOf(
                "/system/bin/su",
                "/system/xbin/su",
                "/sbin/su"
            ).any { path -> java.io.File(path).exists() }

            rootStatus.text = if (detected) {
                "Root status: Possible root detected"
            } else {
                "Root status: No common su file found"
            }
            Toast.makeText(
                this,
                "This is only a basic check, not a reliable root test.",
                Toast.LENGTH_LONG
            ).show()
        }

        addButton(layout, "GRANT OVERLAY PERMISSION") {
            if (!Settings.canDrawOverlays(this)) {
                val intent = Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName")
                )
                startActivity(intent)
            } else {
                Toast.makeText(this, "Overlay permission already granted", Toast.LENGTH_SHORT).show()
            }
        }

        addButton(layout, "PC LOGO ON") {
            if (Settings.canDrawOverlays(this)) {
                val serviceIntent = Intent(this, LogoService::class.java)
                startForegroundService(serviceIntent)
            } else {
                Toast.makeText(this, "Grant overlay permission first", Toast.LENGTH_SHORT).show()
            }
        }

        addButton(layout, "PC LOGO OFF") {
            stopService(Intent(this, LogoService::class.java))
        }

        addButton(layout, "LOGOUT") {
            stopService(Intent(this, LogoService::class.java))
            showLogin()
        }

        setContentView(layout)
    }

    override fun onResume() {
        super.onResume()
    }
}
