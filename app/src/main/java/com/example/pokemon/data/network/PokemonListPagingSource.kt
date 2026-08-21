package com.example.pokemon.data.network

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.pokemon.data.model.PokemonListDTO
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PokemonListPagingSource @Inject constructor(val pokemonApiService: PokemonApiService) :
    PagingSource<Int, PokemonListDTO.Result>() {
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, PokemonListDTO.Result> {
        try {
            val key = params.key
            val list = pokemonApiService.getPokemonList(limit = 10, offset = key ?: 0)
            return LoadResult.Page(
                data = list.results,
                prevKey = key?.minus(list.results.size)
                    ?.let { if (it <= 0) null else key?.minus(list.results.size) },
                nextKey = key?.plus(list.results.size)
                    ?.let { if (it >= list.count) null else key?.plus(list.results.size) }
            )

        } catch (e: Exception) {
            return LoadResult.Error(
                throwable = e
            )
        }
    }

    override fun getRefreshKey(state: PagingState<Int, PokemonListDTO.Result>): Int? {
        return ((state.anchorPosition ?: 0) - state.config.initialLoadSize / 2).coerceAtLeast(0)
    }
}