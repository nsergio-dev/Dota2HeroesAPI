package com.dota2.app.http

import com.dota2.heroes.api.HeroRoutes
import io.ktor.server.application.Application
import io.ktor.server.response.respond
import io.ktor.server.routing.get
import io.ktor.server.routing.route
import io.ktor.server.routing.routing
import org.koin.ktor.ext.inject

// Register HTTP routes
fun Application.configureRouting() {

    val heroRoutes: HeroRoutes by inject()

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
            heroRoutes.install(this)
        }
    }
}
