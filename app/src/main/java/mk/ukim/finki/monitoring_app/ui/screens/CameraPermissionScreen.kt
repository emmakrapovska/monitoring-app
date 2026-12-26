package mk.ukim.finki.monitoring_app.ui.screens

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
import androidx.compose.material.icons.rounded.Accessibility
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.ShowChart
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import mk.ukim.finki.blizu.core.designsystem.BlizuMark
import mk.ukim.finki.blizu.core.designsystem.FinkiDimens
import mk.ukim.finki.blizu.core.designsystem.FinkiFooter
import mk.ukim.finki.blizu.core.designsystem.FinkiOutlinedButton
import mk.ukim.finki.blizu.core.designsystem.FinkiPrimaryButton
import mk.ukim.finki.blizu.core.designsystem.FinkiTheme

@Composable
fun CameraPermissionScreen(
    onRequestPermission: () -> Unit,
    onSkip: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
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
                IconButton(onClick = onBack, modifier = Modifier.size(24.dp)) {
                    Icon(Icons.Rounded.ArrowBack, contentDescription = "Назад")
                }

                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    BlizuMark(Modifier.size(100.dp))
                }

                Text("Дозвола за камера", style = MaterialTheme.typography.headlineLarge)
                Text("За следење ни треба камера. Еве што правиме со неа:", style = MaterialTheme.typography.bodyMedium, color = FinkiTheme.extra.inkMuted)

                Spacer(Modifier.height(FinkiDimens.Space2))

                PermissionInfoRow(
                    icon = Icons.Rounded.Accessibility,
                    text = "Препознаваме дали стоите, седите или лежите."
                )
                PermissionInfoRow(
                    icon = Icons.Rounded.Lock,
                    text = "Сликата не се снима и не излегува од уредот."
                )
                PermissionInfoRow(
                    icon = Icons.Rounded.ShowChart,
                    text = "Се чуваат само резултатите и времињата."
                )
            }

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space3),
            ) {
                FinkiPrimaryButton(
                    text = "Дозволи камера",
                    onClick = onRequestPermission,
                    modifier = Modifier.fillMaxWidth(),
                )

                FinkiOutlinedButton(
                    text = "Не сега",
                    onClick = onSkip,
                    modifier = Modifier.fillMaxWidth(),
                )
                Spacer(Modifier.height(FinkiDimens.Space2))
            }
        }
    }
}

@Composable
private fun PermissionInfoRow(icon: ImageVector, text: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(FinkiDimens.Space4),
    ) {
        Surface(
            modifier = Modifier.size(40.dp),
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLow,
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(icon, contentDescription = null, tint = FinkiTheme.extra.link, modifier = Modifier.size(20.dp))
            }
        }
        Text(text, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
    }
}
