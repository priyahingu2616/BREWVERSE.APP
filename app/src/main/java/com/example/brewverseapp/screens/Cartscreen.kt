package com.example.brewverseapp.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun Cartscreen(navController: NavController, subtotal: Int) {
    var method by remember { mutableStateOf("UPI") }
    val tax = (subtotal * 0.05).toInt()
    val total = subtotal + tax

    Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
        Text("Checkout", style = MaterialTheme.typography.headlineMedium)

        Card(modifier = Modifier.fillMaxWidth().padding(vertical = 20.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Subtotal: ₹$subtotal")
                Text("Tax (5%): ₹$tax")
                Text("Total: ₹$total", style = MaterialTheme.typography.titleLarge)
            }
        }

        Text("Select Payment Method")
        listOf("UPI (GPay/PhonePe)", "Card", "Cash").forEach { m ->
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clickable { method = m }.fillMaxWidth()) {
                RadioButton(selected = method == m, onClick = { method = m })
                Text(m)
            }
        }

        Button(onClick = { navController.navigate("confirmation/$total") }, modifier = Modifier.fillMaxWidth().padding(top = 20.dp)) {
            Text("Pay ₹$total")
        }
    }
}