package com.example.ahorrosmart.data.dao

import androidx.room.*
import com.example.ahorrosmart.data.entities.Compra

@Dao
interface CompraDao {
    @Insert suspend fun insert(compra: Compra): Long
    @Update suspend fun update(compra: Compra)
    @Query("SELECT * FROM compras ORDER BY fecha DESC") suspend fun getAll(): List<Compra>
    @Query("SELECT * FROM compras WHERE id = :id") suspend fun getById(id: Long): Compra?
}
