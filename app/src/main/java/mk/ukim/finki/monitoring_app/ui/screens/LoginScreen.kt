package mk.ukim.finki.monitoring_app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import mk.ukim.finki.blizu.core.designsystem.BlizuMark
import mk.ukim.finki.blizu.core.designsystem.FinkiDimens
import mk.ukim.finki.blizu.core.designsystem.FinkiFooter
import mk.ukim.finki.blizu.core.designsystem.FinkiOutlinedButton
import mk.ukim.finki.blizu.core.designsystem.FinkiPrimaryButton
import mk.ukim.finki.blizu.core.designsystem.FinkiTheme

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    onNavigateRegister: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Surface(modifier = modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .padding(FinkiDimens.Space5),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space4),
            ) {
                Spacer(Modifier.height(FinkiDimens.Space2))
                BlizuMark(Modifier.size(72.dp))
                Text("Најава", style = MaterialTheme.typography.headlineLarge, modifier = Modifier.semantics { heading() })
                Text("Најавете се за да ги видите вашите следења.", style = MaterialTheme.typography.bodyMedium, color = FinkiTheme.extra.inkMuted)

                Spacer(Modifier.height(FinkiDimens.Space2))

                Column(verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space2)) {
                    Text("Е-пошта", style = MaterialTheme.typography.labelLarge)
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        placeholder = { Text("ime@primer.com", color = FinkiTheme.extra.inkMuted) },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space2)) {
                    Text("Лозинка", style = MaterialTheme.typography.labelLarge)
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        placeholder = { Text("...........", color = FinkiTheme.extra.inkMuted) },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    )
                }

                TextButton(onClick = { /* TODO */ }, contentPadding = PaddingValues(0.dp)) {
                    Text("Ја заборавивте лозинката?", style = MaterialTheme.typography.labelLarge, color = FinkiTheme.extra.link)
                }
            }

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space3),
            ) {
                FinkiPrimaryButton(
                    text = "Најави се",
                    onClick = onLoginSuccess,
                    modifier = Modifier.fillMaxWidth(),
                )

                FinkiOutlinedButton(
                    text = "Нов профил",
                    onClick = onNavigateRegister,
                    modifier = Modifier.fillMaxWidth(),
                )
                Spacer(Modifier.height(FinkiDimens.Space2))
            }
        }
    }
}
