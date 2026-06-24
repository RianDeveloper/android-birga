package com.birga.currency.data.remote

import com.birga.currency.data.remote.dto.CbrDailyResponse
import com.birga.currency.data.remote.dto.CbrValuteDto
import org.junit.Assert.assertEquals
import org.junit.Test

class CbrDtoMapperTest {

    @Test
    fun toDomain_calculatesRatePerUnitAndChange() {
        val response = CbrDailyResponse(
            date = "2026-06-24T11:30:00+03:00",
            valute = mapOf(
                "USD" to CbrValuteDto(
                    charCode = "USD",
                    name = "Доллар США",
                    nominal = 1,
                    value = 74.62,
                    previous = 73.76,
                ),
                "JPY" to CbrValuteDto(
                    charCode = "JPY",
                    name = "Иена",
                    nominal = 100,
                    value = 46.18,
                    previous = 45.66,
                ),
            ),
        )

        val (date, rates) = CbrDtoMapper.toDomain(response)

        assertEquals("24.06.2026", date)

        val usd = rates.first { it.code == "USD" }
        assertEquals(74.62, usd.rateRub, 0.001)
        assertEquals(0.86, usd.changeRub, 0.001)

        val jpy = rates.first { it.code == "JPY" }
        assertEquals(0.4618, jpy.rateRub, 0.0001)
        assertEquals(0.0052, jpy.changeRub, 0.0001)
    }
}
