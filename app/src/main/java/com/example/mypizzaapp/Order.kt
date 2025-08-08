package com.example.mypizzaapp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Order : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order)

        val orderDetails = findViewById<TextView>(R.id.orderDetails)
        val receivedOrder = intent.getStringExtra(SecondAactivity.KEY)
        orderDetails.text = receivedOrder
    }
}
