package com.birga.currency

import android.app.Application
import com.birga.currency.di.AppContainer

class BirgaApplication : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer()
    }
}
