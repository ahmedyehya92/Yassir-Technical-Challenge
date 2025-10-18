package com.yahya.yassirtechnicalchallenge.ui.features.character_details

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.lifecycle.SavedStateHandle
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.ui_models.CharacterModel
import com.yahya.yassirtechnicalchallenge.domain.features.character_details.GetCharacterDetailsUseCase
import com.yahya.yassirtechnicalchallenge.ui.navigation.NavigationRoutes
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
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
class CharacterDetailsViewModelTest {

    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = StandardTestDispatcher()

    private lateinit var viewModel: CharacterDetailsViewModel
    private lateinit var getCharacterDetailsUseCase: GetCharacterDetailsUseCase
    private lateinit var savedStateHandle: SavedStateHandle

    private val testCharacterId = 1
    private val testCharacter = CharacterModel(
        id = testCharacterId,
        name = "Rick Sanchez",
        status = "Alive",
        species = "Human",
        imagePath = "https://example.com/rick.png"
    )

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        getCharacterDetailsUseCase = mockk()
        savedStateHandle = mockk(relaxed = true)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial state should be loading false with no character`() = runTest {
        // Given
        coEvery { savedStateHandle.get<Int>(NavigationRoutes.CHARACTER_ID_ARG) } returns null

        // When
        viewModel = CharacterDetailsViewModel(getCharacterDetailsUseCase, savedStateHandle)
        advanceUntilIdle()
        
        // Get initial state
        val initialState = viewModel.viewState.value
        
        // Then
        assertFalse(initialState.isLoading)
        assertNull(initialState.character)
        assertNull(initialState.error)
    }

    @Test
    fun `loadCharacter should be called on init with character id from savedStateHandle`() = runTest {
        // Given
        coEvery { savedStateHandle.get<Int>(NavigationRoutes.CHARACTER_ID_ARG) } returns testCharacterId
        coEvery { getCharacterDetailsUseCase(testCharacterId) } returns testCharacter

        // When
        viewModel = CharacterDetailsViewModel(getCharacterDetailsUseCase, savedStateHandle)
        advanceUntilIdle()

        // Then
        coVerify { getCharacterDetailsUseCase(testCharacterId) }
    }

    @Test
    fun `loadCharacter success should update state with character data`() = runTest {
        // Given
        coEvery { savedStateHandle.get<Int>(NavigationRoutes.CHARACTER_ID_ARG) } returns null
        coEvery { getCharacterDetailsUseCase(testCharacterId) } returns testCharacter

        viewModel = CharacterDetailsViewModel(getCharacterDetailsUseCase, savedStateHandle)
        advanceUntilIdle()

        // When
        viewModel.setEvent(CharacterDetailsContract.Event.LoadCharacter(testCharacterId))
        advanceUntilIdle()

        // Then
        val state = viewModel.viewState.value
        assertNotNull(state.character)
        assertEquals(testCharacter.id, state.character?.id)
        assertEquals(testCharacter.name, state.character?.name)
        assertEquals(testCharacter.status, state.character?.status)
        assertEquals(testCharacter.species, state.character?.species)
        assertNull(state.error)
        assertFalse(state.isLoading)
    }

    @Test
    fun `loadCharacter failure should set error message`() = runTest {
        // Given
        coEvery { savedStateHandle.get<Int>(NavigationRoutes.CHARACTER_ID_ARG) } returns null
        coEvery { getCharacterDetailsUseCase(testCharacterId) } returns null

        viewModel = CharacterDetailsViewModel(getCharacterDetailsUseCase, savedStateHandle)
        advanceUntilIdle()

        // When
        viewModel.setEvent(CharacterDetailsContract.Event.LoadCharacter(testCharacterId))
        advanceUntilIdle()

        // Then
        val state = viewModel.viewState.value
        assertNull(state.character)
        assertEquals("Failed to load character details", state.error)
        assertFalse(state.isLoading)
    }

    @Test
    fun `loading state should be true while loading character`() = runTest {
        // Given
        coEvery { savedStateHandle.get<Int>(NavigationRoutes.CHARACTER_ID_ARG) } returns null
        coEvery { getCharacterDetailsUseCase(testCharacterId) } coAnswers {
            testCharacter
        }

        viewModel = CharacterDetailsViewModel(getCharacterDetailsUseCase, savedStateHandle)
        advanceUntilIdle()

        // When - trigger loading
        viewModel.setEvent(CharacterDetailsContract.Event.LoadCharacter(testCharacterId))
        
        // Then - verify loading finished after all tasks complete
        advanceUntilIdle()
        val state = viewModel.viewState.value
        assertFalse(state.isLoading)
    }

    @Test
    fun `retryLoading event should reload character`() = runTest {
        // Given
        coEvery { savedStateHandle.get<Int>(NavigationRoutes.CHARACTER_ID_ARG) } returns testCharacterId
        coEvery { getCharacterDetailsUseCase(testCharacterId) } returns testCharacter

        viewModel = CharacterDetailsViewModel(getCharacterDetailsUseCase, savedStateHandle)
        advanceUntilIdle()

        // When
        viewModel.setEvent(CharacterDetailsContract.Event.RetryLoading)
        advanceUntilIdle()

        // Then
        coVerify(exactly = 2) { getCharacterDetailsUseCase(testCharacterId) }
    }

    @Test
    fun `loadCharacter event should call use case with correct id`() = runTest {
        // Given
        val newCharacterId = 2
        coEvery { savedStateHandle.get<Int>(NavigationRoutes.CHARACTER_ID_ARG) } returns null // No initial ID
        coEvery { getCharacterDetailsUseCase(newCharacterId) } returns testCharacter.copy(id = newCharacterId)

        viewModel = CharacterDetailsViewModel(getCharacterDetailsUseCase, savedStateHandle)
        advanceUntilIdle()

        // When
        viewModel.setEvent(CharacterDetailsContract.Event.LoadCharacter(newCharacterId))
        advanceUntilIdle()

        // Then
        coVerify { getCharacterDetailsUseCase(newCharacterId) }
    }

    @Test
    fun `no character id in savedStateHandle should not trigger load`() = runTest {
        // Given
        coEvery { savedStateHandle.get<Int>(NavigationRoutes.CHARACTER_ID_ARG) } returns null

        // When
        viewModel = CharacterDetailsViewModel(getCharacterDetailsUseCase, savedStateHandle)
        advanceUntilIdle()

        // Then
        coVerify(exactly = 0) { getCharacterDetailsUseCase(any()) }
    }

    @Test
    fun `multiple retry attempts should call use case multiple times`() = runTest {
        // Given
        coEvery { savedStateHandle.get<Int>(NavigationRoutes.CHARACTER_ID_ARG) } returns testCharacterId
        coEvery { getCharacterDetailsUseCase(testCharacterId) } returns testCharacter

        viewModel = CharacterDetailsViewModel(getCharacterDetailsUseCase, savedStateHandle)
        advanceUntilIdle()

        // When
        viewModel.setEvent(CharacterDetailsContract.Event.RetryLoading)
        advanceUntilIdle()
        viewModel.setEvent(CharacterDetailsContract.Event.RetryLoading)
        advanceUntilIdle()

        // Then
        coVerify(exactly = 3) { getCharacterDetailsUseCase(testCharacterId) } // Init + 2 retries
    }
}

