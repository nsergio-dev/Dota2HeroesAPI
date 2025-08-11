package com.dota2

import com.dota2.di.appModule
import com.dota2.plugins.configureDatabase
import com.dota2.plugins.configureRouting
import com.dota2.utils.configureSwagger
import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule
import io.ktor.http.HttpStatusCode
import io.ktor.serialization.jackson.jackson
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import io.ktor.server.plugins.calllogging.CallLogging
import io.ktor.server.plugins.compression.Compression
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.plugins.cors.routing.CORS
import io.ktor.server.plugins.statuspages.StatusPages
import io.ktor.server.resources.Resources
import io.ktor.server.response.respond
import org.koin.ktor.plugin.Koin

fun main() {
    embeddedServer(Netty, port = 8080, module = Application::module).start(wait = true)
}

fun Application.module() {
    // Base server plugins
    install(CallLogging)
    install(Resources)
    install(Compression)
    install(CORS) {
        anyHost()
        allowNonSimpleContentTypes = true
    }
    install(ContentNegotiation) {
        // Jackson for JSON serialization
        jackson {
            registerModule(JavaTimeModule())
            setSerializationInclusion(JsonInclude.Include.NON_NULL)
        }
    }
    install(StatusPages) {
        // Simple global error handler
        exception<Throwable> { call, cause ->
            call.respond(HttpStatusCode.InternalServerError, mapOf("error" to (cause.message ?: "Internal error")))
            throw cause
        }
    }
    install(Koin) {
        // Load Koin dependency graph
        modules(appModule)
    }

    // Infrastructure and routes
    configureDatabase()
    configureRouting()
    configureSwagger()
}
