package com.keystone.network.di

import NetworkDefinition
import com.keystone.network.HttpClientFactory
import com.keystone.network.NetworkImpl
import org.koin.dsl.module

val networkModule=module{
    single {
        HttpClientFactory().create()
    }

    single<NetworkDefinition> {
        NetworkImpl(
            httpClient = get(),
            baseUrl = "https://jsonplaceholder.typicode.com"
        )
    }
}