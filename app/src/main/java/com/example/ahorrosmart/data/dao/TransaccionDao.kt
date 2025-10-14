package com.example.ahorrosmart.data.dao

import androidx.room.*
import com.example.ahorrosmart.data.entities.Transaccion

@Dao
interface TransaccionDao {
    @Insert suspend fun insert(trans: Transaccion): Long
    @Query("SELECT * FROM transacciones ORDER BY fecha DESC") suspend fun getAll(): List<Transaccion>
}
