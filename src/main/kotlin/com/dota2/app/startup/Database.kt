package com.dota2.app.startup

import com.dota2.app.config.Env
import com.dota2.heroes.domain.HeroRepository
import com.dota2.heroes.infra.Heroes
import com.dota2.utils.heroesList
import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.transactions.transaction
import org.koin.java.KoinJavaComponent.inject

// Configure HikariCP + Exposed and run schema migrations
fun configureDatabase() {
    val env: Env by inject(Env::class.java)
    val repository: HeroRepository by inject(HeroRepository::class.java)

    val heroes = heroesList()

    val config = HikariConfig().apply {
        jdbcUrl = env.dbUrl
        driverClassName = env.dbDriver
        username = env.dbUser
        password = env.dbPassword
        maximumPoolSize = env.dbPool
        isAutoCommit = false
        transactionIsolation = "TRANSACTION_REPEATABLE_READ"
    }
    val dataSource = HikariDataSource(config)
    Database.connect(dataSource)
    transaction {
        // Create tables and bootstrap data
        SchemaUtils.create(Heroes)
    }
    repository.saveInitialHeroes(heroes = heroes)
}
