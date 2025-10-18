package com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.repository

import androidx.paging.PagingData
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.ui_models.CharacterModel
import kotlinx.coroutines.flow.Flow

interface ICharactersListRepository {
    suspend fun getPagingCharacters(): Flow<PagingData<CharacterModel>>
    suspend fun getCharacterById(characterId: Int): CharacterModel?
    suspend fun searchCharacters(query: String): Flow<PagingData<CharacterModel>>
}