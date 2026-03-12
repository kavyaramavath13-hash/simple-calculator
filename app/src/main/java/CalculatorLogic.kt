package com.example.simplecalculator

class CalculatorLogic {

    fun calculate(operand1: Double, operand2: Double, operator: String): Double {
        return when (operator) {
            "+" -> add(operand1, operand2)
            "-" -> subtract(operand1, operand2)
            "×" -> multiply(operand1, operand2)
            "÷" -> divide(operand1, operand2)
            else -> 0.0
        }
    }

    private fun add(a: Double, b: Double) = a + b
    private fun subtract(a: Double, b: Double) = a - b
    private fun multiply(a: Double, b: Double) = a * b
    private fun divide(a: Double, b: Double): Double {
        return if (b != 0.0) a / b else Double.NaN
    }

    fun calculatePercentage(value: Double): Double = value / 100

    fun formatResult(value: Double): String {
        return if (value == value.toLong().toDouble()) {
            value.toLong().toString()
        } else {
            value.toString()
        }
    }
}