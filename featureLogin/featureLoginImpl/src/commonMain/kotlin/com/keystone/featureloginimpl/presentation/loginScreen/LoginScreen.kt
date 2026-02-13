package com.keystone.featureloginimpl.presentation.loginScreen

import androidx.compose.runtime.Composable
import com.keystone.designsystem.DSButton
import com.keystone.designsystem.DSText

@Composable
fun LoginScreen(onDetailsEntered: () -> Unit) {
    DSText("Login Screen")
    DSButton(onClick = onDetailsEntered) {
        DSText("Submit")
    }
}