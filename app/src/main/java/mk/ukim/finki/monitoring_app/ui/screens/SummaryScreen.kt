package mk.ukim.finki.monitoring_app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import mk.ukim.finki.blizu.core.designsystem.FinkiDimens
import mk.ukim.finki.blizu.core.designsystem.FinkiPrimaryButton
import mk.ukim.finki.blizu.core.designsystem.FinkiTheme
import mk.ukim.finki.blizu.core.designsystem.ObservationStatus
import mk.ukim.finki.blizu.core.designsystem.StatusBadge

@Composable
fun SummaryScreen(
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
                IconButton(onClick = onBack, modifier = Modifier.size(24.dp)) {
                    Icon(Icons.Rounded.ArrowBack, contentDescription = "Назад")
                }

                Text("Резиме", style = MaterialTheme.typography.headlineLarge)
                Text("Денес, 14:00 – 14:12 · 12 мин 45 с", style = MaterialTheme.typography.bodyMedium, color = FinkiTheme.extra.inkMuted)

                StatusBadge(ObservationStatus.NoConcern)

                // Breakdown Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                ) {
                    Column(
                        modifier = Modifier.padding(FinkiDimens.Space4),
                        verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space3),
                    ) {
                        // Multi-segment progress bar simulation
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(12.dp)
                                .background(FinkiTheme.extra.surfaceSunken, RoundedCornerShape(6.dp)),
                        ) {
                            Box(modifier = Modifier.weight(7f).fillMaxHeight().background(MaterialTheme.colorScheme.primary, RoundedCornerShape(topStart = 6.dp, bottomStart = 6.dp)))
                            Spacer(Modifier.width(2.dp))
                            Box(modifier = Modifier.weight(4f).fillMaxHeight().background(FinkiTheme.extra.link))
                            Spacer(Modifier.width(2.dp))
                            Box(modifier = Modifier.weight(1.75f).fillMaxHeight().background(FinkiTheme.extra.statusReview, RoundedCornerShape(topEnd = 6.dp, bottomEnd = 6.dp)))
                        }

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Box(modifier = Modifier.size(10.dp).background(MaterialTheme.colorScheme.primary, RoundedCornerShape(5.dp)))
                                Text("Седи", style = MaterialTheme.typography.bodyMedium)
                            }
                            Text("7 мин", style = MaterialTheme.typography.titleMedium)
                        }

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Box(modifier = Modifier.size(10.dp).background(FinkiTheme.extra.link, RoundedCornerShape(5.dp)))
                                Text("Стои", style = MaterialTheme.typography.bodyMedium)
                            }
                            Text("4 мин", style = MaterialTheme.typography.titleMedium)
                        }

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Box(modifier = Modifier.size(10.dp).background(FinkiTheme.extra.statusReview, RoundedCornerShape(5.dp)))
                                Text("Лежи", style = MaterialTheme.typography.bodyMedium)
                            }
                            Text("1 мин 45 с", style = MaterialTheme.typography.titleMedium)
                        }
                    }
                }

                Spacer(Modifier.height(FinkiDimens.Space2))

                Text("Премини (3)", style = MaterialTheme.typography.titleLarge)

                Column(verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space3)) {
                    TransitionRow("14:02", "Седи → Стои")
                    TransitionRow("14:06", "Стои → Седи")
                    TransitionRow("14:10", "Седи → Лежи")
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
private fun TransitionRow(time: String, transition: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(time, style = MaterialTheme.typography.bodyMedium, color = FinkiTheme.extra.inkMuted)
        Text(transition, style = MaterialTheme.typography.bodyLarge)
    }
}
