package com.yahya.yassirtechnicalchallenge.domain.features.character_details

import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.repository.ICharactersListRepository
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.ui_models.CharacterModel
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class GetCharacterDetailsUseCaseTest {

    private lateinit var useCase: GetCharacterDetailsUseCase
    private lateinit var repository: ICharactersListRepository

    private val testCharacter = CharacterModel(
        id = 1,
        name = "Rick Sanchez",
        status = "Alive",
        species = "Human",
        imagePath = "https://example.com/rick.png"
    )

    @Before
    fun setup() {
        repository = mockk()
        useCase = GetCharacterDetailsUseCase(repository)
    }

    @Test
    fun `invoke should return character from repository when found`() = runTest {
        // Given
        val characterId = 1
        coEvery { repository.getCharacterById(characterId) } returns testCharacter

        // When
        val result = useCase(characterId)

        // Then
        assertNotNull(result)
        assertEquals(testCharacter, result)
        coVerify { repository.getCharacterById(characterId) }
    }

    @Test
    fun `invoke should return null when character not found`() = runTest {
        // Given
        val characterId = 999
        coEvery { repository.getCharacterById(characterId) } returns null

        // When
        val result = useCase(characterId)

        // Then
        assertNull(result)
        coVerify { repository.getCharacterById(characterId) }
    }

    @Test
    fun `invoke should call repository with correct character id`() = runTest {
        // Given
        val characterId = 42
        coEvery { repository.getCharacterById(characterId) } returns testCharacter.copy(id = characterId)

        // When
        useCase(characterId)

        // Then
        coVerify(exactly = 1) { repository.getCharacterById(characterId) }
    }

    @Test
    fun `invoke with different ids should call repository with correct parameters`() = runTest {
        // Given
        val id1 = 1
        val id2 = 2
        coEvery { repository.getCharacterById(id1) } returns testCharacter.copy(id = id1)
        coEvery { repository.getCharacterById(id2) } returns testCharacter.copy(id = id2)

        // When
        val result1 = useCase(id1)
        val result2 = useCase(id2)

        // Then
        assertEquals(id1, result1?.id)
        assertEquals(id2, result2?.id)
        coVerify(exactly = 1) { repository.getCharacterById(id1) }
        coVerify(exactly = 1) { repository.getCharacterById(id2) }
    }

    @Test
    fun `multiple invocations with same id should call repository multiple times`() = runTest {
        // Given
        val characterId = 1
        coEvery { repository.getCharacterById(characterId) } returns testCharacter

        // When
        useCase(characterId)
        useCase(characterId)
        useCase(characterId)

        // Then
        coVerify(exactly = 3) { repository.getCharacterById(characterId) }
    }
}


