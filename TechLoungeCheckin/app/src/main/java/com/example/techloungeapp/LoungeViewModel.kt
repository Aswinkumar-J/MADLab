#!/usr/bin/env kotlin

package com.example.techloungeapp

import androidx.lifecycle.ViewModel

class LoungeViewModel : ViewModel() {

    private var studentCount = 0

    fun checkIn() {
        studentCount++
    }

    fun checkOut() {
        if (studentCount > 0) {
            studentCount--
        }
    }

    fun getCount(): Int {
        return studentCount
    }
}
