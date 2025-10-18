package com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.datasource.paging.CharactersPagingSource
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.datasource.remote.ICharactersRemoteDataSource
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.ui_models.CharacterModel
import com.yahya.yassirtechnicalchallenge.data.base.Status
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CharactersListRepositoryImpl @Inject constructor(
    private val charactersPagingSource: CharactersPagingSource,
    private val remoteDataSource: ICharactersRemoteDataSource
) : ICharactersListRepository {

    // Cache for character details
    private val charactersCache = mutableMapOf<Int, CharacterModel>()

    override suspend fun getPagingCharacters(): Flow<PagingData<CharacterModel>> {
        return Pager(
            config = PagingConfig(pageSize = 20),
            pagingSourceFactory = {
                charactersPagingSource.getCharacters()
            }
        ).flow
    }

    override suspend fun getCharacterById(characterId: Int): CharacterModel? {
        // Check cache first
        charactersCache[characterId]?.let { return it }
        
        // In a real app, we'd call a specific endpoint
        // For now, we'll fetch from the API by ID
        return try {
            val result = remoteDataSource.getCharacterById(characterId)
            if (result.status == Status.SUCCESS) {
                result.data?.also { character ->
                    charactersCache[characterId] = character
                }
            } else {
                null
            }
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun searchCharacters(query: String): Flow<PagingData<CharacterModel>> {
        return Pager(
            config = PagingConfig(pageSize = 20),
            pagingSourceFactory = {
                charactersPagingSource.getCharactersWithSearch(query)
            }
        ).flow
    }
}