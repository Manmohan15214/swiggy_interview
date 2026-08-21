package com.example.pokemon.data.model

data class PokemonDetailsDTO(
    val name: String,
    val sprites: Sprites,
    val stats: List<Stat>,
    val types: List<Type>,
) {
    data class Sprites(
        val backDefault: String,
        val backFemale: Any?,
        val backShiny: String,
        val backShinyFemale: Any?,
        val frontDefault: String,
        val frontFemale: Any?,
        val frontShiny: String,
        val frontShinyFemale: Any?,
    )

    data class Stat(
        val baseStat: Int, val effort: Int, val stat: Stat
    ) {
        data class Stat(
            val name: String, val url: String
        )
    }

    data class Type(
        val slot: Int, val type: Type
    ) {
        data class Type(
            val name: String, val url: String
        )
    }
}