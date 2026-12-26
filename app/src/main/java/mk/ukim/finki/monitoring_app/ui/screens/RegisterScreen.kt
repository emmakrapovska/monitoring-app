package mk.ukim.finki.monitoring_app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import mk.ukim.finki.blizu.core.designsystem.FinkiDimens
import mk.ukim.finki.blizu.core.designsystem.FinkiOutlinedButton
import mk.ukim.finki.blizu.core.designsystem.FinkiPrimaryButton
import mk.ukim.finki.blizu.core.designsystem.FinkiTheme

@Composable
fun RegisterScreen(
    onRegisterSuccess: () -> Unit,
    onNavigateLogin: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    Surface(modifier = modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(FinkiDimens.Space5),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space4),
            ) {
                IconButton(onClick = onNavigateLogin, modifier = Modifier.size(24.dp)) {
                    Icon(Icons.Rounded.ArrowBack, contentDescription = "Назад")
                }

                Text("Нов профил", style = MaterialTheme.typography.headlineLarge)
                Text("Пополнете ги податоците подолу.", style = MaterialTheme.typography.bodyMedium, color = FinkiTheme.extra.inkMuted)

                Spacer(Modifier.height(FinkiDimens.Space2))

                Column(verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space2)) {
                    Text("Име и презиме", style = MaterialTheme.typography.labelLarge)
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        placeholder = { Text("Марија Петровска", color = FinkiTheme.extra.inkMuted) },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space2)) {
                    Text("Е-пошта", style = MaterialTheme.typography.labelLarge)
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        placeholder = { Text("ime@primer.com", color = FinkiTheme.extra.inkMuted) },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space2)) {
                    Text("Лозинка", style = MaterialTheme.typography.labelLarge)
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        placeholder = { Text("Најмалку 8 знаци", color = FinkiTheme.extra.inkMuted) },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space2)) {
                    Text("Потврди лозинка", style = MaterialTheme.typography.labelLarge)
                    OutlinedTextField(
                        value = confirmPassword,
                        onValueChange = { confirmPassword = it },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = FinkiDimens.Space5),
                verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space3),
            ) {
                FinkiPrimaryButton(
                    text = "Регистрирај се",
                    onClick = onRegisterSuccess,
                    modifier = Modifier.fillMaxWidth(),
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text("Веќе имате профил? ", style = MaterialTheme.typography.bodyMedium, color = FinkiTheme.extra.inkMuted)
                    TextButton(onClick = onNavigateLogin, contentPadding = PaddingValues(0.dp)) {
                        Text("Најава", style = MaterialTheme.typography.labelLarge, color = FinkiTheme.extra.link)
                    }
                }
            }
        }
    }
}
