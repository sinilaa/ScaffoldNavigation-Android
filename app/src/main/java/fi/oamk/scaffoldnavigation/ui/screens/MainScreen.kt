package fi.oamk.scaffoldnavigation.ui.screens

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.navigation.NavController
import fi.oamk.scaffoldnavigation.ui.components.MainTopAppBar

@Composable
fun MainScreen(navController: NavController) {
    Scaffold(
        // Displays MainTopAppBar component at top with app title and action menu
        topBar = { MainTopAppBar("My app", navController) },
    ) { innerPadding ->
        // Displays home screen text and applies top bar padding to keep layout aligned
        Text(text = "Home Screen", modifier = Modifier.padding(innerPadding))
    }
}
