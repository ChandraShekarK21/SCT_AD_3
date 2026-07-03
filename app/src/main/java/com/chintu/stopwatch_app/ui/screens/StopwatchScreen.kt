package com.chintu.stopwatch_app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.chintu.stopwatch_app.ui.components.ControlButton
import com.chintu.stopwatch_app.utils.TimeFormatter
import com.chintu.stopwatch_app.viewmodel.StopwatchViewModel

@Composable
fun StopwatchScreen(
    viewModel: StopwatchViewModel
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "⏱ Stopwatch",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(30.dp))

        Card {

            Text(
                text = TimeFormatter.formatTime(viewModel.time),
                modifier = Modifier.padding(32.dp),
                style = MaterialTheme.typography.headlineLarge
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        ControlButton(
            text = "Start"
        ) {
            viewModel.start()
        }

        Spacer(modifier = Modifier.height(16.dp))

        ControlButton(
            text = "Pause"
        ) {
            viewModel.pause()
        }

        Spacer(modifier = Modifier.height(16.dp))
        ControlButton(
            text = "Reset"
        ) {
            viewModel.reset()
        }
    }
}