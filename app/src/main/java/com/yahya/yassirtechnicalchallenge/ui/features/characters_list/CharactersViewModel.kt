package com.yahya.yassirtechnicalchallenge.ui.features.characters_list

import androidx.lifecycle.viewModelScope
import com.yahya.yassirtechnicalchallenge.domain.base.UseCaseResult
import com.yahya.yassirtechnicalchallenge.domain.extensions.ErrorResourceProvider
import com.yahya.yassirtechnicalchallenge.domain.features.characters_list.GetCharactersUseCase
import com.yahya.yassirtechnicalchallenge.domain.features.characters_list.SearchCharacterError
import com.yahya.yassirtechnicalchallenge.domain.features.characters_list.SearchCharactersUseCase
import com.yahya.yassirtechnicalchallenge.ui.base.BaseViewModel
import com.yahya.yassirtechnicalchallenge.utils.toErrorMessage
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for Characters List screen
 * Handles pagination, search, and state management using MVI pattern
 */
@OptIn(FlowPreview::class)
@HiltViewModel
class CharactersViewModel @Inject constructor(
    private val getCharactersUseCase: GetCharactersUseCase,
    private val searchCharactersUseCase: SearchCharactersUseCase,
    private val errorProvider: ErrorResourceProvider
) : BaseViewModel<CharactersContract.Event, CharactersContract.State, CharactersContract.Effect>() {

    private var searchJob: Job? = null

    init {
        // Load characters on initialization
        setEvent(CharactersContract.Event.GetCharacters)
    }

    override fun setInitialState(): CharactersContract.State {
        return CharactersContract.State(isLoading = false)
    }

    override fun handleEvents(event: CharactersContract.Event) {
        when (event) {
            is CharactersContract.Event.GetCharacters -> {
                getCharacters()
            }

            is CharactersContract.Event.OnSearchQueryChanged -> {
                handleSearchQuery(event.query)
            }

            is CharactersContract.Event.OnSearchClicked -> {
                setState { copy(isSearchActive = true) }
            }

            is CharactersContract.Event.OnSearchDismissed -> {
                setState {
                    copy(
                        isSearchActive = false,
                        searchQuery = ""
                    )
                }
                getCharacters() // Reload all characters
            }
        }
    }

    private fun getCharacters() {
        viewModelScope.launch {
            setState { copy(isLoading = true, error = null) }

            when (val result = getCharactersUseCase()) {
                is UseCaseResult.Success -> {
                    setState {
                        copy(
                            isLoading = false,
                            pagingCharacters = result.data,
                            error = null
                        )
                    }
                }

                is UseCaseResult.ValidationError -> {
                    setState {
                        copy(
                            isLoading = false,
                            error = "Failed to load characters"
                        )
                    }
                }
            }
        }
    }

    private fun handleSearchQuery(query: String) {
        setState { copy(searchQuery = query) }

        // Cancel previous search job
        searchJob?.cancel()

        // Debounce search to avoid too many API calls
        searchJob = viewModelScope.launch {
            delay(500) // Wait 500ms before searching
            searchCharacters(query)
        }
    }

    private fun searchCharacters(query: String) {
        viewModelScope.launch {
            setState { copy(isLoading = true, error = null) }

            when (val result = searchCharactersUseCase(query)) {
                is UseCaseResult.Success -> {
                    setState {
                        copy(
                            isLoading = false,
                            pagingCharacters = result.data,
                            error = null
                        )
                    }
                }

                is UseCaseResult.ValidationError -> {
                    when (result.validationError) {
                        is SearchCharacterError.LongQuery, is SearchCharacterError.EmptyQuery -> {
                            /**
                             * for showing error message related
                             * with a specific validation error -> result.validationError.toErrorMessage(errorProvider)
                            **/

                            /**
                            *  When query is empty or too long, keep the previous result
                            **/
                            setState { copy(isLoading = false) }
                        }
                    }
                }
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        searchJob?.cancel()
    }
}