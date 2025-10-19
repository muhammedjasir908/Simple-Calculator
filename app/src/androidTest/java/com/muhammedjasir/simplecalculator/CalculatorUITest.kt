package com.muhammedjasir.simplecalculator

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import org.junit.Rule
import org.junit.Test

class CalculatorUITest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun testBasicAddition() {
        onView(withId(R.id.five_btn)).perform(click())
        onView(withId(R.id.add_btn)).perform(click())
        onView(withId(R.id.three_btn)).perform(click())
        onView(withId(R.id.equal_btn)).perform(click())
        // 5. Verify result: "8" in the main display
        onView(withId(R.id.main_text)).check(matches(withText("8")))
        // 6. Verify calculation text is cleared
        onView(withId(R.id.calculation_text)).check(matches(withText("")))
    }

    @Test
    fun testChainedOperationWithDecimals() {
        // 1. 1.5 * 2 = 3.0
        onView(withId(R.id.one_btn)).perform(click())
        onView(withId(R.id.dot_btn)).perform(click())
        onView(withId(R.id.five_btn)).perform(click())
        onView(withId(R.id.multiply_btn)).perform(click()) // calculationText should show "1.5 *"
        onView(withId(R.id.two_btn)).perform(click())

        // 2. Press ADD (Calculates 1.5 * 2 = 3, then prepares for "+")
        onView(withId(R.id.add_btn)).perform(click())
        onView(withId(R.id.calculation_text)).check(matches(withText("3 +")))

        // 3. Enter 7
        onView(withId(R.id.seven_btn)).perform(click())
        onView(withId(R.id.equal_btn)).perform(click())

        // 4. Verify result: "10" (3 + 7)
        onView(withId(R.id.main_text)).check(matches(withText("10")))
    }

    @Test
    fun testBackspaceFunctionality() {
        // 1. Enter "123"
        onView(withId(R.id.one_btn)).perform(click())
        onView(withId(R.id.two_btn)).perform(click())
        onView(withId(R.id.three_btn)).perform(click())

        // 2. Press Backspace
        onView(withId(R.id.backspace_btn)).perform(click())

        // 3. Verify display shows "12"
        onView(withId(R.id.main_text)).check(matches(withText("12")))
    }

    @Test
    fun testClearButton() {
        // 1. Enter some numbers and an operator
        onView(withId(R.id.one_btn)).perform(click())
        onView(withId(R.id.add_btn)).perform(click())
        onView(withId(R.id.two_btn)).perform(click())

        // 2. Press Clear
        onView(withId(R.id.clear_btn)).perform(click())

        // 3. Verify both displays are empty
        onView(withId(R.id.main_text)).check(matches(withText("")))
        onView(withId(R.id.calculation_text)).check(matches(withText("")))
    }


}