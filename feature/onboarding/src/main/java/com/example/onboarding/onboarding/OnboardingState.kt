package com.example.onboarding.onboarding

import android.Manifest
import android.annotation.SuppressLint
import android.os.Build
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.runtime.Immutable
import com.example.design_system.theme.icons.AthlyIcons
import com.example.onboarding.R

internal val onboardingSteps: List<StepDesign> = buildList {
    add(StepDesign.FineLocation())
    add(StepDesign.BackgroundLocation())
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        add(StepDesign.Notifications())
    }
    add(StepDesign.BatteryOptimisation())
    add(StepDesign.OnboardingFinish())
}

@Immutable
data class OnboardingState(
    val steps: List<StepDesign> = onboardingSteps,
    val currentIndex: Int = 0,
)

sealed interface StepDesign {
    val titleRes: Int
    val descriptionRes: Int
    val lightIconRes: Int
    val darkIconRes: Int
    val style: Style

    enum class Style {
        OneButton, TwoButtons, NoButtons,
    }

    data class FineLocation(
        @param:StringRes override val titleRes: Int = R.string.location_fine_title,
        @param:StringRes override val descriptionRes: Int = R.string.location_fine_description,
        @param:DrawableRes override val lightIconRes: Int = AthlyIcons.Multicolored.FineLocationLight,
        @param:DrawableRes override val darkIconRes: Int = AthlyIcons.Multicolored.FineLocationDark,
        override val style: Style = Style.OneButton,
        val primaryButton: StepButton.Primary = StepButton.Primary(
            textRes = R.string.location_fine_button,
            permission = Manifest.permission.ACCESS_FINE_LOCATION,
        ),
    ) : StepDesign

    data class BackgroundLocation(
        @param:StringRes override val titleRes: Int = R.string.location_background_title,
        @param:StringRes override val descriptionRes: Int = R.string.location_background_description,
        @param:DrawableRes override val lightIconRes: Int = AthlyIcons.Multicolored.BackgroundLocationLight,
        @param:DrawableRes override val darkIconRes: Int = AthlyIcons.Multicolored.BackgroundLocationDark,
        override val style: Style = Style.OneButton,
        val primaryButton: StepButton.Primary = StepButton.Primary(
            textRes = R.string.location_background_button,
            permission = Manifest.permission.ACCESS_BACKGROUND_LOCATION,
        ),
    ) : StepDesign

    @SuppressLint("InlinedApi")
    data class Notifications(
        @param:StringRes override val titleRes: Int = R.string.notifications_title,
        @param:StringRes override val descriptionRes: Int = R.string.notifications_description,
        @param:DrawableRes override val lightIconRes: Int = AthlyIcons.Multicolored.NotificationsLight,
        @param:DrawableRes override val darkIconRes: Int = AthlyIcons.Multicolored.NotificationsDark,
        override val style: Style = Style.OneButton,
        val primaryButton: StepButton.Primary = StepButton.Primary(
            textRes = R.string.notifications_button,
            permission = Manifest.permission.POST_NOTIFICATIONS,
        ),
    ) : StepDesign

    data class BatteryOptimisation(
        @param:StringRes override val titleRes: Int = R.string.battery_optimization_title,
        @param:StringRes override val descriptionRes: Int = R.string.battery_optimization_description,
        @param:DrawableRes override val lightIconRes: Int = AthlyIcons.Multicolored.FineLocationLight,
        @param:DrawableRes override val darkIconRes: Int = AthlyIcons.Multicolored.FineLocationDark,
        override val style: Style = Style.TwoButtons,
        val primaryButton: StepButton.Primary = StepButton.Primary(
            textRes = R.string.battery_optimization_button,
            permission = Manifest.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS,
        ),
        val secondaryButton: StepButton.Secondary = StepButton.Secondary()
    ) : StepDesign

    data class OnboardingFinish(
        @param:StringRes override val titleRes: Int = R.string.onboarding_finish_title,
        @param:StringRes override val descriptionRes: Int = R.string.onboarding_finish_description,
        @param:DrawableRes override val lightIconRes: Int = AthlyIcons.Multicolored.OnboardingFinishLight,
        @param:DrawableRes override val darkIconRes: Int = AthlyIcons.Multicolored.OnboardingFinishDark,
        override val style: Style = Style.NoButtons,
    ) : StepDesign
}

sealed interface StepButton {
    val textRes: Int

    data class Primary(
        @param:StringRes override val textRes: Int,
        @param:StringRes val grantedTextRes: Int = R.string.permission_granted,
        val permission: String,
    ) : StepButton

    data class Secondary(
        @param:StringRes override val textRes: Int = R.string.skip
    ) : StepButton
}