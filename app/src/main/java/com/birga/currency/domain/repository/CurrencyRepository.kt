package com.birga.currency.domain.repository

import com.birga.currency.domain.model.CurrencyRate

interface CurrencyRepository {
    suspend fun getRates(): Result<Pair<String, List<CurrencyRate>>>
}
