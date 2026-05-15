package com.example.jenugumpu

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val date = findViewById<EditText>(R.id.date)
        val location = findViewById<EditText>(R.id.location)
        val quantity = findViewById<EditText>(R.id.quantity)
        val floral = findViewById<EditText>(R.id.floral)
        val gradeGroup = findViewById<RadioGroup>(R.id.gradeGroup)
        val saveBtn = findViewById<Button>(R.id.saveBtn)
        val result = findViewById<TextView>(R.id.result)

        saveBtn.setOnClickListener {

            val dateText = date.text.toString()
            val locationText = location.text.toString()
            val quantityText = quantity.text.toString()
            val floralText = floral.text.toString()

            if (dateText.isEmpty() || locationText.isEmpty() || quantityText.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val selectedId = gradeGroup.checkedRadioButtonId
            val grade = when (selectedId) {
                R.id.gradeA -> "A"
                R.id.gradeB -> "B"
                else -> "C"
            }

            val price = when (grade) {
                "A" -> 500
                "B" -> 350
                else -> 250
            }

            val quantityValue = quantityText.toDouble()
            val totalPrice = price * quantityValue

            val batchId = "BATCH" + System.currentTimeMillis()

            result.text = "Batch: $batchId\nGrade: $grade\nTotal Price: ₹$totalPrice"
        }
    }
}