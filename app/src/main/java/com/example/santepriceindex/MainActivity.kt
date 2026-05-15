package com.example.santepriceindex

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnProfitCalc = findViewById<Button>(R.id.btnProfitCalc)
        val btnPriceBoard = findViewById<Button>(R.id.btnPriceBoard)
        val btnTrends = findViewById<Button>(R.id.btnTrends)

        btnProfitCalc.setOnClickListener {
            startActivity(Intent(this@MainActivity, ProfitCalActivity::class.java))
        }

        btnPriceBoard.setOnClickListener {
            startActivity(Intent(this@MainActivity, PriceBoardActivity::class.java))
        }

        btnTrends.setOnClickListener {
            startActivity(Intent(this@MainActivity, TrendsActivity::class.java))
        }
    }
}