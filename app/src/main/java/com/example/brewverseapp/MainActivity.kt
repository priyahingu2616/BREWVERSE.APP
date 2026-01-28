package com.example.brewverseapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.brewverseapp.screens.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()

            NavHost(navController = navController, startDestination = "splash") {
                // 1. Core Navigation
                composable("splash") { Splashscreen(navController) }
                composable("login") { Loginscreen(navController) }
                composable("home") { Homescreen(navController) }

                // 2. Education & Menu
                composable("library") { Coffeelibraryscreen(navController) }
                composable("menu") { Ordermenuscreen(navController) }
                composable("details") { Coffeedetailsscreen(navController) }

                // 3. Customization & Checkout
                composable("customization") { Customizationscreen(navController) }

                composable(
                    route = "cart/{price}",
                    arguments = listOf(navArgument("price") { type = NavType.IntType })
                ) { backStack ->
                    val price = backStack.arguments?.getInt("price") ?: 0
                    Cartscreen(navController, price)
                }

                // 4. Confirmation
                composable(
                    route = "confirmation/{total}",
                    arguments = listOf(navArgument("total") { type = NavType.StringType })
                ) { backStack ->
                    val total = backStack.arguments?.getString("total")
                    Confirmationscreen(navController, total)
                }

                // 5. Journal (The one you were missing!)
                composable("journal") { Journalscreen(navController) }
            }
        }
    }
}