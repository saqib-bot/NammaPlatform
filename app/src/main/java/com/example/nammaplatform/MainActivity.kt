package com.example.nammaplatform

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.example.nammaplatform.screens.*
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            val navController = rememberNavController()

            Scaffold(

                bottomBar = {

                    NavigationBar(
                        containerColor = Color(0xFF1565C0)
                    ) {

                        val items = listOf(
                            "home",
                            "announcement",
                            "about"
                        )

                        items.forEach { screen ->

                            NavigationBarItem(

                                selected = false,

                                onClick = {

                                    navController.navigate(screen) {

                                        popUpTo(
                                            navController.graph.findStartDestination().id
                                        ) {
                                            saveState = true
                                        }

                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },

                                label = {

                                    Text(
                                        when (screen) {
                                            "home" -> "Home"
                                            "announcement" -> "Alerts"
                                            else -> "About"
                                        }
                                    )
                                },

                                icon = {

                                    Text(
                                        when (screen) {
                                            "home" -> "🏠"
                                            "announcement" -> "🔊"
                                            else -> "ℹ"
                                        }
                                    )
                                }
                            )
                        }
                    }
                }
            ) { paddingValues ->

                NavHost(
                    navController = navController,
                    startDestination = "splash",
                    modifier = Modifier
                        .padding(paddingValues)
                ) {

                    composable("splash") {
                        SplashScreen(navController)
                    }

                    composable("home") {
                        HomeScreen()
                    }

                    composable("announcement") {
                        AnnouncementScreen()
                    }

                    composable("about") {
                        AboutScreen()
                    }
                }
            }
        }
    }
}