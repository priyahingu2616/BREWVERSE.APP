package com.example.brewverseapp.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.brewverseapp.R

// Data model for our coffee history
data class CoffeeHistory(
    val name: String,
    val origin: String,
    val year: String,
    val strength: String,
    val caffeine: String,
    val description: String,
    val imageRes: Int
)

@Composable
fun Coffeelibraryscreen(navController: NavController) {
    // List of all 8 coffees with their historical details
    val coffeeList = listOf(
        CoffeeHistory("Espresso", "Italy", "1901", "9/10", "64mg", "The foundation of modern coffee, invented by Luigi Bezzera to speed up the brewing process.", R.drawable.espresso),
        CoffeeHistory("Latte", "Italy/Europe", "17th Century", "4/10", "68mg", "Traditionally a breakfast drink in Europe, modernized in the 1950s in California.", R.drawable.latte),
        CoffeeHistory("Cappuccino", "Austria/Italy", "1700s", "6/10", "68mg", "Named after the Capuchin friars because the color resembles their robes.", R.drawable.cappuccino),
        CoffeeHistory("Mocha Salted", "Yemen", "15th Century", "7/10", "95mg", "Originally from the port of Al-Mocha, the world's oldest coffee marketplace.", R.drawable.mocha_salted),
        CoffeeHistory("Caramel Frappe", "USA", "1995", "3/10", "70mg", "A modern cold-blended treat that popularized iced coffee culture worldwide.", R.drawable.caramel_frappe),
        CoffeeHistory("Iced Americano", "Italy", "1940s", "8/10", "120mg", "Created during WWII when US soldiers diluted Italian espresso with water.", R.drawable.iced_americano),
        CoffeeHistory("Mocha", "Yemen/Ethiopia", "1500s", "6/10", "95mg", "A chocolate-flavored variant of a Caffe Latte, balancing sweetness and caffeine.", R.drawable.mocha),
        CoffeeHistory("Espresso Martini", "London", "1983", "9/10", "80mg", "Invented by Dick Bradsell for a customer who wanted a drink to 'wake them up'.", R.drawable.espresso_martini)
    )

    // State to track which coffee is currently "open" for reading
    var selectedCoffee by remember { mutableStateOf<CoffeeHistory?>(null) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "BrewVerse Library",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF6F4E37)
        )
        Text("Click to read the history of each brew", fontSize = 14.sp, color = Color.Gray)

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(coffeeList) { coffee ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                        .clickable {
                            // Toggle details view
                            selectedCoffee = if (selectedCoffee == coffee) null else coffee
                        },
                    colors = CardDefaults.cardColors(
                        containerColor = if (selectedCoffee == coffee) Color(0xFFEFEBE9) else Color(0xFFFDFBFA)
                    ),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Image(
                                painter = painterResource(id = coffee.imageRes),
                                contentDescription = null,
                                modifier = Modifier
                                    .size(70.dp)
                                    .clip(RoundedCornerShape(8.dp)),
                                contentScale = ContentScale.Crop
                            )
                            Spacer(modifier = Modifier.width(16.dp))
                            Column {
                                Text(coffee.name, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                                Text("${coffee.origin}, ${coffee.year}", color = Color(0xFF6F4E37))
                            }
                        }

                        // This section only appears when the user clicks the card
                        AnimatedVisibility(visible = selectedCoffee == coffee) {
                            Column(modifier = Modifier.padding(top = 16.dp)) {
                                Divider(color = Color.LightGray)
                                Spacer(modifier = Modifier.height(8.dp))

                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                    Text("🔥 Strength: ${coffee.strength}")
                                    Text("⚡ Caffeine: ${coffee.caffeine}")
                                }

                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = coffee.description,
                                    fontSize = 15.sp,
                                    lineHeight = 20.sp,
                                    textAlign = TextAlign.Justify
                                )

                                Button(
                                    onClick = { navController.navigate("menu") },
                                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6F4E37))
                                ) {
                                    Text("Order This Brew")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}