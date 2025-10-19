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

class GetCharactersUseCaseTest {

    private lateinit var useCase: GetCharactersUseCase
    private lateinit var repository: ICharactersListRepository

    @Before
    fun setup() {
        repository = mockk()
        useCase = GetCharactersUseCase(repository)
    }

    @Test
    fun `invoke should return success with paging data from repository`() = runTest {
        // Given
        val mockPagingData = flowOf(PagingData.empty<CharacterModel>())
        coEvery { repository.getPagingCharacters() } returns mockPagingData

        // When
        val result = useCase()

        // Then
        assertTrue(result is UseCaseResult.Success)
        assertEquals(mockPagingData, (result as UseCaseResult.Success).data)
        coVerify { repository.getPagingCharacters() }
    }

    @Test
    fun `invoke should call repository getPagingCharacters exactly once`() = runTest {
        // Given
        val mockPagingData = flowOf(PagingData.empty<CharacterModel>())
        coEvery { repository.getPagingCharacters() } returns mockPagingData

        // When
        useCase()

        // Then
        coVerify(exactly = 1) { repository.getPagingCharacters() }
    }

    @Test
    fun `multiple invocations should call repository multiple times`() = runTest {
        // Given
        val mockPagingData = flowOf(PagingData.empty<CharacterModel>())
        coEvery { repository.getPagingCharacters() } returns mockPagingData

        // When
        useCase()
        useCase()
        useCase()

        // Then
        coVerify(exactly = 3) { repository.getPagingCharacters() }
    }
}


