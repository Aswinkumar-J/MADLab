package com.example.studentfragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class StudentMarkFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_student_mark, container, false)

        val tvMarks = view.findViewById<TextView>(R.id.tvMarks)
        val tvTotal = view.findViewById<TextView>(R.id.tvTotal)
        val tvGradeStatus = view.findViewById<TextView>(R.id.tvGradeStatus)

        val marks = 450
        val total = 500
        val percentage = (marks.toDouble() / total) * 100

        val grade = when {
            percentage >= 90 -> "A"
            percentage >= 75 -> "B"
            percentage >= 60 -> "C"
            percentage >= 50 -> "D"
            else -> "F"
        }

        val status = if (percentage >= 50) "Pass" else "Fail"

        tvMarks.text = "Marks: $marks"
        tvTotal.text = "Total: $total"
        tvGradeStatus.text = "Grade: $grade, Status: $status"

        return view
    }
}