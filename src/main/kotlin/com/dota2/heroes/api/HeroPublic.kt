package com.dota2.heroes.api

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
