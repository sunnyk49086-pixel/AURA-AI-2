package com.auraai.two

import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.CheckBox
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

/** User-driven allow/block list. User must separately enable the Accessibility service in Settings. */
class AppPickerActivity : Activity() {
    private val prefs by lazy { getSharedPreferences("aura", MODE_PRIVATE) }
    private val selected = mutableSetOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        selected.addAll(prefs.getStringSet("blocked_packages", emptySet()) ?: emptySet())

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 24, 24, 24)
            setBackgroundColor(0xFF071B1A.toInt())
        }
        root.addView(TextView(this).apply {
            text = "AURA AI 2 · Choose apps to block"
            textSize = 22f
            setTextColor(0xFF65E6B5.toInt())
        })
        root.addView(TextView(this).apply {
            text = "Select only the apps you want AURA to interrupt. This requires enabling AURA App Shield in Android Accessibility settings."
            textSize = 14f
            setTextColor(0xFFB8C9C4.toInt())
            setPadding(0, 12, 0, 16)
        })

        val scroll = ScrollView(this)
        val list = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        val launcherIntent = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
        val apps = packageManager.queryIntentActivities(launcherIntent, PackageManager.MATCH_ALL)
            .map { it.activityInfo.applicationInfo }
            .distinctBy { it.packageName }
            .filter { it.packageName != packageName }
            .sortedBy { packageManager.getApplicationLabel(it).toString().lowercase() }

        for (app in apps) {
            val pkg = app.packageName
            val check = CheckBox(this).apply {
                text = packageManager.getApplicationLabel(app)
                isChecked = pkg in selected
                textSize = 16f
                setTextColor(0xFFF1F7F4.toInt())
                buttonTintList = android.content.res.ColorStateList.valueOf(0xFF65E6B5.toInt())
                setPadding(4, 8, 4, 8)
                setOnCheckedChangeListener { _, checked ->
                    if (checked) selected.add(pkg) else selected.remove(pkg)
                }
            }
            list.addView(check)
        }
        scroll.addView(list)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))

        root.addView(Button(this).apply {
            text = "Save selected apps"
            setOnClickListener {
                prefs.edit().putStringSet("blocked_packages", selected.toSet()).apply()
                finish()
            }
        })
        root.addView(Button(this).apply {
            text = "Enable App Shield in Settings"
            setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
        })
        setContentView(root)
    }
}
