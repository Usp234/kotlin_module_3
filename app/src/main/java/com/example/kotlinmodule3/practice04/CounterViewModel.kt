package com.example.kotlinmodule3.practice04

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CounterViewModel : ViewModel() {
    private val mutableCount = MutableStateFlow(0)
    val count = mutableCount.asStateFlow()

    fun increment() {
        mutableCount.update { it + 1 }
    }
}
