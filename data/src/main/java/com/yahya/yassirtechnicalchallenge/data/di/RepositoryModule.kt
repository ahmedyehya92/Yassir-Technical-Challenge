package com.yahya.yassirtechnicalchallenge.data.di

import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.repository.CharactersListRepositoryImpl
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.repository.ICharactersListRepository
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.datasource.paging.CharactersPagingSource
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.datasource.remote.ICharactersRemoteDataSource
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
    @Singleton
    @Provides
    fun provideCharactersListRepository(
        charactersPagingSource: CharactersPagingSource,
        remoteDataSource: ICharactersRemoteDataSource
    ): ICharactersListRepository = CharactersListRepositoryImpl(
        charactersPagingSource = charactersPagingSource,
        remoteDataSource = remoteDataSource
    )
}