package com.keystone.network


import NetworkDefinition
import com.keystone.networkdefination.NetworkResponse
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.parameter
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText

import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*

class NetworkImpl(
    private val httpClient: HttpClient,
    private val baseUrl: String
) : NetworkDefinition {

    override suspend fun get(
        path: String,
        query: Map<String, String>,
        headers: Map<String, String>
    ): NetworkResponse {
        return execute(
            method = HttpMethod.Get,
            path = path,
            query = query,
            headers = headers
        )
    }

    override suspend fun post(
        path: String,
        body: Any?,
        headers: Map<String, String>
    ): NetworkResponse {
        return execute(
            method = HttpMethod.Post,
            path = path,
            body = body,
            headers = headers
        )
    }

    override suspend fun put(
        path: String,
        body: Any?,
        headers: Map<String, String>
    ): NetworkResponse {
        return execute(
            method = HttpMethod.Put,
            path = path,
            body = body,
            headers = headers
        )
    }

    override suspend fun patch(
        path: String,
        body: Any?,
        headers: Map<String, String>
    ): NetworkResponse {
        return execute(
            method = HttpMethod.Patch,
            path = path,
            body = body,
            headers = headers
        )
    }

    override suspend fun delete(
        path: String,
        headers: Map<String, String>
    ): NetworkResponse {
        return execute(
            method = HttpMethod.Delete,
            path = path,
            headers = headers
        )
    }

    private suspend fun execute(
        method: HttpMethod,
        path: String,
        body: Any? = null,
        query: Map<String, String> = emptyMap(),
        headers: Map<String, String> = emptyMap()
    ): NetworkResponse {
        return try {
            val response: HttpResponse = httpClient.request("$baseUrl$path") {
                this.method = method

                headers.forEach { (k, v) -> header(k, v) }
                query.forEach { (k, v) -> parameter(k, v) }

                if (body != null) {
                    setBody(body)
                }
            }

            val responseBody = response.bodyAsText()

            if (response.status.value in 200..299) {
                NetworkResponse.Success(responseBody)
            } else {
                NetworkResponse.Error(
                    code = response.status.value,
                    message = responseBody
                )
            }

        } catch (e: Exception) {
            NetworkResponse.Error(
                code = -1,
                message = e.message ?: "Unknown error"
            )
        }
    }
}



