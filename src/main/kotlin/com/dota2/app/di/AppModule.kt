package com.dota2.app.di

import com.dota2.app.config.Env
import com.dota2.heroes.api.HeroRoutes
import org.koin.dsl.module
import com.dota2.heroes.domain.HeroRepository
import com.dota2.heroes.infra.HeroRepositoryImpl

// Application dependency graph
val appModule = module {
    single<Env> { Env() }
    single<HeroRepository> { HeroRepositoryImpl() }
    single<HeroRoutes> { HeroRoutes(get()) }
}
