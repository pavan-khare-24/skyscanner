# Flightscry Setup Guide

Complete step-by-step instructions for setting up and running the Flightscry Android application.

## 📋 Table of Contents

1. [Prerequisites Installation](#prerequisites-installation)
2. [Project Setup](#project-setup)
3. [File Organization](#file-organization)
4. [Running the App](#running-the-app)
5. [Understanding the Code](#understanding-the-code)
6. [Submitting Your Work](#submitting-your-work)

---

## 1. Prerequisites Installation

### Install Android Studio

1. **Download Android Studio**
   - Visit: https://developer.android.com/studio
   - Download the latest stable version (Electric Eel or newer)
   - **Avoid:** Android Studio Dolphin (has Backpack rendering bugs)

2. **Install Android Studio**
   
   **Windows:**
   - Run the downloaded `.exe` file
   - Follow the installation wizard
   - Install recommended components (Android SDK, Android Virtual Device)
   
   **macOS:**
   - Open the downloaded `.dmg` file
   - Drag Android Studio to Applications folder
   - Launch and complete setup wizard
   
   **Linux:**
   ```bash
   sudo tar -xvzf android-studio-*.tar.gz -C /opt/
   cd /opt/android-studio/bin
   ./studio.sh
   ```

3. **Complete First-Time Setup**
   - Choose "Standard" installation
   - Select a UI theme (your preference)
   - Wait for SDK components to download
   - This may take 10-20 minutes depending on your internet connection

### Install Git (if not already installed)

**Windows:**
- Download from: https://git-scm.com/download/win
- Run installer with default options

**macOS:**
```bash
# Using Homebrew
brew install git

# Or install Xcode Command Line Tools
xcode-select --install
```

**Linux (Ubuntu/Debian):**
```bash
sudo apt-get update
sudo apt-get install git
```

**Verify installation:**
```bash
git --version
```

---

## 2. Project Setup

### Option A: From Scratch in Android Studio

If you want to recreate the project yourself:

1. **Create New Project**
   - Open Android Studio
   - Click **New Project**
   - Select **Empty Activity** template
   - Configure:
     - Name: `Flightscry`
     - Package name: `com.skyscanner.flightscry`
     - Save location: Your choice
     - Language: **Kotlin**
     - Minimum SDK: **API 33: Android 13.0 (Tiramisu)**
   - Click **Finish**

2. **Add Backpack Dependency**
   - Wait for initial Gradle sync to complete
   - Open `build.gradle (Module: app)`
   - Find the `dependencies` block
   - Add this line:
     ```gradle
     implementation 'net.skyscanner.backpack:backpack-android:43.0.0'
     ```
   - Click **Sync Now** when prompted

3. **Replace Files**
   - Copy the provided `activity_main.xml` to `app/src/main/res/layout/`
   - Copy the provided `MainActivity.kt` to `app/src/main/java/com/skyscanner/flightscry/`
   - Copy other resource files as needed

### Option B: Clone from Repository

If you have the repository URL:

1. **Clone the Repository**
   ```bash
   git clone <repository-url>
   cd Flightscry
   ```

2. **Open in Android Studio**
   - Launch Android Studio
   - Select **Open**
   - Navigate to the Flightscry folder
   - Click **OK**

3. **Wait for Gradle Sync**
   - Android Studio will automatically detect Gradle files
   - Click **Sync Now** if prompted
   - Wait for all dependencies to download (first time may take several minutes)

---

## 3. File Organization

Organize your files according to this structure:

```
Flightscry/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/
│   │   │   │       └── skyscanner/
│   │   │   │           └── flightscry/
│   │   │   │               └── MainActivity.kt
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   │   └── activity_main.xml      ← YOUR UI LAYOUT
│   │   │   │   ├── values/
│   │   │   │   │   ├── strings.xml
│   │   │   │   │   ├── themes.xml
│   │   │   │   │   └── colors.xml (optional)
│   │   │   │   ├── drawable/                   (for icons/images)
│   │   │   │   └── mipmap/                     (app icon)
│   │   │   └── AndroidManifest.xml
│   │   └── test/                               (unit tests)
│   ├── build.gradle                            ← MODULE BUILD FILE
│   └── proguard-rules.pro
├── gradle/
│   └── wrapper/
│       └── gradle-wrapper.properties
├── build.gradle                                ← PROJECT BUILD FILE
├── settings.gradle
├── gradle.properties
├── .gitignore
└── README.md
```

### Key Files Explained

**activity_main.xml**
- Defines the UI layout
- Contains all Backpack components
- Located in: `app/src/main/res/layout/`

**MainActivity.kt**
- Main activity code
- Currently minimal (just sets content view)
- Located in: `app/src/main/java/com/skyscanner/flightscry/`

**build.gradle (Module: app)**
- Contains app dependencies
- Includes Backpack library
- Located in: `app/build.gradle`

**AndroidManifest.xml**
- Declares app components
- Sets app permissions
- Located in: `app/src/main/`

---

## 4. Running the App

### Configure the Emulator

1. **Open Device Manager**
   - Click the **Device Manager** icon (phone icon) in the right sidebar
   - Or: **Tools → Device Manager**

2. **Create a Virtual Device**
   - Click **Create Device**
   - Select a device definition:
     - Recommended: **Pixel 6** or **Pixel 6 Pro**
   - Click **Next**

3. **Choose System Image**
   - Select a system image (API level 33 or higher)
   - If not downloaded, click **Download** next to the system image
   - Recommended: **Tiramisu (API 33)** or **UpsideDownCake (API 34)**
   - Click **Next**

4. **Verify Configuration**
   - Give your AVD a name (e.g., "Pixel_6_API_33")
   - Review settings
   - Click **Finish**

### Launch the App

1. **Select Device**
   - In the top toolbar, select your emulator from the device dropdown

2. **Run the Application**
   - Click the **Run** button (green play icon)
   - Or press: **Shift + F10** (Windows/Linux) or **Control + R** (macOS)

3. **Wait for Build**
   - First build will take 1-3 minutes
   - Subsequent builds are faster
   - Watch the build progress in the bottom panel

4. **Emulator Launches**
   - The emulator window will appear
   - Initial boot takes 30-60 seconds
   - The app will automatically launch once the emulator is ready

### What You Should See

✅ **Expected Result:**

A screen displaying three cards:

1. **Flight Information Card** (top)
   - Flight number: BA 117
   - Airline: British Airways • Economy

2. **Departure Card** (middle)
   - Airport: LHR - London Heathrow
   - Time: 10:30
   - Date: Feb 14, 2026
   - Terminal: 5
   - Gate: B42

3. **Arrival Card** (bottom)
   - Airport: JFK - New York JFK
   - Time: 13:15
   - Date: Feb 14, 2026
   - Duration: 7h 45m
   - Terminal: 7

All cards should have:
- White background
- Rounded corners (large)
- Subtle shadows
- Proper spacing

---

## 5. Understanding the Code

### The Layout File (activity_main.xml)

```xml
<!-- Root layout - positions all cards on screen -->
<androidx.constraintlayout.widget.ConstraintLayout>
    
    <!-- Flight Info Card -->
    <net.skyscanner.backpack.card.BpkCardView
        app:cornerStyle="large"         <!-- Rounded corners -->
        app:cardElevation="4dp">        <!-- Shadow depth -->
        
        <LinearLayout                    <!-- Vertical stack -->
            android:orientation="vertical">
            
            <BpkText                     <!-- Backpack text component -->
                style="@style/bpkTextHeading3"  <!-- Typography style -->
                android:text="Flight Information" />
            
            <!-- More text components... -->
            
        </LinearLayout>
    </net.skyscanner.backpack.card.BpkCardView>
    
    <!-- Departure and Arrival cards follow similar pattern -->
</androidx.constraintlayout.widget.ConstraintLayout>
```

### Key Backpack Components

**BpkCardView**
- Purpose: Container with elevation and rounded corners
- Attributes:
  - `cornerStyle`: small | large
  - `cardElevation`: shadow depth in dp

**BpkText**
- Purpose: Text display with Skyscanner typography
- Styles available:
  - `@style/bpkTextHeading1` - Largest
  - `@style/bpkTextHeading2` - Large
  - `@style/bpkTextHeading3` - Medium
  - `@style/bpkTextBodyDefault` - Body text

### Constraints and Positioning

```xml
<!-- Top card - positioned relative to parent -->
app:layout_constraintTop_toTopOf="parent"
app:layout_constraintStart_toStartOf="parent"
app:layout_constraintEnd_toEndOf="parent"

<!-- Middle card - positioned below top card -->
app:layout_constraintTop_toBottomOf="@id/flightInfoCard"

<!-- Margins add spacing between cards -->
android:layout_marginTop="16dp"
```

### The MainActivity (MainActivity.kt)

```kotlin
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)  // Loads activity_main.xml
        
        // Future: Add code here to load real flight data
    }
}
```

---

## 6. Submitting Your Work

### Prepare for Submission

1. **Test Thoroughly**
   - Run app on emulator
   - Verify all text displays correctly
   - Check card styling and spacing
   - Test on different screen sizes if possible

2. **Clean Project**
   ```bash
   # In Android Studio: Build → Clean Project
   # Or from terminal:
   ./gradlew clean
   ```

### Create Git Repository

1. **Initialize Git** (if not already done)
   ```bash
   cd /path/to/Flightscry
   git init
   ```

2. **Add Files**
   ```bash
   git add .
   git status  # Verify files are staged
   ```

3. **Commit Changes**
   ```bash
   git commit -m "Initial Flightscry implementation with Backpack UI"
   ```

### Push to GitHub

1. **Create Repository on GitHub**
   - Go to https://github.com
   - Click **New Repository**
   - Name: `Flightscry` or `Flightscry-PoC`
   - Make it **Public**
   - **Don't** initialize with README (you already have one)
   - Click **Create Repository**

2. **Connect Local Repository**
   ```bash
   git remote add origin https://github.com/YOUR_USERNAME/Flightscry.git
   git branch -M main
   git push -u origin main
   ```

3. **Verify on GitHub**
   - Refresh your repository page
   - You should see all files uploaded
   - Verify README.md displays correctly

### Submit Repository URL

Copy your repository URL:
```
https://github.com/YOUR_USERNAME/Flightscry
```

Submit this URL as requested in the task instructions.

---

## 🎯 Completion Checklist

Before submitting, verify:

- [ ] Android Studio is installed and working
- [ ] Project opens without errors
- [ ] Gradle sync completes successfully
- [ ] Backpack dependency is added correctly
- [ ] App runs on emulator without crashes
- [ ] All three cards are visible and styled correctly
- [ ] Flight information displays as expected
- [ ] Code is committed to Git
- [ ] Repository is pushed to GitHub
- [ ] Repository is public and accessible

---

## 🆘 Getting Help

If you encounter issues:

1. **Check Build Output**
   - Look at the Build tab in Android Studio
   - Error messages usually indicate the problem

2. **Gradle Issues**
   - Try: **File → Invalidate Caches / Restart**
   - Delete `.gradle` folder and re-sync

3. **Emulator Issues**
   - Create a new virtual device
   - Check system requirements
   - Try a different API level

4. **Backpack Issues**
   - Verify dependency is correct version
   - Check Maven repository is accessible
   - Ensure using correct Android Studio version (not Dolphin)

5. **Resources**
   - Android Developer Docs: https://developer.android.com
   - Backpack Documentation: https://backpack.github.io
   - Stack Overflow: https://stackoverflow.com/questions/tagged/android

---

## 📚 Additional Learning

To deepen your understanding:

1. **Backpack Components**
   - Explore: https://backpack.github.io/components/android/
   - Try adding: BpkButton, BpkBadge, BpkChip

2. **Android Layouts**
   - Learn about: ConstraintLayout, LinearLayout
   - Practice: Responsive design

3. **Kotlin Basics**
   - Official tutorial: https://kotlinlang.org/docs/getting-started.html

4. **Material Design**
   - Guidelines: https://material.io/design

Good luck with your Flightscry implementation! 🚀
