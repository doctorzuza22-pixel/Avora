package com.avora.marketplace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF111111)
private val Paper = Color(0xFFF7F7F5)
private val Muted = Color(0xFF777777)
private val Gold = Color(0xFFC5A46D)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = lightColorScheme(
                primary = Ink,
                secondary = Gold,
                background = Paper,
                surface = Color.White
            )) {
                AvoraHome()
            }
        }
    }
}

private data class Category(val name: String, val symbol: String, val description: String)

@Composable
private fun AvoraHome() {
    val categories = listOf(
        Category("Food", "🍽", "Restaurants & delivery"),
        Category("Stays", "⌂", "Hotels & accommodation"),
        Category("Shop", "▣", "Groceries & shopping"),
        Category("Travel", "✈", "Transport & rentals"),
        Category("Experiences", "★", "Events & activities"),
        Category("Services", "⚒", "Everyday services")
    )
    var search by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf("Home") }

    Surface(modifier = Modifier.fillMaxSize(), color = Paper) {
        Column(modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
            Spacer(Modifier.height(24.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("AVORA", fontSize = 32.sp, fontWeight = FontWeight.Light, color = Ink, letterSpacing = 5.sp)
                Text("SOUTH AFRICA", fontSize = 10.sp, color = Muted, letterSpacing = 2.sp)
            }
            Text("THE WORLD, WITHIN REACH.", fontSize = 9.sp, color = Muted, letterSpacing = 2.5.sp)
            Spacer(Modifier.height(24.dp))
            Text("Everything you need.", fontSize = 26.sp, fontWeight = FontWeight.SemiBold, color = Ink)
            Text("Discover, book and shop in one place.", fontSize = 14.sp, color = Muted)
            Spacer(Modifier.height(18.dp))
            OutlinedTextField(
                value = search,
                onValueChange = { search = it },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                placeholder = { Text("What are you looking for?") }
            )
            Spacer(Modifier.height(22.dp))
            Text("EXPLORE AVORA", fontSize = 11.sp, color = Muted, letterSpacing = 2.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(bottom = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(categories.filter { it.name.contains(search, ignoreCase = true) || it.description.contains(search, ignoreCase = true) }) { category ->
                    Card(
                        modifier = Modifier.fillMaxWidth().height(126.dp).clickable { selected = category.name },
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize().padding(16.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(category.symbol, fontSize = 25.sp, color = Gold)
                            Column {
                                Text(category.name, fontSize = 17.sp, fontWeight = FontWeight.SemiBold, color = Ink)
                                Text(category.description, fontSize = 11.sp, color = Muted)
                            }
                        }
                    }
                }
            }
            if (selected != "Home") {
                Text("$selected is coming into focus. Listings will appear here as local partners join AVORA.", color = Ink, fontSize = 12.sp, modifier = Modifier.padding(bottom = 10.dp))
            }
            Row(
                modifier = Modifier.fillMaxWidth().background(Color.White, RoundedCornerShape(18.dp)).padding(vertical = 14.dp),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                listOf("Home", "Search", "Bookings", "Profile").forEach { item ->
                    Text(
                        item,
                        color = if (selected == item) Ink else Muted,
                        fontSize = 12.sp,
                        fontWeight = if (selected == item) FontWeight.Bold else FontWeight.Normal,
                        modifier = Modifier.clickable { selected = item }
                    )
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}
