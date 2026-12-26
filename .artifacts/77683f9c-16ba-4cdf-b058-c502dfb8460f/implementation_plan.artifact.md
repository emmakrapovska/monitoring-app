# Implementation Plan - Frontend Screens for Monitoring App

Implement all 10 frontend screens based on the design folder (`design/`), styled with Jetpack Compose and the project's `FinkiTheme`, including a bottom navigation bar on screens where appropriate (or across main screens as requested).

## User Review Required

> [!IMPORTANT]
> - All screens will be implemented as Jetpack Compose composables in `mk.ukim.finki.monitoring_app.ui.screens`.
> - A reusable `FinkiBottomBar` (Bottom Navigation Bar) will be added to main app screens (Home, Live Preview, Summary, Result, History, Profile & Settings).
> - Navigation / state switching between screens will allow previewing and interacting with all 10 screens.

## Open Questions

- None at this stage. All screen names correspond to the design assets (`01 Splash` through `9. Профил и поставки`).

## Proposed Changes

### UI Screens Package (`mk.ukim.finki.monitoring_app.ui.screens`)

#### [NEW] [SplashScreen.kt](file:///C:/Users/grune/OneDrive/Desktop/monitoring-app/app/src/main/java/mk/ukim/finki/monitoring_app/ui/screens/SplashScreen.kt)
- Implements `01 Splash.png` (Splash screen with Blizu logo, app name, and Finki logo).

#### [NEW] [LoginScreen.kt](file:///C:/Users/grune/OneDrive/Desktop/monitoring-app/app/src/main/java/mk/ukim/finki/monitoring_app/ui/screens/LoginScreen.kt)
- Implements `02 Најава.png` (Login form with email/username, password, and login button).

#### [NEW] [RegisterScreen.kt](file:///C:/Users/grune/OneDrive/Desktop/monitoring-app/app/src/main/java/mk/ukim/finki/monitoring_app/ui/screens/RegisterScreen.kt)
- Implements `03 Регистрација.png` (Registration form).

#### [NEW] [CameraPermissionScreen.kt](file:///C:/Users/grune/OneDrive/Desktop/monitoring-app/app/src/main/java/mk/ukim/finki/monitoring_app/ui/screens/CameraPermissionScreen.kt)
- Implements `05 Дозвола за камера.png` (Camera permission request screen).

#### [NEW] [HomeScreen.kt](file:///C:/Users/grune/OneDrive/Desktop/monitoring-app/app/src/main/java/mk/ukim/finki/monitoring_app/ui/screens/HomeScreen.kt)
- Implements `04 Почетен екран.png` (Home dashboard with action tiles and bottom navigation bar).

#### [NEW] [LivePreviewScreen.kt](file:///C:/Users/grune/OneDrive/Desktop/monitoring-app/app/src/main/java/mk/ukim/finki/monitoring_app/ui/screens/LivePreviewScreen.kt)
- Implements `06 Преглед во живо.png` (Live monitoring stream preview with controls and bottom navigation bar).

#### [NEW] [SummaryScreen.kt](file:///C:/Users/grune/OneDrive/Desktop/monitoring-app/app/src/main/java/mk/ukim/finki/monitoring_app/ui/screens/SummaryScreen.kt)
- Implements `07 Резиме.png` (Summary statistics and status cards with bottom navigation bar).

#### [NEW] [ResultScreen.kt](file:///C:/Users/grune/OneDrive/Desktop/monitoring-app/app/src/main/java/mk/ukim/finki/monitoring_app/ui/screens/ResultScreen.kt)
- Implements `7. Резултат.png` (Detailed result / observation outcome with bottom navigation bar).

#### [NEW] [HistoryScreen.kt](file:///C:/Users/grune/OneDrive/Desktop/monitoring-app/app/src/main/java/mk/ukim/finki/monitoring_app/ui/screens/HistoryScreen.kt)
- Implements `8. Историја.png` (Past events and history list with bottom navigation bar).

#### [NEW] [ProfileSettingsScreen.kt](file:///C:/Users/grune/OneDrive/Desktop/monitoring-app/app/src/main/java/mk/ukim/finki/monitoring_app/ui/screens/ProfileSettingsScreen.kt)
- Implements `9. Профил и поставки.png` (Profile details and settings with bottom navigation bar).

#### [NEW] [FinkiBottomBar.kt](file:///C:/Users/grune/OneDrive/Desktop/monitoring-app/app/src/main/java/mk/ukim/finki/monitoring_app/ui/components/FinkiBottomBar.kt)
- Reusable bottom navigation bar component matching the app design and theme.

#### [MODIFY] [MainActivity.kt](file:///C:/Users/grune/OneDrive/Desktop/monitoring-app/app/src/main/java/mk/ukim/finki/monitoring_app/MainActivity.kt)
- Wires up navigation or screen switching to test/demo all implemented screens.

## Verification Plan

### Automated Tests
- Build verification via `gradle_build` (`app:assembleDebug`).

### Manual Verification
- Deploy to emulator and inspect/interact with the screens on the device.
