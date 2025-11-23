package com.tools.morsecodetester.view

import android.app.Activity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.tools.morsecodetester.utils.MainTitle
import com.tools.morsecodetester.utils.MenuLogo
import com.tools.morsecodetester.utils.MenuNormalTouchButton
import com.tools.morsecodetester.utils.routes

@Composable
fun MainMenuPage(navController: NavController){
    val activity = (LocalContext.current as? Activity)
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        MenuLogo()
        MainTitle("v0.1")
        Spacer(Modifier.height(20.dp))
        MenuNormalTouchButton(
            onClick = {
                navController.navigate(routes.generatorpage)
            },
            text = "Start Morse Generator"
        )
        Spacer(Modifier.height(20.dp))
        MenuNormalTouchButton(
            onClick = {activity?.finishAffinity()},
            text = "Exit"
        )

    }

}