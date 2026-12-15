package com.avora.marketplace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Black = Color(0xFF080B0A)
private val DeepGreen = Color(0xFF09251B)
private val Emerald = Color(0xFF20D879)
private val White = Color(0xFFF8FAF9)
private val SoftWhite = Color(0xFFB9C7C0)
private val Tile = Color(0xFF111B17)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(
                primary = Emerald,
                secondary = Emerald,
                background = Black,
                surface = Tile,
                onPrimary = Black,
                onBackground = White,
                onSurface = White
            )) {
                AvoraHome()
            }
        }
    }
}

private data class Category(val name: String, val symbol: String, val description: String)

@Composable
private fun AvoraMark(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val stroke = size.width * 0.105f
        drawArc(
            color = White,
            startAngle = 205f,
            sweepAngle = 310f,
            useCenter = false,
            topLeft = androidx.compose.ui.geometry.Offset(size.width * 0.08f, size.height * 0.06f),
            size = androidx.compose.ui.geometry.Size(size.width * 0.84f, size.height * 0.84f),
            style = Stroke(width = stroke, cap = androidx.compose.ui.graphics.StrokeCap.Round)
        )
        val star = Path().apply {
            moveTo(size.width * 0.50f, size.height * 0.67f)
            lineTo(size.width * 0.56f, size.height * 0.78f)
            lineTo(size.width * 0.50f, size.height * 0.89f)
            lineTo(size.width * 0.44f, size.height * 0.78f)
            close()
        }
        drawPath(star, color = White)
    }
}

@Composable
private fun AvoraHome() {
    val categories = listOf(
        Category("Food", "🍴", "Restaurants & delivery"),
        Category("Stays", "⌂", "Hotels & accommodation"),
        Category("Shop", "▣", "Groceries & shopping"),
        Category("Travel", "✈", "Transport & rentals"),
        Category("Experiences", "★", "Events & activities"),
        Category("Services", "✦", "Everyday services")
    )
    var search by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf("Home") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Black, Color(0xFF0B1711), DeepGreen, Black)))
    ) {
        Column(modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
            Spacer(Modifier.height(22.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AvoraMark(Modifier.size(39.dp))
                    Text("vora", fontSize = 31.sp, fontWeight = FontWeight.Medium, color = White, letterSpacing = 0.5.sp)
                }
                Text("SOUTH AFRICA", fontSize = 9.sp, color = Emerald, letterSpacing = 2.sp, fontWeight = FontWeight.SemiBold)
            }
            Text("THE WORLD, WITHIN REACH.", fontSize = 9.sp, color = SoftWhite, letterSpacing = 2.2.sp, modifier = Modifier.padding(start = 48.dp))
            Spacer(Modifier.height(27.dp))
            Text("Your world. One app.", fontSize = 27.sp, fontWeight = FontWeight.Bold, color = White)
            Text("Discover places, make plans and get things done.", fontSize = 13.sp, color = SoftWhite)
            Spacer(Modifier.height(18.dp))
            Row(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(Color(0xFF17231D)).padding(horizontal = 15.dp, vertical = 15.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("⌕", fontSize = 24.sp, color = Emerald)
                Spacer(Modifier.size(10.dp))
                BasicTextField(
                    value = search,
                    onValueChange = { search = it },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    textStyle = androidx.compose.ui.text.TextStyle(color = White, fontSize = 14.sp),
                    decorationBox = { inner ->
                        Box {
                            if (search.isEmpty()) Text("What are you looking for?", color = SoftWhite, fontSize = 14.sp)
                            inner()
                        }
                    }
                )
            }
            Spacer(Modifier.height(23.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(5.dp).clip(CircleShape).background(Emerald))
                Spacer(Modifier.size(8.dp))
                Text("EXPLORE AVORA", fontSize = 10.sp, color = SoftWhite, letterSpacing = 2.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.height(13.dp))
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(bottom = 14.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(categories.filter { it.name.contains(search, true) || it.description.contains(search, true) }) { category ->
                    Card(
                        modifier = Modifier.fillMaxWidth().height(132.dp).clickable { selected = category.name },
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = Tile),
                        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                    ) {
                        Column(Modifier.fillMaxSize().padding(15.dp), verticalArrangement = Arrangement.SpaceBetween) {
                            Box(
                                modifier = Modifier.size(39.dp).clip(RoundedCornerShape(12.dp)).background(Color(0xFF183B2A)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(category.symbol, fontSize = 22.sp, color = Emerald)
                            }
                            Column {
                                Text(category.name, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = White)
                                Text(category.description, fontSize = 10.sp, color = SoftWhite)
                            }
                        }
                    }
                }
            }
            if (selected != "Home") {
                Text("$selected listings will appear here as approved local partners join AVORA.", color = Emerald, fontSize = 11.sp, modifier = Modifier.padding(bottom = 9.dp))
            }
            Row(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(18.dp)).background(Color(0xFF101A15)).padding(vertical = 14.dp),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                listOf("Home", "Search", "Bookings", "Profile").forEach { item ->
                    Text(
                        item,
                        color = if (selected == item) Emerald else SoftWhite,
                        fontSize = 11.sp,
                        fontWeight = if (selected == item) FontWeight.Bold else FontWeight.Normal,
                        modifier = Modifier.clickable { selected = item }
                    )
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}
