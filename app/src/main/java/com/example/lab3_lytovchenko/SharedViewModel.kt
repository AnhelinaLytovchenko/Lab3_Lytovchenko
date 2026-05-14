package com.example.lab3_lytovchenko

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class SharedViewModel : ViewModel() {
    val resultText = MutableLiveData<String>()
}