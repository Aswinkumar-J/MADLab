package com.example.fontcolorapp

import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val textView = findViewById<TextView>(R.id.textView)
        val btnFont = findViewById<Button>(R.id.btnFont)
        val btnColor = findViewById<Button>(R.id.btnColor)

        btnFont.setOnClickListener {
            textView.typeface = Typeface.SERIF
            Toast.makeText(this, "Font Changed", Toast.LENGTH_SHORT).show()
        }

        btnColor.setOnClickListener {
            textView.setTextColor(Color.RED)
            Toast.makeText(this, "Color Changed", Toast.LENGTH_SHORT).show()
        }
    }
}
