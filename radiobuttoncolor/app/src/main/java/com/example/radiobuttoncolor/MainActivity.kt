package com.example.radiobuttoncolor

import android.graphics.Color
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.RadioGroup
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var radioGroup: RadioGroup
    private lateinit var mainLayout: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        radioGroup = findViewById(R.id.radioGroupColors)
        mainLayout = findViewById(R.id.mainLayout)

        radioGroup.setOnCheckedChangeListener { _, checkedId ->

            when (checkedId) {
                R.id.radioRed -> mainLayout.setBackgroundColor(Color.RED)
                R.id.radioGreen -> mainLayout.setBackgroundColor(Color.GREEN)
                R.id.radioBlue -> mainLayout.setBackgroundColor(Color.BLUE)
            }

        }
    }
}