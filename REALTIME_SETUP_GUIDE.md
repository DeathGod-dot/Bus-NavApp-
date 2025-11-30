# Real-Time Bus Tracking Setup Guide

## ✅ Code Changes Complete

The app is now configured for real-time tracking! Here's what was changed:

### Updated Files:
- **MapScreen.kt**: Now uses `FirebaseBusManager` to get live bus locations
- Markers update automatically when data changes in Firebase
- Shows loading state while fetching data
- **AdminTestScreen.kt**: NEW - Test controls to add/move/clear buses
- **HomeScreen.kt**: Added "Firebase Test Controls" button
- **01_Home.kt**: Added navigation to AdminTestScreen

## 🔧 Firebase Console Setup (Required)

### Step 1: Create Realtime Database
1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Select your project: **bus-tracker-app-2879c**
3. Click **Realtime Database** in left menu
4. Click **Create Database**
5. Choose location: **United States (us-central1)** or closest to you
6. Select **Start in test mode** (for development)
7. Click **Enable**

### Step 2: Set Database Rules (Test Mode)
In the **Rules** tab, paste this:
```json
{
  "rules": {
    ".read": true,
    ".write": true
  }
}
```
⚠️ **Note**: These rules allow anyone to read/write. For production, you'll need proper security rules.

## 📱 Testing Real-Time Updates

### Option 1: Add Test Data via Firebase Console
1. Go to **Realtime Database** → **Data** tab
2. Click the **+** icon next to your database URL
3. Add this structure:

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
  │   └── lastUpdated: 1697500000000
  ├── BUS002/
  │   ├── route: "Route 2"
  │   ├── latitude: 28.6189
  │   ├── longitude: 77.2150
  │   ├── bearing: 90
  │   ├── speed: 25
  │   ├── passengers: 30
  │   ├── capacity: 40
  │   └── lastUpdated: 1697500000000
  └── BUS003/
      ├── route: "Route 3"
      ├── latitude: 28.6089
      ├── longitude: 77.2000
      ├── bearing: 180
      ├── speed: 35
      ├── passengers: 40
      ├── capacity: 40
      └── lastUpdated: 1697500000000
```

### Option 2: Add Test Data Programmatically
Add a button in your app to call:
```kotlin
val firebaseManager = FirebaseBusManager()
firebaseManager.addSampleBuses() // Adds 3 sample buses
```

### Option 3: Simulate Bus Movement
To test real-time updates, use:
```kotlin
val firebaseManager = FirebaseBusManager()
// Move BUS001 slightly
firebaseManager.simulateBusMovement("BUS001", deltaLat = 0.001, deltaLng = 0.001)
```

## 🎯 How It Works Now

1. **App starts** → Connects to Firebase Realtime Database
2. **Listens for changes** → Any update in Firebase triggers automatic UI update
3. **Map updates** → Bus markers move in real-time as data changes
4. **No refresh needed** → Updates happen automatically via Flow

## 🧪 Testing the Real-Time Feature

1. **Build and run the app**
2. **Open the Map screen**
3. **In Firebase Console**, manually change a bus's latitude/longitude
4. **Watch the map** → The bus marker should move immediately!

## 📊 Firebase Data Structure

Your data is stored at:
```
https://bus-tracker-app-2879c-default-rtdb.firebaseio.com/buses
```

Each bus has:
- `id`: Unique identifier (e.g., "BUS001")
- `route`: Route name (e.g., "Route 1")
- `latitude`: Current latitude
- `longitude`: Current longitude
- `bearing`: Direction (0-360 degrees)
- `speed`: Speed in km/h
- `passengers`: Current passenger count
- `capacity`: Maximum capacity
- `lastUpdated`: Timestamp

## 🚀 Next Steps

### For Production:
1. **Secure database rules** - Restrict read/write access
2. **Add authentication** - Only authorized users can update locations
3. **GPS tracking** - Integrate with actual GPS devices on buses
4. **Error handling** - Add offline support and error messages

### For Testing:
1. Create a separate "driver app" to update bus locations
2. Use device GPS to send real location data
3. Test with multiple buses simultaneously

## 🔒 Security Rules (Production)

Replace test rules with:
```json
{
  "rules": {
    "buses": {
      ".read": "auth != null",
      "$busId": {
        ".write": "auth != null && auth.uid == $busId"
      }
    }
  }
}
```

## ✅ Verification Checklist

- [ ] Firebase Realtime Database created
- [ ] Database rules set to test mode
- [ ] Sample data added to Firebase
- [ ] App builds successfully
- [ ] Map screen shows buses from Firebase
- [ ] Real-time updates work when data changes

## 🎉 You're Ready!

Your app now has **real-time bus tracking**! Any changes in Firebase will instantly appear on the map for all users.
