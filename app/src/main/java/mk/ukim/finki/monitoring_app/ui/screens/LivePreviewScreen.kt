package mk.ukim.finki.monitoring_app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import mk.ukim.finki.blizu.core.designsystem.FinkiDimens
import mk.ukim.finki.blizu.core.designsystem.FinkiSosButton
import mk.ukim.finki.blizu.core.designsystem.FinkiTheme

@Composable
fun LivePreviewScreen(
    onStopLive: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(modifier = modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .padding(FinkiDimens.Space5),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space4),
            ) {
                // Top status chips row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Surface(
                        shape = RoundedCornerShape(percent = 50),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, FinkiTheme.extra.border),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(FinkiDimens.Space2),
                        ) {
                            Icon(Icons.Rounded.Lock, contentDescription = null, tint = FinkiTheme.extra.link, modifier = Modifier.size(14.dp))
                            Text("Само на уредот", style = MaterialTheme.typography.labelMedium)
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(percent = 50),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, FinkiTheme.extra.border),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(FinkiDimens.Space2),
                        ) {
                            Box(modifier = Modifier.size(8.dp).background(FinkiTheme.extra.danger, RoundedCornerShape(percent = 50)))
                            Text("12:45", style = MaterialTheme.typography.labelMedium)
                        }
                    }
                }

                Spacer(Modifier.height(FinkiDimens.Space2))

                // Camera view simulation with dashed border & skeleton body
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp),
                    shape = RoundedCornerShape(FinkiDimens.RadiusLg),
                    color = Color(0xFF101018),
                    border = BorderStroke(2.dp, FinkiTheme.extra.link.copy(alpha = 0.5f)),
                ) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space3),
                        ) {
                            // Skeleton representation mockup
                            Box(
                                modifier = Modifier
                                    .size(width = 120.dp, height = 200.dp)
                                    .border(2.dp, FinkiTheme.extra.link, RoundedCornerShape(8.dp)),
                                contentAlignment = Alignment.TopCenter
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    modifier = Modifier.padding(top = 16.dp)
                                ) {
                                    Surface(modifier = Modifier.size(24.dp), shape = RoundedCornerShape(12.dp), color = FinkiTheme.extra.link) {}
                                    Spacer(Modifier.height(24.dp))
                                    Row(horizontalArrangement = Arrangement.spacedBy(40.dp)) {
                                        Surface(modifier = Modifier.size(8.dp), shape = RoundedCornerShape(4.dp), color = Color.White) {}
                                        Surface(modifier = Modifier.size(8.dp), shape = RoundedCornerShape(4.dp), color = Color.White) {}
                                    }
                                }
                            }
                        }
                    }
                }

                Text("Моментална положба", style = MaterialTheme.typography.bodyMedium, color = FinkiTheme.extra.inkMuted)
                Text("Седи", style = MaterialTheme.typography.displaySmall)

                // Stats row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(FinkiDimens.Space4),
                ) {
                    Card(
                        modifier = Modifier.weight(1f),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                    ) {
                        Column(modifier = Modifier.padding(FinkiDimens.Space4), verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space1)) {
                            Text("Видливост", style = MaterialTheme.typography.bodySmall, color = FinkiTheme.extra.inkMuted)
                            Text("Целото тело", style = MaterialTheme.typography.titleMedium)
                        }
                    }
                    Card(
                        modifier = Modifier.weight(1f),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                    ) {
                        Column(modifier = Modifier.padding(FinkiDimens.Space4), verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space1)) {
                            Text("Премини", style = MaterialTheme.typography.bodySmall, color = FinkiTheme.extra.inkMuted)
                            Text("3", style = MaterialTheme.typography.titleMedium)
                        }
                    }
                }
            }

            FinkiSosButton(
                text = "Запри следење",
                onClick = onStopLive,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}
