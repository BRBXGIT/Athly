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
import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.ui.graphics.Shape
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
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.common.ui.effects.CommonUiEffect
import com.example.common.ui.snackbars.SnackbarEffect
import com.example.common.ui.snackbars.SnackbarSeverity
import com.example.design_system.components.icons.AthlyIcon
import com.example.design_system.theme.theme.mColors
import com.example.design_system.theme.theme.mDimens
import com.example.design_system.theme.theme.mShapes
import com.example.design_system.theme.theme.mTypography
import com.example.onboarding.R
import com.example.onboarding.onboarding.CollageIcons
import com.example.onboarding.onboarding.OnboardingIntent
import com.example.onboarding.onboarding.StepContent

@Composable
internal fun OnboardingPage(
    modifier: Modifier = Modifier,
    stepContent: StepContent,
    onCommonEffect: (CommonUiEffect) -> Unit,
    onIntent: (OnboardingIntent) -> Unit,
) {
    val requestPermission = rememberPermissionRequester(onCommonEffect)

    val currentPermission = when (stepContent) {
        is StepContent.BackgroundLocation -> stepContent.primaryButton.permission
        is StepContent.BatteryOptimisation -> stepContent.primaryButton.permission
        is StepContent.FineLocation -> stepContent.primaryButton.permission
        is StepContent.Notifications -> stepContent.primaryButton.permission
        else -> null
    }
    val isGranted = rememberPermissionState(currentPermission)
    val canRequest = !isGranted

    when (stepContent) {
        is StepContent.Start -> {
            OnboardingPage(
                modifier = modifier,
                titleRes = stepContent.titleRes,
                descriptionRes = stepContent.descriptionRes,
                icons = stepContent.collageIcons,
            )
        }
        is StepContent.BackgroundLocation -> {
            OnboardingPage(
                modifier = modifier,
                titleRes = stepContent.titleRes,
                descriptionRes = stepContent.descriptionRes,
                buttonEnabledTextRes = stepContent.primaryButton.textRes,
                buttonDisabledTextRes = stepContent.primaryButton.grantedTextRes,
                onButtonClick = { requestPermission(stepContent.primaryButton.permission) },
                buttonEnabled = canRequest,
                icons = stepContent.collageIcons,
            )
        }
        is StepContent.BatteryOptimisation -> {
            OnboardingPage(
                modifier = modifier,
                titleRes = stepContent.titleRes,
                descriptionRes = stepContent.descriptionRes,
                primaryButtonEnabledTextRes = stepContent.primaryButton.textRes,
                primaryButtonDisabledTextRes = stepContent.primaryButton.grantedTextRes,
                secondaryButtonTextRes = stepContent.secondaryButton.textRes,
                onSecondaryButtonClick = { onIntent(OnboardingIntent.ChangeToNextPage) },
                onPrimaryButtonClick = { requestPermission(stepContent.primaryButton.permission) },
                primaryButtonEnabled = canRequest,
                icons = stepContent.collageIcons,
            )
        }
        is StepContent.FineLocation -> {
            OnboardingPage(
                modifier = modifier,
                titleRes = stepContent.titleRes,
                descriptionRes = stepContent.descriptionRes,
                buttonEnabledTextRes = stepContent.primaryButton.textRes,
                buttonDisabledTextRes = stepContent.primaryButton.grantedTextRes,
                onButtonClick = { requestPermission(stepContent.primaryButton.permission) },
                buttonEnabled = canRequest,
                icons = stepContent.collageIcons,
            )
        }
        is StepContent.Notifications -> {
            OnboardingPage(
                modifier = modifier,
                titleRes = stepContent.titleRes,
                descriptionRes = stepContent.descriptionRes,
                buttonEnabledTextRes = stepContent.primaryButton.textRes,
                buttonDisabledTextRes = stepContent.primaryButton.grantedTextRes,
                onButtonClick = { requestPermission(stepContent.primaryButton.permission) },
                buttonEnabled = canRequest,
                icons = stepContent.collageIcons,
            )
        }
        is StepContent.OnboardingFinish -> {
            OnboardingPage(
                modifier = modifier,
                titleRes = stepContent.titleRes,
                descriptionRes = stepContent.descriptionRes,
                icons = stepContent.collageIcons,
            )
        }
    }
}

@Composable
private fun OnboardingPage(
    modifier: Modifier = Modifier,
    @StringRes titleRes: Int,
    @StringRes descriptionRes: Int,
    icons: CollageIcons,
) {
    Box(modifier) {
        Column(
            modifier = Modifier.align(Alignment.Center),
            verticalArrangement = Arrangement.spacedBy(mDimens.spacingMedium),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                textAlign = TextAlign.Center,
                text = stringResource(titleRes),
                style = mTypography.headlineLarge.copy(
                    fontSize = 32.sp
                ),
            )

            Body(
                icons = icons,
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
}

@Composable
private fun OnboardingPage(
    modifier: Modifier = Modifier,
    @StringRes titleRes: Int,
    @StringRes descriptionRes: Int,
    @StringRes buttonEnabledTextRes: Int,
    @StringRes buttonDisabledTextRes: Int,
    onButtonClick: () -> Unit,
    buttonEnabled: Boolean,
    icons: CollageIcons,
) {
    Box(modifier) {
        Header(
            titleRes = titleRes,
            descriptionRes = descriptionRes,
            modifier = Modifier.align(Alignment.TopCenter)
        )

        Body(
            icons = icons,
            modifier = Modifier
                .align(Alignment.Center)
                .padding(top = mDimens.paddingExtraLarge)
        )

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
private fun OnboardingPage(
    modifier: Modifier = Modifier,
    @StringRes titleRes: Int,
    @StringRes descriptionRes: Int,
    @StringRes primaryButtonEnabledTextRes: Int,
    @StringRes primaryButtonDisabledTextRes: Int,
    @StringRes secondaryButtonTextRes: Int,
    onPrimaryButtonClick: () -> Unit,
    onSecondaryButtonClick: () -> Unit,
    primaryButtonEnabled: Boolean,
    icons: CollageIcons,
) {
    Box(modifier) {
        Header(
            titleRes = titleRes,
            descriptionRes = descriptionRes,
            modifier = Modifier.align(Alignment.TopCenter)
        )

        Body(
            icons = icons,
            modifier = Modifier
                .align(Alignment.Center)
                .padding(top = mDimens.paddingExtraLarge)
        )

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
private fun Header(
    modifier: Modifier = Modifier,
    @StringRes titleRes: Int,
    @StringRes descriptionRes: Int,
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(mDimens.spacingSmall),
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier,
    ) {
        Text(
            textAlign = TextAlign.Center,
            text = stringResource(titleRes),
            style = mTypography.headlineLarge.copy(
                fontSize = 32.sp,
            ),
        )

        Text(
            textAlign = TextAlign.Center,
            text = stringResource(descriptionRes),
            style = mTypography.bodyLarge,
        )
    }
}

@Composable
private fun Body(
    modifier: Modifier = Modifier,
    icons: CollageIcons
) {
    IconCollage(
        modifier = modifier
            .fillMaxWidth()
            .height(250.dp),
        icons = icons,
    )
}

@Composable
private fun IconCollage(
    modifier: Modifier = Modifier,
    icons: CollageIcons,
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        CollageItem(
            icon = icons.topStartIcon,
            containerColor = mColors.secondaryContainer,
            iconColor = mColors.onSecondaryContainer,
            shape = RoundedCornerShape(24.dp),
            rotation = -15f,
            modifier = Modifier.offset(x = (-85).dp, y = 30.dp)
        )

        CollageItem(
            icon = icons.bottomStartIcon,
            containerColor = mColors.tertiaryContainer,
            iconColor = mColors.onTertiaryContainer,
            shape = CircleShape,
            rotation = 12f,
            modifier = Modifier.offset(x = (-60).dp, y = (-50).dp)
        )

        CollageItem(
            icon = icons.bottomEndIcon,
            containerColor = mColors.surfaceContainer,
            iconColor = mColors.onErrorContainer,
            shape = RoundedCornerShape(12.dp),
            rotation = 25f,
            modifier = Modifier.offset(x = 80.dp, y = 40.dp)
        )

        CollageItem(
            icon = icons.topEndIcon,
            containerColor = mColors.surfaceContainerHighest,
            iconColor = mColors.primary,
            shape = RoundedCornerShape(topStart = 30.dp, bottomEnd = 30.dp),
            rotation = -10f,
            modifier = Modifier.offset(x = 70.dp, y = (-70).dp)
        )

        CollageItem(
            icon = icons.centerIcon,
            containerColor = mColors.primaryContainer,
            iconColor = mColors.onPrimaryContainer,
            shape = mShapes.medium,
            rotation = -5f,
            size = 90.dp,
            iconSize = 50.dp,
            modifier = Modifier.offset(x = 0.dp, y = 0.dp)
        )
    }
}

@Composable
private fun CollageItem(
    icon: Int,
    containerColor: Color,
    iconColor: Color,
    shape: Shape,
    rotation: Float,
    modifier: Modifier = Modifier,
    size: Dp = 70.dp,
    iconSize: Dp = 40.dp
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
    onEffect: (CommonUiEffect) -> Unit,
): (String) -> Unit {
    val context = LocalContext.current

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (!isGranted) {
            onEffect(
                CommonUiEffect.ShowSnackbar(
                    SnackbarEffect(
                        messageRes = R.string.permission_denied,
                        severity = SnackbarSeverity.Warning,
                    )
                )
            )
        }
    }

    return remember {
        val sendSnackbar: (() -> Unit) -> Unit = { action ->
            onEffect(
                CommonUiEffect.ShowSnackbar(
                    SnackbarEffect(
                        messageRes = R.string.permission_in_settings,
                        actionLabelRes = R.string.permission_in_settings,
                        action = action,
                        severity = SnackbarSeverity.Info,
                    )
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
    val lifecycleOwner = LocalLifecycleOwner.current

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

@Preview(showBackground = true)
@Composable
private fun OnboardingPagePreview() {
    OnboardingPage(
        modifier = Modifier.fillMaxSize(),
        titleRes = StepContent.OnboardingFinish().titleRes,
        descriptionRes = StepContent.OnboardingFinish().descriptionRes,
        icons = StepContent.OnboardingFinish().collageIcons,
    )
}

@Preview(showBackground = true)
@Composable
private fun OneButtonPagePreview() {
    OnboardingPage(
        modifier = Modifier.fillMaxSize(),
        titleRes = StepContent.FineLocation().titleRes,
        descriptionRes = StepContent.FineLocation().descriptionRes,
        buttonEnabledTextRes = StepContent.FineLocation().primaryButton.textRes,
        buttonDisabledTextRes = StepContent.FineLocation().primaryButton.grantedTextRes,
        onButtonClick = {},
        buttonEnabled = true,
        icons = StepContent.FineLocation().collageIcons,
    )
}

@Preview(showBackground = true)
@Composable
private fun TwoButtonsPagePreview() {
    OnboardingPage(
        modifier = Modifier.fillMaxSize(),
        titleRes = StepContent.BatteryOptimisation().titleRes,
        descriptionRes = StepContent.BatteryOptimisation().descriptionRes,
        primaryButtonEnabledTextRes = StepContent.BatteryOptimisation().primaryButton.textRes,
        primaryButtonDisabledTextRes = StepContent.BatteryOptimisation().primaryButton.grantedTextRes,
        secondaryButtonTextRes = StepContent.BatteryOptimisation().secondaryButton.textRes,
        onSecondaryButtonClick = {},
        onPrimaryButtonClick = {},
        primaryButtonEnabled = true,
        icons = StepContent.BatteryOptimisation().collageIcons,
    )
}