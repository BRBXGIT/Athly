package com.example.onboarding.components

import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.design_system.components.icons.AthlyIcon
import com.example.design_system.theme.icons.AthlyIcons
import com.example.design_system.theme.theme.mColors
import com.example.design_system.theme.theme.mShapes

@Composable
fun NextOrFinishButton(
    onClick: () -> Unit
) {
    Button(
        modifier = Modifier.fillMaxHeight(),
        shape = mShapes.small,
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = mColors.secondary,
            contentColor = mColors.onSecondary
        ),
    ) {
        AthlyIcon(
            AthlyIcons.Filled.ArrowRight,
            modifier = Modifier
        )
    }
}