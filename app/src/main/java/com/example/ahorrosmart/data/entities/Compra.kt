package com.example.ahorrosmart.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "compras")
data class Compra(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val fecha: Long = System.currentTimeMillis(),
    val geolocalizacion: String? = null, // "lat,lon"
    val total: Double = 0.0,
    val local: String? = null
)
