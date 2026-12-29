package com.example.vinyl.domain

import com.example.vinyl.data.model.Album
import com.example.vinyl.data.model.AlbumSort
class SortAlbumsUseCase {
    operator fun invoke(albums: List<Album>, sort: AlbumSort): List<Album> = when (sort) {
        AlbumSort.TITLE -> albums.sortedBy { it.title.lowercase() }
        AlbumSort.ID -> albums.sortedBy { it.id }
        AlbumSort.DATE -> albums.sortedByDescending { it.releaseDate }
    }
}
