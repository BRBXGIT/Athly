package com.example.onboarding.components

import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.example.design_system.components.icons.AthlyIcon
import com.example.design_system.theme.theme.AthlyTheme
import com.example.design_system.theme.theme.mColors
import com.example.design_system.theme.theme.mDimens
import com.example.design_system.theme.theme.mTypography
import com.example.onboarding.onboarding.OnboardingIntent
import com.example.onboarding.onboarding.OnboardingState

@Composable
internal fun BoxScope.OnboardingPage(
    currentStep: OnboardingState.OnboardingStep,
    onIntent: (OnboardingIntent) -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(mDimens.spacingExtraLarge),
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .align(Alignment.Center)
            .fillMaxWidth()
            .background(mColors.background)
            .padding(mDimens.paddingExtraLarge),
    ) {
        val title = stringResource(currentStep.titleRes)
        val description = stringResource(currentStep.descriptionRes)
        Header(
            title = title,
            description = description
        )

        val icon = if (isSystemInDarkTheme()) {
            currentStep.darkThemeIconRes
        } else {
            currentStep.lightThemeIconRes
        }
        Body(icon)

        val button = currentStep.onboardingButton
        button?.let {
            val currentStep = currentStep.onboardingStepType
            Footer(
                button = button,
                onChange = {
                    onIntent(OnboardingIntent.UpdateIsEnabled(currentStep))
                },
            )
        }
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
    button: OnboardingState.OnboardingStep.OnboardingButton,
    onChange: () -> Unit,
) {
    ObservePermission(
        permission = button.permission,
        onChange = onChange
    )

    val permissionResultLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
        onResult = { _ -> }
    )

    Button(
        enabled = button.enabled,
        onClick = {
            permissionResultLauncher.launch(button.permission)
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = mDimens.paddingMedium)
    ) {
        val text = stringResource(button.actualTextRes)
        Text(
            modifier = Modifier.padding(mDimens.paddingSmall),
            text = text,
            style = mTypography.titleMedium
        )
    }
}

@Composable
private fun ObservePermission(
    permission: String,
    onChange: () -> Unit
) {
    val context = LocalContext.current
    val granted = ContextCompat.checkSelfPermission(
        context,
        permission
    ) == PackageManager.PERMISSION_GRANTED
    LaunchedEffect(granted) {
        if (granted) {
            onChange()
        }
    }
}

@Preview
@Composable
private fun OnboardingPagePreview() {
    AthlyTheme {
       Box {
           OnboardingPage(OnboardingState.OnboardingStep()) {}
       }
    }
}