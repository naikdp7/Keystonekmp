package com.keystone.featureloginimpl

import androidx.compose.runtime.Composable
import com.keystone.designsystem.DSButton
import com.keystone.designsystem.DSText

@Composable
fun LoginButton(onLoginClick: () -> Unit) {
    DSButton(onClick = {
        onLoginClick()
        println("Login Screen Clicked")
    }) {
        DSText("Login Screen - Click me!")
    }
}