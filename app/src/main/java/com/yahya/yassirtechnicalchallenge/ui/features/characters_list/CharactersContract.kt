package com.yahya.yassirtechnicalchallenge.ui.features.characters_list

import androidx.paging.PagingData
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.ui_models.CharacterModel
import com.yahya.yassirtechnicalchallenge.ui.base.ViewEvent
import com.yahya.yassirtechnicalchallenge.ui.base.ViewSideEffect
import com.yahya.yassirtechnicalchallenge.ui.base.ViewState
import kotlinx.coroutines.flow.Flow

/**
 * Contract for Characters List screen following MVI pattern
 */
class CharactersContract {
    data class State(
        val isLoading: Boolean = false,
        val pagingCharacters: Flow<PagingData<CharacterModel>>? = null,
        val searchQuery: String = "",
        val isSearchActive: Boolean = false,
        val error: String? = null
    ) : ViewState

    sealed class Event : ViewEvent {
        data object GetCharacters : Event()
        data class OnSearchQueryChanged(val query: String) : Event()
        data object OnSearchClicked : Event()
        data object OnSearchDismissed : Event()
    }

    sealed class Effect : ViewSideEffect {
        data class NavigateToDetails(val characterId: Int) : Effect()
        data class ShowError(val message: String) : Effect()
    }
}