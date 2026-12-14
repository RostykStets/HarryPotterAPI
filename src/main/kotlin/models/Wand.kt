package com.example.models

import kotlinx.serialization.Serializable

@Serializable
data class Wand(
    val wood: String,
    val core: String,
    val length: Double?)