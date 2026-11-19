
package com.example.healthmate.ui.records

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class HealthRecord(
    val id: Int,
    val date: String,
    val steps: Int,
    val calories: Int,
    val water: Int
)

@Composable
fun HealthRecordsScreen(
    onBackClick: () -> Unit
) {

    // sample health records to display
    val records = remember {
        mutableStateListOf(
            HealthRecord(1, "8 November 2026", 100, 100, 100),
            HealthRecord(2, "8 November 2026", 100, 100, 100),
            HealthRecord(3, "8 November 2026", 100, 100, 100),
            HealthRecord(4, "8 November 2026", 100, 100, 100),
            HealthRecord(5, "8 November 2026", 100, 100, 100)
        )
    }

    // keep track of the search and dialog values
    var searchText by remember { mutableStateOf("") }

    var selectedRecord by remember {
        mutableStateOf<HealthRecord?>(null)
    }

    var showDeleteDialog by remember {
        mutableStateOf(false)
    }

    var showEditDialog by remember {
        mutableStateOf(false)
    }

    var editSteps by remember { mutableStateOf("") }
    var editCalories by remember { mutableStateOf("") }
    var editWater by remember { mutableStateOf("") }

    // filter records using the date entered in the search field
    val filteredRecords = records.filter {
        it.date.contains(searchText, ignoreCase = true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Health Records",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "View and manage your daily health records"
        )

        Spacer(modifier = Modifier.height(16.dp))

        // search for a record by date
        OutlinedTextField(
            value = searchText,
            onValueChange = {
                searchText = it
            },
            label = {
                Text("Search by date")
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        // display the records in a scrollable list
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(filteredRecords) { record ->

                // show the details of each record
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            text = record.date,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text("Steps: ${record.steps}")
                        Text("Calories: ${record.calories} kcal")
                        Text("Water: ${record.water} ml")

                        Spacer(modifier = Modifier.height(12.dp))

                        // edit or delete the selected record
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {

                            Button(
                                onClick = {
                                    selectedRecord = record
                                    editSteps = record.steps.toString()
                                    editCalories = record.calories.toString()
                                    editWater = record.water.toString()
                                    showEditDialog = true
                                }
                            ) {
                                Text("Edit")
                            }

                            OutlinedButton(
                                onClick = {
                                    selectedRecord = record
                                    showDeleteDialog = true
                                }
                            ) {
                                Text("Delete")
                            }
                        }
                    }
                }
            }

            // show a message if there are no matching records
            if (filteredRecords.isEmpty()) {
                item {
                    Text("No health records found.")
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // return to the dashboard
        OutlinedButton(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back to Dashboard")
        }
    }

    // show the edit record dialog
    if (showEditDialog && selectedRecord != null) {

        AlertDialog(
            onDismissRequest = {
                showEditDialog = false
            },
            title = {
                Text("Edit Health Record")
            },
            text = {
                Column {

                    OutlinedTextField(
                        value = editSteps,
                        onValueChange = {
                            editSteps = it
                        },
                        label = {
                            Text("Steps")
                        },
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = editCalories,
                        onValueChange = {
                            editCalories = it
                        },
                        label = {
                            Text("Calories")
                        },
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = editWater,
                        onValueChange = {
                            editWater = it
                        },
                        label = {
                            Text("Water (ml)")
                        },
                        singleLine = true
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {

                        // check that all entered values are valid numbers
                        val steps = editSteps.toIntOrNull()
                        val calories = editCalories.toIntOrNull()
                        val water = editWater.toIntOrNull()

                        if (
                            steps != null &&
                            calories != null &&
                            water != null &&
                            steps >= 0 &&
                            calories >= 0 &&
                            water >= 0
                        ) {

                            // update the selected record
                            val index = records.indexOfFirst {
                                it.id == selectedRecord!!.id
                            }

                            if (index != -1) {
                                records[index] = selectedRecord!!.copy(
                                    steps = steps,
                                    calories = calories,
                                    water = water
                                )
                            }

                            showEditDialog = false
                        }
                    }
                ) {
                    Text("Save")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showEditDialog = false
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }

    // ask for confirmation before deleting a record
    if (showDeleteDialog && selectedRecord != null) {

        AlertDialog(
            onDismissRequest = {
                showDeleteDialog = false
            },
            title = {
                Text("Delete Record")
            },
            text = {
                Text("Are you sure you want to delete this health record?")
            },
            confirmButton = {
                TextButton(
                    onClick = {

                        // remove the selected record from the list
                        records.removeAll {
                            it.id == selectedRecord!!.id
                        }

                        showDeleteDialog = false
                    }
                ) {
                    Text("Delete")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDeleteDialog = false
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }
}
