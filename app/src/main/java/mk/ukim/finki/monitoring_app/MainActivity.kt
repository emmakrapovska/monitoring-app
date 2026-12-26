package mk.ukim.finki.monitoring_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.*
import kotlinx.coroutines.delay
import mk.ukim.finki.blizu.core.designsystem.FinkiTheme
import mk.ukim.finki.monitoring_app.ui.components.ScreenRoute
import mk.ukim.finki.monitoring_app.ui.screens.*

enum class AppScreen {
    Splash,
    Login,
    Register,
    CameraPermission,
    Home,
    Live,
    Summary,
    Result,
    History,
    Profile,
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var darkTheme by remember { mutableStateOf(false) }

            FinkiTheme(darkTheme = darkTheme) {
                var currentScreen by remember { mutableStateOf(AppScreen.Splash) }
                var bottomRoute by remember { mutableStateOf(ScreenRoute.Home) }

                LaunchedEffect(Unit) {
                    delay(1500)
                    currentScreen = AppScreen.Login
                }

                when (currentScreen) {
                    AppScreen.Splash -> SplashScreen(
                        onTimeout = { currentScreen = AppScreen.Login }
                    )
                    AppScreen.Login -> LoginScreen(
                        onLoginSuccess = { currentScreen = AppScreen.CameraPermission },
                        onNavigateRegister = { currentScreen = AppScreen.Register }
                    )
                    AppScreen.Register -> RegisterScreen(
                        onRegisterSuccess = { currentScreen = AppScreen.Home },
                        onNavigateLogin = { currentScreen = AppScreen.Login }
                    )
                    AppScreen.CameraPermission -> CameraPermissionScreen(
                        onRequestPermission = { currentScreen = AppScreen.Home },
                        onSkip = { currentScreen = AppScreen.Home },
                        onBack = { currentScreen = AppScreen.Login }
                    )
                    AppScreen.Home -> HomeScreen(
                        currentRoute = bottomRoute,
                        onRouteSelected = { route ->
                            bottomRoute = route
                            when (route) {
                                ScreenRoute.Home -> currentScreen = AppScreen.Home
                                ScreenRoute.History -> currentScreen = AppScreen.History
                                ScreenRoute.Profile -> currentScreen = AppScreen.Profile
                            }
                        },
                        onNavigateLive = { currentScreen = AppScreen.Live },
                        onNavigateHistory = { currentScreen = AppScreen.History; bottomRoute = ScreenRoute.History },
                        onNavigateSettings = { currentScreen = AppScreen.Profile; bottomRoute = ScreenRoute.Profile }
                    )
                    AppScreen.Live -> LivePreviewScreen(
                        onStopLive = { currentScreen = AppScreen.Summary }
                    )
                    AppScreen.Summary -> SummaryScreen(
                        onDone = { currentScreen = AppScreen.Home; bottomRoute = ScreenRoute.Home },
                        onBack = { currentScreen = AppScreen.Live }
                    )
                    AppScreen.Result -> ResultScreen(
                        onDone = { currentScreen = AppScreen.Home; bottomRoute = ScreenRoute.Home },
                        onBack = { currentScreen = AppScreen.History; bottomRoute = ScreenRoute.History }
                    )
                    AppScreen.History -> HistoryScreen(
                        currentRoute = bottomRoute,
                        onRouteSelected = { route ->
                            bottomRoute = route
                            when (route) {
                                ScreenRoute.Home -> currentScreen = AppScreen.Home
                                ScreenRoute.History -> currentScreen = AppScreen.History
                                ScreenRoute.Profile -> currentScreen = AppScreen.Profile
                            }
                        },
                        onViewDetail = { currentScreen = AppScreen.Result }
                    )
                    AppScreen.Profile -> ProfileSettingsScreen(
                        currentRoute = bottomRoute,
                        onRouteSelected = { route ->
                            bottomRoute = route
                            when (route) {
                                ScreenRoute.Home -> currentScreen = AppScreen.Home
                                ScreenRoute.History -> currentScreen = AppScreen.History
                                ScreenRoute.Profile -> currentScreen = AppScreen.Profile
                            }
                        },
                        darkTheme = darkTheme,
                        onDarkThemeChange = { darkTheme = it },
                        onLogout = { currentScreen = AppScreen.Login }
                    )
                }
            }
        }
    }
}
