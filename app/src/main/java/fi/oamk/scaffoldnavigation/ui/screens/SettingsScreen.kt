package fi.oamk.scaffoldnavigation.ui.screens

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.navigation.NavController
import fi.oamk.scaffoldnavigation.ui.components.ScreenTopBar

@Composable
fun SettingsScreen(navController: NavController) {
    Scaffold(
        // Displays ScreenTopBar component at top with title Settings and back arrow
        topBar = { ScreenTopBar("Settings", navController) },
    ) { innerPadding ->
        // Displays screen text and applies top bar padding to prevent content overlapping
        Text(text = "Settings Screen", modifier = Modifier.padding(innerPadding))
    }
}
