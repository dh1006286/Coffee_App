package com.example.campuscoffeeorder

import android.os.Bundle
import android.widget.RadioGroup
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class OrderSummary : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_order_summary)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val name = findViewById<TextView>(R.id.cusName)
        val fullOrder = findViewById<TextView>(R.id.sizeChoice)

        val customerName = intent.getStringExtra("name")
        val sizeChoice = intent.getStringExtra("sizeChoice")
        val type = intent.getStringExtra("type")

        val order = type + " " + sizeChoice

        name.text = customerName
        fullOrder.text = order
    }
}