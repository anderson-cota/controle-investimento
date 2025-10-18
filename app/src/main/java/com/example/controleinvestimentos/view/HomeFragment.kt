package com.example.controleinvestimentos.view

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.controleinvestimentos.R
import com.example.controleinvestimentos.contract.HomeContract
import com.example.controleinvestimentos.model.Investimento
import com.example.controleinvestimentos.model.InvestimentoAdapter
import com.example.controleinvestimentos.presentation.HomePresenter
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.components.Legend
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.utils.ColorTemplate

class HomeFragment : Fragment(), HomeContract.view {

    private lateinit var pieChart: PieChart
    private lateinit var presenter: HomeContract.presenter


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)
        presenter = HomePresenter(this)
        pieChart = view.findViewById(R.id.pieChart)


        setupPieChart()

        return view

    }
    private fun setupPieChart() {
        val entries = ArrayList<PieEntry>()
        entries.add(PieEntry(40f, "Ações"))
        entries.add(PieEntry(35f, "FIIs"))
        entries.add(PieEntry(25f, "Tesouro"))
        entries.add(PieEntry(25f, "Poupança"))


        val dataSet = PieDataSet(entries, "")
        dataSet.colors = ColorTemplate.MATERIAL_COLORS.toList()
        dataSet.valueTextSize = 14f
        dataSet.valueTextColor = Color.WHITE

        val data = PieData(dataSet)
        pieChart.data = data

        pieChart.description.isEnabled = false
        pieChart.isRotationEnabled = false
        pieChart.centerText = "Carteira"
        pieChart.setCenterTextColor(R.color.blue_700)
        pieChart.setCenterTextSize(20f)
        pieChart.animateY(1000)

        val legend = pieChart.legend
        legend.isWordWrapEnabled = true
        legend.textSize = 16f                  // tamanho da letra
        legend.textColor = Color.WHITE         // cor da letra
        legend.form = Legend.LegendForm.CIRCLE // formato do indicador
        legend.verticalAlignment = Legend.LegendVerticalAlignment.BOTTOM
        legend.horizontalAlignment = Legend.LegendHorizontalAlignment.CENTER
        legend.orientation = Legend.LegendOrientation.HORIZONTAL

        // Opcional: aumentar espaço inferior para a legenda
        pieChart.setExtraBottomOffset(5f)        // aumenta padding inferior


        pieChart.invalidate()
    }
}