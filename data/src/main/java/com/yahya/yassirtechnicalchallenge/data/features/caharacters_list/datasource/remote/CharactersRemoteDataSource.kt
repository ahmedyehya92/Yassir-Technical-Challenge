package com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.datasource.remote

import com.yahya.yassirtechnicalchallenge.data.base.BaseDataSource
import com.yahya.yassirtechnicalchallenge.data.base.Resource
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.remote_models.CharactersListRemote
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.remote_models.asDomainEntity
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.ui_models.CharactersListModel
import com.yahya.yassirtechnicalchallenge.data.network.ErrorHandlerImpl
import javax.inject.Inject

class CharactersRemoteDataSource @Inject constructor(
    private val apiService: CharactersListApiService,
    errorHandler: ErrorHandlerImpl
): BaseDataSource(errorHandler), ICharactersRemoteDataSource {
    override suspend fun getCharactersList(page: Int): Resource<CharactersListModel> {
        return getResultRemote(CharactersListRemote::asDomainEntity) {
            apiService.getCharactersList(page)
        }
    }
}