package mk.ukim.finki.monitoring_app.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector

enum class ScreenRoute(val label: String, val icon: ImageVector) {
    Home("Почетна", Icons.Rounded.Home),
    History("Историја", Icons.Rounded.History),
    Profile("Профил", Icons.Rounded.Person),
}

@Composable
fun FinkiBottomBar(
    currentRoute: ScreenRoute,
    onRouteSelected: (ScreenRoute) -> Unit,
    modifier: Modifier = Modifier,
) {
    NavigationBar(modifier = modifier) {
        ScreenRoute.entries.forEach { route ->
            NavigationBarItem(
                selected = currentRoute == route,
                onClick = { onRouteSelected(route) },
                icon = { Icon(route.icon, contentDescription = route.label) },
                label = { Text(route.label) },
            )
        }
    }
}
