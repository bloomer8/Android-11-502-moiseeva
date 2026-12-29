package com.example.vinyl.ui.sorting

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.res.stringResource
import com.example.vinyl.R
import com.example.vinyl.data.model.AlbumSort
import com.example.vinyl.ui.theme.Ink
import com.example.vinyl.ui.theme.Muted
import com.example.vinyl.ui.theme.Paper
import com.example.vinyl.ui.theme.Orange

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SortBottomSheet(selected: AlbumSort, onSelect: (AlbumSort) -> Unit, onDismiss: () -> Unit) {
    ModalBottomSheet(onDismissRequest = onDismiss, containerColor = Paper,
        scrimColor = Ink.copy(alpha = 0.35f), dragHandle = { SortSheetHandle() }) {
        Column(Modifier.fillMaxWidth().padding(horizontal = 24.dp).padding(bottom = 28.dp)) {
            Text(stringResource(R.string.sort_title), fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = Ink)
            Spacer(Modifier.height(5.dp))
            Text(stringResource(R.string.sort_subtitle), fontSize = 13.sp, color = Muted)
            Spacer(Modifier.height(20.dp))
            AlbumSort.entries.forEach { option ->
                Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp))
                    .background(if (selected == option) Color(0xFFF0E3D5) else Color.Transparent)
                    .clickable { onSelect(option) }.padding(horizontal = 14.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(stringResource(when (option) { AlbumSort.TITLE -> R.string.sort_alpha; AlbumSort.ID -> R.string.sort_id; AlbumSort.DATE -> R.string.sort_date }), color = Ink, fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
                        Text(stringResource(when (option) {
                            AlbumSort.TITLE -> R.string.sort_alpha_description
                            AlbumSort.ID -> R.string.sort_id_description
                            AlbumSort.DATE -> R.string.sort_date_description
                        }), color = Muted, fontSize = 11.sp)
                    }
                    RadioButton(selected == option, onClick = { onSelect(option) },
                        colors = RadioButtonDefaults.colors(selectedColor = Orange))
                }
            }
        }
    }
}

@Composable
private fun SortSheetHandle() {
    Box(Modifier.fillMaxWidth().padding(top = 10.dp, bottom = 8.dp), contentAlignment = Alignment.Center) {
        Box(Modifier.width(38.dp).height(4.dp).clip(CircleShape).background(Color(0xFFD6CFC3)))
    }
}
