package com.clothesapp.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import com.clothesapp.AppLanguage
import com.clothesapp.Tr

/** Текущий язык приложения. */
val LocalLanguage = staticCompositionLocalOf { AppLanguage.RU }

@Composable
@ReadOnlyComposable
fun tr(text: Tr): String = text.get(LocalLanguage.current)

/** Надписи интерфейса на трёх языках. */
object Txt {
    val title = Tr("Что надеть сегодня?", "What to wear today?", "Що вдягнути сьогодні?")
    val subtitle = Tr(
        "Введите температуру на улице, и я подскажу, как одеться.",
        "Enter the outdoor temperature and I'll suggest what to wear.",
        "Введіть температуру на вулиці, і я підкажу, як вдягнутися.",
    )
    val tempLabel = Tr("Температура на улице", "Outdoor temperature", "Температура на вулиці")
    val tempDescription = Tr("Температура в градусах Цельсия", "Temperature in degrees Celsius", "Температура в градусах Цельсія")
    val colder = Tr("Холоднее на градус", "One degree colder", "Холодніше на градус")
    val warmer = Tr("Теплее на градус", "One degree warmer", "Тепліше на градус")
    val changeSign = Tr("± сменить знак", "± change sign", "± змінити знак")
    val whatToWear = Tr("Что надеть", "What to wear", "Що вдягнути")
    val hintTitle = Tr("Введите число", "Enter a number", "Введіть число")
    val hintText = Tr(
        "Например, 12 или −5. Знак минуса можно поставить кнопкой «± сменить знак».",
        "For example, 12 or −5. You can add a minus with the “± change sign” button.",
        "Наприклад, 12 або −5. Знак мінуса можна поставити кнопкою «± змінити знак».",
    )
    val settings = Tr("Настройки", "Settings", "Налаштування")
    val back = Tr("Назад", "Back", "Назад")
    val language = Tr("Язык", "Language", "Мова")
    val languageHint = Tr(
        "Язык интерфейса и советов по одежде",
        "Language of the app and clothing advice",
        "Мова інтерфейсу та порад щодо одягу",
    )
    val about = Tr("О приложении", "About", "Про застосунок")
    val aboutText = Tr(
        "Советы подбираются по температуре и работают без интернета.",
        "Advice is based on the temperature and works offline.",
        "Поради підбираються за температурою і працюють без інтернету.",
    )
    val version = Tr("Версия", "Version", "Версія")
}
