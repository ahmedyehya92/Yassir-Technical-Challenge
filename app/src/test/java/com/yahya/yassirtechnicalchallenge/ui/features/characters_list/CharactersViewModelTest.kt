package com.yahya.yassirtechnicalchallenge.ui.features.characters_list

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.paging.PagingData
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.ui_models.CharacterModel
import com.yahya.yassirtechnicalchallenge.domain.base.UseCaseResult
import com.yahya.yassirtechnicalchallenge.domain.extensions.ErrorResourceProvider
import com.yahya.yassirtechnicalchallenge.domain.features.characters_list.GetCharactersUseCase
import com.yahya.yassirtechnicalchallenge.domain.features.characters_list.SearchCharactersUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CharactersViewModelTest {

    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = StandardTestDispatcher()

    private lateinit var viewModel: CharactersViewModel
    private lateinit var getCharactersUseCase: GetCharactersUseCase
    private lateinit var searchCharactersUseCase: SearchCharactersUseCase
    private lateinit var errorProvider: ErrorResourceProvider

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        getCharactersUseCase = mockk()
        searchCharactersUseCase = mockk()
        errorProvider = mockk(relaxed = true)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial state should be loading false`() = runTest {
        // Given
        val mockPagingData = flowOf(PagingData.empty<CharacterModel>())
        coEvery { getCharactersUseCase() } returns UseCaseResult.Success(mockPagingData)

        // When
        viewModel = CharactersViewModel(getCharactersUseCase, searchCharactersUseCase, errorProvider)
        advanceUntilIdle()

        // Then
        val state = viewModel.viewState.value
        assertFalse(state.isLoading)
        assertFalse(state.isSearchActive)
        assertEquals("", state.searchQuery)
        assertNull(state.error)
    }

    @Test
    fun `getCharacters should call use case on initialization`() = runTest {
        // Given
        val mockPagingData = flowOf(PagingData.empty<CharacterModel>())
        coEvery { getCharactersUseCase() } returns UseCaseResult.Success(mockPagingData)

        // When
        viewModel = CharactersViewModel(getCharactersUseCase, searchCharactersUseCase, errorProvider)
        advanceUntilIdle()

        // Then
        coVerify(exactly = 1) { getCharactersUseCase() }
    }

    @Test
    fun `getCharacters success should update state with paging data`() = runTest {
        // Given
        val mockPagingData = flowOf(PagingData.empty<CharacterModel>())
        coEvery { getCharactersUseCase() } returns UseCaseResult.Success(mockPagingData)

        // When
        viewModel = CharactersViewModel(getCharactersUseCase, searchCharactersUseCase, errorProvider)
        advanceUntilIdle()

        // Then
        val state = viewModel.viewState.value
        assertNotNull(state.pagingCharacters)
        assertNull(state.error)
        assertFalse(state.isLoading)
    }

    @Test
    fun `getCharacters validation error should set error message`() = runTest {
        // Given
        coEvery { getCharactersUseCase() } returns UseCaseResult.ValidationError(null)

        // When
        viewModel = CharactersViewModel(getCharactersUseCase, searchCharactersUseCase, errorProvider)
        advanceUntilIdle()

        // Then
        val state = viewModel.viewState.value
        assertEquals("Failed to load characters", state.error)
        assertFalse(state.isLoading)
    }

    @Test
    fun `onSearchClicked should set search active to true`() = runTest {
        // Given
        val mockPagingData = flowOf(PagingData.empty<CharacterModel>())
        coEvery { getCharactersUseCase() } returns UseCaseResult.Success(mockPagingData)
        viewModel = CharactersViewModel(getCharactersUseCase, searchCharactersUseCase, errorProvider)
        advanceUntilIdle()

        // When
        viewModel.setEvent(CharactersContract.Event.OnSearchClicked)
        advanceUntilIdle()

        // Then
        assertTrue(viewModel.viewState.value.isSearchActive)
    }

    @Test
    fun `onSearchDismissed should reset search state and reload characters`() = runTest {
        // Given
        val mockPagingData = flowOf(PagingData.empty<CharacterModel>())
        coEvery { getCharactersUseCase() } returns UseCaseResult.Success(mockPagingData)
        coEvery { searchCharactersUseCase("Rick") } returns UseCaseResult.Success(mockPagingData)
        viewModel = CharactersViewModel(getCharactersUseCase, searchCharactersUseCase, errorProvider)
        advanceUntilIdle()

        // Set search active first
        viewModel.setEvent(CharactersContract.Event.OnSearchClicked)
        viewModel.setEvent(CharactersContract.Event.OnSearchQueryChanged("Rick"))
        advanceUntilIdle()

        // When
        viewModel.setEvent(CharactersContract.Event.OnSearchDismissed)
        advanceUntilIdle()

        // Then
        val state = viewModel.viewState.value
        assertFalse(state.isSearchActive)
        assertEquals("", state.searchQuery)
        coVerify(atLeast = 2) { getCharactersUseCase() } // Initial + after dismiss
    }

    @Test
    fun `search with query should call searchCharactersUseCase`() = runTest {
        // Given
        val query = "Rick"
        val mockPagingData = flowOf(PagingData.empty<CharacterModel>())
        coEvery { getCharactersUseCase() } returns UseCaseResult.Success(mockPagingData)
        coEvery { searchCharactersUseCase(query) } returns UseCaseResult.Success(mockPagingData)

        viewModel = CharactersViewModel(getCharactersUseCase, searchCharactersUseCase, errorProvider)
        advanceUntilIdle()

        // When
        viewModel.setEvent(CharactersContract.Event.OnSearchQueryChanged(query))
        advanceUntilIdle()

        // Then
        assertEquals(query, viewModel.viewState.value.searchQuery)
        coVerify { searchCharactersUseCase(query) }
    }

    @Test
    fun `search with blank query should call searchCharactersUseCase`() = runTest {
        // Given
        val mockPagingData = flowOf(PagingData.empty<CharacterModel>())
        coEvery { getCharactersUseCase() } returns UseCaseResult.Success(mockPagingData)
        coEvery { searchCharactersUseCase("") } returns UseCaseResult.Success(mockPagingData)

        viewModel = CharactersViewModel(getCharactersUseCase, searchCharactersUseCase, errorProvider)
        advanceUntilIdle()

        // When
        viewModel.setEvent(CharactersContract.Event.OnSearchQueryChanged(""))
        advanceUntilIdle()

        // Then
        coVerify { searchCharactersUseCase("") } // Empty query now goes through searchCharactersUseCase
    }

    @Test
    fun `search validation error should keep previous state`() = runTest {
        // Given
        val query = "ThisIsAVeryLongQueryThatExceedsMaxLength"
        val mockPagingData = flowOf(PagingData.empty<CharacterModel>())
        coEvery { getCharactersUseCase() } returns UseCaseResult.Success(mockPagingData)
        coEvery { searchCharactersUseCase(query) } returns UseCaseResult.ValidationError(
            com.yahya.yassirtechnicalchallenge.domain.features.characters_list.SearchCharacterError.LongQuery
        )

        viewModel = CharactersViewModel(getCharactersUseCase, searchCharactersUseCase, errorProvider)
        advanceUntilIdle()

        // When
        viewModel.setEvent(CharactersContract.Event.OnSearchQueryChanged(query))
        advanceUntilIdle()

        // Then
        val state = viewModel.viewState.value
        assertNull(state.error) // Error should remain null as we keep previous state
        assertFalse(state.isLoading)
    }

    @Test
    fun `debounced search should wait for 500ms before executing`() = runTest {
        // Given
        val query = "Rick"
        val mockPagingData = flowOf(PagingData.empty<CharacterModel>())
        coEvery { getCharactersUseCase() } returns UseCaseResult.Success(mockPagingData)
        coEvery { searchCharactersUseCase(query) } returns UseCaseResult.Success(mockPagingData)

        viewModel = CharactersViewModel(getCharactersUseCase, searchCharactersUseCase, errorProvider)
        advanceUntilIdle()

        // When - trigger search multiple times quickly
        viewModel.setEvent(CharactersContract.Event.OnSearchQueryChanged("R"))
        viewModel.setEvent(CharactersContract.Event.OnSearchQueryChanged("Ri"))
        viewModel.setEvent(CharactersContract.Event.OnSearchQueryChanged(query))
        advanceUntilIdle()

        // Then - should only execute once with final query
        coVerify(exactly = 1) { searchCharactersUseCase(query) }
    }
}

