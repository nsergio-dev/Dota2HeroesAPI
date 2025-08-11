package com.dota2.hero

import org.jetbrains.exposed.sql.ResultRow

// Data access ports
interface HeroRepository {

    fun upsertAll(items: List<HeroMode>)

    fun list(query: HeroQuery): List<ResultRow>

    fun count(query: HeroQuery): Long

    fun byId(id: String): ResultRow?

    fun saveInitialHeroes(heroes: List<HeroMode>)
}
