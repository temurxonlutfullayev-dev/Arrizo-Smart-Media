package com.arrizo.smartmedia

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val pad = (20 * resources.displayMetrics.density).toInt()
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(pad, pad, pad, pad)
            setBackgroundColor(android.graphics.Color.rgb(13, 23, 37))
        }
        fun text(value: String, size: Float, color: Int = android.graphics.Color.WHITE) =
            TextView(this).apply {
                this.text = value
                textSize = size
                setTextColor(color)
                setPadding(0, 12, 0, 12)
            }
        layout.addView(text("ARRIZO SMART MEDIA", 25f))
        layout.addView(text("Android Auto uchun audio media ilovasi", 15f,
            android.graphics.Color.LTGRAY))
        layout.addView(text(
            "Avtomobil ekranida Android Auto ruxsat bergan audio kutubxona va boshqaruvlar ko‘rinadi. " +
            "YouTube video Android Auto ekranida chiqarilmaydi.",
            14f, android.graphics.Color.rgb(190, 205, 220)
        ))
        layout.addView(Button(this).apply {
            text = "Audio fayllarga ruxsat berish"
            setOnClickListener { requestAudioPermission() }
        })
        layout.addView(Button(this).apply {
            text = "Android Auto sozlamalarini ochish"
            setOnClickListener {
                runCatching {
                    startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                        Uri.parse("package:com.google.android.projection.gearhead")))
                }.onFailure { startActivity(Intent(Settings.ACTION_SETTINGS)) }
            }
        })
        layout.addView(text(
            "Xavfsizlik: ilova Android Auto video cheklovlarini chetlab o‘tmaydi.",
            12f, android.graphics.Color.rgb(255, 190, 120)
        ))
        setContentView(layout)
        if (!hasAudioPermission()) requestAudioPermission()
    }

    private fun hasAudioPermission(): Boolean =
        if (Build.VERSION.SDK_INT >= 33)
            ContextCompat.checkSelfPermission(this, Manifest.permission.READ_MEDIA_AUDIO) ==
                PackageManager.PERMISSION_GRANTED
        else ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) ==
            PackageManager.PERMISSION_GRANTED

    private fun requestAudioPermission() {
        val permission = if (Build.VERSION.SDK_INT >= 33)
            Manifest.permission.READ_MEDIA_AUDIO else Manifest.permission.READ_EXTERNAL_STORAGE
        ActivityCompat.requestPermissions(this, arrayOf(permission), 41)
    }
}
