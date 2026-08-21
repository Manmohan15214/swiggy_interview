package com.example.pokemon.listing

import androidx.lifecycle.ViewModel
import com.example.pokemon.data.network.PokemonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class PokemonListingViewModel @Inject constructor(pokemonRepository: PokemonRepository) :
    ViewModel() {

    val listinglFlow = pokemonRepository.getPokemonListPagingSource()


}