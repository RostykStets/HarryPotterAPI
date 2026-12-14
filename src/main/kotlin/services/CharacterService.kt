package com.example.services

import com.example.models.Character
import kotlinx.serialization.json.Json
import java.io.File

object CharacterService {

    fun getCharacters(): List<Character> {

        val jsonString = File("data/characters.json").readText()

        val characters = Json.decodeFromString<List<Character>>(jsonString)

        return characters
    }
}