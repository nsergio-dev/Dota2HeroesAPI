package com.dota2.heroes.infra

// Query parameters for filtering heroes
data class HeroQuery(
    val role: String? = null,
    val attr: String? = null,
    val search: String? = null,
    val limit: Int?,
    val offset: Int = 0
)