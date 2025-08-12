package com.dota2.heroes.infra

import com.dota2.heroes.domain.HeroMode
import com.dota2.heroes.domain.HeroRepository
import org.jetbrains.exposed.sql.Op
import org.jetbrains.exposed.sql.ResultRow
import org.jetbrains.exposed.sql.SortOrder
import org.jetbrains.exposed.sql.and
import org.jetbrains.exposed.sql.count
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.lowerCase
import org.jetbrains.exposed.sql.or
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.transactions.transaction
import org.jetbrains.exposed.sql.update
import java.util.UUID

// Exposed-based repository implementation
class HeroRepositoryImpl : HeroRepository {

    override fun upsertAll(items: List<HeroMode>) {
        transaction {
            items.forEach { hero ->
                val exists = checkExistHero(hero = hero)
                if (exists) {
                    updateHero(hero)
                } else {
                    insertHero(hero)
                }
            }
        }
    }

    override fun list(query: HeroQuery): List<ResultRow> = transaction {
        val filters = Op.build {
            var op: Op<Boolean> = Op.TRUE
            query.role?.let { r ->
                op = op and (Heroes.roles like "%$r%")
            }
            query.attr?.let { a ->
                op = op and (Heroes.primaryAttr eq a)
            }
            query.search?.let { s ->
                op = op and ((Heroes.name like "%$s%") or (Heroes.localizedName like "%$s%"))
            }
            op
        }

        val heroList = getHeroes(filters, query)

        heroList
    }

    override fun count(query: HeroQuery): Long = transaction {
        val filters = Op.build {
            var op: Op<Boolean> = Op.TRUE
            query.role?.let { r ->
                op = op and (Heroes.roles like "%$r%")
            }
            query.attr?.let { a ->
                op = op and (Heroes.primaryAttr eq a)
            }
            query.search?.let { s ->
                op = op and ((Heroes.name like "%$s%") or (Heroes.localizedName like "%$s%"))
            }
            op
        }
        val count = getMaxHero(filters)

        count
    }

    override fun getByName(name: String): ResultRow? = transaction {
        val hero = Heroes
            .selectAll()
            .where {
                val nameLower = name.lowercase()
                Heroes.localizedName.lowerCase() like "%${nameLower}%"
            }
            .firstOrNull()

        hero
    }

    override fun byId(id: String): ResultRow? = transaction {

        val uuid = UUID.fromString(id)
        val hero = Heroes
            .selectAll()
            .where { Heroes.id eq uuid }
            .limit(1)
            .firstOrNull()

        hero
    }

    override fun saveInitialHeroes(heroes: List<HeroMode>) {
        upsertAll(heroes)
    }

    private fun getMaxHero(filters: Op<Boolean>): Long {

        val count = Heroes
            .select(Heroes.id.count())
            .where { filters }
            .first()[Heroes.id.count()]

        return count
    }

    private fun getHeroes(
        filters: Op<Boolean>,
        query: HeroQuery
    ): List<ResultRow> {

        val heroesFiltered = Heroes.selectAll()
            .where { filters }
            .orderBy(Heroes.localizedName to SortOrder.ASC)
            .let { myQuery ->
                if (query.limit != null) {
                    myQuery.limit(query.limit, query.offset.toLong())
                } else {
                    myQuery
                }
            }
            .toList()

        return heroesFiltered
    }

    private fun checkExistHero(hero: HeroMode): Boolean {

        val existHero = Heroes
            .selectAll()
            .where { Heroes.name eq hero.name }
            .limit(1)
            .firstOrNull() != null

        return existHero
    }


    private fun insertHero(hero: HeroMode) {

        Heroes.insert {
            it[name] = hero.name
            it[localizedName] = hero.localizedName
            it[primaryAttr] = hero.primaryAttr
            it[attackType] = hero.attackType
            it[roles] = hero.roles.joinToString(",")
            it[legs] = hero.legs
            it[img] = hero.img
            it[icon] = hero.icon
        }
    }

    private fun updateHero(hero: HeroMode) {

        Heroes.update({ Heroes.name eq hero.name }) {
            it[localizedName] = hero.localizedName
            it[primaryAttr] = hero.primaryAttr
            it[attackType] = hero.attackType
            it[roles] = hero.roles.joinToString(",")
            it[legs] = hero.legs
            it[img] = hero.img
            it[icon] = hero.icon
        }
    }
}
