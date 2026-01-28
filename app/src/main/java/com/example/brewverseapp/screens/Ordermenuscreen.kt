package com.example.brewverseapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.brewverseapp.R

data class CoffeeItem(val name: String, val price: String, val imageRes: Int)

@Composable
fun Ordermenuscreen(navController: NavController) {
    // UPDATED LIST WITH ALL YOUR IMAGES
    val menuItems = listOf(
        CoffeeItem("Espresso", "₹200", R.drawable.espresso),
        CoffeeItem("Iced Americano", "₹280", R.drawable.iced_americano),
        CoffeeItem("Latte", "₹320", R.drawable.latte),
        CoffeeItem("Cappuccino", "₹320", R.drawable.cappuccino),
        CoffeeItem("Mocha", "₹380", R.drawable.mocha),
        CoffeeItem("Mocha Salted", "₹450", R.drawable.mocha_salted),
        CoffeeItem("Caramel Frappe", "₹450", R.drawable.caramel_frappe),
        CoffeeItem("Espresso Martini", "₹600", R.drawable.espresso_martini)
    )

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("BrewVerse Menu", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color(0xFF6F4E37))
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(menuItems) { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                        .clickable { navController.navigate("customization") },
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFDFBFA)),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(id = item.imageRes),
                            contentDescription = item.name,
                            modifier = Modifier.size(70.dp).clip(RoundedCornerShape(12.dp)),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(item.name, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            Text(item.price, fontSize = 16.sp, color = Color(0xFF6F4E37))
                        }
                        Text(">", color = Color.LightGray)
                    }
                }
            }
        }
    }
}