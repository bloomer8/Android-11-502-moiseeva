package com.example.vinyl.ui.onboarding

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.res.stringResource
import com.example.vinyl.R
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.vinyl.ui.theme.Ink
import com.example.vinyl.ui.theme.Muted
import com.example.vinyl.ui.theme.Orange
import com.example.vinyl.ui.theme.Paper

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OnboardingBottomSheet(onFinish: () -> Unit) {
    var page by remember { mutableIntStateOf(0) }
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
    BackHandler(enabled = true) { /* Онбординг нельзя закрыть кнопкой Back */ }

    ModalBottomSheet(
        onDismissRequest = { /* Закрытие снаружи запрещено до завершения */ },
        sheetState = rememberModalBottomSheetState(
            skipPartiallyExpanded = true,
            confirmValueChange = { newValue -> newValue != SheetValue.Hidden }
        ),
        sheetGesturesEnabled = false,
        properties = ModalBottomSheetProperties(shouldDismissOnBackPress = false),
        containerColor = Paper,
        scrimColor = Ink.copy(alpha = 0.58f),
        dragHandle = null
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 22.dp).padding(top = 10.dp, bottom = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                Text(stringResource(R.string.onboarding_brand_label), color = Orange, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
            }
            Spacer(Modifier.height(12.dp))
            AnimatedContent(
                targetState = page,
                transitionSpec = {
                    val forward = targetState > initialState
                    (slideInHorizontally(tween(280)) { width -> if (forward) width else -width } + fadeIn(tween(220)))
                        .togetherWith(slideOutHorizontally(tween(280)) { width -> if (forward) -width else width } + fadeOut(tween(180)))
                },
                label = stringResource(R.string.onboarding_slide_label)
            ) { current ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    OnboardingIllustration(current, Modifier.fillMaxWidth().height(205.dp))
                    Spacer(Modifier.height(20.dp))
                    Text(titles[current], color = Ink, fontSize = 25.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = (-0.7).sp)
                    Spacer(Modifier.height(8.dp))
                    Text(descriptions[current], color = Muted, fontSize = 13.sp, lineHeight = 19.sp, textAlign = TextAlign.Center)
                }
            }
            Spacer(Modifier.height(20.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(7.dp), verticalAlignment = Alignment.CenterVertically) {
                repeat(5) { index ->
                    Box(
                        Modifier.width(if (index == page) 22.dp else 7.dp).height(7.dp)
                            .clip(CircleShape).background(if (index == page) Orange else Color(0xFFD9D1C4))
                    )
                }
            }
            Spacer(Modifier.height(22.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedButton(
                    onClick = { if (page > 0) page-- },
                    enabled = page > 0,
                    modifier = Modifier.weight(1f).height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Ink, disabledContentColor = Color(0xFFBDB7AD))
                ) {
                    Text(stringResource(R.string.onboarding_back), fontWeight = FontWeight.SemiBold)
                }
                Button(
                    onClick = { if (page < 4) page++ else onFinish() },
                    modifier = Modifier.weight(1.45f).height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Orange, contentColor = Color.White)
                ) {
                    Text(stringResource(if (page == 4) R.string.onboarding_finish else R.string.onboarding_next), fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun OnboardingIllustration(page: Int, modifier: Modifier = Modifier) {
    val accent = when (page) {
        0 -> Color(0xFFE66B3D)
        1 -> Color(0xFF9A83B8)
        2 -> Color(0xFF6E8B79)
        3 -> Color(0xFFD2A34A)
        else -> Color(0xFF5D718E)
    }
    Box(modifier.clip(RoundedCornerShape(24.dp)).background(Color(0xFFECE5D9)), contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            drawCircle(accent.copy(alpha = 0.14f), radius = h * 0.43f, center = Offset(w * 0.5f, h * 0.52f))
            when (page) {
                0 -> {
                    drawCircle(Ink, radius = h * 0.34f, center = Offset(w * 0.5f, h * 0.5f))
                    drawCircle(Color(0xFFCEC5B7), radius = h * 0.24f, center = Offset(w * 0.5f, h * 0.5f))
                    drawCircle(Ink, radius = h * 0.055f, center = Offset(w * 0.5f, h * 0.5f))
                    drawCircle(accent, radius = h * 0.025f, center = Offset(w * 0.5f, h * 0.5f))
                }
                1 -> {
                    for (i in 0..2) {
                        val x = w * (0.3f + i * 0.2f)
                        drawRoundRect(listOf(accent, Color(0xFF3B4B48), Color(0xFFB17B63))[i], Offset(x - 38.dp.toPx(), h * 0.23f), androidx.compose.ui.geometry.Size(76.dp.toPx(), h * 0.54f), androidx.compose.ui.geometry.CornerRadius(10.dp.toPx()))
                        drawCircle(Color.White.copy(alpha = 0.75f), radius = 7.dp.toPx(), center = Offset(x, h * 0.5f))
                    }
                }
                2 -> {
                    drawCircle(accent, radius = h * 0.31f, center = Offset(w * 0.5f, h * 0.5f))
                    drawCircle(Color(0xFFECE5D9), radius = h * 0.2f, center = Offset(w * 0.5f, h * 0.5f))
                    drawLine(Ink, Offset(w * 0.5f, h * 0.19f), Offset(w * 0.5f, h * 0.81f), strokeWidth = 2.dp.toPx())
                    drawLine(Ink, Offset(w * 0.19f, h * 0.5f), Offset(w * 0.81f, h * 0.5f), strokeWidth = 2.dp.toPx())
                }
                3 -> {
                    for (i in 0..4) {
                        val barHeight = (0.18f + (i % 3) * 0.12f) * h
                        val x = w * (0.32f + i * 0.09f)
                        drawLine(accent, Offset(x, h * 0.5f - barHeight), Offset(x, h * 0.5f + barHeight), strokeWidth = 7.dp.toPx(), cap = StrokeCap.Round)
                    }
                }
                else -> {
                    drawCircle(Ink, radius = h * 0.32f, center = Offset(w * 0.5f, h * 0.5f))
                    drawCircle(Color(0xFFCEC5B7), radius = h * 0.22f, center = Offset(w * 0.5f, h * 0.5f))
                    drawCircle(Ink, radius = h * 0.06f, center = Offset(w * 0.5f, h * 0.5f))
                    drawArc(accent, -90f, 250f, false, topLeft = Offset(w * 0.5f - h * 0.39f, h * 0.11f), size = androidx.compose.ui.geometry.Size(h * 0.78f, h * 0.78f), style = androidx.compose.ui.graphics.drawscope.Stroke(width = 5.dp.toPx(), cap = StrokeCap.Round))
                }
            }
        }
        Text(
            stringResource(when (page) {
                0 -> R.string.onboarding_artwork_1
                1 -> R.string.onboarding_artwork_2
                2 -> R.string.onboarding_artwork_3
                3 -> R.string.onboarding_artwork_4
                else -> R.string.onboarding_artwork_5
            }),
            modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 13.dp),
            color = Ink.copy(alpha = 0.72f), fontSize = 9.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp
        )
    }
}
