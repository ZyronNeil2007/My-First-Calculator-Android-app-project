# 🍎 macOS 26 Liquid Glass Calculator for Android

A modern, native Android Calculator app engineered with a **macOS 26 Liquid Glass** design aesthetic inspired by [NucleusFramework/compose-macos-26-ui](https://github.com/NucleusFramework/compose-macos-26-ui), built using standard Android Views, ConstraintLayout, and Material Components.

![Version](https://img.shields.io/badge/version-1.2.0-blue.svg?style=flat-square)
![Platform](https://img.shields.io/badge/platform-Android%206.0%2B-green.svg?style=flat-square)
![API](https://img.shields.io/badge/Target%20SDK-37-orange.svg?style=flat-square)
![License](https://img.shields.io/badge/license-MIT-lightgrey.svg?style=flat-square)

---

## ✨ Highlights & New Features in v1.2.0

### 🪟 macOS 26 Liquid Glass UI/UX
- **Frosted Glass Display Panel**: Layered gradient sheen with top-edge highlight rim on an elevated surface (`#28282C`), framed by smooth 20dp corners.
- **Authentic Apple System Palette**:
  - Background: Canonical macOS / iOS Dark System Background (`#1C1C1E`)
  - Operators: Signature macOS System Blue (`#007AFF`)
  - Functional Controls (`C`, `⌫`, `%`): Apple System Gray (`#636366`)
  - Numeric Keys: Translucent dark glass (`#3A3A3E`)
  - Equals Action: High-energy accent blue (`#0A84FF`) with glass sheen
- **Pillowed Geometry & Micro-Interactions**: Generous 28dp corner radius on all keys with per-class masked ripple animations.
- **Edge-to-Edge Experience**: Transparent status bar with dynamic `WindowInsets` handling for a true edge-to-edge full-bleed layout.

### 📐 Responsive Auto-Sizing Typography
- **SF Pro Thin Style**: Numerals rendered with `sans-serif-thin` at 72sp with tight `-0.02` tracking.
- **Uniform Text Auto-Sizing**: Automatically scales from 72sp down to 14sp (with up to 3 lines) to guarantee long numbers, decimal expansions, and easter eggs fit cleanly without truncation.

### 🎬 Interactive Easter Eggs
- **Text Easter Egg**: Encoding `1 + 1 =` reveals `"PA BABY PO"` scaled and wrapped cleanly within the glass panel.
- **In-Card Video Easter Egg**: Encoding `6 + 7 =` transforms the display card into an embedded, looping video player playing `67.mp4` directly inside the frosted glass window.
  - Hidden media controls for a distraction-free experience.
  - Infinite seamless looping while untouched.
  - Instantly dismisses and restores calculator functionality upon pressing `C` or tapping anywhere on screen.

---

## 📱 Features

- **Full Arithmetic Engine**: Addition (`+`), subtraction (`−`), multiplication (`×`), and division (`÷`) with real-time intermediate calculation chaining.
- **Functional Helpers**: Decimal precision (`.`), percentage calculation (`%`), single-character backspace (`⌫`), and reset clear (`C`).
- **Formula History Tracking**: Upper formula display reflects typed expressions (e.g. `125 + 37`) before computing the final answer.
- **Resilient State Management**: Zero-division error handling, decimal formatting, and smooth lifecycle handling.

---

## 🛠️ Tech Stack & Requirements

| Component | Specification |
|---|---|
| **Language** | Java 11 / Kotlin DSL |
| **Minimum SDK** | Android 6.0 (API 23) |
| **Target SDK** | Android 16 / SDK 37 |
| **Build System** | Gradle 9.5.0 with AGP (Android Gradle Plugin) |
| **Core Libraries** | `androidx.appcompat`, `com.google.android.material`, `androidx.constraintlayout` |

---

## 🚀 Building & Running

### Prerequisites
- Android Studio Ladybug / Meerkat or newer
- JDK 17 / Java 11

### Commands
```bash
# Clone the repository
git clone https://github.com/ZyronNeil2007/My-First-Calculator-Android-app-project.git
cd My-First-Calculator-Android-app-project

# Build Debug APK
./gradlew assembleDebug

# Build Release APK
./gradlew assembleRelease
```
The compiled APK will be available in `app/build/outputs/apk/debug/app-debug.apk` or `app/build/outputs/apk/release/app-release-unsigned.apk`.

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.
