package com.example.controleinvestimentos.view

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import androidx.fragment.app.Fragment
import com.example.controleinvestimentos.R
import com.example.controleinvestimentos.contract.HomeContract
import com.example.controleinvestimentos.contract.TransactionContract
import com.example.controleinvestimentos.presentation.TransactionPresenter

class TransactionFragment : Fragment(), TransactionContract.view {

    private lateinit var presenter: TransactionContract.presenter
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_transaction, container, false)
        presenter = TransactionPresenter(this)

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val categorias = listOf("Ações", "FIIs", "Tesouro Direto")
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, categorias)
        val autoComplete = view.findViewById<AutoCompleteTextView>(R.id.autoCompleteCategoria)

        autoComplete.setAdapter(adapter)

        val itensPorCategoria = mapOf(
            "Ações" to listOf("PETR4", "VALE3", "ITUB4"),
            "FIIs" to listOf("HGLG11", "MXRF11", "XPML11"),
            "Tesouro Direto" to listOf("Tesouro Selic", "Tesouro IPCA", "Tesouro Prefixado")
        )

        val categoriaAuto = view.findViewById<AutoCompleteTextView>(R.id.autoCompleteCategoria)
        val itemAuto = view.findViewById<AutoCompleteTextView>(R.id.autoCompleteItem)

// Preenche categorias
        categoriaAuto.setAdapter(ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, categorias))

// Quando selecionar uma categoria, muda a lista de itens
        categoriaAuto.setOnItemClickListener { parent, _, position, _ ->
            val categoriaEscolhida = parent.getItemAtPosition(position).toString()
            val itens = itensPorCategoria[categoriaEscolhida] ?: emptyList()

            val adapterItens = ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, itens)
            itemAuto.setAdapter(adapterItens)

            // Limpa seleção anterior
            itemAuto.text.clear()
        }
    }
}