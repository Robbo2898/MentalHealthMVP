package com.robert.mentalhealth.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.robert.mentalhealth.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEntryScreen(vm: HomeViewModel, onBack: () -> Unit) {
    var rating by remember { mutableStateOf(3f) }
    var note by remember { mutableStateOf("") }

    val moodIcon = when(rating.toInt()) {
        1 -> "😔"
        2 -> "🫤"
        3 -> "😐"
        4 -> "🙂"
        5 -> "😊"
        else -> "😐"
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // 🎨 Unified Background (Using 'jounal' resource)
        Image(
            painter = painterResource(id = R.drawable.jounal),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // 🌫️ "Glass" Overlay
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.3f),
                            Color(0xFF5E8B88).copy(alpha = 0.4f)
                        )
                    )
                )
        )

        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            "New Entry",
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(
                                Icons.AutoMirrored.Filled.ArrowBack, 
                                contentDescription = "Back",
                                tint = Color.White
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
                )
            }
        ) { pad ->
            Column(
                modifier = Modifier
                    .padding(pad)
                    .fillMaxSize()
                    .padding(20.dp)
                    .shadow(12.dp, RoundedCornerShape(32.dp))
                    .background(
                        Color.White.copy(alpha = 0.65f), // Matching home screen glass alpha
                        shape = RoundedCornerShape(32.dp)
                    )
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // Mood Display
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Surface(
                        modifier = Modifier.size(80.dp),
                        shape = RoundedCornerShape(20.dp),
                        color = Color.White.copy(alpha = 0.3f)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(text = moodIcon, fontSize = 48.sp)
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Feeling: ${rating.toInt()} / 5",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF2D4746)
                    )
                }

                Slider(
                    value = rating,
                    onValueChange = { rating = it },
                    steps = 3,
                    valueRange = 1f..5f,
                    modifier = Modifier.padding(horizontal = 8.dp),
                    colors = SliderDefaults.colors(
                        thumbColor = Color(0xFF5E8B88),
                        activeTrackColor = Color(0xFF5E8B88),
                        inactiveTrackColor = Color(0xFF5E8B88).copy(alpha = 0.2f)
                    )
                )

                OutlinedTextField(
                    value = note,
                    onValueChange = { note = it },
                    label = { Text("What's on your mind?") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 5,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF5E8B88),
                        unfocusedBorderColor = Color(0xFF2D4746).copy(alpha = 0.2f),
                        focusedLabelColor = Color(0xFF5E8B88),
                        unfocusedLabelColor = Color(0xFF2D4746).copy(alpha = 0.6f)
                    )
                )

                Button(
                    onClick = { vm.addEntry(rating.toInt(), note.ifBlank { "No note" }, onBack) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .bounceClick(),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5E8B88).copy(alpha = 0.85f)),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp)
                ) {
                    Text("Save Entry", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
