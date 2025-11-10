package com.afrodita.examenu2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.examenu2.data.ThemePreferenceManager
import com.example.examenu2.ui.dashboard.DashboardScreen
import com.example.examenu2.ui.settings.SettingsScreen
import com.example.examenu2.ui.theme.ExamenU2Theme
import com.example.examenu2.ui.user.UserScreen
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var themeManager: ThemePreferenceManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val isDarkTheme by themeManager.themeFlow.collectAsState(initial = false)

            ExamenU2Theme(darkTheme = isDarkTheme) {
                val navController = rememberNavController()

                Scaffold { padding ->
                    NavHost(
                        navController = navController,
                        startDestination = "dashboard",
                        modifier = Modifier.padding(padding)
                    ) {
                        composable("dashboard") {
                            DashboardScreen(onNavigate = { route -> navController.navigate(route) })
                        }
                        composable("settings") {
                            SettingsScreen()
                        }
                        composable("user") {
                            UserScreen()
                        }
                    }
                }
            }
        }
    }
}