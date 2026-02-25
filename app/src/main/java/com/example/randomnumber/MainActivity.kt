package com.example.randomnumberapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val minInput = findViewById<EditText>(R.id.minInput)
        val maxInput = findViewById<EditText>(R.id.maxInput)
        val generateButton = findViewById<Button>(R.id.generateButton)
        val resultText = findViewById<TextView>(R.id.resultText)

        generateButton.setOnClickListener {

            val minText = minInput.text.toString()
            val maxText = maxInput.text.toString()

            if (minText.isEmpty() || maxText.isEmpty()) {
                resultText.text = "Please enter both values"
                return@setOnClickListener
            }

            val min = minText.toInt()
            val max = maxText.toInt()

            if (min > max) {
                resultText.text = "Minimum should be less than Maximum"
                return@setOnClickListener
            }

            val randomNumber = Random.nextInt(min, max + 1)

            resultText.text = "Random Number: $randomNumber"
        }
    }
}