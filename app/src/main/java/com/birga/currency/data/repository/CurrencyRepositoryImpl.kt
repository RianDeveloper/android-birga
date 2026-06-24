package com.birga.currency.data.repository

import com.birga.currency.data.remote.CbrApi
import com.birga.currency.data.remote.CbrDtoMapper
import com.birga.currency.domain.model.CurrencyRate
import com.birga.currency.domain.repository.CurrencyRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.withContext

class CurrencyRepositoryImpl(
    private val api: CbrApi,
) : CurrencyRepository {

    override suspend fun getRates(): Result<Pair<String, List<CurrencyRate>>> {
        return withContext(Dispatchers.IO) {
            runCatching {
                val response = api.getDailyRates()
                val (date, rates) = CbrDtoMapper.toDomain(response)
                val mappedRates = rates
                    .map { rate ->
                        async { rate }
                    }
                    .awaitAll()
                date to mappedRates
            }
        }
    }
}
