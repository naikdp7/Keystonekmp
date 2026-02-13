package com.keystone.featureloginentryapi

import androidx.compose.runtime.Composable

interface LoginFeatureEntryDefinition {
    @Composable
    fun LoginEntry(onLoginCompleted: () -> Unit)
}