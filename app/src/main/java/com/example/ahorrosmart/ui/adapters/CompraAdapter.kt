package com.example.ahorrosmart.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.ahorrosmart.R
import com.example.ahorrosmart.data.entities.Compra
import java.text.DateFormat
import java.util.*

class CompraAdapter(
    private var items: List<Compra> = emptyList(),
    private val onClick: ((Compra) -> Unit)? = null
) : RecyclerView.Adapter<CompraAdapter.ViewHolder>() {

    fun setItems(newItems: List<Compra>) {
        items = newItems
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        // Try to inflate a layout named item_compra if exists, otherwise a simple fallback layout
        val inflater = LayoutInflater.from(parent.context)
        val layoutId = try {
            val res = parent.context.resources.getIdentifier("item_compra", "layout", parent.context.packageName)
            if (res != 0) res else R.layout.item_compra_fallback
        } catch (e: Exception) {
            R.layout.item_compra_fallback
        }
        val view = inflater.inflate(layoutId, parent, false)
        return ViewHolder(view, onClick)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    class ViewHolder(itemView: View, private val onClick: ((Compra) -> Unit)?) : RecyclerView.ViewHolder(itemView) {
        private val tvLocal: TextView? = itemView.findViewById(R.id.tvLocal)
        private val tvFecha: TextView? = itemView.findViewById(R.id.tvFecha)
        private val tvTotal: TextView? = itemView.findViewById(R.id.tvTotal)

        fun bind(c: Compra) {
            tvLocal?.text = c.local ?: "-"
            // Format fecha (Long millis) to readable date
            val df = DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.SHORT, Locale.getDefault())
            tvFecha?.text = df.format(Date(c.fecha))
            tvTotal?.text = String.format(Locale.getDefault(), "%.2f", c.total)

            itemView.setOnClickListener { onClick?.invoke(c) }
        }
    }
}
