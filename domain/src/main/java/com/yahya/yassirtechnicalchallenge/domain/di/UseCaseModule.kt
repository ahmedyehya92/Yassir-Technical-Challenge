package com.yahya.yassirtechnicalchallenge.domain.di

import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.repository.CharactersListRepositoryImpl
import com.yahya.yassirtechnicalchallenge.domain.features.characters_list.GetCharactersUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Singleton
    @Provides
    fun provideGetCharacters(repository: CharactersListRepositoryImpl): GetCharactersUseCase =
        GetCharactersUseCase(repository)


}