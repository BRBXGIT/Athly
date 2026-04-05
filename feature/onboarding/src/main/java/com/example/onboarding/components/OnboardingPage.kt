package com.example.onboarding.components

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.DrawableRes
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.common.ui_helpers.effects.UiEffect
import com.example.design_system.components.icons.AthlyIcon
import com.example.design_system.theme.theme.mColors
import com.example.design_system.theme.theme.mDimens
import com.example.design_system.theme.theme.mTypography
import com.example.onboarding.R
import com.example.onboarding.onboarding.OnboardingState

@Composable
internal fun OnboardingPage(
    step: OnboardingState.OnboardingStep,
    onEffect: (UiEffect) -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(mDimens.spacingExtraLarge),
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .padding(mDimens.paddingExtraLarge),
    ) {
        Header(
            title = stringResource(step.titleRes),
            description = stringResource(step.descriptionRes)
        )

        val icon = if (isSystemInDarkTheme()) step.darkThemeIconRes else step.lightThemeIconRes
        Body(icon)

        step.button?.let { button -> Footer(button, onEffect) }
    }
}

@Composable
private fun Header(
    title: String,
    description: String
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(mDimens.spacingMedium),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HeaderText(
            text = title,
            style = mTypography.displayMedium.copy(
                fontSize = 32.sp
            ),
        )

        HeaderText(
            text = description,
            style = mTypography.bodyLarge.copy(
                color = mColors.onSurfaceVariant
            ),
        )
    }
}

@Composable
private fun HeaderText(
    text: String,
    style: TextStyle
) {
    Text(
        text = text,
        style = style,
        textAlign = TextAlign.Center,
    )
}

private val BodyIconSize = 280.dp

@Composable
private fun Body(
    @DrawableRes icon: Int
) {
    AthlyIcon(
        icon = icon,
        tint = Color.Unspecified,
        modifier = Modifier.size(BodyIconSize)
    )
}

@Composable
private fun Footer(
    button: OnboardingState.OnboardingButton,
    onEffect: (UiEffect) -> Unit
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    var isGranted by remember(button.permission) {
        mutableStateOf(ContextCompat.checkSelfPermission(context, button.permission) == PackageManager.PERMISSION_GRANTED)
    }

    DisposableEffect(lifecycleOwner, button.permission) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                isGranted = ContextCompat.checkSelfPermission(
                    context,
                    button.permission
                ) == PackageManager.PERMISSION_GRANTED
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        isGranted = granted
    }

    Button(
        enabled = !isGranted,
        onClick = {
            if (button.permissionInSettings) {
                onEffect(
                    UiEffect.ShowSnackbarWithAction(
                        messageRes = R.string.permission_in_settings,
                        action = { openAppSettings(context) },
                        actionLabel = "Open"
                    )
                )
            } else {
                permissionLauncher.launch(button.permission)
            }
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = mDimens.paddingMedium)
    ) {
        Text(
            modifier = Modifier.padding(mDimens.paddingSmall),
            text = stringResource(if (isGranted) button.permissionGrantedRes else button.textRes),
            style = mTypography.titleMedium
        )
    }
}

fun openAppSettings(context: Context) {
    val intent = Intent(
        Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
        Uri.fromParts("package", context.packageName, null)
    )
    context.startActivity(intent)
}