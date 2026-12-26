package dev.lullakhau.quartz.ui.theme

import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import dev.lullakhau.quartz.R

private val WEIGHTS = listOf(300, 400, 500, 600, 700, 800, 900)

@OptIn(ExperimentalTextApi::class)
val Inter = FontFamily(
    WEIGHTS.map { weight ->
        Font(
            R.font.inter,
            weight = FontWeight(weight),
            variationSettings = FontVariation.Settings(FontVariation.weight(weight)),
        )
    },
)
