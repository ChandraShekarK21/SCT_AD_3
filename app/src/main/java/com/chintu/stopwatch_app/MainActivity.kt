package com.chintu.stopwatch_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chintu.stopwatch_app.ui.screens.StopwatchScreen
import com.chintu.stopwatch_app.ui.theme.Stopwatch_appTheme
import com.chintu.stopwatch_app.viewmodel.StopwatchViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            val viewModel: StopwatchViewModel = viewModel()

            Stopwatch_appTheme {
                StopwatchScreen(viewModel)
            }
        }
    }
}