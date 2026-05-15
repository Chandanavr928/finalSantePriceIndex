package com.example.santepriceindex


import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfitCalActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profit_calc)

        val etMandi     = findViewById<EditText>(R.id.etMandiPrice)
        val etTransport = findViewById<EditText>(R.id.etTransport)
        val etProfit    = findViewById<EditText>(R.id.etProfitPct)
        val btnCalc     = findViewById<Button>(R.id.btnCalc)
        val tvResult    = findViewById<TextView>(R.id.tvResult)

        btnCalc.setOnClickListener {
            val mandi     = etMandi.text.toString().toDoubleOrNull() ?: 0.0
            val transport = etTransport.text.toString().toDoubleOrNull() ?: 0.0
            val profitPct = etProfit.text.toString().toDoubleOrNull() ?: 0.0

            val sellingPrice = mandi + transport + (mandi * profitPct / 100)
            val netProfit    = sellingPrice - mandi - transport

            tvResult.text = "Sell at: ₹%.2f/kg\nNet Profit: ₹%.2f/kg"
                .format(sellingPrice, netProfit)
        }
    }
}