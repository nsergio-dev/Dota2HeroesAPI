package com.dota2.heroes.domain

data class HeroMode(
    val name: String,
    val localizedName: String,
    val primaryAttr: String,
    val attackType: String,
    val roles: List<String>,
    val legs: Int,
    val img: String? = null,
    val icon: String? = null
)