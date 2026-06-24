package com.birga.currency.di

import com.birga.currency.data.remote.RetrofitClient
import com.birga.currency.data.repository.CurrencyRepositoryImpl
import com.birga.currency.domain.repository.CurrencyRepository

class AppContainer {
    val currencyRepository: CurrencyRepository by lazy {
        CurrencyRepositoryImpl(RetrofitClient.cbrApi)
    }
}
