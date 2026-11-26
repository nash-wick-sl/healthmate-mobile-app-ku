
package com.example.healthmate.ui.addrecord

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.healthmate.data.HealthRecordEntity
import com.example.healthmate.viewmodel.HealthViewModel
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException

@Composable
fun AddRecordScreen(
    onBackClick: () -> Unit,
    viewModel: HealthViewModel
) {
    val teal = Color(0xFF008C8C)
    val lightBackground = Color(0xFFF5F7F7)
    val cardBackground = Color.White

    // get today's date
    var date by remember {
        mutableStateOf(
            LocalDate.now().format(
                DateTimeFormatter.ofPattern("dd MMMM yyyy")
            )
        )
    }

    // values entered by the user
    var steps by remember { mutableStateOf("") }
    var calories by remember { mutableStateOf("") }
    var water by remember { mutableStateOf("") }

    // messages shown after clicking the save button
    var errorMessage by remember { mutableStateOf("") }
    var successMessage by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(lightBackground)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        // screen heading
        Text(
            text = "Add Health Record",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Enter your daily health information below.",
            fontSize = 14.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(24.dp))

        // health record form
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = cardBackground
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                // date field
                Text(
                    text = "Date",
                    fontWeight = FontWeight.Medium
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = date,
                    onValueChange = {
                        date = it
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(16.dp))

                // steps field
                Text(
                    text = "Steps",
                    fontWeight = FontWeight.Medium
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = steps,
                    onValueChange = {
                        steps = it
                    },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text("Enter number of steps")
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(16.dp))

                // calories field
                Text(
                    text = "Calories Burned",
                    fontWeight = FontWeight.Medium
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = calories,
                    onValueChange = {
                        calories = it
                    },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text("Enter calories burned")
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(16.dp))

                // water intake field
                Text(
                    text = "Water Intake (ml)",
                    fontWeight = FontWeight.Medium
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = water,
                    onValueChange = {
                        water = it
                    },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text("Enter water intake")
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(24.dp))

                // validate and save the health record
                Button(
                    onClick = {

                        if (
                            date.isBlank() ||
                            steps.isBlank() ||
                            calories.isBlank() ||
                            water.isBlank()
                        ) {
                            errorMessage = "Please fill in all fields."
                            successMessage = ""

                        } else if (
                            (steps.toIntOrNull() ?: -1) < 0 ||
                            (calories.toIntOrNull() ?: -1) < 0 ||
                            (water.toIntOrNull() ?: -1) < 0
                        ) {
                            errorMessage = "Please enter valid positive numbers."
                            successMessage = ""

                        } else {

                            try {
                                // convert the date into database format
                                val displayFormatter =
                                    DateTimeFormatter.ofPattern("dd MMMM yyyy")

                                val recordDate = LocalDate.parse(
                                    date.trim(),
                                    displayFormatter
                                ).toString()

                                // create a new health record
                                val newRecord = HealthRecordEntity(
                                    date = recordDate,
                                    steps = steps.toInt(),
                                    calories = calories.toInt(),
                                    water = water.toInt()
                                )

                                // save the record through the viewmodel
                                viewModel.insertRecord(newRecord)

                                errorMessage = ""
                                successMessage = "Record saved successfully!"

                                // clear the number fields after saving
                                steps = ""
                                calories = ""
                                water = ""

                            } catch (e: DateTimeParseException) {
                                errorMessage = "Please enter a valid date (e.g. 26 November 2026)."
                                successMessage = ""
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = teal
                    ),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = "Save Record",
                        fontSize = 16.sp
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // show an error or success message
                if (errorMessage.isNotEmpty()) {
                    Text(
                        text = errorMessage,
                        color = Color.Red,
                        fontSize = 13.sp
                    )
                }

                if (successMessage.isNotEmpty()) {
                    Text(
                        text = successMessage,
                        color = teal,
                        fontSize = 13.sp
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // back button to dashboard
                OutlinedButton(
                    onClick = onBackClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = "Back to Dashboard",
                        fontSize = 16.sp,
                        color = teal
                    )
                }
            }
        }
    }
}
