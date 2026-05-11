package com.example.onboarding.ui_components

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.PowerManager
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.core.net.toUri
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import com.example.common.ui_helpers.effects.UiEffect
import com.example.design_system.components.icons.AthlyIcon
import com.example.design_system.theme.icons.AthlyIcons
import com.example.design_system.theme.theme.AthlyTheme
import com.example.design_system.theme.theme.mColors
import com.example.design_system.theme.theme.mDimens
import com.example.design_system.theme.theme.mShapes
import com.example.design_system.theme.theme.mTypography
import com.example.onboarding.R
import com.example.onboarding.onboarding.OnboardingIntent
import com.example.onboarding.onboarding.StepDesign

@Composable
private fun ButtonsHeaderDesign(
    modifier: Modifier = Modifier,
    @StringRes titleRes: Int,
    @StringRes descriptionRes: Int,
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(mDimens.spacingMedium),
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier,
    ) {
        Text(
            textAlign = TextAlign.Center,
            text = stringResource(titleRes),
            style = mTypography.displayMedium.copy(
                fontSize = 32.sp
            ),
        )

        Text(
            textAlign = TextAlign.Center,
            text = stringResource(descriptionRes),
            style = mTypography.bodyLarge.copy(
                color = mColors.onSurfaceVariant
            ),
        )
    }
}

@Composable
private fun BodyDesign(modifier: Modifier = Modifier) {
    IconCollage(modifier)
}

@Composable
private fun PrimaryButton(
    modifier: Modifier = Modifier,
    @StringRes buttonDisabledTextRes: Int,
    @StringRes buttonEnabledTextRes: Int,
    enabled: Boolean,
    onButtonClick: () -> Unit,
) {
    Button(
        enabled = enabled,
        onClick = onButtonClick,
        modifier = modifier
    ) {
        Text(
            modifier = Modifier.padding(mDimens.paddingSmall),
            text = stringResource(if (!enabled) buttonDisabledTextRes else buttonEnabledTextRes),
            style = mTypography.titleMedium
        )
    }
}

@Composable
private fun SecondaryButton(
    modifier: Modifier = Modifier,
    @StringRes buttonText: Int,
    onButtonClick: () -> Unit,
) {
    TextButton(
        onClick = onButtonClick,
        modifier = modifier
    ) {
        Text(
            modifier = Modifier.padding(mDimens.paddingSmall),
            text = stringResource(buttonText),
            style = mTypography.titleMedium
        )
    }
}

@Composable
private fun OneButtonDesign(
    modifier: Modifier = Modifier,
    @DrawableRes iconRes: Int,
    @StringRes titleRes: Int,
    @StringRes descriptionRes: Int,
    @StringRes buttonEnabledTextRes: Int,
    @StringRes buttonDisabledTextRes: Int,
    onButtonClick: () -> Unit,
    buttonEnabled: Boolean,
) {
    Box(modifier) {
        ButtonsHeaderDesign(
            modifier = Modifier.align(Alignment.TopCenter),
            titleRes = titleRes,
            descriptionRes = descriptionRes
        )

        BodyDesign(Modifier.align(Alignment.Center))

        PrimaryButton(
            buttonDisabledTextRes = buttonDisabledTextRes,
            buttonEnabledTextRes = buttonEnabledTextRes,
            enabled = buttonEnabled,
            onButtonClick = onButtonClick,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(horizontal = mDimens.paddingMedium)
        )
    }
}


@Composable
private fun TwoButtonsDesign(
    modifier: Modifier = Modifier,
    @DrawableRes iconRes: Int,
    @StringRes titleRes: Int,
    @StringRes descriptionRes: Int,
    @StringRes primaryButtonEnabledTextRes: Int,
    @StringRes primaryButtonDisabledTextRes: Int,
    @StringRes secondaryButtonTextRes: Int,
    onPrimaryButtonClick: () -> Unit,
    onSecondaryButtonClick: () -> Unit,
    primaryButtonEnabled: Boolean,
) {
    Box(modifier) {
        ButtonsHeaderDesign(
            modifier = Modifier.align(Alignment.TopCenter),
            titleRes = titleRes,
            descriptionRes = descriptionRes
        )

        BodyDesign(Modifier.align(Alignment.Center))

        Column(
            verticalArrangement = Arrangement.spacedBy(mDimens.spacingMedium),
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            SecondaryButton(
                onButtonClick = onSecondaryButtonClick,
                buttonText = secondaryButtonTextRes,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = mDimens.paddingMedium)
            )

            PrimaryButton(
                buttonDisabledTextRes = primaryButtonDisabledTextRes,
                buttonEnabledTextRes = primaryButtonEnabledTextRes,
                enabled = primaryButtonEnabled,
                onButtonClick = onPrimaryButtonClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = mDimens.paddingMedium)
            )
        }
    }
}

@Composable
private fun NoButtonsDesign(
    modifier: Modifier = Modifier,
    @DrawableRes iconRes: Int,
    @StringRes titleRes: Int,
    @StringRes descriptionRes: Int,
) {
    Box(modifier) {
        Column(
            modifier = Modifier.align(Alignment.Center),
            verticalArrangement = Arrangement.spacedBy(mDimens.spacingLarge),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                textAlign = TextAlign.Center,
                text = stringResource(titleRes),
                style = mTypography.displayMedium.copy(
                    fontSize = 32.sp
                ),
            )

            BodyDesign()

            Text(
                textAlign = TextAlign.Center,
                text = stringResource(descriptionRes),
                style = mTypography.bodyLarge.copy(
                    color = mColors.onSurfaceVariant
                ),
            )
        }
    }
}

@Composable
internal fun OnboardingPage(
    stepDesign: StepDesign,
    onEffect: (UiEffect) -> Unit,
    onIntent: (OnboardingIntent) -> Unit,
) {
    val iconRes = if (isSystemInDarkTheme()) stepDesign.darkIconRes else stepDesign.lightIconRes
    val requestPermission = rememberPermissionRequester(onEffect)

    val currentPermission = when (stepDesign) {
        is StepDesign.BackgroundLocation -> stepDesign.primaryButton.permission
        is StepDesign.BatteryOptimisation -> stepDesign.primaryButton.permission
        is StepDesign.FineLocation -> stepDesign.primaryButton.permission
        is StepDesign.Notifications -> stepDesign.primaryButton.permission
        is StepDesign.OnboardingFinish -> null
    }
    val isGranted = rememberPermissionState(currentPermission)
    val canRequest = !isGranted

    val commonModifier = Modifier
        .fillMaxSize()
        .padding(mDimens.paddingExtraLarge)
    when (stepDesign) {
        is StepDesign.BackgroundLocation -> {
            OneButtonDesign(
                modifier = commonModifier,
                iconRes = iconRes,
                titleRes = stepDesign.titleRes,
                descriptionRes = stepDesign.descriptionRes,
                buttonEnabledTextRes = stepDesign.primaryButton.textRes,
                buttonDisabledTextRes = stepDesign.primaryButton.grantedTextRes,
                onButtonClick = { requestPermission(stepDesign.primaryButton.permission) },
                buttonEnabled = canRequest,
            )
        }
        is StepDesign.BatteryOptimisation -> {
            TwoButtonsDesign(
                modifier = commonModifier,
                iconRes = iconRes,
                titleRes = stepDesign.titleRes,
                descriptionRes = stepDesign.descriptionRes,
                primaryButtonEnabledTextRes = stepDesign.primaryButton.textRes,
                primaryButtonDisabledTextRes = stepDesign.primaryButton.grantedTextRes,
                secondaryButtonTextRes = stepDesign.secondaryButton.textRes,
                onSecondaryButtonClick = { onIntent(OnboardingIntent.ChangeToNextPage) },
                onPrimaryButtonClick = { requestPermission(stepDesign.primaryButton.permission) },
                primaryButtonEnabled = canRequest,
            )
        }
        is StepDesign.FineLocation -> {
            OneButtonDesign(
                modifier = commonModifier,
                iconRes = iconRes,
                titleRes = stepDesign.titleRes,
                descriptionRes = stepDesign.descriptionRes,
                buttonEnabledTextRes = stepDesign.primaryButton.textRes,
                buttonDisabledTextRes = stepDesign.primaryButton.grantedTextRes,
                onButtonClick = { requestPermission(stepDesign.primaryButton.permission) },
                buttonEnabled = canRequest,
            )
        }
        is StepDesign.Notifications -> {
            OneButtonDesign(
                modifier = commonModifier,
                iconRes = iconRes,
                titleRes = stepDesign.titleRes,
                descriptionRes = stepDesign.descriptionRes,
                buttonEnabledTextRes = stepDesign.primaryButton.textRes,
                buttonDisabledTextRes = stepDesign.primaryButton.grantedTextRes,
                onButtonClick = { requestPermission(stepDesign.primaryButton.permission) },
                buttonEnabled = canRequest,
            )
        }
        is StepDesign.OnboardingFinish -> {
            NoButtonsDesign(
                modifier = commonModifier,
                iconRes = iconRes,
                titleRes = stepDesign.titleRes,
                descriptionRes = stepDesign.descriptionRes,
            )
        }
    }
}

private fun isPermissionGranted(context: Context, permission: String): Boolean {
    return if (permission == Manifest.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS) {
        val powerManager = context.getSystemService(Context.POWER_SERVICE) as PowerManager
        powerManager.isIgnoringBatteryOptimizations(context.packageName)
    } else {
        ContextCompat.checkSelfPermission(context, permission) == PackageManager.PERMISSION_GRANTED
    }
}

@SuppressLint("BatteryLife")
@Composable
fun rememberPermissionRequester(
    onEffect: (UiEffect) -> Unit,
): (String) -> Unit {
    val context = LocalContext.current

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (!isGranted) {
            onEffect(
                UiEffect.ShowSimpleSnackbar(R.string.permission_denied)
            )
        }
    }

    return remember {
        val sendSnackbar: (() -> Unit) -> Unit = { action ->
            onEffect(
                UiEffect.ShowSnackbarWithAction(
                    messageRes =  R.string.permission_in_settings,
                    actionLabelRes = R.string.open_settings,
                    action = action
                )
            )
        }

        { permission: String ->
            when (permission) {
                Manifest.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS ->
                    sendSnackbar {
                        val intent = Intent().apply {
                            action = Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS
                            data = "package:${context.packageName}".toUri()
                        }
                        context.startActivity(intent)
                    }
                Manifest.permission.ACCESS_BACKGROUND_LOCATION -> {
                    sendSnackbar {
                        permissionLauncher.launch(permission)
                    }
                }
                else -> permissionLauncher.launch(permission)
            }
        }
    }
}

@Composable
fun rememberPermissionState(permission: String?): Boolean {
    val context = LocalContext.current
    val lifecycleOwner = androidx.lifecycle.compose.LocalLifecycleOwner.current

    var isGranted by remember(permission) {
        mutableStateOf(permission?.let { isPermissionGranted(context, it) } ?: true)
    }

    DisposableEffect(permission, lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                isGranted = permission?.let { isPermissionGranted(context, it) } ?: true
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    return isGranted
}

@Composable
private fun IconCollage(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        CollageItem(
            icon = AthlyIcons.Filled.DoubleCheck,
            containerColor = mColors.secondaryContainer,
            iconColor = mColors.onSecondaryContainer,
            shape = RoundedCornerShape(24.dp),
            rotation = -15f,
            modifier = Modifier.offset(x = (-100).dp, y = 40.dp)
        )

        CollageItem(
            icon = AthlyIcons.Filled.DoubleCheck,
            containerColor = mColors.tertiaryContainer,
            iconColor = mColors.onTertiaryContainer,
            shape = CircleShape,
            rotation = 12f,
            modifier = Modifier.offset(x = (-70).dp, y = (-60).dp)
        )

        CollageItem(
            icon = AthlyIcons.Filled.ArrowRight,
            containerColor = mColors.errorContainer,
            iconColor = mColors.onErrorContainer,
            shape = RoundedCornerShape(12.dp),
            rotation = 25f,
            modifier = Modifier.offset(x = 90.dp, y = 50.dp)
        )

        CollageItem(
            icon = AthlyIcons.Filled.DoubleCheck,
            containerColor = mColors.surfaceContainerHighest,
            iconColor = mColors.primary,
            shape = RoundedCornerShape(topStart = 30.dp, bottomEnd = 30.dp),
            rotation = -10f,
            modifier = Modifier.offset(x = 80.dp, y = (-70).dp)
        )

        CollageItem(
            icon = AthlyIcons.Filled.ArrowRight,
            containerColor = mColors.primaryContainer,
            iconColor = mColors.onPrimaryContainer,
            shape = mShapes.medium,
            rotation = -5f,
            size = 130.dp,
            iconSize = 70.dp,
            modifier = Modifier.offset(x = 0.dp, y = 0.dp)
        )
    }
}

@Composable
private fun CollageItem(
    icon: Int,
    containerColor: Color,
    iconColor: Color,
    shape: androidx.compose.ui.graphics.Shape,
    rotation: Float,
    modifier: Modifier = Modifier,
    size: Dp = 110.dp,
    iconSize: Dp = 50.dp
) {
    Box(
        modifier = modifier
            .graphicsLayer {
                rotationZ = rotation
            }
            .background(
                color = containerColor,
                shape = shape
            )
            .border(
                width = 2.dp,
                color = mColors.outlineVariant.copy(alpha = 0.5f),
                shape = shape
            )
            .size(size),
        contentAlignment = Alignment.Center
    ) {
        AthlyIcon(
            icon = icon,
            tint = iconColor,
            modifier = Modifier.size(iconSize)
        )
    }
}

@Preview
@Composable
private fun IconCollagePreview() {
    AthlyTheme {
        IconCollage()
    }
}