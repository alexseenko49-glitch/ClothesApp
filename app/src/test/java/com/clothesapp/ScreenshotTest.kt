package com.clothesapp

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.clothesapp.ui.ClothesApp
import com.clothesapp.ui.ClothesTheme
import com.github.takahirom.roborazzi.RobolectricDeviceQualifiers
import com.github.takahirom.roborazzi.captureRoboImage
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/** Делает скриншоты экрана при разной температуре (запускается в GitHub Actions). */
@RunWith(AndroidJUnit4::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [34], qualifiers = RobolectricDeviceQualifiers.Pixel7)
class ScreenshotTest {

    @get:Rule
    val compose = createComposeRule()

    private fun shot(
        temp: Int,
        name: String,
        lang: AppLanguage = AppLanguage.RU,
        settings: Boolean = false,
    ) {
        compose.setContent {
            ClothesTheme {
                ClothesApp(initialTemperature = temp, initialLanguage = lang, startInSettings = settings)
            }
        }
        compose.onRoot().captureRoboImage("build/outputs/roborazzi/$name.png")
    }

    @Test fun frost() = shot(-15, "1-moroz-minus15")
    @Test fun cold() = shot(4, "2-holodno-plus4")
    @Test fun cool() = shot(12, "3-prohladno-plus12")
    @Test fun warm() = shot(22, "4-teplo-plus22")
    @Test fun hot() = shot(31, "5-zharko-plus31")

    /** Весь экран целиком, как если прокрутить его до конца. */
    @Test
    @Config(qualifiers = "w412dp-h1500dp-xxhdpi")
    fun fullScreen() = shot(12, "6-ves-ekran-plus12")

    @Test fun english() = shot(-5, "7-english-minus5", AppLanguage.EN)
    @Test fun ukrainian() = shot(18, "8-ukrainska-plus18", AppLanguage.UK)
    @Test fun settingsRu() = shot(12, "9-nastroyki", AppLanguage.RU, settings = true)
    @Test fun settingsUk() = shot(12, "10-nalashtuvannya-uk", AppLanguage.UK, settings = true)
}
