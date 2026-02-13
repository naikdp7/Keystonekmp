package com.keystone.analytics.di

import com.keystone.analytics.AnalyticsImpl
import com.keystone.analyticsdefination.Analytics
import org.koin.dsl.module

val analyticsModule = module {
    single<Analytics> { AnalyticsImpl(get()) }
}