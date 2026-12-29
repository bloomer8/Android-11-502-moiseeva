package com.example.vinyl.ui.main

import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import kotlinx.coroutines.launch
import com.example.vinyl.R
import com.example.vinyl.data.model.AlbumSort
import com.example.vinyl.ui.components.AlbumRow
import com.example.vinyl.ui.onboarding.OnboardingBottomSheet
import com.example.vinyl.ui.sorting.SortBottomSheet
import com.example.vinyl.ui.theme.Ink
import com.example.vinyl.ui.theme.Line
import com.example.vinyl.ui.theme.Muted
import com.example.vinyl.ui.theme.Orange
import com.example.vinyl.ui.theme.Paper

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(viewModel: MainViewModel) {

    val state = viewModel.uiState
    val albums = viewModel.sortedAlbums

    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_START) {
                coroutineScope.launch {
                    listState.scrollToItem(0)
                }
            }
        }

        lifecycleOwner.lifecycle.addObserver(observer)

        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    BackHandler(
        enabled = state.onboardingComplete && !state.isSortSheetVisible
    ) {
        (context as? Activity)?.finish()
    }

    Scaffold(
        containerColor = Paper,
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = viewModel::showSortSheet,
                containerColor = Ink,
                contentColor = Paper,
                shape = RoundedCornerShape(18.dp),
                icon = {
                    Icon(
                        Icons.Rounded.Tune,
                        contentDescription = null
                    )
                },
                text = {
                    Text(
                        stringResource(R.string.sort_button),
                        fontWeight = FontWeight.SemiBold
                    )
                }
            )
        }
    ) { padding ->

        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 22.dp)
        ) {

            Spacer(Modifier.height(24.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {

                    Text(
                        stringResource(R.string.main_brand_label),
                        color = Orange,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 2.sp
                    )

                    Spacer(Modifier.height(8.dp))

                    Text(
                        stringResource(R.string.screen_title),
                        color = Ink,
                        fontSize = 34.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = (-1).sp
                    )

                    Text(
                        stringResource(
                            R.string.main_collection_count,
                            albums.size
                        ),
                        color = Muted,
                        fontSize = 13.sp
                    )
                }

                Box(
                    Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(Orange),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Rounded.GraphicEq,
                        contentDescription = stringResource(
                            R.string.main_music_content_description
                        ),
                        tint = Color.White,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    stringResource(R.string.main_albums_label),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp,
                    color = Muted
                )

                Spacer(Modifier.weight(1f))

                Text(
                    stringResource(
                        when (state.selectedSort) {
                            AlbumSort.TITLE -> R.string.sort_alpha
                            AlbumSort.ID -> R.string.sort_id
                            AlbumSort.DATE -> R.string.sort_date
                        }
                    ).uppercase(),
                    fontSize = 10.sp,
                    color = Orange,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
            }

            Spacer(Modifier.height(10.dp))

            HorizontalDivider(color = Line)

            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    top = 8.dp,
                    bottom = 100.dp
                ),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                items(
                    albums,
                    key = { it.id }
                ) { album ->
                    AlbumRow(album)
                }
            }
        }
    }

    if (!state.onboardingComplete) {
        OnboardingBottomSheet(
            onFinish = viewModel::completeOnboarding
        )
    }

    if (state.isSortSheetVisible && state.onboardingComplete) {
        SortBottomSheet(
            selected = state.selectedSort,
            onSelect = viewModel::selectSort,
            onDismiss = viewModel::hideSortSheet
        )
    }
}
