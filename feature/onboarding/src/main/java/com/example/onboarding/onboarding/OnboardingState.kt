package com.example.onboarding.onboarding

import android.Manifest
import android.os.Build
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.runtime.Immutable
import com.example.design_system.theme.icons.AthlyIcons
import com.example.onboarding.R

internal val onboardingSteps: List<OnboardingState.OnboardingStep> = buildList {
    add(
        OnboardingState.OnboardingStep(
            type = OnboardingState.OnboardingStepType.LOCATION_FINE,
            darkThemeIconRes = AthlyIcons.Multicolored.FineLocationDark,
            lightThemeIconRes = AthlyIcons.Multicolored.FineLocationLight,
            titleRes = R.string.location_fine_title,
            descriptionRes = R.string.location_fine_description,
            button = OnboardingState.OnboardingButton(
                permission = Manifest.permission.ACCESS_FINE_LOCATION,
                textRes = R.string.location_fine_button,
            )
        )
    )
    add(
        OnboardingState.OnboardingStep(
            type = OnboardingState.OnboardingStepType.LOCATION_BACKGROUND,
            darkThemeIconRes = AthlyIcons.Multicolored.BackgroundLocationDark,
            lightThemeIconRes = AthlyIcons.Multicolored.BackgroundLocationLight,
            titleRes = R.string.location_background_title,
            descriptionRes = R.string.location_background_description,
            button = OnboardingState.OnboardingButton(
                permission = Manifest.permission.ACCESS_BACKGROUND_LOCATION,
                textRes = R.string.location_background_button,
                permissionInSettings = true
            )
        )
    )
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        add(
            OnboardingState.OnboardingStep(
                type = OnboardingState.OnboardingStepType.NOTIFICATIONS,
                darkThemeIconRes = AthlyIcons.Multicolored.NotificationsDark,
                lightThemeIconRes = AthlyIcons.Multicolored.NotificationsLight,
                titleRes = R.string.notifications_title,
                descriptionRes = R.string.notifications_description,
                button = OnboardingState.OnboardingButton(
                    permission = Manifest.permission.POST_NOTIFICATIONS,
                    textRes = R.string.notifications_button,
                )
            )
        )
    }
    add(
        OnboardingState.OnboardingStep(
            type = OnboardingState.OnboardingStepType.FINISH,
            darkThemeIconRes = AthlyIcons.Multicolored.OnboardingFinishDark,
            lightThemeIconRes = AthlyIcons.Multicolored.OnboardingFinishLight,
            titleRes = R.string.onboarding_finish_title,
            descriptionRes = R.string.onboarding_finish_description
        )
    )
}

@Immutable
data class OnboardingState(
    val steps: List<OnboardingStep> = onboardingSteps,
    val currentIndex: Int = 0,
) {
    enum class OnboardingStepType {
        LOCATION_FINE, BATTERY_OPTIMISATION, LOCATION_BACKGROUND, NOTIFICATIONS, FINISH
    }

    @Immutable
    data class OnboardingStep(
        val type: OnboardingStepType,
        @param:DrawableRes val darkThemeIconRes: Int,
        @param:DrawableRes val lightThemeIconRes: Int,
        @param:StringRes val titleRes: Int,
        @param:StringRes val descriptionRes: Int,
        val button: OnboardingButton? = null,
    )

    @Immutable
    data class OnboardingButton(
        val permission: String,
        @param:StringRes val textRes: Int,
        @param:StringRes val permissionGrantedRes: Int = R.string.permission_granted,
        val permissionInSettings: Boolean = false
    )

}