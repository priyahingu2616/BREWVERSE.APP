package com.example.brewverseapp.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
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

@Composable
fun Homescreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "BrewVerse Dashboard",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF6F4E37)
        )

        Spacer(modifier = Modifier.height(20.dp))

        // --- SECTION 1: COFFEE LIBRARY (Education) ---
        Text("WANT TO LEARN?", modifier = Modifier.align(Alignment.Start), fontWeight = FontWeight.Bold)
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .padding(vertical = 8.dp)
                .clickable { navController.navigate("library") }, // CRITICAL: Matches MainActivity
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF5E0D3))
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(16.dp)) {
                Image(
                    painter = painterResource(id = R.drawable.latte),
                    contentDescription = null,
                    modifier = Modifier.size(80.dp).clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Crop
                )
                Text(" Coffee Library\n (Education)", modifier = Modifier.padding(16.dp), fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // --- SECTION 2: ORDER MENU ---
        Text("READY TO DRINK?", modifier = Modifier.align(Alignment.Start), fontWeight = FontWeight.Bold)
        Button(
            onClick = { navController.navigate("menu") }, // CRITICAL: Matches MainActivity
            modifier = Modifier.fillMaxWidth().height(80.dp).padding(vertical = 8.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6F4E37))
        ) {
            Text("Go to Full Menu", fontSize = 20.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // --- SECTION 3: JOURNAL ---
        Text("YOUR THOUGHTS", modifier = Modifier.align(Alignment.Start), fontWeight = FontWeight.Bold)
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
                .clickable { navController.navigate("journal") }, // CRITICAL: Matches MainActivity
            colors = CardDefaults.cardColors(containerColor = Color(0xFFEFEBE9))
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(16.dp)) {
                Text("☕", fontSize = 30.sp)
                Column(modifier = Modifier.padding(start = 16.dp)) {
                    Text("My Coffee Journal", fontWeight = FontWeight.Bold)
                    Text("Record your daily brews", fontSize = 12.sp, color = Color.Gray)
                }
            }
        }
    }
}