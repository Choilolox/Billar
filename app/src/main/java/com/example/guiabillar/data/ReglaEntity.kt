package com.example.guiabillar.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reglas")
data class ReglaEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val titulo: String,
    val descripcion: String,
    val modalidad: String,
    val dificultad: String,
    val bolas: Int,
    val reglasDetalladas: String
)
