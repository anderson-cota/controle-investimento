package com.example.controleinvestimentos.model

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.controleinvestimentos.R

class InvestimentoAdapter(private val lista: List<Investimento>) :
    RecyclerView.Adapter<InvestimentoAdapter.InvestimentoViewHolder>() {

    class InvestimentoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ticker = itemView.findViewById<TextView>(R.id.txt_type_ativo)

        val quantity = itemView.findViewById<TextView>(R.id.txt_quantity)
        val priceTotal = itemView.findViewById<TextView>(R.id.txt_total_value)
        val pricePaid = itemView.findViewById<TextView>(R.id.txt_value_investment)
        val purchaseDateMillis = itemView.findViewById<TextView>(R.id.txt_date_investment)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): InvestimentoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_investment_home, parent, false)
        return InvestimentoViewHolder(view)
    }

    override fun onBindViewHolder(holder: InvestimentoViewHolder, position: Int) {
        val item = lista[position]
        holder.ticker.text = item.ticker
        holder.pricePaid.text = "R$ ${item.pricePaid}"
        holder.purchaseDateMillis.text = "${item.purchaseDateMillis}"
        holder.quantity.text = item.quantity.toString()
        holder.priceTotal.text = "Total: R$ ${item.priceTotal}"

    }

    override fun getItemCount() = lista.size
}