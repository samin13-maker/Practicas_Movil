package com.example.examen_practico

data class PokemonResponse(
    val id: Int,
    val name: String,
    val height: Int,
    val weight: Int,
    val types: List<TypeSlot>,
    val sprites: SpriteUrl
)
data class SpriteUrl(val front_default: String)
data class TypeSlot(val type: TypeName)
data class TypeName(val name: String)