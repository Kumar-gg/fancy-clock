package com.example.fancyclock.utils

import kotlin.random.Random

data class MathProblem(val displayString: String, val correctAnswer: Int)

object MathProblemGenerator {
    fun generateRedAlarmProblem(): MathProblem {
        // Generate 5 single-digit numbers (0-9)
        val numbers = List(5) { Random.nextInt(1, 10) } // 1-9 to avoid leading zeros or weird formatting
        
        // Randomly pick operators (+ or -)
        val operators = List(4) { if (Random.nextBoolean()) '+' else '-' }
        
        val displayBuilder = StringBuilder()
        var currentResult = numbers[0]
        displayBuilder.append(numbers[0])
        
        for (i in 0 until 4) {
            val op = operators[i]
            val nextNum = numbers[i+1]
            displayBuilder.append(" $op $nextNum")
            if (op == '+') {
                currentResult += nextNum
            } else {
                currentResult -= nextNum
            }
        }
        
        return MathProblem(displayBuilder.toString(), currentResult)
    }
}
