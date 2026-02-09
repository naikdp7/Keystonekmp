package com.keystone.kmp

import androidx.compose.ui.window.ComposeUIViewController
import com.keystone.featureloginimpl.LoginFeatureEntryDefinationImpl

fun MainViewController() = ComposeUIViewController { App(
    LoginFeatureEntryDefinationImpl()
) }