package com.keystone.featureloginimpl.presentation.entry

import androidx.lifecycle.ViewModel
import com.keystone.analyticsdefination.Analytics
import com.keystone.loggerdefination.Logger
import kotlinx.coroutines.flow.MutableStateFlow

class LoginEntryViewModel(val logger: Logger, val analytics: Analytics) : ViewModel() {
    val screenState: MutableStateFlow<LoginFeatureScreenState> =
        MutableStateFlow(LoginFeatureScreenState.LoginScreenState())

    private fun onLoginDetailsEntered() {
        logger.d("", "Login details entered, navigating to OTP screen.")
        analytics.trackEvent("LoginDetailsEntered", emptyMap())
        screenState.value = LoginFeatureScreenState.OtpScreenState()
    }

    fun onEvent(event: LoginEntryEvent) {
        when (event) {
            is LoginEntryEvent.LoginDetailsEntered -> onLoginDetailsEntered()
        }
    }
}