package com.example.pokemon.details

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.paging.log
import coil3.compose.AsyncImage
import dagger.hilt.android.lifecycle.HiltViewModel

@Composable
fun PokemonDetails(
    modifier: Modifier = Modifier,
    pokemonDetailViewModel: PokemonDetailViewModel = hiltViewModel(),
) {

    val data by pokemonDetailViewModel.pokemonDetailFlow.collectAsStateWithLifecycle()

    data?.let {
        Column(Modifier.fillMaxWidth()) {
            Text("Pokemon name: ${data?.name}")
            AsyncImage(
                model = data!!.sprites.backDefault,
                contentDescription = "Pokemon Image",
                modifier = Modifier.size(200.dp),
                onError = { error ->
                    Log.d("manmohan", "PokemonDetails: $error")
                }
            )
        }

    }
}