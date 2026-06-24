package com.birga.designsystem.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.birga.designsystem.theme.BirgaSpacing
import com.birga.designsystem.theme.BirgaThemeTokens

@Composable
fun BirgaErrorState(
    message: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(BirgaSpacing.m),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(
            text = message,
            style = MaterialTheme.typography.bodyLarge,
            color = BirgaThemeTokens.danger,
        )
        BirgaPrimaryButton(
            text = "Повторить",
            onClick = onRetry,
            modifier = Modifier
                .padding(top = BirgaSpacing.m)
                .width(BirgaSpacing.xl * 5),
        )
    }
}
