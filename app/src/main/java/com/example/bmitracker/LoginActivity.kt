package com.example.bmitracker

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        initChart()
    }

    private fun initChart() {
        val barChart = findViewById<BarChart>(R.id.barChart)

        val values = listOf(150f, 200f, 50f, 100f, 250f, 80f, 300f)
        val entries = values.mapIndexed { i, v -> BarEntry(i.toFloat(), v) }

        val barDataSet = BarDataSet(entries, "Statistics").apply {
            // R.id ki jagah R.color istemal karein
            val colorList = listOf(
                ContextCompat.getColor(this@LoginActivity, R.color.chartOrange),
                ContextCompat.getColor(this@LoginActivity, R.color.chartPink),
                ContextCompat.getColor(this@LoginActivity, R.color.chartCyan)
            )
            colors = colorList
            setDrawValues(false)
        }

        val data = BarData(barDataSet).apply {
            barWidth = 0.5f
        }

        barChart.data = data
        barChart.invalidate()
    }
}