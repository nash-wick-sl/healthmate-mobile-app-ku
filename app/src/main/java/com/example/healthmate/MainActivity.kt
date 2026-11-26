
package com.example.healthmate

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.compose.BackHandler
import androidx.compose.runtime.*
import androidx.lifecycle.ViewModelProvider
import com.example.healthmate.ui.addrecord.AddRecordScreen
import com.example.healthmate.ui.dashboard.DashboardScreen
import com.example.healthmate.ui.records.HealthRecordsScreen
import com.example.healthmate.ui.theme.HealthMateTheme
import com.example.healthmate.viewmodel.HealthViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // enable edge-to-edge display
        enableEdgeToEdge()

        // create the viewmodel for the application
        val healthViewModel =
            ViewModelProvider(this)[HealthViewModel::class.java]

        setContent {
            HealthMateTheme {

                // screen tracker
                var currentScreen by remember {
                    mutableStateOf("dashboard")
                }

                // go back to the dashboard when the back button is pressed
                BackHandler(
                    enabled = currentScreen != "dashboard"
                ) {
                    currentScreen = "dashboard"
                }

                // show the screen selected by the user
                when (currentScreen) {

                    // open the dashboard
                    "dashboard" -> {
                        DashboardScreen(
                            onAddRecordClick = {
                                currentScreen = "addrecord"
                            },
                            onViewRecordsClick = {
                                currentScreen = "records"
                            },
                            viewModel = healthViewModel
                        )
                    }

                    // open the add record screen
                    "addrecord" -> {
                        AddRecordScreen(
                            onBackClick = {
                                currentScreen = "dashboard"
                            },
                            viewModel = healthViewModel
                        )
                    }

                    // open the health records screen
                    "records" -> {
                        HealthRecordsScreen(
                            onBackClick = {
                                currentScreen = "dashboard"
                            },
                            viewModel = healthViewModel
                        )
                    }
                }
            }
        }
    }
}
