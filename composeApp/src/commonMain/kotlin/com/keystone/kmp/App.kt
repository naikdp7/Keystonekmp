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
import com.keystone.designsystem.DSButton
import com.keystone.designsystem.DSText
import com.keystone.featureloginentryapi.LoginFeatureEntryDefinition
import com.keystone.featureloginentryapi.LoginScreenKey
import kotlinx.serialization.Serializable
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic
import kotlinx.serialization.modules.subclass
import org.koin.compose.getKoin

@Composable
@Preview
fun App() {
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
                    is SplashScreenKey -> DSButton(onClick = {
                        backStack.add(LoginScreenKey)
                    }) {
                        DSText("Splash Screen - Click me!")
                    }

                    is LoginScreenKey -> getKoin().get<LoginFeatureEntryDefinition>().LoginScreen(onLoginClick = {
                        backStack.add(DashboardScreenKey)
                    })

                    is DashboardScreenKey -> DSButton(onClick = {
                        backStack.add(SplashScreenKey)
                    }) {
                        DSText("Dashboard Screen - Click me!")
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

