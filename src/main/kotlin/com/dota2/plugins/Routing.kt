package com.dota2.plugins

import com.dota2.hero.HeroRepository
import io.ktor.server.application.Application
import io.ktor.server.response.respond
import io.ktor.server.routing.get
import io.ktor.server.routing.route
import io.ktor.server.routing.routing
import com.dota2.hero.HeroRoutes
import org.koin.ktor.ext.inject

// Register HTTP routes
fun Application.configureRouting() {

    val repository: HeroRepository by inject()

    routing {
        get("/") {
            call.respond(
                mapOf(
                    "name" to "Dota2HeroesAPI",
                    "status" to "ok"
                )
            )
        }
        route("/api") {
            HeroRoutes(repository).install(this)
        }
    }
}
