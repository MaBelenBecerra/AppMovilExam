package com.example.myapplication.domain

class FibonacciGenerator {
    fun generateNext(currentList: List<Long>): List<Long> {
        if (currentList.size < 2) return currentList

        val last = currentList.last()
        val secondLast = currentList[currentList.size - 2]
        val nextValue = last + secondLast

        return currentList + nextValue
    }
}