package com.example.guiabillar.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ReglaDao {
    @Query("SELECT * FROM reglas")
    fun getAllReglas(): Flow<List<ReglaEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(reglas: List<ReglaEntity>)
}
