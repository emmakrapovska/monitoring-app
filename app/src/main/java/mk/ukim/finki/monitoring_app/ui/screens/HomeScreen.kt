package mk.ukim.finki.monitoring_app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Videocam
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import mk.ukim.finki.blizu.core.designsystem.FinkiDimens
import mk.ukim.finki.blizu.core.designsystem.FinkiOutlinedButton
import mk.ukim.finki.blizu.core.designsystem.FinkiTheme
import mk.ukim.finki.blizu.core.designsystem.InfoCard
import mk.ukim.finki.blizu.core.designsystem.ObservationStatus
import mk.ukim.finki.monitoring_app.ui.components.FinkiBottomBar
import mk.ukim.finki.monitoring_app.ui.components.ScreenRoute

@Composable
fun HomeScreen(
    currentRoute: ScreenRoute,
    onRouteSelected: (ScreenRoute) -> Unit,
    onNavigateLive: () -> Unit,
    onNavigateHistory: () -> Unit,
    onNavigateSettings: () -> Unit,
    modifier: Modifier = Modifier,
) {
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
            // Header with greeting and settings cog
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space1)) {
                    Text("Здраво, Марија", style = MaterialTheme.typography.headlineLarge)
                    Text("Подготвени сме кога ќе ги вклучите.", style = MaterialTheme.typography.bodyMedium, color = FinkiTheme.extra.inkMuted)
                }
                IconButton(onClick = onNavigateSettings) {
                    Icon(Icons.Rounded.Settings, contentDescription = "Поставки", tint = FinkiTheme.extra.link, modifier = Modifier.size(28.dp))
                }
            }

            Spacer(Modifier.height(FinkiDimens.Space2))

            // Big Action Card: "Започни следење"
            Surface(
                onClick = onNavigateLive,
                shape = RoundedCornerShape(FinkiDimens.RadiusLg),
                color = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(FinkiDimens.Space5),
                    verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space4),
                ) {
                    Icon(
                        Icons.Rounded.Videocam,
                        contentDescription = null,
                        modifier = Modifier.size(40.dp),
                        tint = MaterialTheme.colorScheme.onPrimary,
                    )
                    Text("Започни следење", style = MaterialTheme.typography.headlineMedium)
                }
            }

            // Privacy Subtitle row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(FinkiDimens.Space2),
            ) {
                Icon(Icons.Rounded.Lock, contentDescription = null, tint = FinkiTheme.extra.link, modifier = Modifier.size(16.dp))
                Text("Сликата се обработува само на уредот", style = MaterialTheme.typography.bodySmall, color = FinkiTheme.extra.link)
            }

            Spacer(Modifier.height(FinkiDimens.Space2))

            Text("Последно следење", style = MaterialTheme.typography.titleLarge)

            InfoCard(
                status = ObservationStatus.NoConcern,
                title = "Вчера, 14:00 – 16:00",
                body = "Седи 1 ч 20 мин · Стои 25 мин · Лежи 15 мин",
                meta = "6 премини · видлив 96% од времето",
            )

            Spacer(Modifier.height(FinkiDimens.Space2))

            FinkiOutlinedButton(
                text = "Сите следења",
                onClick = onNavigateHistory,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}
