package com.auraai.two

import android.accessibilityservice.AccessibilityService
import android.content.Intent
import android.view.accessibility.AccessibilityEvent
import android.os.SystemClock

/** User-enabled app shield. Requires explicit Accessibility permission in Android Settings. */
class FocusShieldService : AccessibilityService() {
    private var lastLaunchAt = 0L
    private var lastBlockedPackage: String? = null

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event?.eventType != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) return
        val pkg = event.packageName?.toString() ?: return
        if (pkg == packageName || pkg == "com.android.systemui") return
        val blocked = getSharedPreferences("aura", MODE_PRIVATE)
            .getStringSet("blocked_packages", emptySet()) ?: emptySet()
        if (pkg !in blocked) return
        val now = SystemClock.elapsedRealtime()
        if (pkg == lastBlockedPackage && now - lastLaunchAt < 1500) return
        lastBlockedPackage = pkg
        lastLaunchAt = now
        startActivity(Intent(this, BlockedActivity::class.java).apply {
            putExtra("blocked_package", pkg)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP)
        })
    }

    override fun onInterrupt() = Unit
}
