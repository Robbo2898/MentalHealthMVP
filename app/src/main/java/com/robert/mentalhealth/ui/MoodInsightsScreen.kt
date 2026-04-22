package com.robert.mentalhealth.ui

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.robert.mentalhealth.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MoodInsightsScreen(vm: HomeViewModel, onBack: () -> Unit) {
    val entries by vm.entries.collectAsState()
    val weeklyAvg by vm.weeklyAverage.collectAsState()
    
    val chartEntries = remember(entries) { entries.take(7).reversed() }
    val chartData = chartEntries.map { it.rating.toFloat() }

    val dynamicInsight = remember(chartData) {
        if (chartData.size < 2) "Keep tracking to see your journey."
        else {
            val firstHalf = chartData.take(chartData.size / 2).average()
            val secondHalf = chartData.takeLast(chartData.size / 2).average()
            when {
                secondHalf > firstHalf + 0.5 -> "Your mood is clearly lifting! Keep doing what you're doing. 🌟"
                secondHalf < firstHalf - 0.5 -> "Your mood dipped recently, but it’s starting to improve. Be kind to yourself. ❤️"
                else -> "You're staying beautifully steady this week. 🌿"
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(painter = painterResource(R.drawable.misty), contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
        Box(modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(colors = listOf(Color.White.copy(alpha = 0.3f), Color(0xFF5E8B88).copy(alpha = 0.4f)))))

        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = { Text("Mood Insights", fontWeight = FontWeight.Bold, color = Color.White) },
                    navigationIcon = {
                        IconButton(onClick = onBack, modifier = Modifier.bounceClick()) { 
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White) 
                        } 
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
                )
            }
        ) { pad ->
            Column(modifier = Modifier.padding(pad).fillMaxSize().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(24.dp)) {
                Card(modifier = Modifier.fillMaxWidth().shadow(8.dp, RoundedCornerShape(32.dp)), shape = RoundedCornerShape(32.dp), colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.75f)), border = androidx.compose.foundation.BorderStroke(0.5.dp, Color.White.copy(alpha = 0.5f))) {
                    Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Weekly Average", style = MaterialTheme.typography.labelLarge, color = Color(0xFF2D4746).copy(alpha = 0.6f))
                        Text(text = if (weeklyAvg > 0) "%.1f / 5.0".format(weeklyAvg) else "N/A", style = MaterialTheme.typography.displayMedium, fontWeight = FontWeight.Bold, color = Color(0xFF2D4746))
                    }
                }

                Card(modifier = Modifier.fillMaxWidth().shadow(8.dp, RoundedCornerShape(32.dp)), shape = RoundedCornerShape(32.dp), colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.75f)), border = androidx.compose.foundation.BorderStroke(0.5.dp, Color.White.copy(alpha = 0.5f))) {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Text("Your Mood This Week", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color(0xFF2D4746))
                        Spacer(modifier = Modifier.height(24.dp))

                        if (chartData.size >= 2) {
                            Column(modifier = Modifier.fillMaxWidth()) {
                                Row(modifier = Modifier.fillMaxWidth().height(200.dp)) {
                                    Column(
                                        modifier = Modifier.fillMaxHeight().padding(end = 12.dp, bottom = 12.dp),
                                        verticalArrangement = Arrangement.SpaceBetween,
                                        horizontalAlignment = Alignment.End
                                    ) {
                                        listOf("Great", "Good", "Okay", "Low", "Struggling").forEach { label ->
                                            Text(
                                                text = label,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = Color(0xFF2D4746).copy(alpha = 0.9f),
                                                fontWeight = FontWeight.Medium,
                                                fontSize = 9.sp
                                            )
                                        }
                                    }

                                    MoodLineChart(data = chartData, modifier = Modifier.fillMaxSize().padding(bottom = 12.dp), lineColor = Color(0xFF5E8B88))
                                }
                                
                                Row(modifier = Modifier.fillMaxWidth().padding(start = 64.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                                    chartEntries.forEachIndexed { index, _ ->
                                        val isLast = index == chartEntries.size - 1
                                        Text(
                                            text = "Day ${index + 1}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (isLast) Color(0xFF2D4746) else Color(0xFF2D4746).copy(alpha = 0.8f),
                                            fontWeight = if (isLast) FontWeight.ExtraBold else FontWeight.Normal,
                                            fontSize = 9.sp
                                        )
                                    }
                                }
                                
                                Spacer(modifier = Modifier.height(20.dp))
                                HorizontalDivider(color = Color(0xFF2D4746).copy(alpha = 0.1f))
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(text = dynamicInsight, style = MaterialTheme.typography.bodyMedium, color = Color(0xFF2D4746).copy(alpha = 0.9f), fontWeight = FontWeight.Medium, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
                            }
                        } else {
                            Box(modifier = Modifier.height(200.dp).fillMaxWidth(), contentAlignment = Alignment.Center) {
                                Text("Add more entries to see your trend", color = Color.Gray, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MoodLineChart(data: List<Float>, modifier: Modifier = Modifier, lineColor: Color) {
    val pathProgress = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        pathProgress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 1200, easing = LinearOutSlowInEasing)
        )
    }

    Canvas(modifier = modifier) {
        val width = size.width
        val height = size.height
        val spacing = if (data.size > 1) width / (data.size - 1) else 0f
        val maxRating = 5f
        fun getY(rating: Float) = height - ((rating - 1) / (maxRating - 1)) * height
        
        val dashEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)
        for (i in 0..4) {
            val y = height - (i.toFloat() / 4f) * height
            drawLine(color = Color.LightGray.copy(alpha = 0.3f), start = Offset(0f, y), end = Offset(width, y), strokeWidth = 1.dp.toPx(), pathEffect = dashEffect)
        }

        val points = data.mapIndexed { index, rating -> Offset(x = index * spacing, y = getY(rating)) }
        
        clipRect(right = width * pathProgress.value) {
            if (points.isNotEmpty()) {
                val path = Path().apply {
                    moveTo(points[0].x, points[0].y)
                    for (i in 1 until points.size) {
                        val prevPoint = points[i - 1]
                        val currPoint = points[i]
                        val controlPoint1 = Offset(prevPoint.x + (currPoint.x - prevPoint.x) / 2, prevPoint.y)
                        val controlPoint2 = Offset(prevPoint.x + (currPoint.x - prevPoint.x) / 2, currPoint.y)
                        cubicTo(controlPoint1.x, controlPoint1.y, controlPoint2.x, controlPoint2.y, currPoint.x, currPoint.y)
                    }
                }
                drawPath(path = path, color = lineColor, style = Stroke(width = 4.dp.toPx(), cap = StrokeCap.Round))

                points.forEachIndexed { index, point ->
                    val isLast = index == points.size - 1
                    drawCircle(color = lineColor, radius = if (isLast) 8.dp.toPx() else 5.dp.toPx(), center = point)
                    drawCircle(color = Color.White, radius = if (isLast) 4.dp.toPx() else 2.dp.toPx(), center = point)
                }
            }
        }
    }
}
