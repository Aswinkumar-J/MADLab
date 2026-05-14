package com.example.layoutactivity

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var btnReplace: Button
    var status = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnReplace = findViewById(R.id.btReplace)

        btnReplace.setOnClickListener {

            if (status) {
                supportFragmentManager.beginTransaction()
                    .replace(R.id.frameLayout, FirstFragment())
                    .commit()
                status = false
            } else {
                supportFragmentManager.beginTransaction()
                    .replace(R.id.frameLayout, SecondFragment())
                    .commit()
                status = true
            }
        }
    }
}