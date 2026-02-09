package com.example.vistamodelo2026

import androidx.lifecycle.ViewModel

class MainActivityViewModel : ViewModel() {
    var number = 0

    fun addNumber() {
        number++
    }
}