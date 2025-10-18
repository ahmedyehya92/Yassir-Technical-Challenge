package com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.datasource.remote

import com.yahya.yassirtechnicalchallenge.data.base.Resource
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.ui_models.CharactersListModel

interface ICharactersRemoteDataSource {
    suspend fun getCharactersList(page: Int): Resource<CharactersListModel>
}