package com.example.onboarding.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.common.ui.effects.CommonUiEffect
import com.example.design_system.components.snackbars.AthlySnackbarHost
import com.example.design_system.theme.theme.mColors
import com.example.design_system.theme.theme.mDimens
import com.example.onboarding.ui_components.BottomBar
import com.example.onboarding.ui_components.OnboardingPage
import kotlinx.coroutines.launch

@Composable
internal fun Onboarding(
    state: OnboardingState,
    snackbarHostState: SnackbarHostState,
    onIntent: (OnboardingIntent) -> Unit,
    onCommonUiEffect: (CommonUiEffect?) -> Unit
) {
    val pagerState = rememberPagerState(
        initialPage = state.currentIndex,
        pageCount = { state.steps.size },
    )
    val animationScope = rememberCoroutineScope()

    LaunchedEffect(pagerState.currentPage) {
        if (state.currentIndex != pagerState.currentPage) {
            onIntent(OnboardingIntent.SetPage(pagerState.currentPage))
            onCommonUiEffect(null)
        }
    }

    LaunchedEffect(state.currentIndex) {
        if (pagerState.currentPage != state.currentIndex) {
            animationScope.launch {
                pagerState.animateScrollToPage(state.currentIndex)
                onCommonUiEffect(null)
            }
        }
    }

    Scaffold(
        snackbarHost = { AthlySnackbarHost(snackbarHostState) },
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            BottomBar(
                modifier = Modifier.height(100.dp),
                currentIndex = state.currentIndex,
                totalSteps = state.steps.size,
                onIntent = onIntent
            )
        },
    ) { innerPadding ->
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxSize()
                .background(mColors.background)
                .padding(innerPadding)
        ) { page ->
            OnboardingPage(
                stepContent = state.steps[page],
                onCommonEffect = onCommonUiEffect,
                onIntent = onIntent,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(mDimens.paddingLarge),
            )
        }
    }
}