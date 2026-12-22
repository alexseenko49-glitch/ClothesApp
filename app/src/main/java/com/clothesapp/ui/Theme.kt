package com.clothesapp.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import com.clothesapp.ClothesAdvisor

val Background = Color(0xFFF7F8FB)
val CardWhite = Color(0xFFFFFFFF)
val CardBorder = Color(0xFFECEEF3)
val TextMain = Color(0xFF151923)
val TextSoft = Color(0xFF6B7280)
val TextFaint = Color(0xFF9CA3AF)

private val Frost = Color(0xFF3B82F6)
private val Cool = Color(0xFF14B8A6)
private val Mild = Color(0xFF22C55E)
private val Warm = Color(0xFFF59E0B)
private val Hot = Color(0xFFEF4444)

/** Цвет акцента зависит от температуры: от синего в мороз до красного в жару. */
fun accentFor(t: Int): Color {
    val stops = listOf(
        ClothesAdvisor.MIN_TEMP.toFloat() to Frost,
        -10f to Frost,
        8f to Cool,
        17f to Mild,
        25f to Warm,
        33f to Hot,
        ClothesAdvisor.MAX_TEMP.toFloat() to Hot,
    )
    val x = t.toFloat().coerceIn(stops.first().first, stops.last().first)
    for (i in 0 until stops.lastIndex) {
        val (a, ca) = stops[i]
        val (b, cb) = stops[i + 1]
        if (x <= b) return lerp(ca, cb, if (b == a) 0f else (x - a) / (b - a))
    }
    return Hot
}

@Composable
fun ClothesTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Frost,
            background = Background,
            surface = CardWhite,
            onBackground = TextMain,
            onSurface = TextMain,
        ),
        content = content,
    )
}
