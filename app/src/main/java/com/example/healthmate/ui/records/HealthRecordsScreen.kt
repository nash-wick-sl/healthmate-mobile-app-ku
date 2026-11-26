
package com.example.healthmate.ui.records

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.healthmate.data.HealthRecordEntity
import com.example.healthmate.viewmodel.HealthViewModel
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@Composable
fun HealthRecordsScreen(
    onBackClick: () -> Unit,
    viewModel: HealthViewModel
) {

    // get all records from the database
    val records by viewModel.allRecords.collectAsStateWithLifecycle(
        initialValue = emptyList()
    )

    // keep track of the search and dialog values
    var searchText by remember { mutableStateOf("") }

    var selectedRecord by remember {
        mutableStateOf<HealthRecordEntity?>(null)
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
    var editError by remember { mutableStateOf("") }

    // convert the database date into a readable date
    val displayFormatter = DateTimeFormatter.ofPattern("dd MMMM yyyy")

    // filter records using the date entered in the search field
    val filteredRecords = records.filter { record ->
        try {
            LocalDate.parse(record.date).format(displayFormatter)
                .contains(searchText, ignoreCase = true)
        } catch (e: Exception) {
            record.date.contains(searchText, ignoreCase = true)
        }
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

        // display records from the database
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(filteredRecords, key = { it.id }) { record ->

                // show the details of each record
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        val formattedDate = try {
                            LocalDate.parse(record.date)
                                .format(displayFormatter)
                        } catch (e: Exception) {
                            record.date
                        }

                        Text(
                            text = formattedDate,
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
                                    editError = ""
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
                            editError = ""
                        },
                        label = {
                            Text("Steps")
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        ),
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = editCalories,
                        onValueChange = {
                            editCalories = it
                            editError = ""
                        },
                        label = {
                            Text("Calories")
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        ),
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = editWater,
                        onValueChange = {
                            editWater = it
                            editError = ""
                        },
                        label = {
                            Text("Water (ml)")
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        ),
                        singleLine = true
                    )

                    if (editError.isNotEmpty()) {
                        Text(
                            text = editError,
                            color = Color.Red
                        )
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {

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

                            // update the selected database record
                            val updatedRecord = selectedRecord!!.copy(
                                steps = steps,
                                calories = calories,
                                water = water
                            )

                            viewModel.updateRecord(updatedRecord)

                            showEditDialog = false

                        } else {
                            editError = "Please enter valid positive numbers."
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

                        // delete the selected database record
                        viewModel.deleteRecord(selectedRecord!!)

                        showDeleteDialog = false
                        selectedRecord = null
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
