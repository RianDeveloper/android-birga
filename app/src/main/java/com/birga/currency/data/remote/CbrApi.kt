package com.birga.currency.data.remote

import com.birga.currency.data.remote.dto.CbrDailyResponse
import retrofit2.http.GET

interface CbrApi {
    @GET("daily_json.js")
    suspend fun getDailyRates(): CbrDailyResponse
}
