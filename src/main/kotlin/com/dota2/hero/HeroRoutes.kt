package com.dota2.hero

import com.dota2.utils.heroRoles
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import io.ktor.server.routing.route

// HTTP routes for heroes
class HeroRoutes (
    private val repo: HeroRepository
) {

    //private val repo: HeroRepository by inject(HeroRepository::class.java)
    //private val repo by inject(HeroRepository::class.java)

    fun install(parent: Route) = with(parent) {
        route("/heroes") {
            // List heroes with filters and pagination
            get {
                val role = call.request.queryParameters["role"]
                val attr = call.request.queryParameters["attr"]
                val search = call.request.queryParameters["search"]
                val limit = call.request.queryParameters["limit"]?.toIntOrNull() ?: 30
                val offset = call.request.queryParameters["offset"]?.toIntOrNull() ?: 0
                val query = HeroQuery(
                    role = role,
                    attr = attr,
                    search = search,
                    limit = limit,
                    offset = offset
                )
                val rows = repo.list(query)
                val total = repo.count(query)
                val items = rows.map { it.toPublic() }
                call.respond(
                    mapOf(
                        "items" to items,
                        "limit" to limit,
                        "offset" to offset,
                        "total" to total
                    )
                )
            }
            // Get hero by ID
            get("/{id}") {
                val id = call.parameters["id"]
                    ?: return@get call.respond(mapOf("error" to "Missing id"))

                val row = repo.byId(id)
                    ?: return@get call.respond(mapOf("error" to "Not found"))

                call.respond(row.toPublic())
            }
            // Roles catalog
            get("/meta/roles") {
                call.respond(mapOf("roles" to heroRoles))
            }
        }
    }
}
