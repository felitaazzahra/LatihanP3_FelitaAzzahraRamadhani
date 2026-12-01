package com.latihan.mobilelanjut

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.latihan.mobilelanjut.catalog.presentation.CatalogScreen
import com.latihan.mobilelanjut.ui.theme.LatihanP3_ChafidzShafrijalTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LatihanP3_ChafidzShafrijalTheme {
                CatalogScreen()
            }
        }
    }
}
