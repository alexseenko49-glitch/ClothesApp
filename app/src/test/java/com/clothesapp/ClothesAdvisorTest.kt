package com.clothesapp

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ClothesAdvisorTest {

    @Test
    fun everyTemperatureGivesAdviceForAllBodyParts() {
        for (lang in AppLanguage.entries) {
            for (t in ClothesAdvisor.MIN_TEMP..ClothesAdvisor.MAX_TEMP) {
                val advice = ClothesAdvisor.advise(t, lang)
                assertEquals(BodyPart.entries.toList(), advice.items.map { it.part })
                assertTrue(advice.items.all { it.title.isNotBlank() && it.details.isNotBlank() })
                assertTrue(advice.weather.isNotBlank() && advice.tip.isNotBlank())
            }
        }
    }

    @Test
    fun frostMeansDownJacketAndMittens() {
        val items = ClothesAdvisor.advise(-25).items.associateBy { it.part }
        assertTrue(items.getValue(BodyPart.TORSO).title.contains("Пуховик"))
        assertTrue(items.getValue(BodyPart.ARMS).title.contains("варежки", ignoreCase = true))
    }

    @Test
    fun coolDayMeansJeansAndSweater() {
        val items = ClothesAdvisor.advise(12).items.associateBy { it.part }
        assertEquals("Джинсы", items.getValue(BodyPart.LEGS).title)
        assertTrue(items.getValue(BodyPart.TORSO).title.contains("Кофта"))
    }

    @Test
    fun adviceIsTranslated() {
        val en = ClothesAdvisor.advise(12, AppLanguage.EN).items.associateBy { it.part }
        val uk = ClothesAdvisor.advise(12, AppLanguage.UK).items.associateBy { it.part }
        assertEquals("Jeans", en.getValue(BodyPart.LEGS).title)
        assertEquals("Джинси", uk.getValue(BodyPart.LEGS).title)
    }

    @Test
    fun hotDayMeansShortsAndCap() {
        val items = ClothesAdvisor.advise(31).items.associateBy { it.part }
        assertEquals("Шорты", items.getValue(BodyPart.LEGS).title)
        assertTrue(items.getValue(BodyPart.HEAD).title.contains("Кепка"))
    }
}
