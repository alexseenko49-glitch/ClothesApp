package com.clothesapp

import java.util.Locale

/** Языки приложения. */
enum class AppLanguage(val code: String, val nativeName: String, val tag: String) {
    RU("ru", "Русский", "RU"),
    EN("en", "English", "EN"),
    UK("uk", "Українська", "UA");

    val locale: Locale get() = Locale.forLanguageTag(code)

    companion object {
        fun fromCode(code: String?): AppLanguage? = entries.firstOrNull { it.code == code }

        /** Язык по умолчанию берём из системы телефона. */
        fun fromSystem(): AppLanguage = when (Locale.getDefault().language) {
            "uk" -> UK
            "en" -> EN
            else -> RU
        }
    }
}

/** Одна фраза на трёх языках. */
data class Tr(val ru: String, val en: String, val uk: String) {
    fun get(lang: AppLanguage): String = when (lang) {
        AppLanguage.RU -> ru
        AppLanguage.EN -> en
        AppLanguage.UK -> uk
    }
}
