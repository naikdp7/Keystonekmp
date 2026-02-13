package com.keystone.networkdefination

import NetworkDefinition
import kotlinx.serialization.json.Json


suspend inline fun <reified T> NetworkDefinition.getTyped(
    path: String,
    query: Map<String, String> = emptyMap(),
    headers: Map<String, String> = emptyMap()
): T = handleResponse(get(path, query, headers))

suspend inline fun <reified T> NetworkDefinition.postTyped(
    path: String,
    body: Any? = null,
    headers: Map<String, String> = emptyMap()
): T = handleResponse(post(path, body, headers))

suspend inline fun <reified T> NetworkDefinition.putTyped(
    path: String,
    body: Any? = null,
    headers: Map<String, String> = emptyMap()
): T = handleResponse(put(path, body, headers))

suspend inline fun <reified T> NetworkDefinition.patchTyped(
    path: String,
    body: Any? = null,
    headers: Map<String, String> = emptyMap()
): T = handleResponse(patch(path, body, headers))

suspend inline fun <reified T> NetworkDefinition.deleteTyped(
    path: String,
    headers: Map<String, String> = emptyMap()
): T = handleResponse(delete(path, headers))

// Shared handler
suspend inline fun <reified T> handleResponse(response: NetworkResponse): T {
    return when (response) {
        is NetworkResponse.Success -> {
            Json.decodeFromString(response.body)
        }
        is NetworkResponse.Error -> {
            throw RuntimeException("API Error ${response.code}: ${response.message}")
        }
    }
}
