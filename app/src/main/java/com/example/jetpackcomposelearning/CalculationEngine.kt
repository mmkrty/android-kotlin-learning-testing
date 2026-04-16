package com.example.jetpackcomposelearning

import android.util.Log

private const val TAG = "CalculationEngine"

// Data class moved here as it's part of the calculation logic
data class CharAnalysis(val character: Char, val code: Int, val isVowel: Boolean)

object CalculationEngine {

    fun performCalculations(input: String): Int {
        Log.d(TAG, "Starting calculations for: $input")

        val analysisList = mutableListOf<CharAnalysis>()
        var accumulator = 0
        val vowels = setOf('a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U')

        for ((index, char) in input.withIndex()) {
            val charCode = char.code
            val isVowel = char in vowels

            val info = CharAnalysis(char, charCode, isVowel)
            analysisList.add(info)

            accumulator += charCode
            if (isVowel) accumulator += 50

            // Debugger tips still apply here!
            Log.v(TAG, "Index: $index, Char: $char, Current Total: $accumulator")
        }

        if (input == "error") {
            throw IllegalStateException("Testing Debugger with Exceptions")
        }

        val finalResult = (accumulator * 1.5).toInt()
        Log.i(TAG, "Final Result: $finalResult")
        return finalResult
    }
}
