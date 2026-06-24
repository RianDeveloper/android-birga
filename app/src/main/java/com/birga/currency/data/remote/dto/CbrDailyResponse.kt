package com.birga.currency.data.remote.dto

import com.google.gson.annotations.SerializedName

data class CbrDailyResponse(
    @SerializedName("Date") val date: String,
    @SerializedName("Valute") val valute: Map<String, CbrValuteDto>,
)

data class CbrValuteDto(
    @SerializedName("CharCode") val charCode: String,
    @SerializedName("Name") val name: String,
    @SerializedName("Nominal") val nominal: Int,
    @SerializedName("Value") val value: Double,
    @SerializedName("Previous") val previous: Double,
)
