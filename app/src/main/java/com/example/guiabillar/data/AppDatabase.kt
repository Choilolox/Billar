package com.example.guiabillar.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.guiabillar.data.ReglaDao
import com.example.guiabillar.data.ReglaEntity

@Database(entities = [ReglaEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun reglaDao(): ReglaDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "guiabillar_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
