package com.example.vinyl.ui.main

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.vinyl.data.model.Album
import com.example.vinyl.data.model.AlbumSort
import com.example.vinyl.data.preferences.UserPreferences
import com.example.vinyl.domain.SortAlbumsUseCase

/** Owns screen state and coordinates persistence; it contains no UI rendering code. */
class MainViewModel(
    private val albums: List<Album>,
    private val preferences: UserPreferences,
    private val sortAlbums: SortAlbumsUseCase = SortAlbumsUseCase()
) : ViewModel() {
    var uiState by mutableStateOf(
        MainUiState(
            onboardingComplete = preferences.isOnboardingComplete(),
            selectedSort = preferences.getAlbumSort()
        )
    )
        private set

    val sortedAlbums: List<Album>
        get() = sortAlbums(albums, uiState.selectedSort)

    fun showSortSheet() {
        uiState = uiState.copy(isSortSheetVisible = true)
    }

    fun hideSortSheet() {
        uiState = uiState.copy(isSortSheetVisible = false)
    }

    fun selectSort(sort: AlbumSort) {
        preferences.saveAlbumSort(sort)
        uiState = uiState.copy(selectedSort = sort, isSortSheetVisible = false)
    }

    fun completeOnboarding() {
        preferences.setOnboardingComplete()
        uiState = uiState.copy(onboardingComplete = true)
    }
}

data class MainUiState(
    val onboardingComplete: Boolean,
    val selectedSort: AlbumSort,
    val isSortSheetVisible: Boolean = false
)
