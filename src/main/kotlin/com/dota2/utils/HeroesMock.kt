package com.dota2.utils

import com.dota2.heroes.domain.HeroMode

val heroRoles = listOf(
    "Carry",
    "Support",
    "Nuker",
    "Disabler",
    "Jungler",
    "Durable",
    "Escape",
    "Pusher",
    "Initiator"
)

fun heroesList(): List<HeroMode> = listOf(
    HeroMode(
        name = "antimage",
        localizedName = "Anti-Mage",
        primaryAttr = "agi",
        attackType = "Melee",
        roles = listOf("Carry", "Escape", "Nuker"),
        legs = 2,
        img = "/apps/dota2/images/dota_react/heroes/antimage.png",
        icon = null
    ),
    HeroMode(
        name = "axe",
        localizedName = "Axe",
        primaryAttr = "str",
        attackType = "Melee",
        roles = listOf("Initiator", "Durable", "Disabler", "Jungler"),
        legs = 2,
        img = "/apps/dota2/images/dota_react/heroes/axe.png",
        icon = null
    ),
    HeroMode(
        name = "bane",
        localizedName = "Bane",
        primaryAttr = "int",
        attackType = "Ranged",
        roles = listOf("Support", "Disabler", "Nuker", "Durable"),
        legs = 4,
        img = "/apps/dota2/images/dota_react/heroes/bane.png",
        icon = null
    ),
    HeroMode(
        name = "bloodseeker",
        localizedName = "Bloodseeker",
        primaryAttr = "agi",
        attackType = "Melee",
        roles = listOf("Carry", "Disabler", "Nuker", "Initiator"),
        legs = 2,
        img = "/apps/dota2/images/dota_react/heroes/bloodseeker.png",
        icon = null,
    ),
    HeroMode(
        "crystal_maiden",
        "Crystal Maiden",
        "int",
        "Ranged",
        listOf("Support", "Disabler", "Nuker"),
        2,
        "/apps/dota2/images/dota_react/heroes/crystal_maiden.png",
        null
    ),
    HeroMode(
        name = "drow_ranger",
        localizedName = "Drow Ranger",
        primaryAttr = "agi",
        attackType = "Ranged",
        roles = listOf("Carry", "Disabler", "Pusher"),
        legs = 2,
        img = "/apps/dota2/images/dota_react/heroes/drow_ranger.png",
        icon = null
    ),
    HeroMode(
        name = "earthshaker",
        localizedName = "Earthshaker",
        primaryAttr = "str",
        attackType = "Melee",
        roles = listOf("Support", "Initiator", "Disabler", "Nuker"),
        legs = 2,
        img = "/apps/dota2/images/dota_react/heroes/earthshaker.png",
        icon = null
    ),
    HeroMode(
        name = "juggernaut",
        localizedName = "Juggernaut",
        primaryAttr = "agi",
        attackType = "Melee",
        roles = listOf("Carry", "Pusher", "Escape"),
        legs = 2,
        img = "/apps/dota2/images/dota_react/heroes/juggernaut.png",
        icon = null
    ),
    HeroMode(
        name = "lina",
        localizedName = "Lina",
        primaryAttr = "int",
        attackType = "Ranged",
        roles = listOf("Support", "Carry", "Nuker", "Disabler"),
        legs = 2,
        img = "/apps/dota2/images/dota_react/heroes/lina.png",
        icon = null
    ),
    HeroMode(
        name = "lion",
        localizedName = "Lion",
        primaryAttr = "int",
        attackType = "Ranged",
        roles = listOf("Support", "Disabler", "Nuker", "Initiator"),
        legs = 2,
        img = "/apps/dota2/images/dota_react/heroes/lion.png",
        icon = null
    ),
    HeroMode(
        name = "phantom_assassin",
        localizedName = "Phantom Assassin",
        primaryAttr = "agi",
        attackType = "Melee",
        roles = listOf("Carry", "Escape"),
        legs = 2,
        img = "/apps/dota2/images/dota_react/heroes/phantom_assassin.png",
        icon = null
    ),
    HeroMode(
        name = "pudge",
        localizedName = "Pudge",
        primaryAttr = "str",
        attackType = "Melee",
        roles = listOf("Disabler", "Initiator", "Durable", "Nuker"),
        legs = 3,
        img = "/apps/dota2/images/dota_react/heroes/pudge.png",
        icon = null
    ),
    HeroMode(
        name = "invoker",
        localizedName = "Invoker",
        primaryAttr = "int",
        attackType = "Ranged",
        roles = listOf("Carry", "Nuker", "Disabler", "Escape", "Pusher"),
        legs = 2,
        img = "/apps/dota2/images/dota_react/heroes/invoker.png",
        icon = null
    ),
    HeroMode(
        name = "sniper",
        localizedName = "Sniper",
        primaryAttr = "agi",
        attackType = "Ranged",
        roles = listOf("Carry", "Nuker"),
        legs = 2,
        img = "/apps/dota2/images/dota_react/heroes/sniper.png",
        icon = null
    ),
    HeroMode(
        name = "storm_spirit",
        localizedName = "Storm Spirit",
        primaryAttr = "int",
        attackType = "Ranged",
        roles = listOf("Carry", "Escape", "Nuker", "Initiator", "Disabler"),
        legs = 2,
        img = "/apps/dota2/images/dota_react/heroes/storm_spirit.png",
        icon = null
    )
)