package com.example.module3practice

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable

@RunWith(AndroidJUnit4::class)
class NavigationUiTest {
    @get:Rule val composeRule = createComposeRule()

    @Test
    fun navigationHomeDetailsBackToHome() {
        composeRule.setContent {
            val nav = rememberNavController()
            NavHost(navController = nav, startDestination = "list") {
                composable("list") {
                    Column {
                        Text("List")
                        Button(onClick = { nav.navigate("detail") }) { Text("Open detail") }
                    }
                }
                composable("detail") {
                    Column {
                        Text("Detail")
                        Button(onClick = { nav.popBackStack() }) { Text("Back to list") }
                    }
                }
            }
        }
        composeRule.onNodeWithText("List").assertIsDisplayed()
        composeRule.onNodeWithText("Open detail").performClick()
        composeRule.onNodeWithText("Detail").assertIsDisplayed()
        composeRule.onNodeWithText("Back to list").performClick()
        composeRule.onNodeWithText("List").assertIsDisplayed()
    }
}
