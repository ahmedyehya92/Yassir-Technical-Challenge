package com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.datasource.remote

import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.remote_models.CharactersListRemote
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface CharactersListApiService {
    @GET("api/character")
    suspend fun getCharactersList(
        @Query("page") page: Int
    ): Response<CharactersListRemote>

}