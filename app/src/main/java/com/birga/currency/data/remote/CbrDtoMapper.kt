package com.birga.currency.data.remote

import com.birga.currency.data.remote.dto.CbrDailyResponse
import com.birga.currency.domain.model.CurrencyRate
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

object CbrDtoMapper {

    fun toDomain(response: CbrDailyResponse): Pair<String, List<CurrencyRate>> {
        val rates = response.valute.values.map { dto ->
            val nominal = dto.nominal.coerceAtLeast(1)
            CurrencyRate(
                code = dto.charCode,
                name = dto.name,
                rateRub = dto.value / nominal,
                changeRub = (dto.value - dto.previous) / nominal,
                nominal = nominal,
            )
        }
        return formatDate(response.date) to rates
    }

    private fun formatDate(rawDate: String): String {
        return runCatching {
            val parsed = OffsetDateTime.parse(rawDate)
            parsed.format(DateTimeFormatter.ofPattern("dd.MM.yyyy", Locale("ru")))
        }.getOrDefault(rawDate)
    }
}
