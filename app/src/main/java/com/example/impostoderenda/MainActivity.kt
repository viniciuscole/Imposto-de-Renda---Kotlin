package com.example.impostoderenda

import android.annotation.SuppressLint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {
    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val payment = findViewById<EditText>(R.id.payment)
        val spent = findViewById<EditText>(R.id.spent)
        val dependents = findViewById<EditText>(R.id.dependents)
        val content = findViewById<TextView>(R.id.content)
        val button = findViewById<MaterialButton>(R.id.button_one)

        button.setOnClickListener {
            val paymentText = payment.text.toString()
            val spentText = spent.text.toString()
            val dependentsText = dependents.text.toString()

            val paymentValue = paymentText.toDoubleOrNull()
            val spentValue = spentText.toDoubleOrNull()
            val dependentsValue = dependentsText.toIntOrNull()

            if (paymentValue == null || spentValue == null || dependentsValue == null || paymentValue.toInt() == 0) {
                Toast.makeText(this, "Por favor, digite apenas números válidos.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (paymentValue < 0 || spentValue < 0 || dependentsValue < 0) {
                Toast.makeText(this, "Os valores não podem ser negativos.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val base = paymentValue - (dependentsValue * 189.59) - spentValue

            val ir = (base * 0.275) - 908.73
            val irFinal = if (ir < 0) 0.0 else ir

            content.text = "R$ %.2f".format(irFinal)
        }
    }
}
