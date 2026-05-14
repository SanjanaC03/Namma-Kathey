package com.example.nammakathenationalpride

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.nammakathenationalpride.ui.AppNavigation
import com.example.nammakathenationalpride.ui.theme.NammakatheNationalPrideTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NammakatheNationalPrideTheme {
                AppNavigation()
            }
        }
    }
}
