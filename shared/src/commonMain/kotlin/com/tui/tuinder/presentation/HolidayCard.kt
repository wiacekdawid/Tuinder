package com.tui.tuinder.presentation

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tui.tuinder.domain.model.Holiday
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

private val cardColors = listOf(
    Color(0xFFFF6B6B),
    Color(0xFF4ECDC4),
    Color(0xFF45B7D1),
    Color(0xFF96CEB4),
    Color(0xFFFFAA5E),
    Color(0xFFDDA0DD),
    Color(0xFF98D8C8),
    Color(0xFFF7DC6F),
    Color(0xFF85C1E9),
    Color(0xFFF1948A),
)

private val holidayEmojis = listOf("🎄", "🪔", "🎭", "🌸", "🍺", "💀", "☀️", "🐉", "🦃", "🎨")

private const val SWIPE_THRESHOLD = 250f
private const val FLY_OUT_DISTANCE = 1600f

@Composable
fun SwipeableHolidayCard(
    holiday: Holiday,
    holidayIndex: Int,
    onSwipeLeft: () -> Unit,
    onSwipeRight: () -> Unit,
    modifier: Modifier = Modifier
) {
    val offsetX = remember { Animatable(0f) }
    val scope = rememberCoroutineScope()

    val rotation = (offsetX.value / 25f).coerceIn(-15f, 15f)
    val likeAlpha = (offsetX.value / SWIPE_THRESHOLD).coerceIn(0f, 1f)
    val nopeAlpha = (-offsetX.value / SWIPE_THRESHOLD).coerceIn(0f, 1f)

    Box(
        modifier = modifier
            .offset { IntOffset(offsetX.value.roundToInt(), 0) }
            .rotate(rotation)
            .pointerInput(holiday.id) {
                detectHorizontalDragGestures(
                    onDragEnd = {
                        scope.launch {
                            when {
                                offsetX.value > SWIPE_THRESHOLD -> {
                                    offsetX.animateTo(FLY_OUT_DISTANCE, animationSpec = tween(300))
                                    onSwipeRight()
                                }
                                offsetX.value < -SWIPE_THRESHOLD -> {
                                    offsetX.animateTo(-FLY_OUT_DISTANCE, animationSpec = tween(300))
                                    onSwipeLeft()
                                }
                                else -> offsetX.animateTo(
                                    targetValue = 0f,
                                    animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy)
                                )
                            }
                        }
                    },
                    onHorizontalDrag = { _, dragAmount ->
                        scope.launch { offsetX.snapTo(offsetX.value + dragAmount) }
                    }
                )
            }
    ) {
        val cardColor = cardColors[holidayIndex % cardColors.size]
        val emoji = holidayEmojis[holidayIndex % holidayEmojis.size]

        Card(
            shape = RoundedCornerShape(24.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(cardColor)
                    .padding(24.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(modifier = Modifier.weight(1f))
                    Text(text = emoji, fontSize = 96.sp, textAlign = TextAlign.Center)
                    Spacer(modifier = Modifier.height(24.dp))
                    Text(
                        text = holiday.name,
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = holiday.date,
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White.copy(alpha = 0.9f),
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = holiday.country,
                        style = MaterialTheme.typography.titleSmall,
                        color = Color.White.copy(alpha = 0.8f),
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = holiday.description,
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.White.copy(alpha = 0.85f),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.weight(1f))
                }

                if (likeAlpha > 0f) {
                    SwipeLabel(
                        text = "LIKE ♥",
                        color = Color(0xFF2ECC71),
                        alpha = likeAlpha,
                        modifier = Modifier.align(Alignment.TopStart)
                    )
                }
                if (nopeAlpha > 0f) {
                    SwipeLabel(
                        text = "NOPE ✕",
                        color = Color(0xFFE74C3C),
                        alpha = nopeAlpha,
                        modifier = Modifier.align(Alignment.TopEnd)
                    )
                }
            }
        }
    }
}

@Composable
private fun SwipeLabel(text: String, color: Color, alpha: Float, modifier: Modifier = Modifier) {
    Text(
        text = text,
        color = color.copy(alpha = alpha),
        fontWeight = FontWeight.ExtraBold,
        fontSize = 28.sp,
        modifier = modifier.padding(8.dp)
    )
}
