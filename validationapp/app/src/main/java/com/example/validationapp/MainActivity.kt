package com.example.validationapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etID = findViewById<EditText>(R.id.etID)
        val btnValidate = findViewById<Button>(R.id.btnValidate)

        btnValidate.setOnClickListener {

            val username = etUsername.text.toString().trim()
            val id = etID.text.toString().trim()

            // i) Both fields should not be empty
            if (username.isEmpty() || id.isEmpty()) {
                Toast.makeText(this, "Both fields are required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // ii) Name field should have alphabets only
            if (!username.matches(Regex("^[a-zA-Z]+$"))) {
                etUsername.error = "Name should contain only alphabets"
                return@setOnClickListener
            }

            // iii) ID field should have numeric values (only 4-digit)
            if (!id.matches(Regex("^\\d{4}$"))) {
                etID.error = "ID must be exactly 4 digits"
                return@setOnClickListener
            }

            // If all validations pass
            Toast.makeText(this, "Validation Successful!", Toast.LENGTH_SHORT).show()
        }
    }
}