package com.golnegari.footballplayer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.*
import com.golnegari.footballplayer.features.followed_players.FollowedPlayersScreen
import com.golnegari.footballplayer.features.player_list.PlayerListScreen
import com.golnegari.footballplayer.ui.theme.FootbalPlayerTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FootbalPlayerTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val items = listOf(
        BottomNavItem.PlayerList,
        BottomNavItem.FollowedPlayers
    )
    Scaffold(
        bottomBar = {
            NavigationBar {
                val  currentDestination = navController.currentBackStackEntryAsState().value?.destination?.route
                items.forEach { item ->
                    NavigationBarItem(
                        selected = currentDestination == item.route,
                        onClick = {
                            // Avoid multiple copies of the same destination
                            if (currentDestination != item.route) {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.startDestinationId) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        },
                        icon = {}, // Add icons here if desired
                        label = { Text(item.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = BottomNavItem.PlayerList.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(BottomNavItem.PlayerList.route) { PlayerListScreen() }
            composable(BottomNavItem.FollowedPlayers.route) { FollowedPlayersScreen()}
        }
    }
}

// Define your navigation items
sealed class BottomNavItem(val route: String, val label: String) {
    object PlayerList : BottomNavItem("playerList", "Player List")
    object FollowedPlayers : BottomNavItem("followedPlayers", "Followed Players")
}
