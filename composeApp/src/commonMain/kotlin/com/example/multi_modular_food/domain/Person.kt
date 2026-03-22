package com.example.multi_modular_food.domain

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
data class Person(
    val name: String,
    val age: Int,
    val address: String
){
    fun serializable() : String = Json.encodeToString( this)
}

