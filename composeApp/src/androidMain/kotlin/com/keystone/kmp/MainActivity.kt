package com.keystone.kmp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.keystone.analytics.di.analyticsModule
import com.keystone.featureloginimpl.di.loginFeatureModule
import com.keystone.logger.di.loggerModule
import com.keystone.network.di.networkModule
import org.koin.core.context.startKoin

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        startKoin {
            modules(
                listOf(
                    loginFeatureModule,
                    loggerModule,
                    analyticsModule,
                    networkModule,
                )
            )
        }
        setContent {
            App(

            )
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}