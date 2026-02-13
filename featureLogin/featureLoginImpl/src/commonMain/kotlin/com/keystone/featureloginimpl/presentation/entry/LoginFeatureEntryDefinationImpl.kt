package com.keystone.featureloginimpl.presentation.entry

import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.keystone.featureloginentryapi.LoginFeatureEntryDefinition
import com.keystone.featureloginimpl.presentation.loginScreen.LoginScreen
import com.keystone.featureloginimpl.presentation.otpScreen.OtpScreen
import org.koin.compose.viewmodel.koinViewModel

class LoginFeatureEntryDefinationImpl : LoginFeatureEntryDefinition {
    @Composable
    override fun LoginEntry(onLoginCompleted: () -> Unit) {
        val loginEntryViewModel: LoginEntryViewModel = koinViewModel()

        val state = loginEntryViewModel.screenState.collectAsStateWithLifecycle().value

        when (state) {
            is LoginFeatureScreenState.LoginScreenState -> {
                LoginScreen {
                    loginEntryViewModel.onEvent(LoginEntryEvent.LoginDetailsEntered())
                }
            }

            is LoginFeatureScreenState.OtpScreenState -> {
                OtpScreen(onOtpVerified = onLoginCompleted)
            }
        }
    }
}