package com.bahri48.komputerroomdb.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [Komputer::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun komputerDao(): KomputerDao

    companion object {

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {

            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "lab_db"
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }
}