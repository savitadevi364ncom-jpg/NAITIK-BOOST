package com.naitik.boost

import android.app.Activity
import android.os.Bundle
import android.os.StatFs
import android.content.Context
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    private val blue = Color.rgb(35, 130, 255)
    private val dark = Color.rgb(15, 18, 27)
    private val white = Color.WHITE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = dark
        window.navigationBarColor = dark

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 35, 24, 24)
            setBackgroundColor(dark)
        }

        val title = TextView(this).apply {
            text = "NAITIK-BOOST"
            textSize = 27f
            setTextColor(blue)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "SMART PHONE MAINTENANCE"
            textSize = 12f
            setTextColor(white)
            gravity = Gravity.CENTER
        }

        root.addView(title)
        root.addView(subtitle)

        val storage = getStorageInfo()

        val storageCard = createCard(
            "INTERNAL STORAGE",
            storage
        )

        val ramCard = createCard(
            "DEVICE MEMORY",
            getRamInfo()
        )

        val infoCard = createCard(
            "DEVICE",
            "Android ${android.os.Build.VERSION.RELEASE}\n" +
            android.os.Build.MODEL
        )

        root.addView(storageCard)
        root.addView(ramCard)
        root.addView(infoCard)

        val refreshButton = TextView(this).apply {
            text = "REFRESH INFORMATION"
            textSize = 15f
            setTextColor(white)
            gravity = Gravity.CENTER
            setPadding(16, 18, 16, 18)
            setBackgroundColor(blue)

            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    "Information refreshed",
                    Toast.LENGTH_SHORT
                ).show()

                recreate()
            }
        }

        root.addView(
            refreshButton,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                topMargin = 25
            }
        )

        setContentView(root)
    }

    private fun createCard(
        heading: String,
        value: String
    ): LinearLayout {

        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 20, 20, 20)
            setBackgroundColor(Color.rgb(29, 34, 47))
        }

        val title = TextView(this).apply {
            text = heading
            textSize = 13f
            setTextColor(blue)
        }

        val content = TextView(this).apply {
            text = value
            textSize = 19f
            setTextColor(white)
            setPadding(0, 10, 0, 0)
        }

        card.addView(title)
        card.addView(content)

        val params = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        ).apply {
            topMargin = 18
        }

        card.layoutParams = params

        return card
    }

    private fun getStorageInfo(): String {
        return try {
            val stat = StatFs(filesDir.absolutePath)

            val total = stat.totalBytes / (1024 * 1024 * 1024)
            val free = stat.availableBytes / (1024 * 1024 * 1024)

            "$free GB available\n$total GB total"
        } catch (e: Exception) {
            "Storage information unavailable"
        }
    }

    private fun getRamInfo(): String {
        val manager = getSystemService(
            Context.ACTIVITY_SERVICE
        ) as android.app.ActivityManager

        val memory = android.app.ActivityManager.MemoryInfo()
        manager.getMemoryInfo(memory)

        val available = memory.availMem / (1024 * 1024)
        val total = memory.totalMem / (1024 * 1024)

        return "${available} MB available\n${total} MB total"
    }
}
