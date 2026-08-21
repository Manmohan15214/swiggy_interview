package com.example.pokemon.listing

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import coil3.compose.AsyncImage

@Composable
fun PokemonList(
    modifier: Modifier = Modifier,
    pokemonListingViewModel: PokemonListingViewModel = hiltViewModel(),
    onClick: (String) -> Unit
) {

    val pokemonList = pokemonListingViewModel.listinglFlow.collectAsLazyPagingItems()



    LazyColumn(modifier = modifier) {
        items(pokemonList.itemCount) { index ->

            Text(
                pokemonList[index]?.name ?: "Pokemon", modifier = Modifier.clickable(
                    onClick = { onClick(pokemonList[index]?.name ?: "Default Pokemon Name") }
                )
            )


//            pokemonList[index]?.url?.let {
//                AsyncImage(
//                    model = it,
//                    contentDescription = "Pokemon Image",
//                    modifier = Modifier.size(200.dp)
//                )
//            }
        }
    }

}