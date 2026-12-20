package com.auraai.two

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class BlockedActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(Color.rgb(5, 22, 21))
        }
        root.addView(TextView(this).apply {
            text = "AURA AI 2\n\nFOCUS PROTECTED\n\nThis app is paused during your focus session."
            textSize = 22f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
        })
        root.addView(Button(this).apply {
            text = "Back to focus"
            setOnClickListener { finish() }
        })
        setContentView(root)
    }
}
