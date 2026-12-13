package fi.oamk.scaffoldnavigation.ui.components

import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.runtime.*
import androidx.navigation.NavController

// OptIn is required because Material3 TopAppBar API is marked as experimental
@OptIn(ExperimentalMaterial3Api::class)
// This composable creates the main top bar with title, menu button, and dropdown options
@Composable
fun MainTopAppBar(title: String, navController: NavController) {
    // State variable to track whether the dropdown menu is visible or hidden
    var expanded by remember { mutableStateOf(false) }

    // TopAppBar creates the top bar container
    TopAppBar(
        // Defines color styling for the container and title text from theme
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.primary,
        ),
        // Displays the screen title text
        title = {
            Text(text = title)
        },
        // Navigation icon button positioned on the left side of top bar
        navigationIcon = {
            IconButton(onClick = { /* do something */ }) {
                Icon(
                    imageVector = Icons.Filled.Menu,
                    contentDescription = "Open menu"
                )
            }
        },
        // Actions container positioned on the right side of top bar
        actions = {
            // Three-dot icon button that toggles dropdown menu open and closed state
            IconButton(onClick = { expanded = !expanded }) {
                Icon(
                    imageVector = Icons.Filled.MoreVert,
                    contentDescription = "Open submenu"
                )
            }
            // Dropdown menu that opens when expanded state is true
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                // Menu item that navigates user to Info screen
                DropdownMenuItem(
                    text = { Text("Info") },
                    onClick = { navController.navigate("info") }
                )
                // Menu item that navigates user to Settings screen
                DropdownMenuItem(
                    text = { Text("Settings") },
                    onClick = { navController.navigate("settings") }
                )
            }
        },
    )
}
