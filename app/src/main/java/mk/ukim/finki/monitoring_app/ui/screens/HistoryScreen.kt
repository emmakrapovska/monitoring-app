package mk.ukim.finki.monitoring_app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import mk.ukim.finki.blizu.core.designsystem.FinkiDimens
import mk.ukim.finki.blizu.core.designsystem.FinkiTheme
import mk.ukim.finki.blizu.core.designsystem.ObservationStatus
import mk.ukim.finki.blizu.core.designsystem.StatusBadge
import mk.ukim.finki.monitoring_app.ui.components.FinkiBottomBar
import mk.ukim.finki.monitoring_app.ui.components.ScreenRoute

data class HistoryItem(val title: String, val body: String, val date: String, val status: ObservationStatus)

@Composable
fun HistoryScreen(
    currentRoute: ScreenRoute,
    onRouteSelected: (ScreenRoute) -> Unit,
    onViewDetail: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val historyItems = listOf(
        HistoryItem("Лежи", "1 премин, добра видливост.", "26 декември, 02:00", ObservationStatus.NoConcern),
        HistoryItem("Непозната состојба", "Телото не беше видливо.", "25 декември, 20:00", ObservationStatus.UnableToAssess),
        HistoryItem("Проверка без резултат", "Корисникот ја запре проверката.", "25 декември, 18:00", ObservationStatus.Interrupted),
    )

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
                .padding(FinkiDimens.Space5),
            verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space4),
        ) {
            Text("Историја", style = MaterialTheme.typography.headlineLarge)

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space4),
            ) {
                items(historyItems) { item ->
                    Surface(
                        onClick = onViewDetail,
                        shape = RoundedCornerShape(FinkiDimens.RadiusMd),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, FinkiTheme.extra.border),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(FinkiDimens.Space4),
                            verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space3),
                        ) {
                            StatusBadge(item.status)
                            Text(item.title, style = MaterialTheme.typography.titleLarge)
                            Text(item.body, style = MaterialTheme.typography.bodyMedium)
                            Text(item.date, style = MaterialTheme.typography.bodySmall, color = FinkiTheme.extra.inkMuted)
                            Text("Детали →", style = MaterialTheme.typography.labelLarge, color = FinkiTheme.extra.link)
                        }
                    }
                }
            }
        }
    }
}
