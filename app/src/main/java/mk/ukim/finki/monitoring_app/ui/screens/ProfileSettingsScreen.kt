package mk.ukim.finki.monitoring_app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import mk.ukim.finki.blizu.core.designsystem.FinkiDimens
import mk.ukim.finki.blizu.core.designsystem.FinkiFooter
import mk.ukim.finki.blizu.core.designsystem.FinkiOutlinedButton
import mk.ukim.finki.blizu.core.designsystem.FinkiTheme
import mk.ukim.finki.monitoring_app.ui.components.FinkiBottomBar
import mk.ukim.finki.monitoring_app.ui.components.ScreenRoute

@Composable
fun ProfileSettingsScreen(
    currentRoute: ScreenRoute,
    onRouteSelected: (ScreenRoute) -> Unit,
    darkTheme: Boolean,
    onDarkThemeChange: (Boolean) -> Unit,
    onLogout: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var checkDuration by remember { mutableStateOf("30") }
    var liveSkeleton by remember { mutableStateOf(true) }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        bottomBar = {
            FinkiBottomBar(currentRoute = currentRoute, onRouteSelected = onRouteSelected)
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(FinkiDimens.Space5),
            verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space4),
        ) {
            Text("Профил", style = MaterialTheme.typography.headlineLarge)

            // User Email Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                border = BorderStroke(1.dp, FinkiTheme.extra.border),
            ) {
                Column(
                    modifier = Modifier.padding(FinkiDimens.Space4),
                    verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space2),
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(FinkiDimens.Space2)) {
                        Box(modifier = Modifier.width(40.dp).height(2.dp).background(MaterialTheme.colorScheme.onSurface))
                        Box(modifier = Modifier.width(40.dp).height(2.dp).background(MaterialTheme.colorScheme.onSurface))
                    }
                    Text("ime@primer.mk", style = MaterialTheme.typography.bodyLarge, color = FinkiTheme.extra.inkMuted)
                }
            }

            // Duration Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                border = BorderStroke(1.dp, FinkiTheme.extra.border),
            ) {
                Column(
                    modifier = Modifier.padding(FinkiDimens.Space4),
                    verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space3),
                ) {
                    Text("Траење на проверка", style = MaterialTheme.typography.titleMedium)

                    DurationOption("15 секунди", checkDuration == "15") { checkDuration = "15" }
                    DurationOption("30 секунди", checkDuration == "30") { checkDuration = "30" }
                    DurationOption("60 секунди", checkDuration == "60") { checkDuration = "60" }
                }
            }

            // Theme & Skeleton Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                border = BorderStroke(1.dp, FinkiTheme.extra.border),
            ) {
                Column(
                    modifier = Modifier.padding(FinkiDimens.Space4),
                    verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space3),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text("Скелет во живо", style = MaterialTheme.typography.titleMedium)
                        Checkbox(checked = liveSkeleton, onCheckedChange = { liveSkeleton = it })
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text("Темна тема", style = MaterialTheme.typography.titleMedium)
                        Switch(checked = darkTheme, onCheckedChange = onDarkThemeChange)
                    }
                }
            }

            // Privacy Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                border = BorderStroke(1.dp, FinkiTheme.extra.border),
            ) {
                Column(
                    modifier = Modifier.padding(FinkiDimens.Space4),
                    verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space3),
                ) {
                    Text("Приватност", style = MaterialTheme.typography.titleMedium)
                    Text("Сликите не се зачувуваат и не се испраќаат.", style = MaterialTheme.typography.bodyMedium, color = FinkiTheme.extra.inkMuted)

                    FinkiOutlinedButton(
                        text = "Избриши историја",
                        onClick = { /* TODO */ },
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }

            Spacer(Modifier.height(FinkiDimens.Space2))

            FinkiOutlinedButton(
                text = "Одјави се",
                onClick = onLogout,
                modifier = Modifier.fillMaxWidth(),
            )

            Spacer(Modifier.height(FinkiDimens.Space2))
            FinkiFooter()
        }
    }
}

@Composable
private fun DurationOption(label: String, selected: Boolean, onClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(label, style = MaterialTheme.typography.bodyLarge)
        RadioButton(selected = selected, onClick = onClick)
    }
}
