package com.example.pokemon.di

import com.example.pokemon.data.network.PokemonApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    const val BASE_URL = "https://pokeapi.co/api/v2/"

    @Provides
    @Singleton
    fun getRetrofit(): PokemonApiService {
        val retrofit =
            Retrofit.Builder().client(OkHttpClient()).baseUrl(BASE_URL).addConverterFactory(
                GsonConverterFactory.create()
            ).build()
        return retrofit.create<PokemonApiService>()
    }

}