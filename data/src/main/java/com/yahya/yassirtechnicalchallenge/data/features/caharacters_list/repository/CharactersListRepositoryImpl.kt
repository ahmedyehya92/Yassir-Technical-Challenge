package com.ecomcorex.client.data.features.orders_list.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.datasource.paging.CharactersPagingSource
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.ui_models.CharacterModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CharactersListRepositoryImpl @Inject constructor(
    private val charactersPagingSource: CharactersPagingSource
) : ICharactersListRepository {

    override suspend fun getPagingCharacters(
    ): Flow<PagingData<CharacterModel>> {
        return Pager(
            config = PagingConfig(pageSize = 25),
            pagingSourceFactory = {
                charactersPagingSource.getCharacters()
            }
        ).flow
    }
}