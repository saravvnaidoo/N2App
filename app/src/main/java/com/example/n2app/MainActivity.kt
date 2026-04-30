package com.example.n2app

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    // Price of petrol per litre
    private val PETROL_PRICE = 22.50

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Linking code to the UI elements
        val etFuelAmount = findViewById<EditText>(R.id.etFuelAmount)
        val etConsumption = findViewById<EditText>(R.id.etConsumption)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        btnCalculate.setOnClickListener {
            val fuelString = etFuelAmount.text.toString()
            val consumptionString = etConsumption.text.toString()

            // Check if user left anything blank
            if (fuelString.isEmpty() || consumptionString.isEmpty()) {
                tvResult.text = "Please fill in both fields"
            } else {
                try {
                    val fuel = fuelString.toDouble()
                    val consumption = consumptionString.toDouble()

                    // Calculations
                    val range = calculateRange(fuel, consumption)
                    
                    // Assuming tank is 15 litres to find how much we need to refill
                    val litresNeeded = 15.0 - fuel
                    val refillCost = calculateRefillCost(litresNeeded, PETROL_PRICE)

                    // Displaying the output
                    val resultText = String.format("Range: %.2f km\nRefill Cost: R%.2f", range, refillCost)
                    tvResult.text = resultText

                } catch (e: NumberFormatException) {
                    // Just in case someone types something weird
                    tvResult.text = "Numbers only please"
                }
            }
        }
    }

    // Function to see how far we can go
    fun calculateRange(litres: Double, consumption: Double): Double {
        return litres * consumption
    }

    // Function to see how much it costs to top up
    fun calculateRefillCost(litresNeeded: Double, pricePerLitre: Double): Double {
        return if (litresNeeded > 0) litresNeeded * pricePerLitre else 0.0
    }
}
