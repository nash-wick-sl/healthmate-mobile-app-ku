
package com.example.healthmate.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.healthmate.data.HealthDatabase
import com.example.healthmate.data.HealthRecordEntity
import com.example.healthmate.repository.HealthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

// handle health record operations for the application
class HealthViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: HealthRepository

    // provide all health records to the screens
    val allRecords: Flow<List<HealthRecordEntity>>

    init {
        val dao = HealthDatabase.getDatabase(application).healthRecordDao()

        repository = HealthRepository(dao)

        allRecords = repository.allRecords
    }

    // add a new health record
    fun insertRecord(record: HealthRecordEntity) {
        viewModelScope.launch {
            repository.insertRecord(record)
        }
    }

    // update an existing health record
    fun updateRecord(record: HealthRecordEntity) {
        viewModelScope.launch {
            repository.updateRecord(record)
        }
    }

    // delete a health record
    fun deleteRecord(record: HealthRecordEntity) {
        viewModelScope.launch {
            repository.deleteRecord(record)
        }
    }

    // search records by date
    fun getRecordsByDate(date: String): Flow<List<HealthRecordEntity>> {
        return repository.getRecordsByDate(date)
    }
}
