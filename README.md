# Pratham Chikitse — ಪ್ರಥಮ ಚಿಕಿತ್ಸೆ
### Emergency First Aid Guide | MindMatrix VTU Internship — Project #54

---

## 📱 How to Open in Android Studio

1. Launch **Android Studio** (Hedgehog / Iguana or newer recommended)
2. Click **"Open"** → navigate to `C:\Mind_matrix_project\PrathamChikitse`
3. Let Gradle sync finish (it will download dependencies automatically)
4. Connect an Android device or start an emulator (API 21+)
5. Press ▶ **Run**

---

## 🗂 Project Structure

```
PrathamChikitse/
├── app/src/main/
│   ├── java/com/prathamchikitse/app/
│   │   ├── SplashActivity.java          ← Branded launch screen
│   │   ├── MainActivity.java            ← 20-tile emergency grid + search
│   │   ├── EmergencyDetailActivity.java ← Step-by-step + Audio + Do's/Don'ts
│   │   ├── HospitalFinderActivity.java  ← 3 nearest hospitals + emergency calls
│   │   ├── EmergencyData.java           ← All 20 emergencies (EN + Kannada)
│   │   ├── EmergencyAdapter.java        ← RecyclerView grid adapter
│   │   └── StepPagerAdapter.java        ← ViewPager2 step adapter
│   ├── res/
│   │   ├── layout/                      ← 7 XML layouts
│   │   ├── drawable/                    ← 23 vector icons
│   │   └── values/                      ← colors, strings, themes
│   └── AndroidManifest.xml
```

---

## ✅ Features Implemented

| Feature | Status |
|---|---|
| 20 Emergency Tiles (grid) | ✅ |
| Kannada + English bilingual | ✅ |
| Step-by-Step via ViewPager2 | ✅ |
| Audio Mode (TTS, toggleable) | ✅ |
| Language toggle (EN ↔ KN) | ✅ |
| Do's and Don'ts per emergency | ✅ |
| Hospital Finder (3 simulated) | ✅ |
| One-tap 108 / 102 / 112 dial | ✅ |
| Live search (EN + KN) | ✅ |
| 100% Offline — no internet needed | ✅ |
| Loads in < 500ms (no network calls) | ✅ |
| Splash screen with animation | ✅ |

---

## 🚑 20 Emergencies Covered

1. Snake Bite — ಹಾವು ಕಡಿತ
2. Heart Attack — ಹೃದಯಾಘಾತ
3. Choking — ಉಸಿರು ಕಟ್ಟುವಿಕೆ
4. Burns — ಸುಟ್ಟ ಗಾಯ
5. Fracture — ಮೂಳೆ ಮುರಿತ
6. Drowning — ಮುಳುಗುವಿಕೆ
7. Electric Shock — ವಿದ್ಯುತ್ ಶಾಕ್
8. Seizure — ಅಪಸ್ಮಾರ
9. Severe Bleeding — ತೀವ್ರ ರಕ್ತಸ್ರಾವ
10. Fainting — ಮೂರ್ಛೆ
11. Diabetic Emergency — ಮಧುಮೇಹ ತುರ್ತು
12. Heatstroke — ಶಾಖ ಪ್ರಕೋಪ
13. Allergic Reaction — ಅಲರ್ಜಿ ಪ್ರತಿಕ್ರಿಯೆ
14. Eye Injury — ಕಣ್ಣಿನ ಗಾಯ
15. Dog Bite — ನಾಯಿ ಕಡಿತ
16. Nose Bleed — ಮೂಗಿನ ರಕ್ತಸ್ರಾವ
17. Poisoning — ವಿಷ ಸೇವನೆ
18. Stroke — ಪಾರ್ಶ್ವವಾಯು
19. Spinal Injury — ಬೆನ್ನೆಲುಬಿನ ಗಾಯ
20. Emergency Childbirth — ತುರ್ತು ಹೆರಿಗೆ

---

## 🔧 Tech Stack

- **Language:** Java
- **Min SDK:** 21 (Android 5.0) — covers 98%+ of devices
- **Target SDK:** 34 (Android 14)
- **UI:** RecyclerView + ViewPager2 + CardView + Material Components
- **Audio:** Android TextToSpeech API (Kannada + English)
- **Architecture:** Activity-based, fully offline

---

*MindMatrix VTU Internship Program — Android App Development using GenAI*
