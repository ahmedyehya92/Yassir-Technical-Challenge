package com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.datasource.remote

import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.remote_models.CharacterRemote
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.remote_models.CharactersListRemote
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface CharactersListApiService {
    @GET("api/character")
    suspend fun getCharactersList(
        @Query("page") page: Int
    ): Response<CharactersListRemote>

    @GET("api/character/{id}")
    suspend fun getCharacterById(
        @Path("id") characterId: Int
    ): Response<CharacterRemote>

    @GET("api/character")
    suspend fun searchCharacters(
        @Query("page") page: Int,
        @Query("name") name: String
    ): Response<CharactersListRemote>
}