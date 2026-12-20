package com.auraai.two

import android.net.VpnService
import android.content.Intent
import android.os.ParcelFileDescriptor

/**
 * Layer 2 integration point. This is intentionally a safe scaffold, NOT an active DNS filter.
 * A production DNS VPN must parse IPv4/IPv6 packets, handle UDP/TCP DNS, forward permitted
 * queries, synthesize blocked responses, manage lifecycle, and pass leak/failure tests.
 */
class DnsShieldVpnService : VpnService() {
    private var tunnel: ParcelFileDescriptor? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        // Do not create a tunnel until a tested packet-processing engine is integrated.
        stopSelf()
        return START_NOT_STICKY
    }

    override fun onDestroy() {
        tunnel?.close()
        tunnel = null
        super.onDestroy()
    }

    override fun onBind(intent: Intent?) = super.onBind(intent)
}
