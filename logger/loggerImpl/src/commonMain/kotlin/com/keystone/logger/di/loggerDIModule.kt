package com.keystone.logger.di

import com.keystone.logger.LoggerImpl
import com.keystone.loggerdefination.Logger
import org.koin.dsl.module

val loggerModule = module {
    single<Logger> {
        LoggerImpl()
    }
}