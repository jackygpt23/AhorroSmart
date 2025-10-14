package com.example.ahorrosmart.data.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "detalle_compra",
    foreignKeys = [ForeignKey(entity = Compra::class,
        parentColumns = ["id"], childColumns = ["id_compra"], onDelete = ForeignKey.CASCADE)]
)
data class DetalleCompra(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "id_compra") val idCompra: Long,
    val nombre: String,
    val precio: Double = 0.0,
    val cantidad: Int = 1,
    val descuento: Double = 0.0,
    val total: Double = 0.0
)
