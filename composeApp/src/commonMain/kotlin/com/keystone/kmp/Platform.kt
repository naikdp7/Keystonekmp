package com.keystone.kmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform