package com.dota2.hero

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