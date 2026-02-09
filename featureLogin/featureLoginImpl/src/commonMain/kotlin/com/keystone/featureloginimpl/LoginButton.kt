package com.keystone.featureloginimpl

import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.material3.Text

@Composable
fun LoginButton(onLoginClick: () -> Unit) {
    Button(onClick = {
        onLoginClick()
        println("Login Screen Clicked")
    }) {
        Text("Login Screen - Click me!")
    }
}