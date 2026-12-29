package com.example.vinyl.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.res.stringResource
import com.example.vinyl.R
import com.example.vinyl.data.model.Album
import com.example.vinyl.ui.theme.Ink
import com.example.vinyl.ui.theme.Muted
import com.example.vinyl.ui.theme.Orange
import com.example.vinyl.ui.theme.Line

@Composable
fun AlbumRow(album: Album) {
    Row(Modifier.fillMaxWidth().padding(vertical = 9.dp), verticalAlignment = Alignment.CenterVertically) {
        AlbumArtwork(album, Modifier.size(66.dp))
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f)) {
            Text(album.title, color = Ink, fontWeight = FontWeight.Bold, fontSize = 15.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Spacer(Modifier.height(3.dp))
            Text(album.artist, color = Muted, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Spacer(Modifier.height(5.dp))
            Text(stringResource(R.string.album_release_date, album.releaseDate), color = Orange, fontSize = 9.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
        }
        Text(stringResource(R.string.album_number, album.id), color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Medium)
    }
    HorizontalDivider(color = Line, thickness = 0.7.dp)
}
