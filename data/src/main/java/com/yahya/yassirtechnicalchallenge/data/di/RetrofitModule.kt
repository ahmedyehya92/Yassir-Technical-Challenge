package com.yahya.yassirtechnicalchallenge.data.di

import com.google.gson.Gson
import com.jakewharton.retrofit2.adapter.kotlin.coroutines.CoroutineCallAdapterFactory
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.datasource.remote.CharactersListApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Qualifier
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
object RetrofitModule {
    
    @Singleton
    @Provides
    @RickAndMortyApi
    fun provideOkHttpClient(): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(okhttp3.logging.HttpLoggingInterceptor().apply {
                level = okhttp3.logging.HttpLoggingInterceptor.Level.BODY
            })
            .build()
    }

    @Singleton
    @Provides
    @RickAndMortyApi
    fun provideRetrofit(@RickAndMortyApi httpClient: OkHttpClient): Retrofit.Builder =
        Retrofit.Builder()
            .baseUrl("https://rickandmortyapi.com/") // We can use BuildConfig.[ENVIRONMENT] here to make baseUrl depend on environment QA, PROD...
            .client(httpClient)
            .addCallAdapterFactory(CoroutineCallAdapterFactory())
            .addConverterFactory(GsonConverterFactory.create(Gson()))


    @Singleton
    @Provides
    fun provideCharactersListApiService(@RickAndMortyApi retrofit: Retrofit.Builder): CharactersListApiService =
        retrofit.build().create(CharactersListApiService::class.java)
}
@Qualifier
@MustBeDocumented
@Retention(AnnotationRetention.RUNTIME)
annotation class RickAndMortyApi
