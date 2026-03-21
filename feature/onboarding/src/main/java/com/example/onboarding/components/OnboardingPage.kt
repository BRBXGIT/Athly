package com.example.onboarding.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.design_system.components.icons.AthlyIcon
import com.example.design_system.theme.icons.AthlyIcons
import com.example.design_system.theme.theme.AthlyTheme
import com.example.design_system.theme.theme.mColors
import com.example.design_system.theme.theme.mDimens
import com.example.design_system.theme.theme.mTypography

@Composable
internal fun OnboardingPage(currentStep: Int) {
    Column(
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .background(mColors.background)
            .padding(mDimens.paddingExtraLarge),
    ) {
        Header(
            title = "Notifications",
            description = "Enable notifications to control your training from the lock screen and notification shade"
        )

        Body(icon = AthlyIcons.Multicolored.NotificationsDark)

        Footer(text = "Enable Notifications")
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

private val BodyIconSize = 320.dp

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
private fun Footer(text: String) {
    Button(
        onClick = {  },
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = mDimens.paddingMedium)
    ) {
        Text(
            modifier = Modifier.padding(mDimens.paddingSmall),
            text = text,
            style = mTypography.titleMedium
        )
    }
}

@Preview
@Composable
private fun OnboardingPagePreview() {
    AthlyTheme {
        OnboardingPage(1)
    }
}