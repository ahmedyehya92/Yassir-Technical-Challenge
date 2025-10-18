package com.yahya.yassirtechnicalchallenge.data.di

import com.ecomcorex.client.data.features.orders_list.repository.CharactersListRepositoryImpl
import com.ecomcorex.client.data.features.orders_list.repository.ICharactersListRepository
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.datasource.paging.CharactersPagingSource
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
    @Singleton
    @Provides
    fun provideCharactersListRepository(
        charactersPagingSource: CharactersPagingSource,
    ): ICharactersListRepository = CharactersListRepositoryImpl(
        charactersPagingSource = charactersPagingSource,
    )
}