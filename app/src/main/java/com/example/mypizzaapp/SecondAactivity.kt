package com.example.mypizzaapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.mypizzaapp.databinding.ActivitySecondAactivityBinding

class SecondAactivity: AppCompatActivity() {

    private lateinit var binding: ActivitySecondAactivityBinding

    companion object {
        const val KEY = "com.example.mypizzaapp.ORDER_KEY"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondAactivityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnOrder.setOnClickListener {
            val ordersPlaced = listOf(
                binding.btnOrder1.text,
                binding.btnOrder2.text,
                binding.btnOrder3.text,
                binding.btnOrder4.text
            ).joinToString("\n")

            val intent = Intent(this, Order::class.java)
            intent.putExtra(KEY, ordersPlaced)
            startActivity(intent)
        }
    }
}
