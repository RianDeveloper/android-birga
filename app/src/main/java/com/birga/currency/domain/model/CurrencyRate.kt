package com.birga.currency.domain.model

data class CurrencyRate(
    val code: String,
    val name: String,
    val rateRub: Double,
    val changeRub: Double,
    val nominal: Int,
)
