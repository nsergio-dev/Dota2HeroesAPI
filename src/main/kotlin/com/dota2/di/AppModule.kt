package com.dota2.di

import org.koin.dsl.module
import com.dota2.env.Env
import com.dota2.hero.HeroRepository
import com.dota2.hero.HeroRepositoryImpl

// Application dependency graph
val appModule = module {
    single { Env() }
    single<HeroRepository> { HeroRepositoryImpl() }
}
