package com.keystone.featureloginimpl

import androidx.compose.runtime.Composable
import com.keystone.featureloginentryapi.LoginFeatureEntryDefinition

class LoginFeatureEntryDefinationImpl: LoginFeatureEntryDefinition() {
    @Composable
    override fun LoginScreen(onLoginClick: () -> Unit) {
        LoginButton {
                onLoginClick()
        }
    }
}