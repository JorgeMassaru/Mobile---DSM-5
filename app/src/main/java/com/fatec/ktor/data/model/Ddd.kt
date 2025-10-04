package com.fatec.ktor.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Ddd(
    val state: String,
    val name:String,
)
