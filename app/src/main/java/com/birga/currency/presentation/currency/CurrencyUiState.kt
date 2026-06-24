package com.birga.currency.presentation.currency

import com.birga.currency.domain.model.CurrencyRate

data class CurrencyUiState(
    val isLoading: Boolean = false,
    val rates: List<CurrencyRate> = emptyList(),
    val filteredRates: List<CurrencyRate> = emptyList(),
    val searchQuery: String = "",
    val rateDate: String = "",
    val errorMessage: String? = null,
)
