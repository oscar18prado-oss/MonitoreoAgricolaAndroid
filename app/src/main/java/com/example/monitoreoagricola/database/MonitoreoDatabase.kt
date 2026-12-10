
package com.example.monitoreoagricola.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        CultivoEntity::class,
        PlagaEntity::class,
        EnfermedadEntity::class,
        MonitoreoEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class MonitoreoDatabase : RoomDatabase() {

    abstract fun monitoreoDao(): MonitoreoDao

    companion object {

        @Volatile
        private var INSTANCE: MonitoreoDatabase? = null

        fun obtenerInstancia(
            context: Context
        ): MonitoreoDatabase {

            return INSTANCE ?: synchronized(this) {

                val instancia = Room.databaseBuilder(
                    context.applicationContext,
                    MonitoreoDatabase::class.java,
                    "monitoreo_agricola_db"
                ).build()

                INSTANCE = instancia
                instancia
            }
        }
    }
}
