package com.tools.morsecodetester.utils

import android.media.MediaPlayer
import android.media.SoundPool
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tools.morsecodetester.R


val doto = FontFamily(
    Font(R.font.doto_variable)
)

@Composable
fun MainTitle(value: String) {
    Text(
        text = value,
        fontSize = 30.sp,
        fontFamily = doto,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF4785c5)
    )
}

@Composable
fun SubMainTitle(value: String) {
    Text(
        text = value,
        fontSize = 15.sp,
        fontFamily = doto,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF4785c5)
    )
}

@Composable
fun BigTitle(value: String) {
    Text(
        text = value,
        fontSize = 75.sp,
        fontFamily = doto,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF4785c5)
    )
}

@Composable
fun BigTitleBlack(value: String) {
    Text(
        text = value,
        fontSize = 200.sp,
        fontFamily = doto,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF000000)
    )
}

@Composable
fun MediumTitle(value: String) {
    Text(
        text = value,
        fontSize = 26.sp,
        fontFamily = doto,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF4785c5)
    )
}

@Composable
fun NormalTouchTitle(value: String) {
    Text(
        text = value,
        fontSize = 20.sp,
        fontFamily = doto,
        fontWeight = FontWeight.Bold,
        color = Color.White
    )
}

@Composable
fun MenuNormalTouchTitle(value: String) {
    Text(
        text = value,
        fontSize = 24.sp,
        fontFamily = doto,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF4785c5)
    )
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun NormalTouchButton(
    onClick: () -> Unit,
    text: String
) {
    val borderColor = Color(0xFF4785c5)

    Surface(
        modifier = Modifier
            .combinedClickable(onClick = onClick)
            .border(
                width = 2.dp,
                color = borderColor,
                shape = RoundedCornerShape(4.dp)
            ),
        color = Color.White,
        tonalElevation = 0.dp,
        shadowElevation = 0.dp
    ) {
        NormalTouchTitle(text)
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun DotTouchButton() {
    val context = LocalContext.current
    val borderColor = Color(0xFF4785c5)

    // SoundPool
    val soundPool = remember {
        SoundPool.Builder()
            .setMaxStreams(4)
            .build()
    }

    // ID załadowanego dźwięku
    var soundId by remember { mutableStateOf(0) }

    // Załaduj dźwięk raz
    LaunchedEffect(Unit) {
        soundId = soundPool.load(context, R.raw.dot, 1)
    }

    Surface(
        modifier = Modifier
            .combinedClickable(
                onClick = {
                    if (soundId != 0) {
                        soundPool.play(
                            soundId,
                            1.0f,   // leftVolume
                            1.0f,   // rightVolume
                            1,      // priority
                            0,      // loop
                            1.0f    // rate = 1.0 (normalna prędkość)
                        )
                    }
                }
            )
            .border(
                width = 2.dp,
                color = borderColor,
                shape = RoundedCornerShape(24.dp)
            ),
        color = Color.White,
        tonalElevation = 0.dp,
        shadowElevation = 0.dp
    ) {
        Doticon()
    }

    // Sprzątanie
    DisposableEffect(Unit) {
        onDispose {
            soundPool.release()
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun DashTouchButton() {
    val context = LocalContext.current
    val borderColor = Color(0xFF4785c5)

    // SoundPool
    val soundPool = remember {
        SoundPool.Builder()
            .setMaxStreams(4)
            .build()
    }

    // ID załadowanego dźwięku
    var soundId by remember { mutableStateOf(0) }

    // Załaduj dźwięk raz
    LaunchedEffect(Unit) {
        soundId = soundPool.load(context, R.raw.dash, 1)
    }

    Surface(
        modifier = Modifier
            .combinedClickable(
                onClick = {
                    if (soundId != 0) {
                        soundPool.play(
                            soundId,
                            1.0f,   // leftVolume
                            1.0f,   // rightVolume
                            1,      // priority
                            0,      // loop
                            1.0f    // rate = 1.0 (normalna prędkość)
                        )
                    }
                }
            )
            .border(
                width = 2.dp,
                color = borderColor,
                shape = RoundedCornerShape(24.dp)
            ),
        color = Color.White,
        tonalElevation = 0.dp,
        shadowElevation = 0.dp
    ) {
        Dashicon()
    }

    // Sprzątanie
    DisposableEffect(Unit) {
        onDispose {
            soundPool.release()
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun MenuNormalTouchButton(
    onClick: () -> Unit,
    text: String
) {
    Surface(
        modifier = Modifier
            .combinedClickable(
                onClick = onClick,
            )
    ) {
        MenuNormalTouchTitle(text)
    }
}

@Composable
fun BackButton(
    onClick: () -> Unit
){
    TextButton(
        onClick = onClick
    ) {
        SubMainTitle("< Back")
    }
}

@Composable
fun QuestionTable(
    value: String
){
    Box(
        modifier = Modifier
            .border(width = 1.dp, color = Color(0xFF4785c5))
            .padding(8.dp)
    )
    {
        BigTitle(value)
    }
}

@Composable
fun MessageTable(
    value: String
){
    Box(
        modifier = Modifier
            .border(width = 1.dp, color = Color(0xFF4785c5))
            .padding(8.dp)
    )
    {
        MediumTitle(value)
    }
}

