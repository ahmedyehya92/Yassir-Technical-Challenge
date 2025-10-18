@file:OptIn(ExperimentalPagingApi::class)

package com.yahya.yassirtechnicalchallenge.data.di

import androidx.paging.ExperimentalPagingApi
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.datasource.paging.CharactersPagingSource
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.datasource.remote.CharactersListApiService
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.datasource.remote.CharactersRemoteDataSource
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.datasource.remote.ICharactersRemoteDataSource
import com.yahya.yassirtechnicalchallenge.data.network.ErrorHandlerImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
object DataSourceModule {
    
    @Singleton
    @Provides
    fun provideErrorHandler(): ErrorHandlerImpl = ErrorHandlerImpl()

    @Singleton
    @Provides
    fun provideCharactersRemoteDataSource(
        apiService: CharactersListApiService,
        errorHandlerImpl: ErrorHandlerImpl
    ): ICharactersRemoteDataSource = CharactersRemoteDataSource(
        apiService = apiService,
        errorHandler = errorHandlerImpl
    )

    @Singleton
    @Provides
    fun provideCharactersPagingSource(
        charactersListRemoteDataSource: ICharactersRemoteDataSource,
    ): CharactersPagingSource = CharactersPagingSource(
        charactersRemoteDataSource = charactersListRemoteDataSource
    )

}