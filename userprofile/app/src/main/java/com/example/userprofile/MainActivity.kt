package com.example.userprofile

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etAge: EditText
    private lateinit var rgColour: RadioGroup
    private lateinit var etBio: EditText
    private lateinit var btnSave: Button

    private val sharedPrefs by lazy {
        getSharedPreferences("user_profile_prefs", Context.MODE_PRIVATE)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initializeViews()
        loadData()

        btnSave.setOnClickListener {
            saveData()
        }
    }

    private fun initializeViews() {
        etName = findViewById(R.id.etName)
        etEmail = findViewById(R.id.etEmail)
        etAge = findViewById(R.id.etAge)
        rgColour = findViewById(R.id.rgColour)
        etBio = findViewById(R.id.etBio)
        btnSave = findViewById(R.id.btnSave)
    }

    private fun saveData() {
        val name = etName.text.toString()
        val email = etEmail.text.toString()
        val age = etAge.text.toString()
        val bio = etBio.text.toString()
        val colourId = rgColour.checkedRadioButtonId

        with(sharedPrefs.edit()) {
            putString("name", name)
            putString("email", email)
            putString("age", age)
            putString("bio", bio)
            putInt("colour_id", colourId)
            apply()
        }

        Toast.makeText(this, "Profile Saved Successfully!", Toast.LENGTH_SHORT).show()
    }

    private fun loadData() {
        val name = sharedPrefs.getString("name", "")
        val email = sharedPrefs.getString("email", "")
        val age = sharedPrefs.getString("age", "")
        val bio = sharedPrefs.getString("bio", "")
        val colourId = sharedPrefs.getInt("colour_id", -1)

        etName.setText(name)
        etEmail.setText(email)
        etAge.setText(age)
        etBio.setText(bio)
        if (colourId != -1) {
            rgColour.check(colourId)
        }
    }
}