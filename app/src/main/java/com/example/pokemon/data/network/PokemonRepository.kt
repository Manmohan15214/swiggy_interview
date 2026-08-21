package com.example.pokemon.data.network

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.pokemon.data.model.PokemonDetailsDTO
import com.example.pokemon.data.model.PokemonListDTO
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PokemonRepository @Inject constructor(val pagingSource: PokemonListPagingSource, val pokemonApiService: PokemonApiService) {

    fun getPokemonListPagingSource(): Flow<PagingData<PokemonListDTO.Result>> {
        return Pager(
            config = PagingConfig(
                pageSize = 10,
            ),
            initialKey = 0,
            pagingSourceFactory = {
                pagingSource
            }
        ).flow
    }

    suspend fun getPokemonDetail(name: String): PokemonDetailsDTO {
        return pokemonApiService.getPokemonDetail(name)
    }
}