# 🌊 Sahyadri-Siri — Android App

> Community Water-Quality Map for the Western Ghats  
> Built in **Kotlin + Jetpack Compose**, converted from the AI Studio web prototype.

---

## What This App Does

| Screen | Description |
|--------|-------------|
| 🗺 Health Map | Google Maps showing every citizen water report as a colour-coded marker (blue = pristine → brown = critical) |
| 🔔 Alert Feed | Real-time Firestore alerts for turbidity spikes and illegal dumping |
| 📚 Wiki | Educational articles about Sahyadri's sacred springs and ecosystem |
| 📋 Report Form | GPS-verified stream report (River name, clarity 1-5, flow rate, smell, notes) with anonymous option |

All screens update in **real-time** via Firestore `addSnapshotListener`.

---

## Tech Stack

- **Language**: Kotlin
- **UI**: Jetpack Compose + Material 3
- **Maps**: Google Maps Compose
- **Backend**: Firebase Firestore (real-time) + Firebase Auth (anonymous)
- **DI**: Hilt
- **Architecture**: MVVM (ViewModel + StateFlow)

---

## Setup — Step by Step

### Prerequisites
- Android Studio Ladybug (2024.2) or newer — [download](https://developer.android.com/studio)
- Android phone (API 26+) OR emulator
- Google account (for Firebase + Maps Console)

---

### Step 1 — Firebase Setup (~10 minutes)

1. Go to [console.firebase.google.com](https://console.firebase.google.com)
2. Open your existing project **evocative-tube-490611-g3** (Sahyadri-Siri)  
   — or create a new project if needed
3. Click **⚙ Settings → Project Settings**
4. Under "Your apps", look for Android app with package `com.sahyadrisiri.app`
   - If missing: click **+ Add app → Android icon**
   - Package name: `com.sahyadrisiri.app`
   - Click through the wizard
5. **Download `google-services.json`**
6. Place it inside the `app/` folder (delete the placeholder `.txt` file there)

**Enable Firestore:**
1. Left sidebar → **Firestore Database**
2. Click **Create database**
3. Select **Start in test mode** (allows all reads/writes for 30 days)
4. Choose a region (e.g. `asia-south1` for India) → Done

**Enable Anonymous Auth:**
1. Left sidebar → **Authentication → Sign-in method**
2. Enable **Anonymous**

---

### Step 2 — Google Maps API Key (~5 minutes)

1. Go to [console.cloud.google.com](https://console.cloud.google.com)
2. Select your Firebase project (same project)
3. Search **"Maps SDK for Android"** → **Enable**
4. Go to **APIs & Services → Credentials → + Create Credentials → API key**
5. Copy the key

Create a file `local.properties` in the project root (if it doesn't exist):
```
MAPS_API_KEY=AIzaSy...your_key_here
```

> ⚠️ `local.properties` is in `.gitignore` — never commit your API key.

---

### Step 3 — Open in Android Studio

```bash
# Unzip the project
unzip sahyadri-siri-android.zip
cd sahyadri-siri-android
```

1. Open **Android Studio**
2. **File → Open** → select the `sahyadri-siri-android` folder
3. Wait for Gradle sync (first time: 3-5 minutes, downloads ~200MB of libraries)
4. If Gradle sync fails: **File → Invalidate Caches → Invalidate and Restart**

---

### Step 4 — Run the App

**Option A — Physical phone (recommended):**
1. On your phone: Settings → Developer Options → USB Debugging → ON
2. Connect via USB
3. Press ▶ **Run** in Android Studio

**Option B — Emulator:**
1. Tools → Device Manager → Create Device
2. Choose Pixel 7 → API 34 → Finish
3. Press ▶ **Run**

---

### Step 5 — First Launch

When the map screen opens, the app **automatically seeds demo data** into Firestore if it's empty (same 3 water reports + 2 alerts as the web app). You'll see coloured markers on the map immediately.

---

## Firestore Data Structure

```
reports/                    ← citizen water reports
  {docId}/
    riverName: string       ← name of the river or stream
    location: { lat, lng }
    clarity: 1-5
    flow: "High"|"Medium"|"Low"|"Dry"
    hasSmell: boolean
    pollution: string
    healthScore: 0-100      ← calculated from clarity+flow+smell
    isAnonymous: boolean
    userId: string
    timestamp: Timestamp

alerts/                     ← water quality warnings
  {docId}/
    title: string
    message: string
    severity: "Low"|"Medium"|"High"|"Critical"
    locationName: string
    timestamp: Timestamp
```

---

## Health Score Formula

Matches the original web app (`utils.ts`) exactly:

```
score = (clarity / 5) × 50      // 0–50 pts from clarity
      + flowScore                 // High=30, Medium=25, Low=15, Dry=0
      − (hasSmell ? 20 : 0)      // smell penalty

Clamped to 0–100
```

| Score | Colour | Status |
|-------|--------|--------|
| ≥ 80  | 🔵 Blue | Pristine |
| ≥ 60  | 🔵 Light Blue | Good |
| ≥ 40  | 🟡 Yellow | Warning |
| ≥ 20  | 🟤 Brown | Poor |
| < 20  | ⚫ Dark Brown | Critical |

---

## Project Structure

```
app/src/main/java/com/sahyadrisiri/app/
├── SahyadriApp.kt              ← Application (Hilt entry point)
├── MainActivity.kt             ← NavHost + BottomBar + TopBar
├── di/
│   └── FirebaseModule.kt       ← Hilt providers for Firestore + Auth
├── data/
│   ├── model/Models.kt         ← WaterReport, AppAlert, WikiArticle
│   └── repository/
│       └── SahyadriRepository.kt ← Real-time Firestore + health score
└── ui/
    ├── theme/Theme.kt          ← Siri Blue colour palette
    ├── map/
    │   ├── MapScreen.kt        ← Google Maps + markers + legend
    │   └── MapViewModel.kt
    ├── alerts/
    │   ├── AlertsScreen.kt     ← Real-time alert cards
    │   └── AlertsViewModel.kt
    ├── report/
    │   ├── ReportBottomSheet.kt ← GPS form + anonymous toggle
    │   └── ReportViewModel.kt
    └── wiki/
        └── WikiScreen.kt       ← Educational articles
```

---

## Troubleshooting

| Problem | Fix |
|---------|-----|
| `google-services.json not found` | Place it inside `app/` folder |
| Map shows blank / grey | Check `MAPS_API_KEY` in `local.properties` |
| `No markers on map` | Check Firestore rules → test mode; check internet |
| `Gradle sync fails` | File → Invalidate Caches → Restart |
| `Cannot resolve symbol` | Wait for full Gradle sync to finish |
| `Location not working on emulator` | Use physical phone or set emulator location manually |
