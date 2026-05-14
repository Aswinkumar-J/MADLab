package com.example.studentfragment

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import androidx.fragment.app.Fragment

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnBasicDetails = findViewById<Button>(R.id.btnBasicDetails)
        val btnStudentMarks = findViewById<Button>(R.id.btnStudentMarks)

        btnBasicDetails.setOnClickListener {
            loadFragment(StudentBasicDetailsFragment())
        }

        btnStudentMarks.setOnClickListener {
            loadFragment(StudentMarkFragment())
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}