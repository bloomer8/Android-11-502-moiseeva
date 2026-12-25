package com.example.vinyl.data.preferences

import android.content.Context
import com.example.vinyl.data.model.AlbumSort

/** Persists onboarding completion and the selected catalogue order. */
class UserPreferences(context: Context) {
    private val preferences = context.getSharedPreferences(FILE_NAME, Context.MODE_PRIVATE)

    fun isOnboardingComplete(): Boolean = preferences.getBoolean(KEY_ONBOARDING, false)

    fun setOnboardingComplete() {
        preferences.edit().putBoolean(KEY_ONBOARDING, true).apply()
    }

    fun getAlbumSort(): AlbumSort = runCatching {
        AlbumSort.valueOf(preferences.getString(KEY_SORT, AlbumSort.TITLE.name) ?: AlbumSort.TITLE.name)
    }.getOrDefault(AlbumSort.TITLE)

    fun saveAlbumSort(sort: AlbumSort) {
        preferences.edit().putString(KEY_SORT, sort.name).apply()
    }

    private companion object {
        const val FILE_NAME = "vinyl_settings"
        const val KEY_ONBOARDING = "onboarding_complete"
        const val KEY_SORT = "album_sort"
    }
}
