package com.birga.designsystem.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.birga.designsystem.theme.BirgaCodeTextStyle
import com.birga.designsystem.theme.BirgaRateTextStyle
import com.birga.designsystem.theme.BirgaSpacing
import com.birga.designsystem.theme.BirgaThemeTokens

@Composable
fun BirgaCurrencyCard(
    code: String,
    name: String,
    rateText: String,
    changeText: String,
    isPositiveChange: Boolean,
    modifier: Modifier = Modifier,
) {
    val changeColor = if (isPositiveChange) {
        BirgaThemeTokens.success
    } else {
        BirgaThemeTokens.danger
    }
    val changeArrow = if (isPositiveChange) "▲" else "▼"

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(BirgaSpacing.m),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = code,
                    style = BirgaCodeTextStyle,
                    color = MaterialTheme.colorScheme.primary,
                )
                Text(
                    text = name,
                    style = MaterialTheme.typography.bodyMedium,
                    color = BirgaThemeTokens.onSurfaceVariant,
                    modifier = Modifier.padding(top = BirgaSpacing.xs),
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = rateText,
                    style = BirgaRateTextStyle,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = "$changeArrow $changeText",
                    style = MaterialTheme.typography.labelMedium,
                    color = changeColor,
                    modifier = Modifier.padding(top = BirgaSpacing.xs),
                )
            }
        }
    }
}
