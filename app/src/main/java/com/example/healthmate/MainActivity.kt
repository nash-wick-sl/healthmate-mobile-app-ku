
package com.example.healthmate

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.compose.BackHandler
import androidx.compose.runtime.*
import com.example.healthmate.ui.addrecord.AddRecordScreen
import com.example.healthmate.ui.dashboard.DashboardScreen
import com.example.healthmate.ui.records.HealthRecordsScreen
import com.example.healthmate.ui.theme.HealthMateTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // fullscrnen
        enableEdgeToEdge()

        setContent {
            HealthMateTheme {

                // screen tracker
                var currentScreen by remember {
                    mutableStateOf("dashboard")
                }

                // go back to the dashboard when buttons pressed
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
                            }
                        )
                    }

                    // open the add record screen
                    "addrecord" -> {
                        AddRecordScreen(
                            onBackClick = {
                                currentScreen = "dashboard"
                            }
                        )
                    }

                    // open the health records screen
                    "records" -> {
                        HealthRecordsScreen(
                            onBackClick = {
                                currentScreen = "dashboard"
                            }
                        )
                    }
                }
            }
        }
    }
}
