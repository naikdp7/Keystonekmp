package com.keystone.networkdefination

import kotlinx.serialization.Serializable

@Serializable
sealed class NetworkResponse {
    data class Success(val body: String) : NetworkResponse()
    data class Error(val code: Int, val message: String) : NetworkResponse()
}