package com.birga.designsystem.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.birga.designsystem.theme.BirgaSpacing
import com.birga.designsystem.theme.BirgaThemeTokens

@Composable
fun BirgaLoadingState(
    message: String = "Загрузка курсов…",
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        CircularProgressIndicator(
            color = MaterialTheme.colorScheme.primary,
        )
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = BirgaThemeTokens.onSurfaceVariant,
            modifier = Modifier
                .align(Alignment.Center)
                .padding(top = BirgaSpacing.xl + BirgaSpacing.l),
        )
    }
}
