
package com.example.monitoreoagricola.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface MonitoreoDao {

    // CULTIVOS
    @Insert
    suspend fun insertarCultivo(cultivo: CultivoEntity)

    @Query("SELECT * FROM cultivos ORDER BY id DESC")
    suspend fun obtenerCultivos(): List<CultivoEntity>

    // PLAGAS
    @Insert
    suspend fun insertarPlaga(plaga: PlagaEntity)

    @Query("SELECT * FROM plagas ORDER BY id DESC")
    suspend fun obtenerPlagas(): List<PlagaEntity>

    // ENFERMEDADES
    @Insert
    suspend fun insertarEnfermedad(
        enfermedad: EnfermedadEntity
    )

    @Query("SELECT * FROM enfermedades ORDER BY id DESC")
    suspend fun obtenerEnfermedades(): List<EnfermedadEntity>

    // MONITOREOS
    @Insert
    suspend fun insertarMonitoreo(
        monitoreo: MonitoreoEntity
    )

    @Query("SELECT * FROM monitoreos ORDER BY id DESC")
    suspend fun obtenerMonitoreos(): List<MonitoreoEntity>
}
