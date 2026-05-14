package com.example.emailvalidation

import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnValidate = findViewById<Button>(R.id.btnValidate)

        btnValidate.setOnClickListener {

            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            // i) Check empty fields
            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Both fields are required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // ii) Validate College Email (example: must end with @college.edu)
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches() ||
                !email.endsWith("@college.edu")) {

                etEmail.error = "Enter valid college email (example@college.edu)"
                return@setOnClickListener
            }

            // iii) Password Validation
            val passwordRegex = Regex(
                "^(?=.*[A-Z])(?=.*[a-zA-Z])(?=.*\\d)(?=.*[@#\$%^&+=!]).{12,}$"
            )

            if (!password.matches(passwordRegex)) {
                etPassword.error =
                    "Password must be 12+ chars, 1 uppercase, 1 number, 1 special symbol"
                return@setOnClickListener
            }

            Toast.makeText(this, "Validation Successful!", Toast.LENGTH_SHORT).show()
        }
    }
}