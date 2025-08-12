package com.dota2.app.config

import com.typesafe.config.ConfigFactory
import io.ktor.server.config.HoconApplicationConfig

// Typed access to application.yaml and environment variables
class Env {
    private val config = HoconApplicationConfig(ConfigFactory.load())
    val dbUrl: String = config.propertyOrNull("db.url")?.getString() ?: "jdbc:postgresql://localhost:5432/dota2"
    val dbDriver: String = config.propertyOrNull("db.driver")?.getString() ?: "org.postgresql.Driver"
    val dbUser: String = config.propertyOrNull("db.user")?.getString() ?: "dota2"
    val dbPassword: String = config.propertyOrNull("db.password")?.getString() ?: "dota2"
    val dbPool: Int = config.propertyOrNull("db.maximumPoolSize")?.getString()?.toIntOrNull() ?: 10
}
