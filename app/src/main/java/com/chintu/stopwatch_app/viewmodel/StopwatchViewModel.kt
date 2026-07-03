package com.chintu.stopwatch_app.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.*

class StopwatchViewModel : ViewModel() {

    var time by mutableLongStateOf(0L)
        private set

    var isRunning by mutableStateOf(false)
        private set

    private var job: Job? = null

    fun start() {

        if (isRunning) return

        isRunning = true

        job = CoroutineScope(Dispatchers.Main).launch {

            while (isRunning) {

                delay(10)

                time += 10
            }
        }
    }

    fun pause() {

        isRunning = false

        job?.cancel()
    }

    fun reset() {

        pause()

        time = 0L
    }

    override fun onCleared() {
        super.onCleared()

        job?.cancel()
    }
}