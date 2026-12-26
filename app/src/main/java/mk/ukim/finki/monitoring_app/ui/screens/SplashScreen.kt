package mk.ukim.finki.monitoring_app.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import mk.ukim.finki.blizu.core.designsystem.FinkiSplashScreen

@Composable
fun SplashScreen(
    onTimeout: () -> Unit,
    modifier: Modifier = Modifier,
) {
    FinkiSplashScreen(
        moduleName = "Тука сме за Вас.",
        modifier = modifier,
        showProgress = false,
    )
}
