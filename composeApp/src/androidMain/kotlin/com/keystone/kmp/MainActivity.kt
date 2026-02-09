package com.keystone.kmp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.keystone.featureloginimpl.LoginFeatureEntryDefinationImpl

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            App(
                LoginFeatureEntryDefinationImpl()
            )
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App(LoginFeatureEntryDefinationImpl())
}