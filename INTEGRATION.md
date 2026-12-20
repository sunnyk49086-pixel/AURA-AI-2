AURA AI 2 — ANDROID NATIVE PROTECTION INTEGRATION

STATUS / HONEST LIMITATIONS
- App Shield source includes a user-controlled app picker and an AccessibilityService that opens a blocking screen for selected launchable apps. It is a prototype and has not been compiled or device-tested here. The user must explicitly enable the service in Android Settings. OEM behavior, app switching and battery management can vary; users can disable or bypass it.
- DNS Shield is only a VpnService scaffold. It does NOT filter DNS or block websites yet. Do not describe it as active protection.
- Layer 3 is a planned permission/integrity status monitor. It does not prevent uninstall, Settings changes or bypasses.
- No payment, account backend, cloud sync or production AI API is connected. Premium is a demo UI only.

FILES
Copy the Kotlin files into android/app/src/main/java/com/auraai/two/ and copy res/xml/aura_accessibility_config.xml plus res/values/strings.xml into matching Android resource folders.

MANIFEST MERGE
Add the following inside <manifest> (outside <application>):
<queries>
  <intent><action android:name="android.intent.action.MAIN"/><category android:name="android.intent.category.LAUNCHER"/></intent>
</queries>

Add the following inside <application>:
<activity android:name="com.auraai.two.AppPickerActivity" android:exported="false" />
<activity android:name="com.auraai.two.BlockedActivity" android:exported="false" />
<service android:name="com.auraai.two.FocusShieldService"
    android:permission="android.permission.BIND_ACCESSIBILITY_SERVICE" android:exported="true">
  <intent-filter><action android:name="android.accessibilityservice.AccessibilityService" /></intent-filter>
  <meta-data android:name="android.accessibilityservice" android:resource="@xml/aura_accessibility_config" />
</service>
<service android:name="com.auraai.two.DnsShieldVpnService"
    android:permission="android.permission.BIND_VPN_SERVICE" android:exported="false">
  <intent-filter><action android:name="android.net.VpnService" /></intent-filter>
</service>

OPEN THE PICKER
From the native Android host, launch AppPickerActivity with an explicit Intent. A Capacitor bridge/plugin still needs to be added to expose this screen from the web UI. Do not enable Accessibility or VPN silently; Android must show the system consent/settings screens.

BUILD THE WEB + ANDROID WRAPPER
1. Install Node.js LTS and Android Studio.
2. In the extracted aura-ai-2 folder run: npm install
3. Run: npx cap add android
4. Copy the native Kotlin and resource files as described above, then merge the manifest entries.
5. Run: npx cap sync android
6. Open the android folder in Android Studio, allow Gradle sync, connect a test phone, and run the app.
7. For a test APK use Build > Build Bundle(s) / APK(s) > Build APK(s). The APK is not included in this ZIP.

BEFORE RELEASE
Implement and independently review a real DNS packet-processing engine (IPv4/IPv6, UDP/TCP DNS, VPN consent, foreground notification, leak/fail-safe tests); connect the native picker to the UI; test app-switch behavior, reboot, battery restrictions and Android versions; add privacy disclosures and a real billing backend before selling Premium. Review Google Play Accessibility API and VpnService policies. Do not claim guaranteed blocking or security.
