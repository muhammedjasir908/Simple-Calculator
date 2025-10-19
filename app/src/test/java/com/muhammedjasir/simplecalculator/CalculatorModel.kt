package com.muhammedjasir.simplecalculator

class CalculatorModel {

    var calculation: Double = 0.0

    fun calculate(operator: String, number: Double) : Double {

        when(operator) {
            "+" -> calculation += number
            "-" -> calculation -= number
            "*" -> calculation *= number
            "/" ->{
                if(number != 0.0) calculation /= number
                else throw ArithmeticException("Division by zero")
            }
            "%" -> {
                if(number != 0.0) calculation %= number
                else throw ArithmeticException("Division by zero")
            }
        }

        return calculation
    }
}