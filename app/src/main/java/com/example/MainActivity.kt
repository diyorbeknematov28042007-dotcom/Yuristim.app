package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.data.YuristimuzDatabase
import com.example.data.YuristimuzRepository
import com.example.ui.MainAppLayout
import com.example.ui.YuristimuzViewModel
import com.example.ui.YuristimuzViewModelFactory
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Initialize Room Database & Repository
        val database = YuristimuzDatabase.getDatabase(applicationContext)
        val repository = YuristimuzRepository(database.yuristimuzDao())
        
        // Setup ViewModel using Factory
        val factory = YuristimuzViewModelFactory(repository)
        val viewModel = ViewModelProvider(this, factory)[YuristimuzViewModel::class.java]

        setContent {
            MyApplicationTheme {
                MainAppLayout(viewModel = viewModel)
            }
        }
    }
}
