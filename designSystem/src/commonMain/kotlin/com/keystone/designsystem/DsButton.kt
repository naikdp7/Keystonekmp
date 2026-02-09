package com.keystone.designsystem

import androidx.compose.material3.Button
import androidx.compose.runtime.Composable

@Composable
fun DSButton(onClick: () -> Unit, content: @Composable () -> Unit = {}) {
    Button(onClick = onClick) {
        content.invoke()
    }
}