package com.example.superbmi

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val weightIn = findViewById<EditText>(R.id.weightInput)
        val heightIn = findViewById<EditText>(R.id.heightInput)
        val btn = findViewById<Button>(R.id.calculateButton)
        val res = findViewById<TextView>(R.id.resultText)

        btn.setOnClickListener {
            val w = weightIn.text.toString().toDoubleOrNull()
            val h = heightIn.text.toString().toDoubleOrNull()
            if (w != null && h != null && h > 0) {
                val bmi = w / ((h/100) * (h/100))
                val cat = when {
                    bmi < 18.5 -> "ผอม"
                    bmi < 23.0 -> "ปกติ"
                    else -> "เริ่มอ้วน"
                }
                res.text = "BMI: %.2f\n%s".format(bmi, cat)
            }
        }
    }
}