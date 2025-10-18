package com.yahya.yassirtechnicalchallenge.ui.features.character_details

import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.ui_models.CharacterModel
import com.yahya.yassirtechnicalchallenge.ui.base.ViewEvent
import com.yahya.yassirtechnicalchallenge.ui.base.ViewSideEffect
import com.yahya.yassirtechnicalchallenge.ui.base.ViewState

/**
 * Contract for Character Details screen following MVI pattern
 * Defines State, Events, and Side Effects for the feature
 */
class CharacterDetailsContract {
    
    /**
     * UI State for Character Details screen
     */
    data class State(
        val isLoading: Boolean = false,
        val character: CharacterModel? = null,
        val error: String? = null
    ) : ViewState
    
    /**
     * User actions/events
     */
    sealed class Event : ViewEvent {
        data class LoadCharacter(val characterId: Int) : Event()
        data object RetryLoading : Event()
    }
    
    /**
     * One-time side effects (e.g., navigation, toasts)
     */
    sealed class Effect : ViewSideEffect {
        data class ShowError(val message: String) : Effect()
    }
}


