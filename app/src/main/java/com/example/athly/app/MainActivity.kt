package com.example.athly.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.athly.navigation.NavGraph
import com.example.athly.starting.AppStartingVM
import com.example.design_system.theme.theme.AthlyTheme
import com.example.domain.onboarding.models.OnboardingState
import com.example.onboarding.navigation.OnboardingRoute
import com.example.track.navigation.TrackRoute
import org.koin.androidx.compose.koinViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val appStartingVM = koinViewModel<AppStartingVM>()
            val appStartingState by appStartingVM.state.collectAsStateWithLifecycle()

            AthlyTheme {
                if (appStartingState.onboardingState !is OnboardingState.Loading) {
                    val startDestination = when (appStartingState.onboardingState) {
                        OnboardingState.Passed -> TrackRoute
                        else -> OnboardingRoute
                    }
                    NavGraph(startDestination)
                }
            }
        }
    }
}