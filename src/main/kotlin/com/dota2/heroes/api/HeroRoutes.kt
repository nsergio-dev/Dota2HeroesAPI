package com.dota2.heroes.api

import com.dota2.heroes.api.mapers.onBadRequest
import com.dota2.heroes.api.mapers.onNotFound
import com.dota2.heroes.api.mapers.onSuccess
import com.dota2.heroes.domain.HeroRepository
import com.dota2.heroes.infra.HeroQuery
import com.dota2.heroes.infra.toPublic
import com.dota2.utils.heroRoles
import io.ktor.http.HttpStatusCode
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import io.ktor.server.routing.route

// HTTP routes for heroes
class HeroRoutes(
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
                val limitParam = call.request.queryParameters["limit"]?.toIntOrNull()
                val offset = call.request.queryParameters["offset"]?.toIntOrNull() ?: 0
                val limit = if (limitParam == null || limitParam == 0) null else limitParam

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

                call.onSuccess(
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
                    ?: return@get call.onBadRequest("Missing id")

                val row = repo.byId(id)
                    ?: return@get call.onNotFound()

                call.onSuccess(row.toPublic())
            }
            // Roles catalog
            get("/meta/roles") {
                call.onSuccess(mapOf("roles" to heroRoles))
            }

            get("/name/{name}") {
                val nameParam = call.parameters["name"]
                    ?: return@get call.onBadRequest("Missing name")

                val hero = repo.getByName(nameParam)?.toPublic()
                    ?: return@get call.onNotFound("Hero not found")

                call.onSuccess(hero)
            }
        }

    }
}
