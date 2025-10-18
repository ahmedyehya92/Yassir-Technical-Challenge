package com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.datasource.remote

import com.yahya.yassirtechnicalchallenge.data.base.Resource
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.ui_models.CharacterModel
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.ui_models.CharactersListModel

interface ICharactersRemoteDataSource {
    suspend fun getCharactersList(page: Int): Resource<CharactersListModel>
    suspend fun getCharacterById(characterId: Int): Resource<CharacterModel>
    suspend fun searchCharacters(page: Int, name: String): Resource<CharactersListModel>
}