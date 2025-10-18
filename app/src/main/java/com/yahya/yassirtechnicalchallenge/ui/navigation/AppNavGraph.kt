package com.yahya.yassirtechnicalchallenge.ui.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.yahya.yassirtechnicalchallenge.ui.features.character_details.CharacterDetailsScreen
import com.yahya.yassirtechnicalchallenge.ui.features.character_details.CharacterDetailsViewModel
import com.yahya.yassirtechnicalchallenge.ui.features.characters_list.CharactersScreen
import com.yahya.yassirtechnicalchallenge.ui.features.characters_list.CharactersViewModel

/**
 * Main navigation graph for the application
 * Handles navigation between Characters List and Character Details screens
 */
@Composable
fun AppNavGraph(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = NavigationRoutes.CharactersList.route
    ) {
        // Characters List Screen
        composable(route = NavigationRoutes.CharactersList.route) {
            val viewModel: CharactersViewModel = hiltViewModel()
            CharactersScreen(
                viewModel = viewModel,
                onCharacterClick = { characterId ->
                    navController.navigate(
                        NavigationRoutes.CharacterDetails.createRoute(characterId)
                    )
                }
            )
        }
        
        // Character Details Screen
        composable(
            route = NavigationRoutes.CharacterDetails.route,
            arguments = listOf(
                navArgument(NavigationRoutes.CHARACTER_ID_ARG) {
                    type = NavType.IntType
                }
            )
        ) {
            val viewModel: CharacterDetailsViewModel = hiltViewModel()
            CharacterDetailsScreen(
                viewModel = viewModel,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}


