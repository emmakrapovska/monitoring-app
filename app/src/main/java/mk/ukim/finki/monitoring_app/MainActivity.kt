package mk.ukim.finki.monitoring_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import kotlinx.coroutines.delay
import mk.ukim.finki.blizu.core.designsystem.FinkiDimens
import mk.ukim.finki.blizu.core.designsystem.FinkiPrimaryButton
import mk.ukim.finki.blizu.core.designsystem.FinkiSplashScreen
import mk.ukim.finki.blizu.core.designsystem.FinkiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()                       // 1. системски splash, ПРЕД super.onCreate
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FinkiTheme {                            // 2. FINKI темата наместо онаа од шаблонот
                var ready by remember { mutableStateOf(false) }
                LaunchedEffect(Unit) {
                    delay(1500)                     // привремено, додека нема вистинско вчитување
                    ready = true
                }

                if (!ready) {
                    FinkiSplashScreen(moduleName = "Тука сме за Вас.")   // 3. splash од PDF-от
                } else {
                    PocetenEkran()
                }
            }
        }
    }
}

@Composable
fun PocetenEkran() {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(FinkiDimens.Space4)
        ) {
            Text("Здраво од Тим 3", style = MaterialTheme.typography.headlineMedium)
            FinkiPrimaryButton(text = "Проба", onClick = { })
        }
    }
}