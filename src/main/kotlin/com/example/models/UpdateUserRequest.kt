package com.example.models

import kotlinx.serialization.Serializable

@Serializable
data class UpdateUserRequest(
    val name: String,
    val age: Int,
    val city: String
)