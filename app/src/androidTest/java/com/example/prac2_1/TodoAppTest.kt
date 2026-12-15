package com.example.prac2_1

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test

class TodoAppTest {
    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun allTodosAreDisplayed() {
        composeTestRule.onNodeWithText("Купить молоко").assertIsDisplayed()
        composeTestRule.onNodeWithText("Позвонить маме").assertIsDisplayed()
        composeTestRule.onNodeWithText("Сделать ДЗ по Android").assertIsDisplayed()
    }

    @Test
    fun checkboxIsSwitching() {
        val chk = composeTestRule.onNodeWithTag("todo_checkbox_1")
        chk.assertIsOff()
        chk.performClick()
        chk.assertIsOn()
    }

    @Test
    fun checkNavigation() {
        composeTestRule.onNodeWithText("Купить молоко").assertIsDisplayed()
        composeTestRule.onNodeWithText("Купить молоко").performClick()
        composeTestRule.onNodeWithContentDescription("Назад").assertIsDisplayed()
        composeTestRule.onNodeWithContentDescription("Назад").performClick()
        composeTestRule.onNodeWithText("Купить молоко").assertIsDisplayed()
    }
}