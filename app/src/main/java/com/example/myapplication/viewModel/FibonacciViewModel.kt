package com.example.myapplication.viewModel

import androidx.lifecycle.ViewModel
import com.example.myapplication.domain.FibonacciGenerator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class FibonacciViewModel : ViewModel() {
    private val generator = FibonacciGenerator()

    private val _fibList = MutableStateFlow<List<Long>>(listOf(0, 1))
    val fibList: StateFlow<List<Long>> = _fibList.asStateFlow()

    fun generateNext() {
        _fibList.value = generator.generateNext(_fibList.value)
    }

    fun reset() {
        _fibList.value = listOf(0, 1)
    }
}