package com.example.vinyl

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.vinyl.data.albums
import com.example.vinyl.data.preferences.UserPreferences
import com.example.vinyl.domain.SortAlbumsUseCase
import com.example.vinyl.ui.main.MainScreen
import com.example.vinyl.ui.main.MainViewModel
import com.example.vinyl.ui.theme.VinylTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val albumList = albums
        val preferences = UserPreferences(applicationContext)
        val factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
                    return MainViewModel(albumList, preferences, SortAlbumsUseCase()) as T
                }
                throw IllegalArgumentException("Unknown ViewModel: ${modelClass.name}")
            }
        }
        val viewModel = ViewModelProvider(this, factory)[MainViewModel::class.java]

        setContent {
            VinylTheme {
                MainScreen(viewModel)
            }
        }
    }
}
