package com.example.controleinvestimentos.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.controleinvestimentos.R
import com.example.controleinvestimentos.contract.ListTrasactionsContract
import com.example.controleinvestimentos.contract.MyInvestimentsContract
import com.example.controleinvestimentos.presentation.MyInvestimentsPresenter

class MyInvestimentsFragment : Fragment(), MyInvestimentsContract.view {
    private lateinit var presenter: MyInvestimentsContract.presenter
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_my_investments, container, false)
        presenter = MyInvestimentsPresenter(this)
    }
}