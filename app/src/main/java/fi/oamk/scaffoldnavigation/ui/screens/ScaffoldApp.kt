package fi.oamk.scaffoldnavigation.ui.screens

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

// Main composable that manages navigation flow between all app screens
@Composable
fun ScaffoldApp() {
    // Creates and remembers NavController object that handles screen transitions and backstack
    val navController = rememberNavController()

    // NavHost container links route names to composables and starts at home screen
    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        // Maps route home to MainScreen composable
        composable(route = "home") { MainScreen(navController) }

        // Maps route info to InfoScreen composable
        composable(route = "info") { InfoScreen(navController) }

        // Maps route settings to SettingsScreen composable
        composable(route = "settings") { SettingsScreen(navController) }
    }
}
