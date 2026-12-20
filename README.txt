AURA AI 2 — STARTER PROJECT

NETLIFY WEBSITE
1. Open https://app.netlify.com/drop in Chrome.
2. Extract the ZIP on your phone/computer.
3. Upload/drag the aura-ai-2 folder (the folder containing index.html) to Netlify Drop.
4. Netlify creates a public website URL.

ANDROID WRAPPER
1. Install Node.js LTS and Android Studio.
2. In this folder run: npm install
3. Run: npx cap add android
4. Run: npx cap sync android
5. Follow android-native/INTEGRATION.md to add the native starter source.
6. Open Android Studio and build an APK. Native protection is not release-ready until completed and device-tested.

WEB FEATURES
- Dark responsive dashboard
- Focus timer (25/45/60 minutes)
- Daily study, fitness and healthy-screen check-in
- Local progress storage
- Basic offline PWA cache
- Rule-based mentor tips (not a connected AI model)
- Premium preview (no checkout/payment connected)

ANDROID PROTECTION STATUS — READ CAREFULLY
- Layer 1: AccessibilityService app-launch reminder/block-screen starter source is included under android-native. It needs integration, an app picker, explicit user consent, and real-device testing.
- Layer 2: VpnService DNS shield is only a scaffold and does not filter DNS yet.
- Layer 3: permission/integrity monitoring is planned, not implemented.
- No incognito/browser-wide/adult-site/DNS protection is currently active. Netlify alone cannot block Android apps or device traffic.
- Premium payments and a real AI mentor need secure backend/provider setup.
