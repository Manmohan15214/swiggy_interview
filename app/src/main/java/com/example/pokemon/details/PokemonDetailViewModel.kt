package com.example.pokemon.details

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokemon.data.model.PokemonDetailsDTO
import com.example.pokemon.data.network.PokemonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class PokemonDetailViewModel @Inject constructor(
    val pokemonRepository: PokemonRepository,
    val savedStateHandle: SavedStateHandle
) :
    ViewModel() {

    init {
        getPokemonDetail()
    }

    private val _pokemoneDetail = MutableStateFlow<PokemonDetailsDTO?>(
        null
    )
    val pokemonDetailFlow = _pokemoneDetail.asStateFlow()

    fun getPokemonDetail() {
        viewModelScope.launch {
            try {
                val name = savedStateHandle.get<String>("name").toString()
                val pokemonData = pokemonRepository.getPokemonDetail(name)
                _pokemoneDetail.value = pokemonData
            } catch (e: Exception) {
                _pokemoneDetail.value = null
            }
        }
    }

}