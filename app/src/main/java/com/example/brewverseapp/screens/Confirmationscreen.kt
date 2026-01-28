package com.example.brewverseapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.brewverseapp.R

@Composable
fun Confirmationscreen(navController: NavController, total: String?) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(painter = painterResource(id = R.drawable.latte), contentDescription = null, modifier = Modifier.size(150.dp))
        Text("Order Confirmed!", fontSize = 30.sp, color = MaterialTheme.colorScheme.primary)
        Text("Paid Total: ₹$total", fontSize = 20.sp)

        Spacer(modifier = Modifier.height(30.dp))

        Button(onClick = { navController.navigate("home") }) {
            Text("Back to Home")
        }
    }
}