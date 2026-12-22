package com.clothesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.clothesapp.ui.ClothesScreen
import com.clothesapp.ui.ClothesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // Белый экран со светлыми системными панелями и тёмными значками на них.
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(0x00000000, 0x00000000),
            navigationBarStyle = SystemBarStyle.light(0x00000000, 0x00000000),
        )
        super.onCreate(savedInstanceState)
        setContent {
            ClothesTheme {
                ClothesScreen()
            }
        }
    }
}
