package com.dota2.heroes.api.mapers

import io.ktor.http.HttpStatusCode
import io.ktor.server.application.*
import io.ktor.server.response.*

private const val API_NAME = "Dota2HeroesAPI"

suspend fun ApplicationCall.onSuccess(body: Any?): Unit =
    respond(
        HttpStatusCode.OK,
        mapOf(
            "api_name" to API_NAME,
            "response" to body,
            "error" to null,
            "status" to HttpStatusCode.OK.value
        )
    )

suspend fun ApplicationCall.onCreatedSuccess(body: Any?): Unit =
    respond(
        HttpStatusCode.Created,
        mapOf(
            "api_name" to API_NAME,
            "response" to body,
            "error" to null,
            "status" to HttpStatusCode.Created.value
        )
    )

suspend fun ApplicationCall.onBadRequest(message: String, code: Int = 4000): Unit =
    respond(
        HttpStatusCode.BadRequest,
        mapOf(
            "api_name" to API_NAME,
            "response" to null,
            "error" to mapOf("message" to message, "code" to code),
            "status" to HttpStatusCode.BadRequest.value
        )
    )

suspend fun ApplicationCall.onNotFound(message: String = "Not found", code: Int = 440): Unit =
    respond(
        HttpStatusCode.NotFound,
        mapOf(
            "api_name" to API_NAME,
            "response" to null,
            "error" to mapOf("message" to message, "code" to code),
            "status" to HttpStatusCode.NotFound.value
        )
    )

suspend fun ApplicationCall.onFail(
    status: HttpStatusCode = HttpStatusCode.InternalServerError,
    message: String = "Internal error",
    code: Int = 5000
): Unit =
    respond(
        status,
        mapOf(
            "api_name" to API_NAME,
            "response" to null,
            "error" to mapOf("message" to message, "code" to code),
            "status" to status.value
        )
    )