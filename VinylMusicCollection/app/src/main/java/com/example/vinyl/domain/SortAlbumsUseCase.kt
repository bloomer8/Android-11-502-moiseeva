package com.example.vinyl.domain

import com.example.vinyl.data.model.Album
import com.example.vinyl.data.model.AlbumSort

/** Contains the catalogue ordering rules, independent from Compose UI. */
class SortAlbumsUseCase {
    operator fun invoke(albums: List<Album>, sort: AlbumSort): List<Album> = when (sort) {
        AlbumSort.TITLE -> albums.sortedBy { it.title.lowercase() }
        AlbumSort.ID -> albums.sortedBy { it.id }
        // ISO-8601 dates (yyyy-MM-dd) sort lexicographically in chronological order.
        AlbumSort.DATE -> albums.sortedByDescending { it.releaseDate }
    }
}
