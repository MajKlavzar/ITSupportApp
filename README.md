# IT Support Booking App

An Android application designed for scheduling and reserving IT repair and support services for devices such as Computers, Mobile Phones, and Printers.

---

## 📱 Features

- **Device Selection Screen**
  - Interactive selection cards for **Computer**, **Phone**, and **Printer**.
  - Custom vector icons and service summaries.
  - Informational guide box on how reservations work.

- **Booking Form Screen**
  - Contact Information inputs (Full Name, Email Address, Phone Number).
  - Service Type dropdown (Diagnostics, Repair, Upgrade, Maintenance).
  - Interactive **Date Picker** (`DatePickerDialog`) preventing past date selection.
  - Interactive **Time Picker** (`TimePickerDialog`).
  - Multiline issue description text field.

- **Confirmation Flow**
  - Material Design confirmation dialog (`MaterialAlertDialogBuilder`) presenting a complete summary of reservation details prior to submission.
  - Toast notifications and seamless fragment navigation.

- **UI & Theme**
  - Primary Accent Color: Dark Blue (`#123456`).
  - Clean Background: White (`#FFFFFF`).
  - Edge-to-edge support with custom status bar headers.

---

## 🛠️ Built With

- **Language:** Java 11
- **UI Framework:** Android XML Layouts & Google Material Design 3 Components (`com.google.android.material`)
- **Navigation:** AndroidX FragmentManager
- **Min SDK:** 24 (Android 7.0)
- **Target SDK:** 37

---

## 🚀 Getting Started

### Prerequisites

- [Android Studio](https://developer.android.com/studio) (2024.1+ recommended)
- JDK 11 or higher
- Android SDK 37

### Installation & Build

1. **Clone or Open Project:**
   Open `P:/Documents/School/4.Ra/ITSupport` in Android Studio.

2. **Gradle Sync:**
   Let Android Studio perform a Gradle sync to download required dependencies.

3. **Run the App:**
   - Select an connected Android device or Virtual Device (Emulator).
   - Click **Run** (`Shift + F10`) or execute `./gradlew :app:assembleDebug`.

---

## 📂 Project Structure

```text
ITSupport/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/itsupport/
│   │       │   ├── MainActivity.java
│   │       │   ├── DeviceSelectionFragment.java
│   │       │   └── BookingFormFragment.java
│   │       └── res/
│   │           ├── drawable/           # Custom vector icons and background shapes
│   │           ├── layout/             # Fragment & item layout XMLs
│   │           └── values/             # Colors, themes, and string resources
└── build.gradle.kts
```
