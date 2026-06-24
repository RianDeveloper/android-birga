package com.birga.designsystem.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import com.birga.designsystem.theme.BirgaSpacing
import com.birga.designsystem.theme.BirgaThemeTokens

@Composable
fun BirgaTopBar(
    title: String,
    subtitle: String,
    clockText: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = BirgaSpacing.m, vertical = BirgaSpacing.m),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
            )
            if (subtitle.isNotEmpty()) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = BirgaThemeTokens.onSurfaceVariant,
                    modifier = Modifier.padding(top = BirgaSpacing.xs),
                )
            }
        }
        Text(
            text = clockText,
            style = MaterialTheme.typography.labelMedium,
            color = BirgaThemeTokens.onSurfaceVariant,
            textAlign = TextAlign.End,
        )
    }
}
