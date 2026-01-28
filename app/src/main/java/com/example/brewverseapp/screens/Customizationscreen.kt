package com.example.brewverseapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Customizationscreen(navController: NavController) {
    var size by remember { mutableStateOf("Medium") }
    var milk by remember { mutableStateOf("Whole") }

    val basePrice = 250
    val sizeExtra = if(size == "Large") 100 else if(size == "Small") -50 else 0
    val milkExtra = if(milk != "Whole") 80 else 0
    val subtotal = basePrice + sizeExtra + milkExtra

    Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
        Text("Customize Your Brew", style = MaterialTheme.typography.headlineMedium)

        Text("Size", modifier = Modifier.padding(top = 10.dp))
        Row {
            FilterChip(selected = size == "Small", onClick = { size = "Small" }, label = { Text("Small (-₹50)") })
            FilterChip(selected = size == "Medium", onClick = { size = "Medium" }, label = { Text("Medium") })
            FilterChip(selected = size == "Large", onClick = { size = "Large" }, label = { Text("Large (+₹100)") })
        }

        Text("Milk (+₹80 for non-dairy)", modifier = Modifier.padding(top = 10.dp))
        listOf("Whole", "Oat", "Almond").forEach { m ->
            Row {
                RadioButton(selected = milk == m, onClick = { milk = m })
                Text(m, modifier = Modifier.padding(top = 12.dp))
            }
        }

        Spacer(modifier = Modifier.weight(1f))
        Button(onClick = { navController.navigate("cart/$subtotal") }, modifier = Modifier.fillMaxWidth()) {
            Text("Add to Cart: ₹$subtotal")
        }
    }
}