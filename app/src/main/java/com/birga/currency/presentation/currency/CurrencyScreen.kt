package com.birga.currency.presentation.currency

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.birga.currency.BirgaApplication
import com.birga.currency.domain.model.CurrencyRate
import com.birga.designsystem.components.BirgaCurrencyCard
import com.birga.designsystem.components.BirgaErrorState
import com.birga.designsystem.components.BirgaLoadingState
import com.birga.designsystem.components.BirgaPrimaryButton
import com.birga.designsystem.components.BirgaSearchField
import com.birga.designsystem.components.BirgaTopBar
import com.birga.designsystem.theme.BirgaSpacing
import com.birga.designsystem.theme.BirgaThemeTokens
import kotlinx.coroutines.delay
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun CurrencyScreen(
    modifier: Modifier = Modifier,
    viewModel: CurrencyViewModel = currencyViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var clockText by remember { mutableStateOf(currentTimeText()) }

    LaunchedEffect(Unit) {
        while (true) {
            clockText = currentTimeText()
            delay(1000L)
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
        ) {
            BirgaTopBar(
                title = "Курсы валют ЦБ РФ",
                subtitle = if (uiState.rateDate.isNotEmpty()) {
                    "Дата курса: ${uiState.rateDate}"
                } else {
                    ""
                },
                clockText = "Обновлено: $clockText",
            )

            Column(
                modifier = Modifier.padding(horizontal = BirgaSpacing.m),
                verticalArrangement = Arrangement.spacedBy(BirgaSpacing.s),
            ) {
                BirgaSearchField(
                    value = uiState.searchQuery,
                    onValueChange = viewModel::updateSearchQuery,
                    placeholder = "Поиск валюты…",
                )
                BirgaPrimaryButton(
                    text = "Обновить",
                    onClick = viewModel::refresh,
                    enabled = !uiState.isLoading,
                )
            }

            when {
                uiState.isLoading && uiState.rates.isEmpty() -> {
                    BirgaLoadingState()
                }
                uiState.errorMessage != null && uiState.rates.isEmpty() -> {
                    BirgaErrorState(
                        message = uiState.errorMessage ?: "Ошибка загрузки",
                        onRetry = viewModel::refresh,
                    )
                }
                else -> {
                    CurrencyRatesList(
                        rates = uiState.filteredRates,
                        isLoading = uiState.isLoading,
                        searchQuery = uiState.searchQuery,
                    )
                }
            }
        }
    }
}

@Composable
private fun CurrencyRatesList(
    rates: List<CurrencyRate>,
    isLoading: Boolean,
    searchQuery: String,
) {
    if (rates.isEmpty()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(BirgaSpacing.m),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                text = if (searchQuery.isBlank()) {
                    "Нет данных о курсах"
                } else {
                    "Валюта «$searchQuery» не найдена"
                },
                style = MaterialTheme.typography.bodyLarge,
                color = BirgaThemeTokens.extendedColors.onSurfaceVariant,
            )
        }
        return
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            horizontal = BirgaSpacing.m,
            vertical = BirgaSpacing.m,
        ),
        verticalArrangement = Arrangement.spacedBy(BirgaSpacing.s),
    ) {
        if (isLoading) {
            item {
                Text(
                    text = "Обновление…",
                    style = MaterialTheme.typography.bodyMedium,
                    color = BirgaThemeTokens.extendedColors.onSurfaceVariant,
                    modifier = Modifier.padding(bottom = BirgaSpacing.s),
                )
            }
        }

        items(rates, key = { it.code }) { rate ->
            BirgaCurrencyCard(
                code = rate.code,
                name = rate.name,
                rateText = formatRate(rate.rateRub),
                changeText = formatChange(rate.changeRub),
                isPositiveChange = rate.changeRub >= 0,
            )
        }
    }
}

@Composable
private fun currencyViewModel(): CurrencyViewModel {
    val context = LocalContext.current
    val container = (context.applicationContext as BirgaApplication).container
    return viewModel(factory = CurrencyViewModel.Factory(container.currencyRepository))
}

private fun currentTimeText(): String {
    return LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"))
}

private fun formatRate(value: Double): String {
    return String.format(Locale("ru"), "%.2f ₽", value)
}

private fun formatChange(value: Double): String {
    val sign = if (value >= 0) "+" else ""
    return String.format(Locale("ru"), "%s%.2f", sign, value)
}
