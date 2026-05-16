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
    val collageIcons: CollageIcons

    data class FineLocation(
        @param:StringRes override val titleRes: Int = R.string.location_fine_title,
        @param:StringRes override val descriptionRes: Int = R.string.location_fine_description,
        override val collageIcons: CollageIcons = CollageIcons(
            topStartIcon = AthlyIcons.Outlined.Clock,
            bottomStartIcon = AthlyIcons.Outlined.Stop,
            centerIcon = AthlyIcons.Outlined.PointOnMap,
            topEndIcon = AthlyIcons.Outlined.Map,
            bottomEndIcon = AthlyIcons.Filled.Hand,
        ),
        val primaryButton: StepButton.Primary = StepButton.Primary(
            textRes = R.string.location_fine_button,
            permission = Manifest.permission.ACCESS_FINE_LOCATION,
        ),
    ) : StepDesign

    data class BackgroundLocation(
        @param:StringRes override val titleRes: Int = R.string.location_background_title,
        @param:StringRes override val descriptionRes: Int = R.string.location_background_description,
        override val collageIcons: CollageIcons = CollageIcons(
            topStartIcon = AthlyIcons.Filled.Star,
            bottomStartIcon = AthlyIcons.Outlined.Eye,
            centerIcon = AthlyIcons.Outlined.Gps,
            topEndIcon = AthlyIcons.Filled.MusicNote,
            bottomEndIcon = AthlyIcons.Outlined.Pallete,
        ),
        val primaryButton: StepButton.Primary = StepButton.Primary(
            textRes = R.string.location_background_button,
            permission = Manifest.permission.ACCESS_BACKGROUND_LOCATION,
        ),
    ) : StepDesign

    @SuppressLint("InlinedApi")
    data class Notifications(
        @param:StringRes override val titleRes: Int = R.string.notifications_title,
        @param:StringRes override val descriptionRes: Int = R.string.notifications_description,
        override val collageIcons: CollageIcons = CollageIcons(
            topStartIcon = AthlyIcons.Filled.Info,
            bottomStartIcon = AthlyIcons.Outlined.Fire,
            centerIcon = AthlyIcons.Outlined.PhoneVibration,
            topEndIcon = AthlyIcons.Filled.HandStars,
            bottomEndIcon = AthlyIcons.Outlined.Balls,
        ),
        val primaryButton: StepButton.Primary = StepButton.Primary(
            textRes = R.string.notifications_button,
            permission = Manifest.permission.POST_NOTIFICATIONS,
        ),
    ) : StepDesign

    data class BatteryOptimisation(
        @param:StringRes override val titleRes: Int = R.string.battery_optimization_title,
        @param:StringRes override val descriptionRes: Int = R.string.battery_optimization_description,
        override val collageIcons: CollageIcons = CollageIcons(
            topStartIcon = AthlyIcons.Outlined.History,
            bottomStartIcon = AthlyIcons.Outlined.Gameboy,
            centerIcon = AthlyIcons.Outlined.Battery,
            topEndIcon = AthlyIcons.Filled.MagicStick,
            bottomEndIcon = AthlyIcons.Outlined.Lightbulb,
        ),
        val primaryButton: StepButton.Primary = StepButton.Primary(
            textRes = R.string.battery_optimization_button,
            grantedTextRes = R.string.battery_optimization_disabled,
            permission = Manifest.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS,
        ),
        val secondaryButton: StepButton.Secondary = StepButton.Secondary()
    ) : StepDesign

    data class OnboardingFinish(
        @param:StringRes override val titleRes: Int = R.string.onboarding_finish_title,
        @param:StringRes override val descriptionRes: Int = R.string.onboarding_finish_description,
        override val collageIcons: CollageIcons = CollageIcons(
            topStartIcon = AthlyIcons.Outlined.Whisk,
            bottomStartIcon = AthlyIcons.Filled.Flag,
            centerIcon = AthlyIcons.Outlined.CheckCircle,
            topEndIcon = AthlyIcons.Filled.Heart,
            bottomEndIcon = AthlyIcons.Outlined.Cycling,
        ),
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
        @param:StringRes override val textRes: Int = R.string.skip,
    ) : StepButton
}

data class CollageIcons(
    @param:DrawableRes val topStartIcon: Int,
    @param:DrawableRes val bottomStartIcon: Int,
    @param:DrawableRes val centerIcon: Int,
    @param:DrawableRes val topEndIcon: Int,
    @param:DrawableRes val bottomEndIcon: Int,
)