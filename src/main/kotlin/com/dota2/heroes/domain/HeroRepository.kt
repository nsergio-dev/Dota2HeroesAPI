package com.dota2.heroes.domain
import com.dota2.heroes.api.HeroPublic
import com.dota2.heroes.infra.HeroQuery
import org.jetbrains.exposed.sql.ResultRow

// Data access ports
interface HeroRepository {

    fun upsertAll(items: List<HeroMode>)

    fun list(query: HeroQuery): List<ResultRow>

    fun count(query: HeroQuery): Long

    fun getByName(name: String): ResultRow?

    fun byId(id: String): ResultRow?

    fun saveInitialHeroes(heroes: List<HeroMode>)
}
