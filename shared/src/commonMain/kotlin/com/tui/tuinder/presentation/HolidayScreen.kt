package com.tui.tuinder.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HolidayScreen(viewModel: HolidayViewModel, modifier: Modifier = Modifier) {
    val uiState by viewModel.uiState.collectAsState()
    HolidayScreenContent(
        uiState = uiState,
        onSwipeLeft = viewModel::onSwipeLeft,
        onSwipeRight = viewModel::onSwipeRight,
        onRetry = viewModel::loadHolidays,
        modifier = modifier
    )
}

@Composable
fun HolidayScreenContent(
    uiState: HolidayUiState,
    onSwipeLeft: () -> Unit = {},
    onSwipeRight: () -> Unit = {},
    onRetry: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Tuinder",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        when {
            uiState.isLoading -> LoadingContent()
            uiState.error != null -> ErrorContent(
                message = uiState.error!!,
                onRetry = onRetry
            )
            uiState.isFinished -> FinishedContent(
                likedCount = uiState.likedCount,
                total = uiState.holidays.size,
                onRestart = onRetry
            )
            else -> SwipeContent(
                uiState = uiState,
                onSwipeLeft = onSwipeLeft,
                onSwipeRight = onSwipeRight
            )
        }
    }
}

@Composable
private fun ColumnScope.SwipeContent(
    uiState: HolidayUiState,
    onSwipeLeft: () -> Unit,
    onSwipeRight: () -> Unit
) {
    val currentHoliday = uiState.currentHoliday ?: return

    Text(
        text = "${uiState.remaining} holidays left",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
    )

    Spacer(modifier = Modifier.height(12.dp))

    // key() resets the card animation state when the holiday changes
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .weight(1f)
    ) {
        key(currentHoliday.id) {
            SwipeableHolidayCard(
                holiday = currentHoliday,
                holidayIndex = uiState.currentIndex,
                onSwipeLeft = onSwipeLeft,
                onSwipeRight = onSwipeRight,
                modifier = Modifier.fillMaxSize()
            )
        }
    }

    Spacer(modifier = Modifier.height(16.dp))

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        ActionButton(label = "✕", color = Color(0xFFD40E14), onClick = onSwipeLeft)
        Text(
            text = "❤️ Liked: ${uiState.likedCount}",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )
        ActionButton(label = "♥", color = Color(0xFF1B115C), onClick = onSwipeRight)
    }

    Spacer(modifier = Modifier.height(8.dp))

    Text(
        text = "← Swipe or tap buttons →",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
    )

    Spacer(modifier = Modifier.height(8.dp))
}

@Composable
private fun ActionButton(label: String, color: Color, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(containerColor = color),
        contentPadding = PaddingValues(0.dp),
        modifier = Modifier.size(64.dp)
    ) {
        Text(text = label, fontSize = 24.sp, color = Color.White)
    }
}

@Composable
private fun LoadingContent() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            CircularProgressIndicator()
            Spacer(modifier = Modifier.height(16.dp))
            Text("Loading holidays...")
        }
    }
}

@Composable
private fun ErrorContent(message: String, onRetry: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(24.dp)) {
            Text(text = "😕", fontSize = 64.sp)
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Something went wrong",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = onRetry,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B115C))
            ) { Text("Try Again") }
        }
    }
}

@Composable
private fun FinishedContent(likedCount: Int, total: Int, onRestart: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(24.dp)) {
            Text(text = "🎉", fontSize = 72.sp)
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "All done!",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "You liked $likedCount out of $total holidays",
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = onRestart,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B115C))
            ) { Text("Start Over") }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HolidayScreenPreview() {
    MaterialTheme {
        HolidayScreenContent(
            uiState = HolidayUiState(
                holidays = listOf(
                    com.tui.tuinder.domain.model.Holiday(
                        id = "1",
                        name = "Sunny Beach Resort",
                        location = "Mallorca, Spain",
                        pricePerPerson = 499.0,
                        previousPrice = 599.0,
                        discountText = "Save £100",
                        rating = 4.5,
                        board = "All Inclusive",
                        deal = "Early Bird",
                        imageUrl = "",
                        features = listOf("Pool", "Spa", "Beach"),
                        durationInNights = 7
                    )
                ),
                currentIndex = 0,
                likedCount = 2
            )
        )
    }
}
