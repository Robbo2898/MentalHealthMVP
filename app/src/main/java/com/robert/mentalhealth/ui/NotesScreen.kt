package com.robert.mentalhealth.ui

import android.text.format.DateUtils
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.robert.mentalhealth.R
import com.robert.mentalhealth.data.MoodEntry

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotesScreen(vm: HomeViewModel, onBack: () -> Unit) {
    val entries by vm.entries.collectAsState()
    val notesOnly = remember(entries) { entries.filter { it.note.isNotBlank() && it.note != "No note" } }

    var entryToReflect by remember { mutableStateOf<MoodEntry?>(null) }

    Box(modifier = Modifier.fillMaxSize()) {

        // 🎨 Unified Background (Using 'jounal' resource)
        Image(
            painter = painterResource(id = R.drawable.jounal),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // 🌫️ "Glass" Overlay to match Home Screen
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
                            "Your Journal",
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
            if (notesOnly.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize().padding(pad),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "No journal entries yet.",
                        color = Color.White.copy(alpha = 0.7f),
                        fontWeight = FontWeight.Medium
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .padding(pad)
                        .fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(notesOnly) { entry ->
                        val timeAgo = DateUtils.getRelativeTimeSpanString(
                            entry.createdAt,
                            System.currentTimeMillis(),
                            DateUtils.MINUTE_IN_MILLIS
                        ).toString()

                        // 🧊 Glassmorphism Cards
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .shadow(8.dp, RoundedCornerShape(24.dp)),
                            shape = RoundedCornerShape(24.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.7f)),
                            border = BorderStroke(0.5.dp, Color.White.copy(alpha = 0.4f))
                        ) {
                            Column(modifier = Modifier.padding(20.dp)) {
                                // Header: Emoji, Mood, and Time
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Surface(
                                        modifier = Modifier.size(44.dp),
                                        shape = RoundedCornerShape(12.dp),
                                        color = Color.White.copy(alpha = 0.4f)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = when(entry.rating) {
                                                    1 -> "😔"
                                                    2 -> "🫤"
                                                    3 -> "😐"
                                                    4 -> "🙂"
                                                    5 -> "😊"
                                                    else -> "😐"
                                                },
                                                fontSize = 22.sp
                                            )
                                        }
                                    }
                                    Spacer(modifier = Modifier.width(16.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = "Mood: ${entry.rating}/5",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = Color(0xFF2D4746),
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = timeAgo,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color(0xFF2D4746).copy(alpha = 0.5f)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(16.dp))

                                // The User's Note
                                Text(
                                    text = entry.note,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = Color(0xFF2D4746).copy(alpha = 0.9f),
                                    lineHeight = 24.sp,
                                    fontWeight = FontWeight.Medium
                                )

                                // --- REFLECTION SECTION ---
                                if (entry.whatHelped.isNotBlank() || entry.whatDidntHelp.isNotBlank()) {
                                    Spacer(modifier = Modifier.height(16.dp))
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .background(Color(0xFF5E8B88).copy(alpha = 0.08f), RoundedCornerShape(16.dp))
                                            .padding(16.dp)
                                    ) {
                                        if (entry.whatHelped.isNotBlank()) {
                                            Text("✨ A little win:", style = MaterialTheme.typography.labelSmall, color = Color(0xFF5E8B88), fontWeight = FontWeight.Bold)
                                            Text(entry.whatHelped, style = MaterialTheme.typography.bodyMedium, color = Color(0xFF2D4746).copy(alpha = 0.8f))
                                        }
                                        if (entry.whatDidntHelp.isNotBlank()) {
                                            if (entry.whatHelped.isNotBlank()) Spacer(modifier = Modifier.height(12.dp))
                                            Text("☁️ Cloudy moment:", style = MaterialTheme.typography.labelSmall, color = Color(0xFFE57373), fontWeight = FontWeight.Bold)
                                            Text(entry.whatDidntHelp, style = MaterialTheme.typography.bodyMedium, color = Color(0xFF2D4746).copy(alpha = 0.8f))
                                        }
                                    }
                                }

                                // 🤖 AI Response Box (if present)
                                if (entry.aiResponse.isNotBlank()) {
                                    Spacer(modifier = Modifier.height(16.dp))
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .background(Color.White.copy(alpha = 0.4f), RoundedCornerShape(16.dp))
                                            .padding(16.dp)
                                    ) {
                                        Row(verticalAlignment = Alignment.Top) {
                                            Text("✨", fontSize = 14.sp)
                                            Spacer(modifier = Modifier.width(12.dp))
                                            Text(
                                                text = entry.aiResponse,
                                                style = MaterialTheme.typography.bodySmall,
                                                fontStyle = FontStyle.Italic,
                                                color = Color(0xFF2D4746).copy(alpha = 0.8f),
                                                lineHeight = 20.sp
                                            )
                                        }
                                    }
                                }

                                // --- REFLECT BUTTON AT THE BOTTOM ---
                                if (entry.whatHelped.isBlank() && entry.whatDidntHelp.isBlank()) {
                                    Spacer(modifier = Modifier.height(16.dp))
                                    OutlinedButton(
                                        onClick = { entryToReflect = entry },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(48.dp)
                                            .bounceClick(), // Press animation
                                        shape = RoundedCornerShape(12.dp),
                                        border = BorderStroke(1.5.dp, Color(0xFF5E8B88).copy(alpha = 0.7f)), // Thicker border
                                        colors = ButtonDefaults.outlinedButtonColors(
                                            contentColor = Color(0xFF2D4746), // High contrast text
                                            containerColor = Color(0xFF5E8B88).copy(alpha = 0.1f) // Subtle tint
                                        )
                                    ) {
                                        Text("Reflect on this day ✨", fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Reflection Dialog
        if (entryToReflect != null) {
            ReflectionDialog(
                onDismiss = { entryToReflect = null },
                onConfirm = { helped, didntHelp ->
                    vm.addReflection(entryToReflect!!, helped, didntHelp)
                    entryToReflect = null
                }
            )
        }
    }
}

@Composable
fun ReflectionDialog(onDismiss: () -> Unit, onConfirm: (String, String) -> Unit) {
    var helped by remember { mutableStateOf("") }
    var didntHelp by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            Button(
                onClick = { onConfirm(helped, didntHelp) },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5E8B88)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Save Reflection", fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", color = Color(0xFF2D4746))
            }
        },
        title = { Text("Daily Reflection", fontWeight = FontWeight.Bold, color = Color(0xFF2D4746)) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                OutlinedTextField(
                    value = helped,
                    onValueChange = { helped = it },
                    label = { Text("What helped today? ✨") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF5E8B88),
                        focusedLabelColor = Color(0xFF5E8B88)
                    )
                )
                OutlinedTextField(
                    value = didntHelp,
                    onValueChange = { didntHelp = it },
                    label = { Text("What didn't help? ☁️") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF5E8B88),
                        focusedLabelColor = Color(0xFF5E8B88)
                    )
                )
            }
        },
        shape = RoundedCornerShape(28.dp),
        containerColor = Color.White.copy(alpha = 0.95f)
    )
}
