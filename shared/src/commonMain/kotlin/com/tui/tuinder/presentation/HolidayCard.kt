package com.tui.tuinder.presentation

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.tui.tuinder.domain.model.Holiday
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

private val cardFallbackColors = listOf(
    Color(0xFF1A6B8A), Color(0xFF2E7D52), Color(0xFF8B4513),
    Color(0xFF1B5E7B), Color(0xFF6A3B8F), Color(0xFF8B2635),
    Color(0xFF2C5F6E), Color(0xFF3D6B2C), Color(0xFF7B4F2E),
    Color(0xFF1F4E79), Color(0xFF5C3A6B),
)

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
        val fallbackColor = cardFallbackColors[holidayIndex % cardFallbackColors.size]

        Card(
            shape = RoundedCornerShape(24.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            Box(modifier = Modifier.fillMaxSize()) {

                // Fallback color shown while image loads or on error
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(fallbackColor)
                )

                // Hotel photo
                AsyncImage(
                    model = holiday.imageUrl,
                    contentDescription = holiday.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                // Dark gradient so text is always readable over the photo
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colorStops = arrayOf(
                                    0.0f to Color.Black.copy(alpha = 0.15f),
                                    0.45f to Color.Transparent,
                                    1.0f to Color.Black.copy(alpha = 0.90f)
                                )
                            )
                        )
                )

                // Card content on top of gradient
                HolidayCardContent(holiday = holiday)

                // Swipe labels
                if (likeAlpha > 0f) {
                    SwipeLabel(
                        text = "LIKE ♥",
                        color = Color(0xFF1B115C),
                        alpha = likeAlpha,
                        modifier = Modifier.align(Alignment.TopStart).padding(16.dp)
                    )
                }
                if (nopeAlpha > 0f) {
                    SwipeLabel(
                        text = "NOPE ✕",
                        color = Color(0xFFD40E14),
                        alpha = nopeAlpha,
                        modifier = Modifier.align(Alignment.TopEnd).padding(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun HolidayCardContent(holiday: Holiday) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        // Deal badge at the top
        if (holiday.deal != null) {
            DealBadge(text = holiday.deal)
        }

        Spacer(modifier = Modifier.weight(1f))

        // Hotel name
        Text(
            text = holiday.name,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )

        Spacer(modifier = Modifier.height(4.dp))

        // Location
        Text(
            text = "📍 ${holiday.location}",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.White.copy(alpha = 0.9f)
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Rating + Board row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (holiday.rating > 0.0) {
                Text(
                    text = "⭐ ${holiday.rating}",
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp
                )
            }
            BoardBadge(board = holiday.board)
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Features
        holiday.features.take(3).forEach { feature ->
            Text(
                text = "✓  $feature",
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.9f),
                modifier = Modifier.padding(vertical = 1.dp)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        HorizontalDivider(color = Color.White.copy(alpha = 0.4f))

        Spacer(modifier = Modifier.height(10.dp))

        // Price row
        Row(
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column {
                Text(
                    text = "FROM",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.7f),
                    letterSpacing = 1.sp
                )
                Text(
                    text = "£${holiday.pricePerPerson.toInt()} pp",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White
                )
                if (holiday.previousPrice != null) {
                    Text(
                        text = "was £${holiday.previousPrice.toInt()} pp",
                        style = MaterialTheme.typography.bodySmall.copy(
                            textDecoration = TextDecoration.LineThrough
                        ),
                        color = Color.White.copy(alpha = 0.6f)
                    )
                }
            }
            Text(
                text = "${holiday.durationInNights} nights",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = Color.White.copy(alpha = 0.85f)
            )
        }
    }
}

@Composable
private fun DealBadge(text: String) {
    Surface(
        shape = RoundedCornerShape(6.dp),
        color = Color(0xFFD40E14)
    ) {
        Text(
            text = "🔥 $text",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

@Composable
private fun BoardBadge(board: String) {
    val color = when (board) {
        "All Inclusive" -> Color(0xFF27AE60)
        "Half Board" -> Color(0xFFE67E22)
        else -> Color(0xFF2980B9)
    }
    Surface(
        shape = RoundedCornerShape(6.dp),
        color = color.copy(alpha = 0.9f)
    ) {
        Text(
            text = board,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.SemiBold,
            color = Color.White,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
        )
    }
}

@Composable
private fun SwipeLabel(text: String, color: Color, alpha: Float, modifier: Modifier = Modifier) {
    Text(
        text = text,
        color = color.copy(alpha = alpha),
        fontWeight = FontWeight.ExtraBold,
        fontSize = 28.sp,
        modifier = modifier
    )
}
