
package com.example.healthmate.data

import androidx.room.Entity
import androidx.room.PrimaryKey

// define the health records table
@Entity(tableName = "health_records")
data class HealthRecordEntity(

    // unique id for each health record
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    // date of the health record
    val date: String,

    // daily health information
    val steps: Int,
    val calories: Int,
    val water: Int
)
