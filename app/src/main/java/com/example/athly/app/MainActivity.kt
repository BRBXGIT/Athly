package com.example.athly.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.athly.navigation.NavGraph
import com.example.athly.starting.AppStartingVM
import com.example.design_system.theme.theme.AthlyTheme
import com.example.domain.onboarding.models.DomainOnboardingState
import com.example.onboarding.navigation.OnboardingRoute
import com.example.track.navigation.HomeRoute
import org.koin.androidx.compose.koinViewModel

internal class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val appStartingVM = koinViewModel<AppStartingVM>()
            val appStartingState by appStartingVM.state.collectAsStateWithLifecycle()

            AthlyTheme {
                if (appStartingState.domainOnboardingState !is DomainOnboardingState.Loading) {
                    val startDestination = when (appStartingState.domainOnboardingState) {
                        DomainOnboardingState.Passed -> HomeRoute
                        else -> OnboardingRoute
                    }
                    NavGraph(startDestination)
                }
            }
        }
    }
}