package com.tui.tuinder

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tui.tuinder.di.AppModule
import com.tui.tuinder.presentation.HolidayScreen

@Composable
fun App() {
    MaterialTheme {
        val holidayViewModel = viewModel { AppModule.provideHolidayViewModel() }
        HolidayScreen(
            viewModel = holidayViewModel,
            modifier = Modifier
                .background(MaterialTheme.colorScheme.background)
                .safeContentPadding()
                .fillMaxSize()
        )
    }
}
