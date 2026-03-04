package com.example.campuscoffeeorder

import android.content.Intent
import android.os.Bundle
import android.provider.Telephony
import android.util.Log
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        Log.d("Lifecycle", "onCreate")
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btn = findViewById<Button>(R.id.btnSubmit)
        val customerName = findViewById<TextView>(R.id.customerName)
        val type = findViewById<TextView>(R.id.type)
        val size = findViewById<RadioGroup>(R.id.drinkSize)

        btn.setOnClickListener {

            if (customerName.text.length == 0)
            {
                val message = "Enter a Name"
                Toast.makeText(this, message, Toast.LENGTH_LONG).show()
            }
            else {
                val sizeChoiceID = size.checkedRadioButtonId

                val sizeChoice = findViewById<RadioButton>(sizeChoiceID)

                val sizeC = sizeChoice.text
                val name = customerName.text.toString()
                val coffeeType = type.text.toString()

                val intent = Intent(this@MainActivity, OrderSummary::class.java)

                intent.putExtra("sizeChoice", sizeC)
                intent.putExtra("name", name)
                intent.putExtra("type", coffeeType)

                startActivity(intent)
            }
        }
    }

//    Lifecycle Logs
    override fun onStart(){
        super.onStart()
        Log.d("Lifecycle", "onStart")
    }

    override fun onResume(){
        super.onResume()
        Log.d("Lifecycle", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("Lifecycle", "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("Lifecycle", "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("Lifecycle", "onDestroy")
    }
}