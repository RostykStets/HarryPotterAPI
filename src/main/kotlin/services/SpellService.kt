package com.example.services

import com.example.models.Spell
import kotlinx.serialization.json.Json
import java.io.File

object SpellService {

    fun getSpells(): List<Spell> {

        val jsonString = File("data/spells.json").readText()

        val spells = Json.decodeFromString<List<Spell>>(jsonString)

        return spells
    }
}