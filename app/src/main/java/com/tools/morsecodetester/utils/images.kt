package com.tools.morsecodetester.utils

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.tools.morsecodetester.R

@Composable
fun MenuLogo(){
    Image(
        painter = painterResource(id = R.drawable.logo),
        contentDescription = "logo",
        modifier = Modifier
            .size(300.dp)
    )
}

@Composable
fun Doticon(){
    Image(
        painter = painterResource(id = R.drawable.dot),
        contentDescription = "logo",
        modifier = Modifier
            .size(190.dp)
    )
}

@Composable
fun Dashicon(){
    Image(
        painter = painterResource(id = R.drawable.dash),
        contentDescription = "logo",
        modifier = Modifier
            .size(190.dp)
    )
}