package com.robert.mentalhealth.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.Lock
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.robert.mentalhealth.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuthScreen(
    vm: AuthViewModel,
    isSignUp: Boolean,
    onAuthenticated: () -> Unit,
    onTriggerBiometric: (onSuccess: () -> Unit) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var pin by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    
    val userName by vm.userName.collectAsState()

    // Auto-trigger biometric on login screen
    LaunchedEffect(Unit) {
        if (!isSignUp) {
            onTriggerBiometric(onAuthenticated)
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(R.drawable.misty),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.4f)),
                        startY = 300f
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(12.dp, RoundedCornerShape(32.dp)),
                shape = RoundedCornerShape(32.dp),
                color = Color.White.copy(alpha = 0.75f),
                border = androidx.compose.foundation.BorderStroke(0.5.dp, Color.White.copy(alpha = 0.5f))
            ) {
                Column(
                    modifier = Modifier.padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    Surface(
                        modifier = Modifier.size(64.dp),
                        shape = CircleShape,
                        color = Color(0xFF5E8B88).copy(alpha = 0.15f)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                if (isSignUp) Icons.Default.Lock else Icons.Default.Fingerprint,
                                contentDescription = null,
                                tint = Color(0xFF5E8B88),
                                modifier = Modifier.size(32.dp)
                            )
                        }
                    }

                    Text(
                        text = if (isSignUp) "Welcome" else "Welcome back,\n$userName",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF2D4746),
                        textAlign = TextAlign.Center
                    )

                    if (isSignUp) {
                        OutlinedTextField(
                            value = name,
                            onValueChange = { name = it },
                            label = { Text("Your Name") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color(0xFF5E8B88),
                                focusedLabelColor = Color(0xFF5E8B88)
                            )
                        )
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = if (isSignUp) "Create a 4-digit PIN" else "Enter your PIN to unlock",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFF2D4746).copy(alpha = 0.7f)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        OutlinedTextField(
                            value = pin,
                            onValueChange = { 
                                if (it.length <= 4 && it.all { char -> char.isDigit() }) {
                                    pin = it
                                    if (it.length == 4 && !isSignUp) {
                                        if (vm.validatePin(it)) {
                                            onAuthenticated()
                                        } else {
                                            error = "Incorrect PIN"
                                            pin = ""
                                        }
                                    }
                                }
                            },
                            visualTransformation = PasswordVisualTransformation(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.width(150.dp),
                            textStyle = LocalTextStyle.current.copy(
                                textAlign = TextAlign.Center,
                                fontSize = 24.sp,
                                letterSpacing = 8.sp,
                                fontWeight = FontWeight.Bold
                            ),
                            shape = RoundedCornerShape(16.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color(0xFF5E8B88),
                                errorBorderColor = Color.Red.copy(alpha = 0.5f)
                            ),
                            isError = error != null
                        )
                    }

                    if (error != null) {
                        Text(error!!, color = Color.Red.copy(alpha = 0.7f), style = MaterialTheme.typography.labelMedium)
                    }

                    if (isSignUp) {
                        Button(
                            onClick = {
                                if (name.isNotBlank() && pin.length == 4) {
                                    vm.signUp(name, pin)
                                    onAuthenticated()
                                } else {
                                    error = "Please enter name and 4-digit PIN"
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp)
                                .bounceClick(),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5E8B88))
                        ) {
                            Text("Start Journey", fontWeight = FontWeight.Bold)
                        }
                    } else {
                        // Biometric shortcut button
                        TextButton(
                            onClick = { onTriggerBiometric(onAuthenticated) }
                        ) {
                            Text("Use Biometric Unlock", color = Color(0xFF5E8B88))
                        }
                    }
                }
            }
        }
    }
}
