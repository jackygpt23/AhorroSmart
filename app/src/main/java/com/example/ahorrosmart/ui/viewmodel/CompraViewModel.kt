package com.example.ahorrosmart.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.ahorrosmart.data.AppDatabase
import com.example.ahorrosmart.data.entities.Compra
import com.example.ahorrosmart.data.entities.DetalleCompra
import com.example.ahorrosmart.repository.CompraRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class CompraViewModel(application: Application): AndroidViewModel(application) {
    private val repo = CompraRepository(AppDatabase.getInstance(application))

    fun guardarCompraYDetalles(compra: Compra, detalles: List<DetalleCompra>, onComplete: (Long)->Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            val id = repo.insertCompra(compra.copy(total = detalles.sumOf { it.total }))
            detalles.forEach { repo.insertDetalle(it.copy(idCompra = id)) }
            onComplete(id)
        }
    }
}
