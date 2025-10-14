package com.example.ahorrosmart.data.dao

import androidx.room.*
import com.example.ahorrosmart.data.entities.DetalleCompra

@Dao
interface DetalleDao {
    @Insert suspend fun insert(detalle: DetalleCompra): Long
    @Update suspend fun update(detalle: DetalleCompra)
    @Delete suspend fun delete(detalle: DetalleCompra)

    // List all details for a given compra id
    @Query("SELECT * FROM detalle_compra WHERE id_compra = :compraId") suspend fun getByCompra(compraId: Long): List<DetalleCompra>

    // Sum total of a compra
    @Query("SELECT SUM(total) FROM detalle_compra WHERE id_compra = :compraId") suspend fun sumTotalByCompra(compraId: Long): Double?
}
