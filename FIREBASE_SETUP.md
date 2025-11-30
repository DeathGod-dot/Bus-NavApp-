# 🔥 Firebase Real-Time Tracking Setup Guide

## ✅ What's Been Done

1. **Firebase Dependencies Added** ✓
   - Firebase BOM: `32.7.0`
   - Firebase Realtime Database
   - Firebase Analytics
   - Firebase Auth
   - Google Services Plugin

2. **FirebaseBusManager Created** ✓
   - Real-time bus location updates
   - Flow-based reactive updates
   - Add/Update/Remove bus functions
   - Sample data generator
   - Bus movement simulator

3. **MapScreen Updated** ✓
   - Integrated with Firebase
   - Real-time marker updates
   - Loading states
   - Auto-refresh when data changes

## 🚀 Setup Steps

### Step 1: Create Firebase Project

1. **Go to Firebase Console**
   - Visit: https://console.firebase.google.com/
   - Click "Add project"

2. **Create Project**
   - Enter project name: "College Bus Tracker"
   - Enable Google Analytics (optional)
   - Click "Create project"

3. **Add Android App**
   - Click "Add app" → Android icon
   - Package name: `com.example.busapp`
   - App nickname: "Bus Tracker"
   - Click "Register app"

### Step 2: Download google-services.json

1. **Download Configuration File**
   - Click "Download google-services.json"
   - Save the file

2. **Add to Project**
   - Copy `google-services.json` to:
     ```
     BusApp2/app/google-services.json
     ```
   - Make sure it's in the `app` folder, NOT the root!

### Step 3: Enable Realtime Database

1. **Go to Realtime Database**
   - In Firebase Console, click "Realtime Database"
   - Click "Create Database"

2. **Choose Location**
   - Select closest region (e.g., `us-central1`)
   - Click "Next"

3. **Security Rules**
   - Start in **test mode** (for development)
   - Click "Enable"

4. **Update Rules (Important!)**
   - Go to "Rules" tab
   - Replace with:
   ```json
   {
     "rules": {
       "buses": {
         ".read": true,
         ".write": true,
         "$busId": {
           ".validate": "newData.hasChildren(['route', 'latitude', 'longitude'])"
         }
       }
     }
   }
   ```
   - Click "Publish"

### Step 4: Sync and Build

1. **Sync Project**
   - Click "Sync Now" in Android Studio
   - Wait for Gradle sync

2. **Build Project**
   - Build → Make Project
   - Fix any errors

3. **Run the App**
   - Click Run
   - App should connect to Firebase!

## 📱 How to Use

### For Students (Your App)

1. **Open App**
2. **Tap "Live Tracking"**
3. **See Real-Time Buses**
   - Buses update automatically
   - No refresh needed!
   - Markers move as buses move

### For Testing (Add Sample Data)

Add this code temporarily to test Firebase:

```kotlin
// In MainActivity.kt onCreate()
val firebaseManager = FirebaseBusManager()
firebaseManager.addSampleBuses() // Run once to add test data
```

Or use Firebase Console:
1. Go to Realtime Database
2. Click "+" to add data
3. Add structure:
```json
{
  "buses": {
    "BUS001": {
      "route": "Route 1",
      "latitude": 28.6139,
      "longitude": 77.2090,
      "bearing": 45,
      "speed": 30,
      "passengers": 25,
      "capacity": 40,
      "lastUpdated": 1234567890
    }
  }
}
```

## 🚌 For Bus Drivers (Separate App)

Create a simple driver app that updates location:

```kotlin
// In driver app
val firebaseManager = FirebaseBusManager()

// Get GPS location
val location = getGPSLocation() // Your GPS code

// Update Firebase
firebaseManager.updateBusLocation(
    BusLocation(
        id = "BUS001",
        route = "Route 1",
        latitude = location.latitude,
        longitude = location.longitude,
        bearing = location.bearing,
        speed = location.speed,
        passengers = getCurrentPassengerCount(),
        capacity = 40
    )
)
```

## 🧪 Testing Real-Time Updates

### Method 1: Firebase Console

1. Go to Firebase Console → Realtime Database
2. Edit any bus location
3. Watch your app update instantly! 🎉

### Method 2: Simulate Movement

Add this to your app temporarily:

```kotlin
// Simulate bus moving
LaunchedEffect(Unit) {
    while(true) {
        delay(5000) // Every 5 seconds
        firebaseManager.simulateBusMovement("BUS001", 0.001, 0.001)
    }
}
```

### Method 3: Multiple Devices

1. Run app on 2 devices/emulators
2. Update location on one
3. See it update on the other instantly!

## 📊 Firebase Database Structure

```
buses/
  ├── BUS001/
  │   ├── route: "Route 1"
  │   ├── latitude: 28.6139
  │   ├── longitude: 77.2090
  │   ├── bearing: 45
  │   ├── speed: 30
  │   ├── passengers: 25
  │   ├── capacity: 40
  │   └── lastUpdated: 1234567890
  ├── BUS002/
  │   └── ...
  └── BUS003/
      └── ...
```

## 🔒 Security Rules (Production)

For production, use stricter rules:

```json
{
  "rules": {
    "buses": {
      ".read": true,
      ".write": "auth != null", 
      "$busId": {
        ".validate": "newData.hasChildren(['route', 'latitude', 'longitude'])"
      }
    }
  }
}
```

## 🎯 Features

### ✅ Implemented
- Real-time bus location updates
- Automatic marker refresh
- Multiple bus tracking
- Loading states
- Bus count display
- Flow-based reactive updates

### 🚀 Next Steps
1. **GPS Tracking Service**
   - Create background service for drivers
   - Auto-update location every 5 seconds

2. **ETA Calculation**
   - Calculate arrival times
   - Show countdown timers

3. **Push Notifications**
   - Alert when bus is near
   - Notify about delays

4. **Route Visualization**
   - Draw route lines on map
   - Show all stops

5. **Historical Data**
   - Track bus history
   - Analytics dashboard

## 🔧 Troubleshooting

### App crashes on launch?
- ✅ Check if `google-services.json` is in `app/` folder
- ✅ Sync project again
- ✅ Clean and rebuild project

### No data showing?
- ✅ Check Firebase Console → Realtime Database
- ✅ Verify rules allow read access
- ✅ Add sample data manually
- ✅ Check internet connection

### Data not updating?
- ✅ Check Logcat for errors
- ✅ Verify Firebase rules
- ✅ Test with Firebase Console edit

### "Permission denied" error?
- ✅ Update security rules to allow read/write
- ✅ Check if database is in test mode

## 📚 Resources

- [Firebase Realtime Database Docs](https://firebase.google.com/docs/database)
- [Firebase Android Setup](https://firebase.google.com/docs/android/setup)
- [Security Rules Guide](https://firebase.google.com/docs/database/security)

## ✅ Checklist

- [ ] Create Firebase project
- [ ] Download `google-services.json`
- [ ] Add file to `app/` folder
- [ ] Enable Realtime Database
- [ ] Set security rules
- [ ] Sync project
- [ ] Add sample data
- [ ] Test real-time updates
- [ ] Build driver app (optional)
- [ ] Deploy to production

---

**Your app now has real-time tracking! 🎉**

Buses update automatically as they move. No refresh needed!
