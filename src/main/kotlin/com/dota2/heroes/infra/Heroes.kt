package com.dota2.heroes.infra

import org.jetbrains.exposed.dao.id.UUIDTable

object Heroes : UUIDTable(name = "heroes") {
    val name = varchar("name", 80).uniqueIndex()
    val localizedName = varchar("localized_name", 120)
    val primaryAttr = varchar("primary_attr", 8)
    val attackType = varchar("attack_type", 16)
    val roles = varchar("roles", 200)
    val legs = integer("legs")
    val img = varchar("img", 400).nullable()
    val icon = varchar("icon", 400).nullable()
}
