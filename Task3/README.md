# Flightscry - Flight Itinerary Viewer

A proof of concept (PoC) Android application for viewing flight itineraries on mobile devices, built using Skyscanner's Backpack UI library.

## 📱 Overview

Flightscry is a mobile application that displays flight itinerary information in a clean, user-friendly interface. This PoC demonstrates the integration of Backpack components to create a professional-looking flight booking interface.

## ✨ Features

The app displays the following flight information:

### Flight Information Card
- Flight number (e.g., BA 117)
- Airline name and class
- Visual card with large corner styling

### Departure Card
- Airport code (e.g., LHR - London Heathrow)
- Departure time
- Departure date
- Terminal number
- Gate number

### Arrival Card
- Airport code (e.g., JFK - New York JFK)
- Arrival time
- Arrival date
- Flight duration
- Terminal number

## 🏗️ Architecture

**Built with:**
- **Language:** Kotlin
- **Min SDK:** API 33 (Android Tiramisu)
- **Target SDK:** API 34
- **UI Library:** Backpack Android 43.0.0
- **Build System:** Gradle

**Backpack Components Used:**
- `BpkCardView` - Card containers with elevation and rounded corners
- `BpkText` - Typography following Skyscanner's design system
- Layout components with proper spacing and alignment

## 📋 Prerequisites

Before you begin, ensure you have the following installed:

1. **Android Studio** (Electric Eel or newer recommended)
   - Download from: https://developer.android.com/studio
   - Note: Avoid Android Studio Dolphin due to Backpack rendering bugs

2. **Java Development Kit (JDK)** - Version 8 or higher

3. **Git** - For version control

## 🚀 Getting Started

### Step 1: Clone the Repository

```bash
git clone <your-repo-url>
cd Flightscry
```

### Step 2: Open in Android Studio

1. Launch Android Studio
2. Select **File → Open**
3. Navigate to the Flightscry project directory
4. Click **OK**

### Step 3: Sync Gradle

Android Studio should automatically detect the Gradle files and prompt you to sync. If not:

1. Look for the notification bar at the top: "Gradle files have changed..."
2. Click **Sync Now**
3. Wait for the sync to complete (check the progress bar in the bottom right)

### Step 4: Run the Application

#### Using the Android Emulator

1. Click the **Run** button (green arrow) in the top toolbar
2. Select an emulator device or create a new one:
   - Click **Create Device**
   - Choose a phone (e.g., Pixel 6)
   - Select a system image (API 33 or higher)
   - Click **Finish**
3. The app will build and launch on the emulator

#### Using a Physical Device

1. Enable Developer Options on your Android device:
   - Go to **Settings → About Phone**
   - Tap **Build Number** 7 times
2. Enable USB Debugging:
   - Go to **Settings → Developer Options**
   - Enable **USB Debugging**
3. Connect your device via USB
4. Click the **Run** button and select your device

## 📂 Project Structure

```
Flightscry/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/skyscanner/flightscry/
│   │   │   │   └── MainActivity.kt          # Main activity
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   │   └── activity_main.xml    # UI layout
│   │   │   │   ├── values/
│   │   │   │   │   ├── strings.xml          # String resources
│   │   │   │   │   └── themes.xml           # App themes
│   │   │   │   └── ...
│   │   │   └── AndroidManifest.xml          # App manifest
│   │   └── ...
│   └── build.gradle                          # Module build config
├── build.gradle                              # Project build config
├── settings.gradle                           # Project settings
└── README.md                                 # This file
```

## 🎨 UI Design

The app follows Skyscanner's design principles using the Backpack library:

### Color Scheme
- **Primary Blue:** #0770E3
- **Dark Blue:** #05203C
- **Background Gray:** #F1F2F8
- **Text Primary:** #05203C
- **Text Secondary:** #68697F

### Typography
- **Heading 1:** Large airport codes
- **Heading 2:** Times and flight numbers
- **Heading 3:** Section headers (Departure, Arrival)
- **Body Default:** Supporting text

### Spacing
- Card margins: 16dp
- Card padding: 16dp
- Card elevation: 4dp
- Corner style: Large

## 🛠️ Customization

### Changing Flight Data

To modify the displayed flight information, edit `activity_main.xml`:

```xml
<!-- Flight Number -->
<net.skyscanner.backpack.text.BpkText
    android:id="@+id/flightNumber"
    android:text="BA 117"  <!-- Change this -->
    ... />

<!-- Departure Airport -->
<net.skyscanner.backpack.text.BpkText
    android:id="@+id/departureAirport"
    android:text="LHR"  <!-- Change this -->
    ... />
```

### Adding New Features

Future enhancements could include:
- Multiple flight legs
- Passenger information
- Seat selection
- Check-in functionality
- Booking reference display
- QR code for boarding pass
- Real-time flight status

## 📦 Dependencies

```gradle
// Backpack UI Library
implementation 'net.skyscanner.backpack:backpack-android:43.0.0'

// AndroidX Core
implementation 'androidx.core:core-ktx:1.12.0'
implementation 'androidx.appcompat:appcompat:1.6.1'

// Material Design
implementation 'com.google.android.material:material:1.11.0'

// ConstraintLayout
implementation 'androidx.constraintlayout:constraintlayout:2.1.4'
```

## 🐛 Troubleshooting

### Issue: Gradle Sync Failed

**Solution:**
1. Check your internet connection
2. Try **File → Invalidate Caches / Restart**
3. Verify Gradle wrapper is up to date

### Issue: Emulator Won't Start

**Solution:**
1. Check system requirements (need virtualization enabled)
2. Try creating a new virtual device
3. Consult: https://developer.android.com/studio/run/emulator-troubleshooting

### Issue: Backpack Components Not Rendering in Design View

**Solution:**
- This is a known bug in Android Studio Dolphin
- Use Android Studio Electric Eel or newer
- Components will still work when running the app

### Issue: Build Errors

**Solution:**
1. Clean project: **Build → Clean Project**
2. Rebuild: **Build → Rebuild Project**
3. Check that SDK is properly installed

## 📚 Resources

### Backpack Documentation
- Official Docs: https://backpack.github.io/
- Android Components: https://backpack.github.io/components/android/
- GitHub: https://github.com/Skyscanner/backpack-android

### Android Development
- Android Developer Guide: https://developer.android.com/guide
- Kotlin Documentation: https://kotlinlang.org/docs/home.html
- Material Design: https://material.io/design

### Git & Version Control
- Git Book: https://git-scm.com/book/en/v2
- GitHub Guides: https://guides.github.com/

## 🧪 Testing

Currently, the app displays static dummy data. To test:

1. Run the app on an emulator or device
2. Verify all three cards are displayed:
   - Flight Information
   - Departure
   - Arrival
3. Check that all text is readable and properly styled
4. Verify cards have proper shadows and rounded corners

## 📝 Development Notes

### Current Implementation
- ✅ UI layout with Backpack components
- ✅ Static flight data display
- ✅ Responsive card-based design
- ✅ Skyscanner brand colors and typography

### Future Integration
- ⏳ API integration for real flight data
- ⏳ Database for storing itineraries
- ⏳ Multiple flight support
- ⏳ User authentication
- ⏳ Push notifications for flight updates
- ⏳ Offline mode

## 🤝 Contributing

This is a proof of concept for educational purposes. To contribute:

1. Fork the repository
2. Create a feature branch: `git checkout -b feature-name`
3. Commit your changes: `git commit -am 'Add feature'`
4. Push to the branch: `git push origin feature-name`
5. Submit a pull request

## 📄 License

This project is part of the Skyscanner coding assessment.

## 👥 Authors

- Your Name - Initial PoC implementation

## 🙏 Acknowledgments

- Skyscanner for the Backpack UI library
- Android development community
- Material Design team

---

**Built with ❤️ using Skyscanner's Backpack**
