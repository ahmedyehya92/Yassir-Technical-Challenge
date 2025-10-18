package com.yahya.yassirtechnicalchallenge.domain.features.characters_list

import androidx.paging.PagingData
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.repository.ICharactersListRepository
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.ui_models.CharacterModel
import com.yahya.yassirtechnicalchallenge.domain.base.UseCaseResult
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class SearchCharactersUseCaseTest {

    private lateinit var useCase: SearchCharactersUseCase
    private lateinit var repository: ICharactersListRepository

    @Before
    fun setup() {
        repository = mockk()
        useCase = SearchCharactersUseCase(repository)
    }

    @Test
    fun `invoke should return success with paging data from repository`() = runTest {
        // Given
        val query = "Rick"
        val mockPagingData = flowOf(PagingData.empty<CharacterModel>())
        coEvery { repository.searchCharacters(query) } returns mockPagingData

        // When
        val result = useCase(query)

        // Then
        assertTrue(result is UseCaseResult.Success)
        assertEquals(mockPagingData, (result as UseCaseResult.Success).data)
        coVerify { repository.searchCharacters(query) }
    }

    @Test
    fun `invoke should call repository searchCharacters with correct query`() = runTest {
        // Given
        val query = "Morty"
        val mockPagingData = flowOf(PagingData.empty<CharacterModel>())
        coEvery { repository.searchCharacters(query) } returns mockPagingData

        // When
        useCase(query)

        // Then
        coVerify(exactly = 1) { repository.searchCharacters(query) }
    }

    @Test
    fun `invoke with different queries should call repository with correct parameters`() = runTest {
        // Given
        val query1 = "Rick"
        val query2 = "Morty"
        val mockPagingData = flowOf(PagingData.empty<CharacterModel>())
        coEvery { repository.searchCharacters(any()) } returns mockPagingData

        // When
        useCase(query1)
        useCase(query2)

        // Then
        coVerify(exactly = 1) { repository.searchCharacters(query1) }
        coVerify(exactly = 1) { repository.searchCharacters(query2) }
    }

    @Test
    fun `invoke with empty query should still call repository`() = runTest {
        // Given
        val query = ""
        val mockPagingData = flowOf(PagingData.empty<CharacterModel>())
        coEvery { repository.searchCharacters(query) } returns mockPagingData

        // When
        val result = useCase(query)

        // Then
        assertTrue(result is UseCaseResult.Success)
        coVerify { repository.searchCharacters(query) }
    }
}

