package com.dota2.heroes.infra

import com.dota2.heroes.api.HeroPublic
import org.jetbrains.exposed.sql.ResultRow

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
