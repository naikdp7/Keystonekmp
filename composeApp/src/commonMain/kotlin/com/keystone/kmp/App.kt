package com.keystone.kmp

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.savedstate.serialization.SavedStateConfiguration
import com.keystone.featureloginentryapi.LoginFeatureEntryDefinition
import com.keystone.featureloginentryapi.LoginScreenKey
import kotlinx.serialization.Serializable
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic
import kotlinx.serialization.modules.subclass

@Composable
@Preview
fun App(loginFeatureEntryDefinition: LoginFeatureEntryDefinition) {
    MaterialTheme {
        val backStack = rememberNavBackStack(
            configuration = SavedStateConfiguration {
                serializersModule = SerializersModule {
                    polymorphic(NavKey::class) {
                        subclass(SplashScreenKey::class)
                        subclass(LoginScreenKey::class)
                        subclass(DashboardScreenKey::class)
                    }
                }
            },
            SplashScreenKey
        )
        Box(
            modifier = Modifier
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                when (backStack.last()) {
                    is SplashScreenKey -> Button(onClick = {
                        backStack.add(LoginScreenKey)
                    }) {
                        Text("Splash Screen - Click me!")
                    }

                    is LoginScreenKey -> loginFeatureEntryDefinition.LoginScreen(onLoginClick = {
                        backStack.add(DashboardScreenKey)
                    })

                    is DashboardScreenKey -> Button(onClick = {
                        backStack.add(SplashScreenKey)
                    }) {
                        Text("Dashboard Screen - Click me!")
                    }
                }
            }
        }
    }
}

@Serializable
data object SplashScreenKey : NavKey

@Serializable
data object DashboardScreenKey : NavKey

