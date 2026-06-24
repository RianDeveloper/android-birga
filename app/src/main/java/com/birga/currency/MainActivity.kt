package com.birga.currency

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.birga.currency.presentation.currency.CurrencyScreen
import com.birga.designsystem.theme.BirgaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BirgaTheme {
                CurrencyScreen()
            }
        }
    }
}
