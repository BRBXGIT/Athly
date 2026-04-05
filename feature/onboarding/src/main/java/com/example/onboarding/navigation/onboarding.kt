package com.example.onboarding.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.common.navigation.NavigationBase
import com.example.common.ui_helpers.effects.HandleCommonEffects
import com.example.onboarding.onboarding.Onboarding
import com.example.onboarding.onboarding.OnboardingIntent
import com.example.onboarding.onboarding.OnboardingVM
import kotlinx.serialization.Serializable
import org.koin.androidx.compose.koinViewModel

@Serializable
data object OnboardingRoute : NavigationBase

fun NavGraphBuilder.onboarding(
    navController: NavController
) = composable<OnboardingRoute> {
    val onboardingVM = koinViewModel<OnboardingVM>()
    val state by onboardingVM.state.collectAsStateWithLifecycle()

    BackHandler(enabled = state.currentIndex > 0) {
        onboardingVM.sendIntent(OnboardingIntent.ChangeToPreviousPage)
    }

    val snackbarHostState = remember { SnackbarHostState() }
    val effects = onboardingVM.effects
    HandleCommonEffects(
        effects = effects,
        navController = navController,
        snackbarHostState = snackbarHostState
    )

    Onboarding(
        state = state,
        snackbarHostState = snackbarHostState,
        onIntent = onboardingVM::sendIntent,
        onEffect = onboardingVM::sendEffect
    )
}