package com.example.vinyl.ui.onboarding

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.vinyl.R
import com.example.vinyl.ui.theme.Ink
import com.example.vinyl.ui.theme.Muted
import com.example.vinyl.ui.theme.Orange
import com.example.vinyl.ui.theme.Paper

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OnboardingBottomSheet(onFinish: () -> Unit) {
    var page by remember { mutableIntStateOf(0) }

    val lifecycleOwner = LocalLifecycleOwner.current

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_START) {
                page = 0
            }
        }

        lifecycleOwner.lifecycle.addObserver(observer)

        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    val titles = listOf(
        stringResource(R.string.onboarding_title_1),
        stringResource(R.string.onboarding_title_2),
        stringResource(R.string.onboarding_title_3),
        stringResource(R.string.onboarding_title_4),
        stringResource(R.string.onboarding_title_5)
    )

    val descriptions = listOf(
        stringResource(R.string.onboarding_description_1),
        stringResource(R.string.onboarding_description_2),
        stringResource(R.string.onboarding_description_3),
        stringResource(R.string.onboarding_description_4),
        stringResource(R.string.onboarding_description_5)
    )

    BackHandler(enabled = true) {
        if (page > 0) {
            page--
        }
    }

    ModalBottomSheet(
        onDismissRequest = {},
        sheetState = rememberModalBottomSheetState(
            skipPartiallyExpanded = true,
            confirmValueChange = { newValue ->
                newValue != SheetValue.Hidden
            }
        ),
        properties = ModalBottomSheetProperties(
            shouldDismissOnBackPress = false
        ),
        containerColor = Paper,
        scrimColor = Ink.copy(alpha = 0.58f),
        dragHandle = null
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 22.dp)
                .padding(top = 10.dp, bottom = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                Text(
                    stringResource(R.string.onboarding_brand_label),
                    color = Orange,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )
            }

            Spacer(Modifier.height(12.dp))

            AnimatedContent(
                targetState = page,
                transitionSpec = {
                    val forward = targetState > initialState

                    (
                            slideInHorizontally(tween(280)) { width ->
                                if (forward) width else -width
                            } + fadeIn(tween(220))
                            ).togetherWith(
                            slideOutHorizontally(tween(280)) { width ->
                                if (forward) -width else width
                            } + fadeOut(tween(180))
                        )
                },
                label = stringResource(R.string.onboarding_slide_label)
            ) { current ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    OnboardingIllustration(
                        current,
                        Modifier
                            .fillMaxWidth()
                            .height(205.dp)
                    )

                    Spacer(Modifier.height(20.dp))

                    Text(
                        titles[current],
                        color = Ink,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = (-0.7).sp
                    )

                    Spacer(Modifier.height(8.dp))

                    Text(
                        descriptions[current],
                        color = Muted,
                        fontSize = 13.sp,
                        lineHeight = 19.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(Modifier.height(20.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(7.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(5) { index ->
                    Box(
                        Modifier
                            .width(if (index == page) 22.dp else 7.dp)
                            .height(7.dp)
                            .clip(CircleShape)
                            .background(
                                if (index == page) Orange
                                else Color(0xFFD9D1C4)
                            )
                    )
                }
            }

            Spacer(Modifier.height(22.dp))

            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        if (page > 0) page--
                    },
                    enabled = page > 0,
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = Ink,
                        disabledContentColor = Color(0xFFBDB7AD)
                    )
                ) {
                    Text(
                        stringResource(R.string.onboarding_back),
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Button(
                    onClick = {
                        if (page < 4) {
                            page++
                        } else {
                            onFinish()
                        }
                    },
                    modifier = Modifier
                        .weight(1.45f)
                        .height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Orange,
                        contentColor = Color.White
                    )
                ) {
                    Text(
                        stringResource(
                            if (page == 4) {
                                R.string.onboarding_finish
                            } else {
                                R.string.onboarding_next
                            }
                        ),
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun OnboardingIllustration(
    page: Int,
    modifier: Modifier = Modifier
) {
    val imageRes = when (page) {
        0 -> R.drawable.onboarding_1
        1 -> R.drawable.onboarding_2
        2 -> R.drawable.onboarding_3
        3 -> R.drawable.onboarding_4
        else -> R.drawable.onboarding_5
    }

    val artworkDescription = stringResource(
        when (page) {
            0 -> R.string.onboarding_artwork_1
            1 -> R.string.onboarding_artwork_2
            2 -> R.string.onboarding_artwork_3
            3 -> R.string.onboarding_artwork_4
            else -> R.string.onboarding_artwork_5
        }
    )

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(24.dp))
            .background(Color(0xFFECE5D9)),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = artworkDescription,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Fit
        )

        Text(
            artworkDescription,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 13.dp),
            color = Ink.copy(alpha = 0.72f),
            fontSize = 9.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp
        )
    }
}
