package com.clothesapp.ui

import android.content.Context
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.clothesapp.AppLanguage

private const val PREFS = "settings"
private const val KEY_LANGUAGE = "language"

private fun loadLanguage(context: Context): AppLanguage =
    AppLanguage.fromCode(context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY_LANGUAGE, null))
        ?: AppLanguage.fromSystem()

private fun saveLanguage(context: Context, lang: AppLanguage) {
    context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putString(KEY_LANGUAGE, lang.code).apply()
}

/** Всё приложение: главный экран и настройки. */
@Composable
fun ClothesApp(
    initialTemperature: Int = 15,
    initialLanguage: AppLanguage? = null,
    startInSettings: Boolean = false,
) {
    val context = LocalContext.current
    var langCode by rememberSaveable { mutableStateOf((initialLanguage ?: loadLanguage(context)).code) }
    val lang = AppLanguage.fromCode(langCode) ?: AppLanguage.RU
    var text by rememberSaveable { mutableStateOf(initialTemperature.toString()) }
    var inSettings by rememberSaveable { mutableStateOf(startInSettings) }

    BackHandler(enabled = inSettings) { inSettings = false }

    CompositionLocalProvider(LocalLanguage provides lang) {
        AnimatedContent(
            targetState = inSettings,
            transitionSpec = { fadeIn(tween(220)) togetherWith fadeOut(tween(220)) },
            label = "screen",
        ) { settings ->
            if (settings) {
                SettingsScreen(
                    language = lang,
                    accent = accentFor(text.toIntOrNull() ?: 10),
                    onLanguage = {
                        langCode = it.code
                        saveLanguage(context, it)
                    },
                    onBack = { inSettings = false },
                )
            } else {
                ClothesScreen(
                    text = text,
                    onText = { text = it },
                    onOpenSettings = { inSettings = true },
                )
            }
        }
    }
}
