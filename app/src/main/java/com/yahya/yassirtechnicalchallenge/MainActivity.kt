package com.yahya.yassirtechnicalchallenge

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.yahya.yassirtechnicalchallenge.ui.navigation.AppNavGraph
import com.yahya.yassirtechnicalchallenge.ui.theme.YassirTechnicalChallengeTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * Main Activity
 * Entry point for the Rick and Morty Characters application
 * Uses Jetpack Compose and Navigation for UI and routing
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            YassirTechnicalChallengeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    AppNavGraph(navController = navController)
                }
            }
        }
    }
}