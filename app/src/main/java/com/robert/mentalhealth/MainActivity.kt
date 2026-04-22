package com.robert.mentalhealth

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.biometric.BiometricPrompt
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.robert.mentalhealth.ui.*
import com.robert.mentalhealth.ui.theme.AppTheme

class MainActivity : FragmentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val app = application as App

        setContent {
            AppTheme {
                val nav = rememberNavController()
                val vm: HomeViewModel = viewModel(factory = HomeVmFactory(app.repo))
                val authVm: AuthViewModel = viewModel()
                val isRegistered by authVm.isRegistered.collectAsState()

                // 1. Screen Transitions: Fade-in + slight upward slide
                val enterTransition = fadeIn(animationSpec = tween(400)) + 
                        slideInVertically(animationSpec = tween(400), initialOffsetY = { it / 20 })
                val exitTransition = fadeOut(animationSpec = tween(400))

                NavHost(
                    navController = nav, 
                    startDestination = if (isRegistered) "login" else "signup",
                    enterTransition = { enterTransition },
                    exitTransition = { exitTransition },
                    popEnterTransition = { enterTransition },
                    popExitTransition = { exitTransition }
                ) {
                    composable("signup") {
                        AuthScreen(
                            vm = authVm,
                            isSignUp = true,
                            onAuthenticated = { 
                                nav.navigate("home") {
                                    popUpTo("signup") { inclusive = true }
                                }
                            },
                            onTriggerBiometric = { onSuccess -> showBiometricPrompt(onSuccess) }
                        )
                    }
                    composable("login") {
                        AuthScreen(
                            vm = authVm,
                            isSignUp = false,
                            onAuthenticated = { 
                                nav.navigate("home") {
                                    popUpTo("login") { inclusive = true }
                                }
                            },
                            onTriggerBiometric = { onSuccess -> showBiometricPrompt(onSuccess) }
                        )
                    }
                    composable("home") {
                        HomeScreen(
                            vm = vm,
                            onAdd = { nav.navigate("add") },
                            onSupport = { nav.navigate("support") },
                            onNotes = { nav.navigate("notes") },
                            onResources = { nav.navigate("resources") },
                            onInsights = { nav.navigate("insights") }
                        )
                    }
                    composable("add") {
                        AddEntryScreen(
                            vm = vm,
                            onBack = { nav.popBackStack() }
                        )
                    }
                    composable("support") {
                        SupportScreen(
                            vm = vm,
                            onBack = { nav.popBackStack() },
                            onResources = { nav.navigate("resources") }
                        )
                    }
                    composable("notes") {
                        NotesScreen(
                            vm = vm,
                            onBack = { nav.popBackStack() }
                        )
                    }
                    composable("resources") {
                        ResourcesScreen(
                            onBack = { nav.popBackStack() }
                        )
                    }
                    composable("insights") {
                        MoodInsightsScreen(
                            vm = vm,
                            onBack = { nav.popBackStack() }
                        )
                    }
                }
            }
        }
    }

    private fun showBiometricPrompt(onAuthenticated: () -> Unit) {
        val executor = ContextCompat.getMainExecutor(this)
        val biometricPrompt = BiometricPrompt(this, executor,
            object : BiometricPrompt.AuthenticationCallback() {
                override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                    super.onAuthenticationSucceeded(result)
                    onAuthenticated()
                }
            })

        val promptInfo = BiometricPrompt.PromptInfo.Builder()
            .setTitle("Biometric Login")
            .setSubtitle("Log in using your biometric credential")
            .setNegativeButtonText("Use PIN")
            .build()

        biometricPrompt.authenticate(promptInfo)
    }
}
