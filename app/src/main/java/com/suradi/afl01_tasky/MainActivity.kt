package com.suradi.afl01_tasky

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.suradi.afl01_tasky.ui.theme.AFL01_TaskyTheme
import com.suradi.afl01_tasky.ui.view.TaskyScreen
import com.suradi.afl01_tasky.ui.viewmodel.TaskViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AFL01_TaskyTheme {
                val vm: TaskViewModel = viewModel()
                TaskyScreen(viewModel = vm)
            }
        }
    }
}