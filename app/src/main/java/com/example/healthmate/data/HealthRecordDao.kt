
package com.example.healthmate.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

// define the database operations
@Dao
interface HealthRecordDao {

    // add a new health record
    @Insert
    suspend fun insertRecord(record: HealthRecordEntity)

    // get all health records
    @Query("SELECT * FROM health_records ORDER BY date DESC")
    fun getAllRecords(): Flow<List<HealthRecordEntity>>

    // update an existing health record
    @Update
    suspend fun updateRecord(record: HealthRecordEntity)

    // delete a health record
    @Delete
    suspend fun deleteRecord(record: HealthRecordEntity)

    // get records for a particular date
    @Query("SELECT * FROM health_records WHERE date = :recordDate")
    fun getRecordsByDate(recordDate: String): Flow<List<HealthRecordEntity>>
}
