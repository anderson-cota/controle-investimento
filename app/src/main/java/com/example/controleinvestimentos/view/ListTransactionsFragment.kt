package com.example.controleinvestimentos.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.controleinvestimentos.R
import com.example.controleinvestimentos.contract.HomeContract
import com.example.controleinvestimentos.contract.ListTrasactionsContract
import com.example.controleinvestimentos.model.Investimento
import com.example.controleinvestimentos.model.InvestimentoAdapter
import com.example.controleinvestimentos.presentation.ListTrasactionsPresenter

class ListTransactionsFragment : Fragment(), ListTrasactionsContract.view {

    private lateinit var recyclerView: RecyclerView
    private lateinit var presenter: ListTrasactionsContract.presenter
    private lateinit var adapter: InvestimentoAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {

        val view = inflater.inflate(R.layout.fragment_list_transactions, container, false)

        presenter = ListTrasactionsPresenter(this)

        recyclerView = view.findViewById(R.id.rv_main)
        recyclerView.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)

        // 🔹 Lista mockada
        val listaFake = listOf(
            Investimento("Ação","PETR4",  10, 27.50, "12/08/2024"),
            Investimento("FII", "MXRF11", 50, 10.20, "20/07/2024"),
            Investimento("Tesouro","Tesouro Selic 2029",  1, 1100.00, "01/01/2024"),
            Investimento("Ação","PETR4",  10, 27.50, "12/08/2024"),
            Investimento("FII", "MXRF11", 50, 10.20, "20/07/2024"),
            Investimento("Tesouro","Tesouro Selic 2029",  1, 1100.00, "01/01/2024"),
            Investimento("Ação","PETR4",  10, 27.50, "12/08/2024"),
            Investimento("FII", "MXRF11", 50, 10.20, "20/07/2024"),
            Investimento("Tesouro","Tesouro",  1, 1100.00, "01/01/2024")
        )

        adapter = InvestimentoAdapter(listaFake)
        recyclerView.adapter = adapter

        return view
    }
}