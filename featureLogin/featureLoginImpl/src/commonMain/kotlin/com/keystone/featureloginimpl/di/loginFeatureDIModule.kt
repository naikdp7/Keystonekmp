package com.keystone.featureloginimpl.di

import com.keystone.featureloginentryapi.LoginFeatureEntryDefinition
import com.keystone.featureloginimpl.presentation.entry.LoginEntryViewModel
import com.keystone.featureloginimpl.presentation.entry.LoginFeatureEntryDefinationImpl
import org.koin.dsl.module

val loginFeatureModule = module {
    //Entry Point
    factory<LoginFeatureEntryDefinition> {
        LoginFeatureEntryDefinationImpl()
    }

    //Entry ViewModel
    factory<LoginEntryViewModel> {
        LoginEntryViewModel(get(), get())
    }
}