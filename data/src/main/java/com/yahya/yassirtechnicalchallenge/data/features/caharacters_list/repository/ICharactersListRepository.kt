package com.ecomcorex.client.data.features.orders_list.repository

import androidx.paging.PagingData
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.ui_models.CharacterModel
import kotlinx.coroutines.flow.Flow

interface ICharactersListRepository {
    suspend fun getPagingCharacters(
    ): Flow<PagingData<CharacterModel>>
}