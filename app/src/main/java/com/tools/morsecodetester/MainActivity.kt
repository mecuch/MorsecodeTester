package com.tools.morsecodetester

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.tools.morsecodetester.ui.theme.MorsecodeTesterTheme
import com.tools.morsecodetester.utils.routes
import com.tools.morsecodetester.view.GeneratorPage
import com.tools.morsecodetester.view.MainMenuPage

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            NavHost(navController, startDestination = routes.menupage){
                composable(routes.menupage){ MainMenuPage(navController) }
                composable(routes.generatorpage){ GeneratorPage(navController) }
            }
        }
    }
}

