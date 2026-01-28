package com.example.brewverseapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import java.text.SimpleDateFormat
import java.util.*

// This list stays alive as long as the app is open
val coffeeEntries = mutableStateListOf<Pair<String, String>>()

@Composable
fun Journalscreen(navController: NavController) {
    var noteText by remember { mutableStateOf("") }
    var isAdding by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("My Coffee Journal", fontSize = 26.sp, color = Color(0xFF6F4E37))
        Spacer(modifier = Modifier.height(16.dp))

        if (isAdding) {
            OutlinedTextField(
                value = noteText,
                onValueChange = { noteText = it },
                label = { Text("How was your coffee today?") },
                modifier = Modifier.fillMaxWidth().height(150.dp)
            )
            Row(modifier = Modifier.padding(top = 8.dp)) {
                Button(onClick = {
                    if (noteText.isNotBlank()) {
                        val date = SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault()).format(Date())
                        coffeeEntries.add(0, date to noteText) // Add new at top
                        noteText = ""
                        isAdding = false
                    }
                }) { Text("Save") }
                Spacer(modifier = Modifier.width(8.dp))
                TextButton(onClick = { isAdding = false }) { Text("Cancel") }
            }
        } else {
            Button(onClick = { isAdding = true }, modifier = Modifier.fillMaxWidth()) {
                Text("+ Add New Entry")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // This list displays all saved entries
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(coffeeEntries) { entry ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF7F2F0))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = entry.first, fontSize = 12.sp, color = Color.Gray) // Date
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = entry.second, fontSize = 16.sp) // Journal Text
                    }
                }
            }
        }
    }
}