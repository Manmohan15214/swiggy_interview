package com.example.pokemon.data.network

import com.example.pokemon.data.model.PokemonDetailsDTO
import com.example.pokemon.data.model.PokemonListDTO
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface PokemonApiService {

    @GET("pokemon")
    suspend fun getPokemonList(
        @Query(value = "limit") limit: Int,
        @Query(value = "offset") offset: Int
    ): PokemonListDTO

    @GET(value = "pokemon/{name}")
    suspend fun getPokemonDetail(@Path(value = "name") id: String): PokemonDetailsDTO

}