package com.example.onboarding.onboarding

import android.Manifest
import android.os.Build
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.runtime.Immutable
import com.example.design_system.theme.icons.AthlyIcons
import com.example.onboarding.R

private val onboardingSteps = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
    listOf(
        OnboardingState.OnboardingStep(
            darkThemeIconRes = AthlyIcons.Multicolored.FineLocationDark,
            lightThemeIconRes = AthlyIcons.Multicolored.FineLocationLight,
            titleRes = R.string.location_fine_title,
            descriptionRes = R.string.location_fine_description,
            onboardingStepType = OnboardingState.OnboardingStepType.LOCATION_FINE,
            onboardingButton = OnboardingState.OnboardingStep.OnboardingButton(
                textRes = R.string.location_fine_button,
                permission = Manifest.permission.ACCESS_FINE_LOCATION,
                enabled = true
            ),
        ),
        OnboardingState.OnboardingStep(
            darkThemeIconRes = AthlyIcons.Multicolored.BackgroundLocationDark,
            lightThemeIconRes = AthlyIcons.Multicolored.BackgroundLocationLight,
            titleRes = R.string.location_background_title,
            descriptionRes = R.string.location_background_description,
            onboardingStepType = OnboardingState.OnboardingStepType.LOCATION_BACKGROUND,
            onboardingButton = OnboardingState.OnboardingStep.OnboardingButton(
                textRes = R.string.location_background_button,
                permission = Manifest.permission.ACCESS_BACKGROUND_LOCATION,
                enabled = true
            ),
        ),
        OnboardingState.OnboardingStep(
            darkThemeIconRes = AthlyIcons.Multicolored.NotificationsDark,
            lightThemeIconRes = AthlyIcons.Multicolored.NotificationsLight,
            titleRes = R.string.notifications_title,
            descriptionRes = R.string.notifications_description,
            onboardingStepType = OnboardingState.OnboardingStepType.NOTIFICATIONS,
            onboardingButton = OnboardingState.OnboardingStep.OnboardingButton(
                textRes = R.string.notifications_button,
                permission = Manifest.permission.POST_NOTIFICATIONS,
                enabled = true
            ),
        ),
        OnboardingState.OnboardingStep(
            darkThemeIconRes = AthlyIcons.Multicolored.OnboardingFinishDark,
            lightThemeIconRes = AthlyIcons.Multicolored.OnboardingFinishLight,
            titleRes = R.string.onboarding_finish_title,
            descriptionRes = R.string.onboarding_finish_description,
            onboardingStepType = OnboardingState.OnboardingStepType.FINISH,
        )
    )
} else {
    listOf(
        OnboardingState.OnboardingStep(
            darkThemeIconRes = AthlyIcons.Multicolored.FineLocationDark,
            lightThemeIconRes = AthlyIcons.Multicolored.FineLocationLight,
            titleRes = R.string.location_fine_title,
            descriptionRes = R.string.location_fine_description,
            onboardingStepType = OnboardingState.OnboardingStepType.LOCATION_FINE,
            onboardingButton = OnboardingState.OnboardingStep.OnboardingButton(
                textRes = R.string.location_fine_button,
                permission = Manifest.permission.ACCESS_FINE_LOCATION,
                enabled = true
            ),
        ),
        OnboardingState.OnboardingStep(
            darkThemeIconRes = AthlyIcons.Multicolored.BackgroundLocationDark,
            lightThemeIconRes = AthlyIcons.Multicolored.BackgroundLocationLight,
            titleRes = R.string.location_background_title,
            descriptionRes = R.string.location_background_description,
            onboardingStepType = OnboardingState.OnboardingStepType.LOCATION_BACKGROUND,
            onboardingButton = OnboardingState.OnboardingStep.OnboardingButton(
                textRes = R.string.location_background_button,
                permission = Manifest.permission.ACCESS_BACKGROUND_LOCATION,
                enabled = true
            ),
        ),
        OnboardingState.OnboardingStep(
            darkThemeIconRes = AthlyIcons.Multicolored.OnboardingFinishDark,
            lightThemeIconRes = AthlyIcons.Multicolored.OnboardingFinishLight,
            titleRes = R.string.onboarding_finish_title,
            descriptionRes = R.string.onboarding_finish_description,
            onboardingStepType = OnboardingState.OnboardingStepType.FINISH,
        )
    )
}

@Immutable
data class OnboardingState(
    val steps: List<OnboardingStep> = onboardingSteps,
    val currentStep: OnboardingStep = onboardingSteps[0]
) {
    enum class OnboardingStepType {
        LOCATION_FINE, LOCATION_BACKGROUND, NOTIFICATIONS, FINISH;
        fun typeToPage() =
            when(this) {
                LOCATION_FINE -> 1
                LOCATION_BACKGROUND -> 2
                NOTIFICATIONS -> 3
                FINISH -> 4
            }
    }

    @Immutable
    data class OnboardingStep(
        @param:DrawableRes val darkThemeIconRes: Int = AthlyIcons.Multicolored.FineLocationDark,
        @param:DrawableRes val lightThemeIconRes: Int = AthlyIcons.Multicolored.FineLocationLight,
        @param:StringRes val titleRes: Int = R.string.location_fine_title,
        @param:StringRes val descriptionRes: Int = R.string.location_fine_description,
        val onboardingStepType: OnboardingStepType = OnboardingStepType.LOCATION_FINE,
        val onboardingButton: OnboardingButton? = null,
    ) {
        @Immutable
        data class OnboardingButton(
            @param:StringRes val textRes: Int? = null,
            val permission: String? = null,
            val enabled: Boolean? = null,
        )
    }
}