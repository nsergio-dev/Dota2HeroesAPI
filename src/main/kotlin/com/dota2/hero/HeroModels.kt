package com.dota2.hero

import org.jetbrains.exposed.dao.id.UUIDTable
import org.jetbrains.exposed.sql.ResultRow

// Public DTO returned by the API
data class HeroPublic(
    val id: String,
    val name: String,
    val localizedName: String,
    val primaryAttr: String,
    val attackType: String,
    val roles: List<String>,
    val legs: Int,
    val img: String?,
    val icon: String?
)

// Query parameters for filtering heroes
data class HeroQuery(
    val role: String? = null,
    val attr: String? = null,
    val search: String? = null,
    val limit: Int = 30,
    val offset: Int = 0
)

// Table definition (simple model; roles stored as comma-separated string for portability)
object Heroes : UUIDTable(name = "heroes") {
    val name = varchar("name", 80).uniqueIndex()
    val localizedName = varchar("localized_name", 120)
    val primaryAttr = varchar("primary_attr", 8) // str, agi, int, uni
    val attackType = varchar("attack_type", 10) // Melee, Ranged
    val roles = varchar("roles", 200) // comma-separated
    val legs = integer("legs")
    val img = varchar("img", 300).nullable()
    val icon = varchar("icon", 300).nullable()
}

// Mapper from ResultRow to DTO
fun ResultRow.toPublic(): HeroPublic = HeroPublic(
    id = this[Heroes.id].value.toString(),
    name = this[Heroes.name],
    localizedName = this[Heroes.localizedName],
    primaryAttr = this[Heroes.primaryAttr],
    attackType = this[Heroes.attackType],
    roles = this[Heroes.roles].split(",").map { it.trim() }.filter { it.isNotEmpty() },
    legs = this[Heroes.legs],
    img = this[Heroes.img],
    icon = this[Heroes.icon]
)
