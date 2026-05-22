package com.example.laboratorio4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.laboratorio4.screens.TaskScreen
import com.example.laboratorio4.viewmodel.GeneralViewModel
import com.example.laboratorio4.ui.theme.Laboratorio4Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Laboratorio4Theme {
                val viewModel: GeneralViewModel = viewModel()
                TaskScreen(viewModel)
            }
        }
    }
}