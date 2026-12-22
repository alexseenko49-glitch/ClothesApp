package com.clothesapp.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.clothesapp.Advice
import com.clothesapp.ClothesAdvisor
import com.clothesapp.Recommendation
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import kotlin.math.roundToInt

private val CardShape = RoundedCornerShape(24.dp)

internal fun Modifier.whiteCard(shape: androidx.compose.ui.graphics.Shape = CardShape, elevation: Dp = 10.dp) = this
    .shadow(elevation, shape, ambientColor = Color(0x1A1E293B), spotColor = Color(0x1A1E293B))
    .background(CardWhite, shape)
    .border(1.dp, CardBorder, shape)

/** Разрешаем только целое число со знаком минус: «-», «12», «-7». */
private fun cleanInput(raw: String): String {
    val minus = raw.startsWith("-") || raw.startsWith("−")
    val digits = raw.filter { it.isDigit() }.take(2)
    return (if (minus) "-" else "") + digits
}

private fun parseTemp(text: String): Int? =
    text.toIntOrNull()?.coerceIn(ClothesAdvisor.MIN_TEMP, ClothesAdvisor.MAX_TEMP)

@Composable
fun ClothesScreen(text: String, onText: (String) -> Unit, onOpenSettings: () -> Unit) {
    val lang = LocalLanguage.current
    val temp = parseTemp(text)
    val accent by animateColorAsState(accentFor(temp ?: 10), tween(400), label = "accent")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .verticalScroll(rememberScrollState())
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .padding(horizontal = 20.dp, vertical = 12.dp),
    ) {
        Header(onOpenSettings)
        Spacer(Modifier.height(18.dp))
        TemperatureCard(
            text = text,
            temp = temp,
            accent = accent,
            onText = { onText(cleanInput(it)) },
            onSet = { onText(it.coerceIn(ClothesAdvisor.MIN_TEMP, ClothesAdvisor.MAX_TEMP).toString()) },
        )
        Spacer(Modifier.height(16.dp))
        if (temp == null) {
            HintCard()
        } else {
            val advice = ClothesAdvisor.advise(temp, lang)
            WeatherCard(advice, accent)
            Spacer(Modifier.height(20.dp))
            Text(
                tr(Txt.whatToWear),
                color = TextMain,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 4.dp, bottom = 12.dp),
            )
            advice.items.forEach { item ->
                RecommendationCard(item, accent)
                Spacer(Modifier.height(10.dp))
            }
        }
        Spacer(Modifier.height(12.dp))
    }
}

@Composable
private fun Header(onOpenSettings: () -> Unit) {
    val lang = LocalLanguage.current
    val today = LocalDate.now()
        .format(DateTimeFormatter.ofPattern("EEEE, d MMMM", lang.locale))
        .replaceFirstChar { it.uppercase() }
    Column(Modifier.padding(start = 4.dp, top = 8.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                today,
                color = TextFaint,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.weight(1f),
            )
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(46.dp)
                    .whiteCard(CircleShape, elevation = 4.dp)
                    .clip(CircleShape)
                    .clickable(onClick = onOpenSettings)
                    .testTag("settings"),
            ) {
                Icon(Icons.Filled.Settings, contentDescription = tr(Txt.settings), tint = TextMain)
            }
        }
        Spacer(Modifier.height(4.dp))
        Text(
            tr(Txt.title),
            color = TextMain,
            fontSize = 30.sp,
            fontWeight = FontWeight.ExtraBold,
            lineHeight = 36.sp,
        )
        Spacer(Modifier.height(6.dp))
        Text(
            tr(Txt.subtitle),
            color = TextSoft,
            fontSize = 15.sp,
            lineHeight = 21.sp,
        )
    }
}

@Composable
private fun TemperatureCard(
    text: String,
    temp: Int?,
    accent: Color,
    onText: (String) -> Unit,
    onSet: (Int) -> Unit,
) {
    val focus = LocalFocusManager.current
    val description = tr(Txt.tempDescription)
    Column(
        Modifier
            .fillMaxWidth()
            .whiteCard()
            .padding(horizontal = 18.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(tr(Txt.tempLabel), color = TextSoft, fontSize = 14.sp, fontWeight = FontWeight.Medium)
        Spacer(Modifier.height(8.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth(),
        ) {
            RoundButton("−", accent, tr(Txt.colder)) { onSet((temp ?: 0) - 1) }
            Row(verticalAlignment = Alignment.Top) {
                BasicTextField(
                    value = text,
                    onValueChange = onText,
                    singleLine = true,
                    textStyle = TextStyle(
                        color = TextMain,
                        fontSize = 64.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                    ),
                    cursorBrush = SolidColor(accent),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number,
                        imeAction = ImeAction.Done,
                    ),
                    keyboardActions = KeyboardActions(onDone = { focus.clearFocus() }),
                    modifier = Modifier
                        .width((text.length.coerceAtLeast(1) * 40 + 8).dp)
                        .testTag("temperature")
                        .semantics { contentDescription = description },
                )
                Text(
                    "°C",
                    color = accent,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 14.dp, start = 2.dp),
                )
            }
            RoundButton("+", accent, tr(Txt.warmer)) { onSet((temp ?: 0) + 1) }
        }
        Spacer(Modifier.height(6.dp))
        Slider(
            value = (temp ?: 0).toFloat(),
            onValueChange = { onSet(it.roundToInt()) },
            valueRange = ClothesAdvisor.MIN_TEMP.toFloat()..ClothesAdvisor.MAX_TEMP.toFloat(),
            colors = SliderDefaults.colors(
                thumbColor = accent,
                activeTrackColor = accent,
                inactiveTrackColor = accent.copy(alpha = 0.15f),
            ),
            modifier = Modifier.fillMaxWidth(),
        )
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("${ClothesAdvisor.MIN_TEMP}°", color = TextFaint, fontSize = 12.sp)
            Text(
                tr(Txt.changeSign),
                color = accent,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .clickable { onText(if (text.startsWith("-")) text.drop(1) else "-$text") }
                    .background(accent.copy(alpha = 0.10f))
                    .padding(horizontal = 12.dp, vertical = 5.dp),
            )
            Text("+${ClothesAdvisor.MAX_TEMP}°", color = TextFaint, fontSize = 12.sp)
        }
    }
}

@Composable
private fun RoundButton(label: String, accent: Color, description: String, onClick: () -> Unit) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(52.dp)
            .clip(CircleShape)
            .background(accent.copy(alpha = 0.10f))
            .clickable(onClick = onClick)
            .semantics { contentDescription = description },
    ) {
        Text(label, color = accent, fontSize = 28.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun WeatherCard(advice: Advice, accent: Color) {
    Column(
        Modifier
            .fillMaxWidth()
            .clip(CardShape)
            .background(accent.copy(alpha = 0.09f))
            .border(1.dp, accent.copy(alpha = 0.18f), CardShape)
            .padding(18.dp)
            .animateContentSize(),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier
                    .size(10.dp)
                    .clip(CircleShape)
                    .background(accent),
            )
            Spacer(Modifier.width(8.dp))
            Text(advice.weather, color = accent, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(6.dp))
        Text(advice.tip, color = TextMain.copy(alpha = 0.8f), fontSize = 15.sp, lineHeight = 21.sp)
    }
}

@Composable
private fun RecommendationCard(item: Recommendation, accent: Color) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .whiteCard(RoundedCornerShape(20.dp), elevation = 6.dp)
            .padding(horizontal = 14.dp, vertical = 14.dp)
            .animateContentSize(),
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(50.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(accent.copy(alpha = 0.10f)),
        ) {
            Icon(
                imageVector = ClothesIcons.forPart(item.part),
                contentDescription = null,
                tint = accent,
                modifier = Modifier.size(30.dp),
            )
        }
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f)) {
            Text(
                tr(item.part.label).uppercase(LocalLanguage.current.locale),
                color = TextFaint,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 1.sp,
            )
            Spacer(Modifier.height(2.dp))
            Text(item.title, color = TextMain, fontSize = 17.sp, fontWeight = FontWeight.SemiBold, lineHeight = 22.sp)
            Spacer(Modifier.height(2.dp))
            Text(item.details, color = TextSoft, fontSize = 13.5.sp, lineHeight = 18.sp)
        }
    }
}

@Composable
private fun HintCard() {
    Column(
        Modifier
            .fillMaxWidth()
            .whiteCard()
            .padding(20.dp),
    ) {
        Text(tr(Txt.hintTitle), color = TextMain, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(4.dp))
        Text(
            tr(Txt.hintText),
            color = TextSoft,
            fontSize = 14.sp,
            lineHeight = 20.sp,
        )
    }
}
