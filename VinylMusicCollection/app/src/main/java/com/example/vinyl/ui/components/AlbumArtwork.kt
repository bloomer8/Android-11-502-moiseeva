package com.example.vinyl.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import com.example.vinyl.data.model.Album

private val coverColors = listOf(
    Color(0xFFB5A2D6), Color(0xFF242424), Color(0xFF5B2429), Color(0xFFE6A7A1),
    Color(0xFF7A6B54), Color(0xFF303B56), Color(0xFFB5B0A5), Color(0xFF252C45),
    Color(0xFF9C6E5C), Color(0xFFB5A08D), Color(0xFF283A37), Color(0xFF8C5A6C),
    Color(0xFFD8C5B4), Color(0xFFB7B2A6), Color(0xFF708B82), Color(0xFF6D845B),
    Color(0xFF6E252B), Color(0xFF8D4B78), Color(0xFFB7A6C7), Color(0xFF343C42)
)

@Composable
fun AlbumArtwork(album: Album, modifier: Modifier = Modifier) {
    val background = coverColors[((album.palette % coverColors.size) + coverColors.size) % coverColors.size]
    Box(modifier.clip(RoundedCornerShape(9.dp)).background(background), contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val center = Offset(size.width / 2, size.height / 2)
            drawCircle(Color.White.copy(alpha = 0.13f), radius = size.minDimension * 0.39f, center = center)
            drawCircle(Color.Black.copy(alpha = 0.18f), radius = size.minDimension * 0.28f, center = center, style = Stroke(width = 2.dp.toPx()))
            drawCircle(Color.White.copy(alpha = 0.7f), radius = size.minDimension * 0.045f, center = center)
            drawLine(Color.White.copy(alpha = 0.25f), Offset(0f, size.height * 0.82f), Offset(size.width, size.height * 0.18f), strokeWidth = 1.dp.toPx())
        }
        Text(album.artist.take(1).uppercase(), color = Color.White.copy(alpha = 0.9f), fontSize = 18.sp, fontWeight = FontWeight.Black)
    }
}
