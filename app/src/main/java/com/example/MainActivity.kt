package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.data.AppDatabase
import com.example.data.AppRepository
import com.example.ui.screens.MainAppScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.MainViewModel
import com.example.ui.viewmodel.MainViewModelFactory

class MainActivity : ComponentActivity() {

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()

    // Initialize Room Database
    val database = AppDatabase.getDatabase(applicationContext)
    val levelProgressDao = database.levelProgressDao()
    val childToGuideDao = database.childToGuideDao()
    val repository = AppRepository(levelProgressDao, childToGuideDao)

    // Instantiate State Management ViewModel
    val viewModel: MainViewModel by viewModels {
      MainViewModelFactory(repository)
    }

    setContent {
      MyApplicationTheme {
        Surface(
          modifier = Modifier.fillMaxSize()
        ) {
          MainAppScreen(viewModel = viewModel)
        }
      }
    }
  }
}

