package com.example

import com.example.services.CharacterService
import com.example.services.SpellService
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing {
        get("/") {
            call.respondText("Hello, World!")
        }
        get("/json/kotlinx-serialization") {
            call.respond(mapOf("hello" to "world"))
        }

        get("/spells") {
            call.respond(SpellService.getSpells())
            call.application.log.info("${SpellService.getSpells().size} spells")
        }

        get("/characters") {
            call.respond(CharacterService.getCharacters())
            call.application.log.info("${CharacterService.getCharacters().size} characters")
        }
    }
}
