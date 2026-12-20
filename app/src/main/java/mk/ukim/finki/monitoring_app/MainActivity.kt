package mk.ukim.finki.monitoring_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.delay
import mk.ukim.finki.blizu.core.designsystem.FinkiDimens
import mk.ukim.finki.blizu.core.designsystem.FinkiPrimaryButton
import mk.ukim.finki.blizu.core.designsystem.FinkiSplashScreen
import mk.ukim.finki.blizu.core.designsystem.FinkiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FinkiTheme {
                var ready by remember { mutableStateOf(false) }
                LaunchedEffect(Unit) {
                    delay(1500)
                    ready = true
                }

                if (!ready) {
                    FinkiSplashScreen(moduleName = "Тука сме за Вас.")
                } else {
                    var loggedIn by remember {
                        mutableStateOf(FirebaseAuth.getInstance().currentUser != null)
                    }
                    Surface(modifier = Modifier.fillMaxSize()) {
                        if (loggedIn) {
                            PocetenEkran(onLogout = { loggedIn = false })
                        } else {
                            AuthScreen(onLoggedIn = { loggedIn = true })
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PocetenEkran(onLogout: () -> Unit) {
    val user = FirebaseAuth.getInstance().currentUser
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(FinkiDimens.Space4)
        ) {
            Text("Здраво од Тим 3", style = MaterialTheme.typography.headlineMedium)
            Text(user?.email ?: "")
            Spacer(Modifier.height(FinkiDimens.Space4))
            FinkiPrimaryButton(
                text = "Одјави се",
                onClick = {
                    FirebaseAuth.getInstance().signOut()
                    onLogout()
                }
            )
        }
    }
}