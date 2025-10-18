package com.yahya.yassirtechnicalchallenge.ui.features.character_details

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.yahya.yassirtechnicalchallenge.domain.features.character_details.GetCharacterDetailsUseCase
import com.yahya.yassirtechnicalchallenge.ui.base.BaseViewModel
import com.yahya.yassirtechnicalchallenge.ui.navigation.NavigationRoutes
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for Character Details screen
 * Handles business logic and state management using MVI pattern
 */
@HiltViewModel
class CharacterDetailsViewModel @Inject constructor(
    private val getCharacterDetailsUseCase: GetCharacterDetailsUseCase,
    savedStateHandle: SavedStateHandle
) : BaseViewModel<CharacterDetailsContract.Event, CharacterDetailsContract.State, CharacterDetailsContract.Effect>() {

    private var currentCharacterId: Int? = null

    init {
        // Get character ID from navigation arguments
        val characterId = savedStateHandle.get<Int>(NavigationRoutes.CHARACTER_ID_ARG)
        characterId?.let {
            setEvent(CharacterDetailsContract.Event.LoadCharacter(it))
        }
    }

    override fun setInitialState(): CharacterDetailsContract.State {
        return CharacterDetailsContract.State()
    }

    override fun handleEvents(event: CharacterDetailsContract.Event) {
        when (event) {
            is CharacterDetailsContract.Event.LoadCharacter -> {
                currentCharacterId = event.characterId
                loadCharacter(event.characterId)
            }
            is CharacterDetailsContract.Event.RetryLoading -> {
                currentCharacterId?.let { characterId ->
                    loadCharacter(characterId)
                }
            }
        }
    }

    private fun loadCharacter(characterId: Int) {
        viewModelScope.launch {
            setState { copy(isLoading = true, error = null) }
            
            val result = getCharacterDetailsUseCase(characterId)
            
            setState {
                copy(
                    isLoading = false,
                    character = result,
                    error = if (result == null) "Failed to load character details" else null
                )
            }
        }
    }
}


