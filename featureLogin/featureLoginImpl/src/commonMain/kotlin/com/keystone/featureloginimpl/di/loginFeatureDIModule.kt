package com.keystone.featureloginimpl.di

import com.keystone.featureloginentryapi.LoginFeatureEntryDefinition
import com.keystone.featureloginimpl.LoginFeatureEntryDefinationImpl
import org.koin.dsl.module

val loginFeatureModule = module {
    factory<LoginFeatureEntryDefinition> {
        LoginFeatureEntryDefinationImpl()
    }
}