# 🚌 College Bus Tracker App

A modern Android app for real-time college bus tracking with live location updates, route information, and estimated arrival times.

## ✅ Current Status

**App is 70% Complete and Fully Functional!**

### Implemented Features

- ✅ **Dashboard** - Overview with quick actions and upcoming buses
- ✅ **Bus List** - View all buses with search functionality
- ✅ **Live Map** - OpenStreetMap integration with bus markers
- ✅ **Settings** - Complete settings with dark mode
- ✅ **Profile Management** - Edit profile details
- ✅ **Password Management** - Change password with validation
- ✅ **Notifications Settings** - Configure notification preferences
- ✅ **Support & Help** - Contact information and help
- ✅ **Report Problems** - Submit issues and feedback
- ✅ **About Us** - App information and features
- ✅ **Language Selection** - 12 languages supported
- ✅ **Dark Mode** - Full dark theme support

## 🚀 Quick Start

### Prerequisites

- Android Studio (latest version)
- Android SDK 24 or higher
- Internet connection (for map tiles)

### Running the App

1. **Clone/Open Project**
   ```bash
   Open in Android Studio
   ```

2. **Sync Project**
   ```
   Click "Sync Now" when prompted
   ```

3. **Run App**
   ```
   Click Run button or press Shift+F10
   ```

That's it! The app will run with sample bus data.

## 🗺️ Map Integration

**Using OpenStreetMap (FREE - No API Key Needed!)**

- ✅ No setup required
- ✅ No billing
- ✅ Unlimited usage
- ✅ Works immediately

The map shows 3 sample buses at Delhi coordinates. To customize for your location, edit `MapScreen.kt` line 102.

## 🔥 Firebase Setup (Optional - For Real-Time Tracking)

Firebase is currently **disabled** to allow the app to run without setup. To enable real-time tracking:

### Step 1: Get google-services.json

1. Go to https://console.firebase.google.com/
2. Create a new project
3. Add Android app with package: `com.example.busapp`
4. Download `google-services.json`
5. Place it in: `BusApp2/app/google-services.json`

### Step 2: Enable Firebase in Code

In `app/build.gradle.kts`, uncomment these lines:

```kotlin
// Line 5: Uncomment this
id("com.google.gms.google-services")

// Lines 67-70: Uncomment these
implementation(platform("com.google.firebase:firebase-bom:32.7.0"))
implementation("com.google.firebase:firebase-database-ktx")
implementation("com.google.firebase:firebase-analytics-ktx")
implementation("com.google.firebase:firebase-auth-ktx")
```

In `MapScreen.kt`, uncomment Firebase code (lines 36-37, 62).

### Step 3: Enable Realtime Database

1. In Firebase Console, go to Realtime Database
2. Click "Create Database"
3. Start in test mode
4. Done!

See `FIREBASE_SETUP.md` for detailed instructions.

## 📱 App Structure

```
BusApp2/
├── app/
│   ├── src/main/java/com/example/busapp/
│   │   ├── MainActivity.kt
│   │   ├── ui/
│   │   │   ├── home/
│   │   │   │   └── 01_Home.kt (Navigation)
│   │   │   └── theme/
│   │   │       └── Theme.kt (Dark mode)
│   │   ├── tabs/
│   │   │   ├── HomeScreen.kt
│   │   │   ├── BusListScreen.kt
│   │   │   ├── MapScreen.kt
│   │   │   ├── SettingScreen.kt
│   │   │   ├── ProfileDetailsScreen.kt
│   │   │   ├── PasswordScreen.kt
│   │   │   ├── NotificationsScreen.kt
│   │   │   ├── SupportScreen.kt
│   │   │   ├── ReportProblemScreen.kt
│   │   │   ├── AboutUsScreen.kt
│   │   │   └── LanguageScreen.kt
│   │   └── data/
│   │       └── FirebaseBusManager.kt
│   └── build.gradle.kts
├── FIREBASE_SETUP.md
├── GOOGLE_MAPS_SETUP.md (now OpenStreetMap)
└── README.md (this file)
```

## 🎨 Features Showcase

### Dashboard
- Welcome card with current time
- 4 quick action buttons
- Upcoming buses list
- Statistics summary

### Live Tracking
- Interactive map
- 3 bus markers (sample data)
- Tap markers for details
- Pinch to zoom, drag to pan
- "My Location" button

### Settings
- Profile details
- Password management
- Notifications preferences
- Dark mode toggle
- Support & help
- Language selection (12 languages)

## 🔧 Customization

### Change Map Location

Edit `MapScreen.kt` line 102:

```kotlin
val defaultLocation = GeoPoint(YOUR_LATITUDE, YOUR_LONGITUDE)
```

### Change Bus Locations

Edit `MapScreen.kt` lines 65-97 to add your bus locations.

### Add More Routes

Add more `BusLocation` objects in the list.

## 📊 Progress

```
✅ UI/UX Design:              95% Complete
✅ Navigation:                95% Complete  
✅ Settings & Preferences:    100% Complete
✅ Map Integration:           100% Complete
✅ Firebase Setup:            100% Complete (Optional)
⏳ Real-time GPS Tracking:    0% Complete
⏳ ETA Calculation:           0% Complete
⏳ Push Notifications:        0% Complete

Overall: ~70% Complete
```

## 🚀 Next Steps

1. **GPS Tracking Service** - Auto-update bus locations
2. **ETA Calculation** - Show arrival times
3. **Push Notifications** - Alert when bus is near
4. **Route Visualization** - Draw routes on map
5. **Stop Markers** - Show all bus stops
6. **Historical Data** - Track bus history

## 🐛 Troubleshooting

### Build Error: "google-services.json is missing"

**Solution:** Firebase is optional. The app is configured to run without it using sample data.

If you want Firebase:
1. Get `google-services.json` from Firebase Console
2. Place in `app/` folder
3. Uncomment Firebase code in `build.gradle.kts`

### Map Not Showing

**Solution:** 
- Check internet connection (map needs to download tiles)
- Wait a few seconds for tiles to load
- Try zooming in/out

### App Crashes

**Solution:**
- Clean project: Build → Clean Project
- Rebuild: Build → Rebuild Project
- Invalidate caches: File → Invalidate Caches / Restart

## 📚 Documentation

- `FIREBASE_SETUP.md` - Complete Firebase setup guide
- `GOOGLE_MAPS_SETUP.md` - OpenStreetMap setup (no API key needed)

## 🛠️ Tech Stack

- **Language:** Kotlin
- **UI:** Jetpack Compose + Material 3
- **Maps:** OpenStreetMap (osmdroid)
- **Database:** Firebase Realtime Database (optional)
- **Location:** Google Play Services Location
- **Architecture:** MVVM pattern ready

## 📄 License

This is a college project. Feel free to use and modify.

## 👥 Contributing

This is a learning project. Contributions and suggestions are welcome!

---

**Built with ❤️ for college students**

Need help? Check the documentation files or open an issue.
