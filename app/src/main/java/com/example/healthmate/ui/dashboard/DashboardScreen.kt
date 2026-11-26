
package com.example.healthmate.ui.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.healthmate.viewmodel.HealthViewModel
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

// dashboard colours
private val teal = Color(0xFF008C8C)
private val lightBackground = Color(0xFFF5F7F7)
private val cardBackground = Color(0xFFE3E5F0)

// main dashboard screen
@Composable
fun DashboardScreen(
    onAddRecordClick: () -> Unit,
    onViewRecordsClick: () -> Unit,
    viewModel: HealthViewModel
) {

    // get today's date
    val today = LocalDate.now()

    val formattedDate = today.format(
        DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.ENGLISH)
    )

    // get health records from the database
    val records by viewModel.allRecords.collectAsState(
        initial = emptyList()
    )

    // get records saved for today
    val todayRecords = records.filter { record ->

        val recordDate = record.date.trim()

        // try to read the date in ISO format
        val isoDate = runCatching {
            LocalDate.parse(recordDate)
        }.getOrNull()

        // try to read the date in display format
        val displayDate = runCatching {
            LocalDate.parse(
                recordDate,
                DateTimeFormatter.ofPattern(
                    "dd MMMM yyyy",
                    Locale.ENGLISH
                )
            )
        }.getOrNull()

        // check whether the record belongs to today
        isoDate == today || displayDate == today
    }

    // calculate today's health totals
    val totalSteps = todayRecords.sumOf { it.steps }
    val totalCalories = todayRecords.sumOf { it.calories }
    val totalWater = todayRecords.sumOf { it.water }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(lightBackground)
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // app title
        Text(
            text = "HealthMate",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = teal
        )

        // greeting
        Text(
            text = "Welcome back!",
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold,
            color = teal
        )

        Spacer(modifier = Modifier.height(20.dp))

        // welcome message
        Text(
            text = "Welcome to HealthMate",
            fontSize = 16.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(12.dp))

        // today's date card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp),

            shape = RoundedCornerShape(18.dp),

            colors = CardDefaults.cardColors(
                containerColor = cardBackground
            ),

            elevation = CardDefaults.cardElevation(
                defaultElevation = 4.dp
            )
        ) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),

                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                Text(
                    text = "Today's Date",
                    fontSize = 14.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = formattedDate,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = teal
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // main daily health summary cards
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            // steps card
            Card(
                modifier = Modifier
                    .weight(1f)
                    .height(110.dp),

                shape = RoundedCornerShape(16.dp),

                colors = CardDefaults.cardColors(
                    containerColor = cardBackground
                )
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(10.dp),

                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {

                    Text(
                        text = "Steps",
                        fontSize = 14.sp,
                        color = Color.DarkGray
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = totalSteps.toString(),
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = teal
                    )
                }
            }

            // calories card
            Card(
                modifier = Modifier
                    .weight(1f)
                    .height(110.dp),

                shape = RoundedCornerShape(16.dp),

                colors = CardDefaults.cardColors(
                    containerColor = cardBackground
                )
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(10.dp),

                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {

                    Text(
                        text = "Calories",
                        fontSize = 14.sp,
                        color = Color.DarkGray
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = totalCalories.toString(),
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = teal
                    )
                }
            }

            // water card
            Card(
                modifier = Modifier
                    .weight(1f)
                    .height(110.dp),

                shape = RoundedCornerShape(16.dp),

                colors = CardDefaults.cardColors(
                    containerColor = cardBackground
                )
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(10.dp),

                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {

                    Text(
                        text = "Water",
                        fontSize = 14.sp,
                        color = Color.DarkGray
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = totalWater.toString(),
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = teal
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // add record screen button
        Button(
            onClick = onAddRecordClick,

            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),

            shape = RoundedCornerShape(12.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = teal
            )
        ) {

            Text(
                text = "+ Add Health Record",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // button for health records screen
        OutlinedButton(
            onClick = onViewRecordsClick,

            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),

            shape = RoundedCornerShape(12.dp)
        ) {

            Text(
                text = "View Health Records",
                fontSize = 16.sp,
                color = teal
            )
        }
    }
}
