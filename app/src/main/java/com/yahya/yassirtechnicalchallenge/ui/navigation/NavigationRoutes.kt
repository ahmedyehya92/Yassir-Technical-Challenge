package com.yahya.yassirtechnicalchallenge.ui.navigation

/**
 * Navigation routes for the application
 * Using sealed class to ensure type-safety and prevent routing errors
 */
sealed class NavigationRoutes(val route: String) {
    
    /**
     * Characters List Screen - Main entry point
     */
    data object CharactersList : NavigationRoutes("characters_list")
    
    /**
     * Character Details Screen - Shows detailed information about a character
     * @param characterId - The ID of the character to display
     */
    data object CharacterDetails : NavigationRoutes("character_details/{characterId}") {
        fun createRoute(characterId: Int): String = "character_details/$characterId"
    }
    
    companion object {
        const val CHARACTER_ID_ARG = "characterId"
    }
}


