package com.tools.morsecodetester.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.tools.morsecodetester.utils.BackButton
import com.tools.morsecodetester.utils.DashTouchButton
import com.tools.morsecodetester.utils.DotTouchButton
import com.tools.morsecodetester.utils.MainTitle
import com.tools.morsecodetester.utils.NormalTouchButton
import com.tools.morsecodetester.utils.routes

@Composable
fun GeneratorPage(navController: NavController){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding(),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically
        ){
            BackButton {
                navController.navigate(routes.menupage)
            }
        }
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            MainTitle("GENERATE!")
            Spacer(Modifier.height(20.dp))
            Row{
                DotTouchButton()
                DashTouchButton()
            }
        }

    }
}




