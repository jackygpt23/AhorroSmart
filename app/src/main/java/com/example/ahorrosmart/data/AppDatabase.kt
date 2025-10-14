package com.example.ahorrosmart.data

// Importaciones correctas para Room:
// DAOs (Interfaces de Acceso a Datos)
// Entidades (Tablas de la base de datos)
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.ahorrosmart.data.dao.CompraDao
import com.example.ahorrosmart.data.dao.DetalleDao
import com.example.ahorrosmart.data.dao.TransaccionDao
import com.example.ahorrosmart.data.entities.Compra
import com.example.ahorrosmart.data.entities.DetalleCompra
import com.example.ahorrosmart.data.entities.Transaccion

@Database(
    entities = [
        Compra::class,
        DetalleCompra::class,
        Transaccion::class
    ],
    version = 1,
    exportSchema = false // Buena práctica: añade esto para desactivar la exportación del esquema si no lo necesitas.
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun compraDao(): CompraDao
    abstract fun detalleDao(): DetalleDao
    abstract fun transaccionDao(): TransaccionDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            // El bloque synchronized previene que múltiples hilos creen instancias diferentes.
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "ahorrosmart.db"
                )
                    // Permite que Room recree las tablas si se actualiza la versión sin una migración.
                    .fallbackToDestructiveMigration()
                    .build() // Esta función .build() es parte de Room y no necesita una importación especial.
                INSTANCE = instance
                // Devolvemos la instancia.
                instance
            }
        }
    }
}


