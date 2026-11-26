
package com.example.healthmate.repository

import com.example.healthmate.data.HealthRecordDao
import com.example.healthmate.data.HealthRecordEntity
import kotlinx.coroutines.flow.Flow

// handle communication with the database
class HealthRepository(private val healthRecordDao: HealthRecordDao) {

    // get all health records
    val allRecords: Flow<List<HealthRecordEntity>> =
        healthRecordDao.getAllRecords()

    // get records for a particular date
    fun getRecordsByDate(date: String): Flow<List<HealthRecordEntity>> {
        return healthRecordDao.getRecordsByDate(date)
    }

    // add a new health record
    suspend fun insertRecord(record: HealthRecordEntity) {
        healthRecordDao.insertRecord(record)
    }

    // update an existing health record
    suspend fun updateRecord(record: HealthRecordEntity) {
        healthRecordDao.updateRecord(record)
    }

    // delete a health record
    suspend fun deleteRecord(record: HealthRecordEntity) {
        healthRecordDao.deleteRecord(record)
    }
}
