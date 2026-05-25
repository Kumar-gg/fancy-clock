# FancyClock 🕰️✨

**FancyClock** is a feature-rich, highly stylized themed clock application for Android built entirely with **Kotlin** and **Jetpack Compose**. Designed as a modern showcase of dynamic styling, custom canvas graphics, and interactive user interfaces, FancyClock transforms the everyday utility of a clock into a personalized, visual art piece.

---

## 🎨 Visual Themes & Design Philosophy
At the core of FancyClock is a custom-engineered **Dynamic Theme Engine** that transitions between **12 pre-configured, immersive themes** across 6 distinct categories. Switching themes instantly morphs the entire application—re-rendering the clock face, altering colors, adjusting typography, swapping background/dial vector assets, and shifting animation speeds.

| Category | Theme Name | Description | Key Aesthetics |
| :--- | :--- | :--- | :--- |
| **Cyberpunk** | **Night City Neon** | Rain, chrome, and restless color | High-contrast neon grid, intense cyan/pink/yellow glow |
| **Fantasy / Gaming**| **World Tree Relic** | Ancient gold over quiet ruins | Warm gold runes, medieval-inspired serif typography |
| **Minimalist** | **Warm Studio** | Soft, quiet, and precise | Clean off-white surfaces, light lines, minimalist typography |
| **Glassmorphism** | **Aurora Glass** | Frosted glass and polar lights | Frosted glass overlays with slow-moving aurora ribbons |
| **Retro-Future** | **Solar Bloom** | Optimistic city and warm machinery | Warm garden-tech aesthetic, amber/mint accents |
| **Cityscape** | **Tokyo Rain** | Wet asphalt, neon signs, late trains | Deep indigo gradients, pink/cyan glow, rain-soaked styling |
| **Minimalist** | **Lunar Station** | Clean orbital calm | Restrained monochrome sci-fi instrument panel details |
| **Cityscape** | **New York Skyline** | Glass towers at blue hour | Deep blue sky gradients, warm amber lights |
| **Cityscape** | **Agra Moonstone** | White marble, dawn haze | Luminous white marble styling, elegant serif clock hands |
| **Retro-Future** | **Synthwave Dunes** | Desert chrome and hot horizons | Kinetic sunset grid, hot orange/pink gradients |
| **Fantasy / Gaming**| **Arcane Library** | Spellwork, brass, and old paper | Warm parchment, moving runes, brass indicators |
| **Glassmorphism** | **Abyssal Glass** | Submerged light, quiet depth | Translucent deep ocean glass with slow current lines |

---

## 🚀 Core Features

### 1. Dynamic Theme Engine (`CustomTheme.kt` & `Themes.kt`)
- Custom `CompositionLocalProvider` (`ProvideClockTheme`) that propagates the active theme state down the Compose hierarchy.
- Dynamic typography scaling and color mapping for hands (hour, minute, second), tick marks, dial backgrounds, and surface containers.

### 2. Location-Based World Clock (`WorldClockScreen.kt`)
- A global clock interface supporting multiple timezones.
- **Smart Theme Selection**: Searching for specific cities automatically applies matching regional themes:
  - 🗼 *Tokyo, Osaka, Japan* ➡️ **Tokyo Rain**
  - 🗽 *New York, Manhattan, Brooklyn* ➡️ **New York Skyline**
  - 🕌 *Agra, Delhi, India* ➡️ **Agra Moonstone**
  - 🏜️ *Dubai, Desert* ➡️ **Synthwave Dunes**
  - 🇪🇺 *London, Paris, Europe* ➡️ **Aurora Glass**

### 3. Custom Canvas-Based Analog Clock Renderer (`ClockFaceRenderer.kt` & `AnalogClock.kt`)
- Built from the ground up using Jetpack Compose `Canvas`.
- Implements custom dial rendering, including tick mark plotting, numbers, and smooth sweep-second animations based on device frame rates.
- Supports layered image compositing for themes that utilize custom background and dial images.

### 4. Full Clock Utility Suite
- **Alarms (`AlarmScreen.kt` & `AlarmTriggerActivity.kt`)**: Set, toggle, and trigger customized alarms with local notification services and responsive trigger layouts.
- **Stopwatch (`StopwatchScreen.kt`)**: High-accuracy millisecond stopwatch for tracking intervals.
- **Timer (`TimerScreen.kt`)**: Circular-progress visual timer with clean control inputs.

---

## 🛠️ Technology Stack
- **Language**: Kotlin 2.2.10
- **UI Framework**: Jetpack Compose (BOM 2023.10.01) with Material Design 3
- **Navigation**: Jetpack Compose Navigation (2.7.7)
- **Asynchronous Execution**: Kotlin Coroutines & Flow (StateFlow / SharedFlow)
- **Dependency Management**: Gradle Kotlin DSL (kts)
- **Target SDK**: 34 (Android 14)
- **Min SDK**: 26 (Android 8.0 Oreo)

---

## 📁 Project Structure

```
FancyClock/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/fancyclock/
│   │   │   │   ├── MainActivity.kt           # App Entrypoint & Theme State Provider
│   │   │   │   ├── AlarmTriggerActivity.kt   # Alarm Fire Screen
│   │   │   │   ├── theme/
│   │   │   │   │   ├── CustomTheme.kt        # Clock Theme & Typography Definitions
│   │   │   │   │   └── Themes.kt             # The 12 Pre-configured Themes
│   │   │   │   ├── ui/
│   │   │   │   │   ├── components/
│   │   │   │   │   │   ├── AnalogClock.kt        # Canvas Analog Clock Controller
│   │   │   │   │   │   ├── ClockFaceRenderer.kt  # Custom Dial Drawing Code
│   │   │   │   │   │   └── ThemeChrome.kt        # Base Layout & Theme Selector Chrome
│   │   │   │   │   ├── navigation/
│   │   │   │   │   │   └── ClockNavigation.kt    # Navigation Graphs (Tabs & Sub-Screens)
│   │   │   │   │   └── screens/
│   │   │   │   │       ├── AlarmScreen.kt
│   │   │   │   │       ├── StopwatchScreen.kt
│   │   │   │   │       ├── TimerScreen.kt
│   │   │   │   │       └── WorldClockScreen.kt
│   │   │   │   └── utils/                    # Shared Helpers & Extensions
│   │   │   └── res/                          # Vector Graphics, Drawables & App Icons
│   └── build.gradle.kts                      # Module Build Configuration
├── build.gradle.kts                          # Project Root Build Configuration
└── settings.gradle.kts                       # Root Settings
```

---

## 🏁 Getting Started

### Prerequisites
- Android Studio Ladybug (2024.2.1) or newer
- JDK 17 or higher
- Android SDK 34 (Android 14) installed

### Installation & Run
1. **Clone the Repository** (replace with your repository link):
   ```bash
   git clone https://github.com/Kumar-gg/FancyClock.git
   ```
2. **Open in Android Studio**:
   - Choose **File > Open** and select the cloned `FancyClock` directory.
   - Wait for Gradle to finish syncing.
3. **Run on Device / Emulator**:
   - Select your target device or emulator in the device manager dropdown.
   - Click the green **Run (Play)** button or press `Shift + F10`.
