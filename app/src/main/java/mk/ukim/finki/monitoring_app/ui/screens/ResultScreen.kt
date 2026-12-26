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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import mk.ukim.finki.blizu.core.designsystem.FinkiDimens
import mk.ukim.finki.blizu.core.designsystem.FinkiPrimaryButton
import mk.ukim.finki.blizu.core.designsystem.FinkiTheme
import mk.ukim.finki.blizu.core.designsystem.InfoCard
import mk.ukim.finki.blizu.core.designsystem.ObservationStatus

@Composable
fun ResultScreen(
    onDone: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(modifier = modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(FinkiDimens.Space5),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space4),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    IconButton(onClick = onBack, modifier = Modifier.size(24.dp)) {
                        Icon(Icons.Rounded.ArrowBack, contentDescription = "Назад")
                    }
                    TextButton(onClick = onBack, contentPadding = PaddingValues(0.dp)) {
                        Text("Назад", style = MaterialTheme.typography.titleMedium, color = FinkiTheme.extra.link)
                    }
                }

                Text("Резултат од проверка", style = MaterialTheme.typography.headlineLarge)

                InfoCard(
                    status = ObservationStatus.NoConcern,
                    title = "Состојба: Лежи",
                    body = "Телото беше видливо поголемиот дел од времето.",
                    meta = "26 декември, 02:00 · 30 секунди",
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                ) {
                    Column(
                        modifier = Modifier.padding(FinkiDimens.Space4),
                        verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space3),
                    ) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Видливост", style = MaterialTheme.typography.bodyMedium, color = FinkiTheme.extra.inkMuted)
                            Text("87%", style = MaterialTheme.typography.titleMedium)
                        }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Средна сигурност", style = MaterialTheme.typography.bodyMedium, color = FinkiTheme.extra.inkMuted)
                            Text("91%", style = MaterialTheme.typography.titleMedium)
                        }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Премини", style = MaterialTheme.typography.bodyMedium, color = FinkiTheme.extra.inkMuted)
                            Text("1", style = MaterialTheme.typography.titleMedium)
                        }
                    }
                }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                ) {
                    Column(
                        modifier = Modifier.padding(FinkiDimens.Space4),
                        verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space3),
                    ) {
                        Text("Временска линија", style = MaterialTheme.typography.titleLarge)
                        TimelineRow("00:00", "Седи")
                        TimelineRow("00:07", "Премин: седи → лежи")
                        TimelineRow("00:09", "Лежи")
                    }
                }
            }

            Spacer(Modifier.height(FinkiDimens.Space5))

            FinkiPrimaryButton(
                text = "Готово",
                onClick = onDone,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

@Composable
private fun TimelineRow(time: String, event: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(time, style = MaterialTheme.typography.bodyMedium, color = FinkiTheme.extra.inkMuted)
        Text(event, style = MaterialTheme.typography.bodyLarge)
    }
}
