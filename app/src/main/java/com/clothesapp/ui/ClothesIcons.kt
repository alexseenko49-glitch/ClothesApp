package com.clothesapp.ui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.addPathNodes
import androidx.compose.ui.unit.dp
import com.clothesapp.BodyPart

/** Простые значки одежды, нарисованные векторами (24×24). */
object ClothesIcons {

    private fun icon(name: String, vararg paths: String): ImageVector {
        val builder = ImageVector.Builder(
            name = name,
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        )
        paths.forEach { builder.addPath(pathData = addPathNodes(it), fill = SolidColor(Color.Black)) }
        return builder.build()
    }

    /** Шапка с помпоном. */
    val Hat = icon(
        "Hat",
        "M12,2.5a2,2 0,1 1,0 4a2,2 0,1 1,0 -4z",
        "M5,15.5C5,10.8 8.1,7.5 12,7.5C15.9,7.5 19,10.8 19,15.5Z",
        "M4,16.5H20V20H4Z",
    )

    /** Шарф. */
    val Scarf = icon(
        "Scarf",
        "M4,5.5C4,4.7 4.7,4 5.5,4H18.5C19.3,4 20,4.7 20,5.5V8.5C20,9.3 19.3,10 18.5,10H16V19.5L14,21L12,19.5V10H5.5C4.7,10 4,9.3 4,8.5Z",
    )

    /** Футболка / кофта. */
    val Shirt = icon(
        "Shirt",
        "M8.5,3L3.5,5.2L1.5,10L5.2,11.6L6.5,9.8V21H17.5V9.8L18.8,11.6L22.5,10L20.5,5.2L15.5,3C15,4.6 13.7,5.6 12,5.6C10.3,5.6 9,4.6 8.5,3Z",
    )

    /** Варежка. */
    val Mitten = icon(
        "Mitten",
        "M7.5,17V10.5C7.5,6.5 9,3.5 12,3.5C14.6,3.5 16,5.6 16,8.5V10.6L17.4,9.3C18.4,8.4 19.9,9.4 19.3,10.7L16.2,17Z",
        "M7,18.2H16.6V21.5H7Z",
    )

    /** Штаны / джинсы. */
    val Pants = icon(
        "Pants",
        "M6,2.5H18L19.3,21.5H14.6L12,9.5L9.4,21.5H4.7Z",
    )

    /** Ботинок. */
    val Boot = icon(
        "Boot",
        "M6,3H12.5V12.2L18.3,13.9C20,14.4 21.2,15.6 21.2,17.2V18.2H4.5V16.5L6,12Z",
        "M4.5,19.4H21.2V21.5H4.5Z",
    )

    fun forPart(part: BodyPart): ImageVector = when (part) {
        BodyPart.HEAD -> Hat
        BodyPart.NECK -> Scarf
        BodyPart.TORSO -> Shirt
        BodyPart.ARMS -> Mitten
        BodyPart.LEGS -> Pants
        BodyPart.FEET -> Boot
    }
}
