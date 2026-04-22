package com.robert.mentalhealth.ui

import android.text.format.DateUtils
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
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

// 3. Button Press Feedback Modifier
fun Modifier.bounceClick() = composed {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.95f else 1f,
        animationSpec = tween(150),
        label = "bounce"
    )
    this.scale(scale)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    vm: HomeViewModel,
    onAdd: () -> Unit,
    onSupport: () -> Unit,
    onNotes: () -> Unit,
    onResources: () -> Unit,
    onInsights: () -> Unit
) {
    val entries by vm.entries.collectAsState()
    val weeklyAvg by vm.weeklyAverage.collectAsState()
    val insight by vm.moodInsight.collectAsState()
    val streak by vm.streakCount.collectAsState()

    // 4. Reach Out Button Pulse
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.03f,
        animationSpec = infiniteRepeatable(
            animation = tween(1800, easing = LinearOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseScale"
    )

    Box(modifier = Modifier.fillMaxSize()) {

        // 🌿 Background image (Misty background)
        Image(
            painter = painterResource(R.drawable.misty),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Scaffold(
            containerColor = Color.Transparent,
            floatingActionButton = {
                FloatingActionButton(
                    onClick = onAdd,
                    containerColor = Color(0xFF5E8B88).copy(alpha = 0.9f),
                    contentColor = Color.White,
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier
                        .padding(bottom = 24.dp, end = 12.dp)
                        .size(64.dp)
                        .shadow(12.dp, RoundedCornerShape(20.dp))
                        .bounceClick()
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add Entry", modifier = Modifier.size(32.dp))
                }
            }
        ) { pad ->

            Column(
                modifier = Modifier
                    .padding(pad)
                    .fillMaxSize()
            ) {

                Spacer(modifier = Modifier.height(48.dp)) 

                // 🖼️ HERO BANNER
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .padding(horizontal = 24.dp)
                ) {
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        shape = RoundedCornerShape(28.dp),
                        color = Color.White.copy(alpha = 0.1f)
                    ) {
                        Box {
                            Image(
                                painter = painterResource(R.drawable.calm),
                                contentDescription = null,
                                contentScale = ContentScale.Crop,
                                alpha = 0.8f,
                                modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(28.dp))
                            )

                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.4f)),
                                            startY = 150f
                                        )
                                    )
                            )

                            Column(
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(bottom = 20.dp, start = 24.dp, end = 24.dp)
                            ) {
                                Text(
                                    text = "Welcome back,",
                                    color = Color.White,
                                    style = MaterialTheme.typography.bodyLarge,
                                    fontWeight = FontWeight.Light
                                )
                                Text(
                                    text = "Check in with yourself",
                                    color = Color.White,
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // 🌿 UNIFIED CONTENT BOX
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(horizontal = 16.dp)
                        .padding(bottom = 16.dp)
                        .shadow(8.dp, RoundedCornerShape(32.dp)),
                    shape = RoundedCornerShape(32.dp),
                    color = Color.White.copy(alpha = 0.65f)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 20.dp)
                    ) {

                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.spacedBy(20.dp),
                            contentPadding = PaddingValues(top = 28.dp, bottom = 100.dp)
                        ) {

                            // 📊 MOOD TREND & DYNAMIC INSIGHT (Clickable to open MoodInsightsScreen)
                            item {
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { onInsights() }
                                        .bounceClick(),
                                    shape = RoundedCornerShape(24.dp),
                                    colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.4f)),
                                    border = androidx.compose.foundation.BorderStroke(1.dp, Color.White.copy(alpha = 0.5f))
                                ) {
                                    Column(modifier = Modifier.padding(20.dp)) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text("Recent Average", style = MaterialTheme.typography.labelMedium, color = Color(0xFF2D4746).copy(alpha = 0.7f))
                                                Text(
                                                    text = if (weeklyAvg > 0) "%.1f / 5.0".format(weeklyAvg) else "N/A",
                                                    style = MaterialTheme.typography.headlineSmall,
                                                    fontWeight = FontWeight.Bold,
                                                    color = Color(0xFF2D4746)
                                                )
                                            }
                                            Column(horizontalAlignment = Alignment.End) {
                                                // 🔥 Streak Indicator
                                                if (streak > 0) {
                                                    Surface(
                                                        shape = RoundedCornerShape(8.dp),
                                                        color = Color(0xFF5E8B88).copy(alpha = 0.15f)
                                                    ) {
                                                        Text(
                                                            text = "🔥 $streak Day Streak",
                                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                                            style = MaterialTheme.typography.labelSmall,
                                                            fontWeight = FontWeight.Bold,
                                                            color = Color(0xFF5E8B88)
                                                        )
                                                    }
                                                    Spacer(modifier = Modifier.height(4.dp))
                                                }

                                                Text(
                                                    text = when {
                                                        weeklyAvg >= 4 -> "Doing Great ✨"
                                                        weeklyAvg >= 3 -> "Steady 🌿"
                                                        weeklyAvg > 0 -> "Heads up 🧡"
                                                        else -> "Start tracking"
                                                    },
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    fontWeight = FontWeight.SemiBold,
                                                    color = Color(0xFF2D4746)
                                                )
                                                LinearProgressIndicator(
                                                    progress = { if (weeklyAvg > 0) weeklyAvg / 5f else 0f },
                                                    modifier = Modifier.width(100.dp).height(8.dp).padding(top = 8.dp),
                                                    color = Color(0xFF5E8B88),
                                                    trackColor = Color.White.copy(alpha = 0.3f),
                                                    strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
                                                )
                                            }
                                        }

                                        // 🧠 Dynamic Mood Insight Feedback
                                        Spacer(modifier = Modifier.height(16.dp))
                                        HorizontalDivider(color = Color(0xFF2D4746).copy(alpha = 0.1f))
                                        Spacer(modifier = Modifier.height(12.dp))

                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Surface(
                                                modifier = Modifier.size(36.dp),
                                                shape = RoundedCornerShape(10.dp),
                                                color = Color(insight.trendColor).copy(alpha = 0.15f)
                                            ) {
                                                Box(contentAlignment = Alignment.Center) {
                                                    Text(text = insight.emoji, fontSize = 18.sp)
                                                }
                                            }
                                            Spacer(modifier = Modifier.width(12.dp))
                                            Column {
                                                Text(
                                                    text = insight.message,
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    color = Color(0xFF2D4746).copy(alpha = 0.9f),
                                                    fontWeight = FontWeight.Medium
                                                )
                                                if (streak >= 3) {
                                                    Text(
                                                        text = "You've checked in $streak days in a row! Keep it up. 🚀",
                                                        style = MaterialTheme.typography.labelSmall,
                                                        color = Color(0xFF5E8B88),
                                                        fontWeight = FontWeight.Bold
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            // 🔘 ACTION BUTTONS
                            item {
                                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                        OutlinedButton(
                                            onClick = onSupport,
                                            modifier = Modifier.weight(1f).height(56.dp).bounceClick(),
                                            shape = RoundedCornerShape(16.dp),
                                            border = androidx.compose.foundation.BorderStroke(1.5.dp, Color(0xFF5E8B88).copy(alpha = 0.6f)),
                                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF2D4746))
                                        ) {
                                            Text("Support AI", fontWeight = FontWeight.SemiBold)
                                        }

                                        Button(
                                            onClick = onNotes,
                                            modifier = Modifier.weight(1f).height(56.dp).bounceClick(),
                                            shape = RoundedCornerShape(16.dp),
                                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5E8B88).copy(alpha = 0.85f))
                                        ) {
                                            Icon(Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(18.dp))
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text("Journal", fontWeight = FontWeight.SemiBold)
                                        }
                                    }

                                    // 🆘 Reach Out Button
                                    Button(
                                        onClick = onResources,
                                        modifier = Modifier.fillMaxWidth().height(56.dp).scale(pulseScale).bounceClick(),
                                        shape = RoundedCornerShape(16.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE57373).copy(alpha = 0.85f))
                                    ) {
                                        Icon(Icons.Default.Favorite, contentDescription = null, modifier = Modifier.size(20.dp))
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text("Reach Out", fontWeight = FontWeight.Bold)
                                    }
                                }
                            }

                            // 📜 RECENT MOODS
                            item {
                                Text(
                                    text = "Recent Moods",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF2D4746)
                                )
                            }

                            items(
                                items = entries,
                                key = { it.id }
                            ) { entry ->
                                MoodItem(
                                    entry = entry
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MoodItem(
    entry: MoodEntry
) {
    val timeAgo = DateUtils.getRelativeTimeSpanString(
        entry.createdAt,
        System.currentTimeMillis(),
        DateUtils.MINUTE_IN_MILLIS
    ).toString()

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.5f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        border = androidx.compose.foundation.BorderStroke(0.5.dp, Color.White.copy(alpha = 0.3f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    modifier = Modifier.size(44.dp),
                    shape = RoundedCornerShape(12.dp),
                    color = Color.White.copy(alpha = 0.3f)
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

                Column(modifier = Modifier.weight(1.0f)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Feeling ${entry.rating}/5",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF2D4746)
                        )
                        Text(
                            text = timeAgo,
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFF2D4746).copy(alpha = 0.5f)
                        )
                    }
                    Text(
                        text = if (entry.note.isBlank() || entry.note == "No note") "No reflections added" else entry.note,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF2D4746).copy(alpha = 0.7f),
                        maxLines = 1
                    )
                }
            }

            // 🤖 AI Response (Only visible after UNLOCKED)
            if (entry.aiSeen && entry.aiResponse.isNotBlank()) {
                Spacer(modifier = Modifier.height(12.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF5E8B88).copy(alpha = 0.1f), RoundedCornerShape(12.dp))
                        .padding(12.dp)
                ) {
                    Row(verticalAlignment = Alignment.Top) {
                        Text("✨", fontSize = 14.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = entry.aiResponse,
                            style = MaterialTheme.typography.bodySmall,
                            fontStyle = FontStyle.Italic,
                            color = Color(0xFF2D4746).copy(alpha = 0.8f)
                        )
                    }
                }
            }

            // ➕ Reflection: What Helped / What Didn't (Cloudy moment first, then A little win)
            if (entry.whatDidntHelp.isNotBlank()) {
                Spacer(modifier = Modifier.height(12.dp))
                Text("Cloudy moment: ☁️", style = MaterialTheme.typography.labelSmall, color = Color(0xFFE57373))
                Text(text = entry.whatDidntHelp, style = MaterialTheme.typography.bodyMedium, color = Color(0xFF2D4746).copy(alpha = 0.8f))
            }

            if (entry.whatHelped.isNotBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text("A little win: ✨", style = MaterialTheme.typography.labelSmall, color = Color(0xFF4CAF50))
                Text(text = entry.whatHelped, style = MaterialTheme.typography.bodyMedium, color = Color(0xFF2D4746).copy(alpha = 0.8f))
            }
        }
    }
}
