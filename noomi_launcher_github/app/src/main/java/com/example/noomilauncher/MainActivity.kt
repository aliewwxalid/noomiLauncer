package com.example.noomilauncher

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    private val targetPackage = "CHANGE_ME_TO_GAME_PACKAGE"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(Color.rgb(18, 18, 24))
        }
        fun button(label: String, action: () -> Unit) {
            val b = Button(this).apply { text = label }
            root.addView(b, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = 18 })
            b.setOnClickListener { action() }
        }
        val title = TextView(this).apply {
            text = "NOOMI LAUNCHER"
            textSize = 24f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }
        root.addView(title, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = 28 })
        button("Launch game") {
            val intent = packageManager.getLaunchIntentForPackage(targetPackage)
            if (intent != null) startActivity(intent)
            else Toast.makeText(this, "Set the target package name first", Toast.LENGTH_LONG).show()
        }
        button("Local UI settings") {
            val panel = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(24,24,24,24) }
            val toggles = listOf("Show launcher tips", "Use compact layout", "Purple accent")
            toggles.forEach { label -> panel.addView(CheckBox(this).apply { text = label }) }
            AlertDialog.Builder(this).setTitle("Settings").setView(panel).setPositiveButton("Close", null).show()
        }
        button("About") {
            AlertDialog.Builder(this).setTitle("About")
                .setMessage("Launcher shell only. It does not modify game memory or files.")
                .setPositiveButton("OK", null).show()
        }
        setContentView(root)
    }
}
