package com.example.monitoreoagricola.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cultivos")
data class CultivoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nombre: String,
    val ubicacion: String
)

@Entity(tableName = "plagas")
data class PlagaEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nombre: String,
    val cultivo: String
)

@Entity(tableName = "enfermedades")
data class EnfermedadEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nombre: String,
    val cultivo: String
)

@Entity(tableName = "monitoreos")
data class MonitoreoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val cultivo: String,
    val observacion: String,
    val fecha: Long = System.currentTimeMillis()
)
