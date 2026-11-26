
package com.example.healthmate.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// define the healthmate database
@Database(
    entities = [HealthRecordEntity::class],
    version = 1,
    exportSchema = false
)
abstract class HealthDatabase : RoomDatabase() {

    // connect the database to the dao
    abstract fun healthRecordDao(): HealthRecordDao

    companion object {

        // keep one database instance for the application
        @Volatile
        private var INSTANCE: HealthDatabase? = null

        // create or return the database
        fun getDatabase(context: Context): HealthDatabase {

            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    HealthDatabase::class.java,
                    "healthmate_database"
                ).build()

                INSTANCE = instance

                instance
            }
        }
    }
}
