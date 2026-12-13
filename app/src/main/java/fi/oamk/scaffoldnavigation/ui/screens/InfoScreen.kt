package fi.oamk.scaffoldnavigation.ui.screens

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.navigation.NavController
import fi.oamk.scaffoldnavigation.ui.components.ScreenTopBar

@Composable
fun InfoScreen(navController: NavController) {
    Scaffold(
        // Displays ScreenTopBar component at the top with title Info and back arrow
        topBar = { ScreenTopBar("Info", navController) },
    ) { innerPadding ->
        // Displays screen text and applies top bar padding to prevent overlapping content
        Text(text = "Info Screen", modifier = Modifier.padding(innerPadding))
    }
}
