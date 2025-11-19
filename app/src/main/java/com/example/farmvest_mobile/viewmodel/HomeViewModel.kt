package com.example.farmvest_mobile.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import android.util.Log

class HomeViewModel : ViewModel() {
    // UI state
    val buttonClicked = mutableStateOf(false)

    fun onButtonClick() {
        buttonClicked.value = true
        Log.d("HomeViewModel","BUTTON CLICKED")
    }
}
