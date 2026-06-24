package com.birga.currency.presentation.currency

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.birga.currency.domain.model.CurrencyRate
import com.birga.currency.domain.repository.CurrencyRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CurrencyViewModel(
    private val repository: CurrencyRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(CurrencyUiState())
    val uiState: StateFlow<CurrencyUiState> = _uiState.asStateFlow()

    init {
        loadRates()
    }

    fun loadRates() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            repository.getRates()
                .onSuccess { (date, rates) ->
                    val sorted = sortRates(rates)
                    _uiState.update { state ->
                        state.copy(
                            isLoading = false,
                            rates = sorted,
                            filteredRates = filterRates(sorted, state.searchQuery),
                            rateDate = date,
                            errorMessage = null,
                        )
                    }
                }
                .onFailure { error ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = error.message ?: "Не удалось загрузить курсы",
                        )
                    }
                }
        }
    }

    fun refresh() {
        loadRates()
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { state ->
            state.copy(
                searchQuery = query,
                filteredRates = filterRates(state.rates, query),
            )
        }
    }

    private fun filterRates(rates: List<CurrencyRate>, query: String): List<CurrencyRate> {
        if (query.isBlank()) return rates
        val normalized = query.trim().lowercase()
        return rates.filter { rate ->
            rate.code.lowercase().contains(normalized) ||
                rate.name.lowercase().contains(normalized)
        }
    }

    private fun sortRates(rates: List<CurrencyRate>): List<CurrencyRate> {
        val priority = listOf("USD", "EUR", "CNY", "GBP", "JPY")
        return rates.sortedWith(
            compareBy<CurrencyRate> { rate ->
                val index = priority.indexOf(rate.code)
                if (index == -1) Int.MAX_VALUE else index
            }.thenBy { it.code },
        )
    }

    class Factory(
        private val repository: CurrencyRepository,
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(CurrencyViewModel::class.java)) {
                return CurrencyViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
