package com.mtg.lifecounter.ui

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.mtg.lifecounter.BuildConfig

private val TouchFill = Color(1f, 0.15f, 0.7f, 0.28f)
private val TouchStroke = Color(1f, 0.2f, 0.85f, 0.9f)

/** Overlays the composable's hit bounds when the TouchDebug build is selected. */
fun Modifier.touchAreaHighlight(): Modifier {
    if (!BuildConfig.TOUCH_DEBUG) return this
    return drawBehind {
        drawRect(TouchFill)
        drawRect(TouchStroke, style = Stroke(width = 2.dp.toPx()))
    }
}
