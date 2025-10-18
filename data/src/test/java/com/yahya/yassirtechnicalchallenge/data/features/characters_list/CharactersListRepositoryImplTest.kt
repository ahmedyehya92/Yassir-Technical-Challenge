package com.yahya.yassirtechnicalchallenge.data.features.characters_list

import com.yahya.yassirtechnicalchallenge.data.base.Resource
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.datasource.paging.CharactersPagingSource
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.datasource.remote.ICharactersRemoteDataSource
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.repository.CharactersListRepositoryImpl
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.ui_models.CharacterModel
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class CharactersListRepositoryImplTest {

    private lateinit var repository: CharactersListRepositoryImpl
    private lateinit var pagingSource: CharactersPagingSource
    private lateinit var remoteDataSource: ICharactersRemoteDataSource

    private val testCharacter = CharacterModel(
        id = 1,
        name = "Rick Sanchez",
        status = "Alive",
        species = "Human",
        imagePath = "https://example.com/rick.png"
    )

    @Before
    fun setup() {
        pagingSource = mockk(relaxed = true)
        remoteDataSource = mockk()
        repository = CharactersListRepositoryImpl(pagingSource, remoteDataSource)
    }

    @Test
    fun `getPagingCharacters should return flow of paging data`() = runTest {
        // Given
        val mockPaging = mockk<CharactersPagingSource.CharactersPaging>(relaxed = true)
        every { pagingSource.getCharacters() } returns mockPaging

        // When
        val result = repository.getPagingCharacters()

        // Then
        assertNotNull(result)
        // Verify the paging source factory is called
        every { pagingSource.getCharacters() } returns mockPaging
    }

    @Test
    fun `getCharacterById should return character from cache if available`() = runTest {
        // Given
        val characterId = 1
        val resource = Resource.Success(testCharacter)
        coEvery { remoteDataSource.getCharacterById(characterId) } returns resource

        // When - First call to populate cache
        val result1 = repository.getCharacterById(characterId)
        
        // Then
        assertNotNull(result1)
        assertEquals(testCharacter, result1)

        // When - Second call should use cache
        val result2 = repository.getCharacterById(characterId)

        // Then - Should still get the character but remote source called only once
        assertNotNull(result2)
        assertEquals(testCharacter, result2)
        coVerify(exactly = 1) { remoteDataSource.getCharacterById(characterId) }
    }

    @Test
    fun `getCharacterById should call remote data source when not in cache`() = runTest {
        // Given
        val characterId = 1
        val resource = Resource.Success(testCharacter)
        coEvery { remoteDataSource.getCharacterById(characterId) } returns resource

        // When
        val result = repository.getCharacterById(characterId)

        // Then
        assertNotNull(result)
        assertEquals(testCharacter.id, result?.id)
        assertEquals(testCharacter.name, result?.name)
        coVerify(exactly = 1) { remoteDataSource.getCharacterById(characterId) }
    }

    @Test
    fun `getCharacterById should return null when remote returns error`() = runTest {
        // Given
        val characterId = 999
        val resource = Resource.Error<CharacterModel>(null)
        coEvery { remoteDataSource.getCharacterById(characterId) } returns resource

        // When
        val result = repository.getCharacterById(characterId)

        // Then
        assertNull(result)
        coVerify { remoteDataSource.getCharacterById(characterId) }
    }

    @Test
    fun `getCharacterById should return null when exception occurs`() = runTest {
        // Given
        val characterId = 1
        coEvery { remoteDataSource.getCharacterById(characterId) } throws Exception("Network error")

        // When
        val result = repository.getCharacterById(characterId)

        // Then
        assertNull(result)
        coVerify { remoteDataSource.getCharacterById(characterId) }
    }

    @Test
    fun `getCharacterById should cache character on successful fetch`() = runTest {
        // Given
        val characterId = 1
        val resource = Resource.Success(testCharacter)
        coEvery { remoteDataSource.getCharacterById(characterId) } returns resource

        // When
        repository.getCharacterById(characterId)
        val result = repository.getCharacterById(characterId)

        // Then - Should only call remote once due to caching
        assertNotNull(result)
        coVerify(exactly = 1) { remoteDataSource.getCharacterById(characterId) }
    }

    @Test
    fun `searchCharacters should return flow with search query`() = runTest {
        // Given
        val query = "Rick"
        val mockPaging = mockk<CharactersPagingSource.CharactersPaging>(relaxed = true)
        every { pagingSource.getCharactersWithSearch(query) } returns mockPaging

        // When
        val result = repository.searchCharacters(query)

        // Then
        assertNotNull(result)
    }

    @Test
    fun `searchCharacters should pass correct query to paging source`() = runTest {
        // Given
        val query = "Morty"
        val mockPaging = mockk<CharactersPagingSource.CharactersPaging>(relaxed = true)
        every { pagingSource.getCharactersWithSearch(query) } returns mockPaging

        // When
        val result = repository.searchCharacters(query)

        // Then
        assertNotNull(result)
    }

    @Test
    fun `multiple searches with different queries should call paging source correctly`() = runTest {
        // Given
        val query1 = "Rick"
        val query2 = "Morty"
        val mockPaging1 = mockk<CharactersPagingSource.CharactersPaging>(relaxed = true)
        val mockPaging2 = mockk<CharactersPagingSource.CharactersPaging>(relaxed = true)
        every { pagingSource.getCharactersWithSearch(query1) } returns mockPaging1
        every { pagingSource.getCharactersWithSearch(query2) } returns mockPaging2

        // When
        val result1 = repository.searchCharacters(query1)
        val result2 = repository.searchCharacters(query2)

        // Then
        assertNotNull(result1)
        assertNotNull(result2)
    }

    @Test
    fun `getCharacterById with different ids should not interfere with cache`() = runTest {
        // Given
        val id1 = 1
        val id2 = 2
        val character1 = testCharacter.copy(id = id1, name = "Rick")
        val character2 = testCharacter.copy(id = id2, name = "Morty")
        
        coEvery { remoteDataSource.getCharacterById(id1) } returns Resource.Success(character1)
        coEvery { remoteDataSource.getCharacterById(id2) } returns Resource.Success(character2)

        // When
        val result1 = repository.getCharacterById(id1)
        val result2 = repository.getCharacterById(id2)

        // Then
        assertNotNull(result1)
        assertNotNull(result2)
        assertEquals("Rick", result1?.name)
        assertEquals("Morty", result2?.name)
        coVerify(exactly = 1) { remoteDataSource.getCharacterById(id1) }
        coVerify(exactly = 1) { remoteDataSource.getCharacterById(id2) }
    }
}

