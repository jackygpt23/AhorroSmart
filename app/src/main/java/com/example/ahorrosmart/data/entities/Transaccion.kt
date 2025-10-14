package com.example.ahorrosmart.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transacciones")
data class Transaccion(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val fecha: Long = System.currentTimeMillis(),
    val nombre: String,
    val precio: Double,
    val tipo: String // "ingreso" o "egreso"
)
