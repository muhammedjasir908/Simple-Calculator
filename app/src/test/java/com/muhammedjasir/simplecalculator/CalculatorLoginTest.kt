package com.muhammedjasir.simplecalculator

import junit.framework.TestCase.assertEquals
import org.junit.Before
import org.junit.Test

class CalculatorLoginTest {

    private lateinit var model: CalculatorModel

    @Before
    fun setUp() {
        // Initialize a fresh model for each test
        model = CalculatorModel()
    }

    @Test
    fun testAddition() {
        model.calculation = 5.0
        val result = model.calculate("+",3.0)
        assertEquals("Addition Failed",8.0,result,0.001)
    }

    @Test
    fun testSubtract() {
        model.calculation = 10.0
        model.calculate("-",4.0)
        val result = model.calculate("-",1.5)
        assertEquals("Subtraction Failed",4.5,result,0.001)
    }

    @Test
    fun testDivisionByZero() {
        model.calculation = 10.0
        // Expect an exception for division by zero
        try {
            model.calculate("/", 0.0)
            // If we reach here, the test should fail
            assert(false) { "Division by zero did not throw exception" }
        } catch (e: ArithmeticException) {
            // Test passed successfully
            assert(true)
        }
    }

    @Test
    fun testFloatingPointMultiplication() {
        model.calculation = 2.5
        val result = model.calculate("*", 2.0)
        assertEquals("Float multiplication failed", 5.0, result, 0.001)
    }
}