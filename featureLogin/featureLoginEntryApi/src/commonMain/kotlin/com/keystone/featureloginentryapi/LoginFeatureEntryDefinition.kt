package com.keystone.featureloginentryapi

import androidx.compose.runtime.Composable

abstract class LoginFeatureEntryDefinition {
    @Composable
    abstract fun LoginScreen(onLoginClick: () -> Unit)
}