package com.example.ahorrosmart.repository

import com.example.ahorrosmart.data.AppDatabase
import com.example.ahorrosmart.data.entities.Compra
import com.example.ahorrosmart.data.entities.DetalleCompra
import com.example.ahorrosmart.data.entities.Transaccion

class CompraRepository(private val db: AppDatabase) {
    suspend fun insertCompra(compra: Compra): Long = db.compraDao().insert(compra)
    suspend fun updateCompra(compra: Compra) = db.compraDao().update(compra)

    // insert detalle and update compra total atomically from repository layer.
    // This method will compute detalle.total if it's zero or not provided.
    suspend fun insertDetalle(detalle: DetalleCompra): Long {
        // ensure total is calculated as precio * cantidad - descuento
        val computedTotal = detalle.precio * detalle.cantidad - detalle.descuento
        val detalleToInsert = if (detalle.total == 0.0) detalle.copy(total = computedTotal) else detalle

        val id = db.detalleDao().insert(detalleToInsert)
        // Recalculate total for the compra and update the Compra row
        val sum = db.detalleDao().sumTotalByCompra(detalleToInsert.idCompra) ?: 0.0
        val compra = db.compraDao().getById(detalleToInsert.idCompra)
        if (compra != null) {
            val updated = compra.copy(total = sum)
            db.compraDao().update(updated)
        }
        return id
    }

    // delete a detalle and recalculate the compra total
    suspend fun deleteDetalle(detalle: DetalleCompra) {
        db.detalleDao().delete(detalle)
        val sum = db.detalleDao().sumTotalByCompra(detalle.idCompra) ?: 0.0
        val compra = db.compraDao().getById(detalle.idCompra)
        if (compra != null) {
            val updated = compra.copy(total = sum)
            db.compraDao().update(updated)
        }
    }

    suspend fun getDetalles(compraId: Long) = db.detalleDao().getByCompra(compraId)
    suspend fun getCompras() = db.compraDao().getAll()
    suspend fun insertTransaccion(t: Transaccion) = db.transaccionDao().insert(t)
}
