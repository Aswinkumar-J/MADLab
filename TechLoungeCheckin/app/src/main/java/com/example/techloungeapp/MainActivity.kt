package com.example.techloungeapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var viewModel: LoungeViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        viewModel = LoungeViewModel()

        val tvCount = findViewById<TextView>(R.id.tvCount)
        val btnCheckIn = findViewById<Button>(R.id.btnCheckIn)
        val btnCheckOut = findViewById<Button>(R.id.btnCheckOut)

        fun updateUI() {
            tvCount.text = viewModel.getCount().toString()

        }

        btnCheckIn.setOnClickListener {
            viewModel.checkIn()
            updateUI()
        }

        btnCheckOut.setOnClickListener {
            viewModel.checkOut()
            updateUI()
        }

        updateUI()
    }
}
