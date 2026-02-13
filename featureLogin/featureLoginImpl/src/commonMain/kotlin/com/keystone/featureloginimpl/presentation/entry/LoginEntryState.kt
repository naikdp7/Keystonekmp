package com.keystone.featureloginimpl.presentation.entry

sealed class LoginFeatureScreenState {
    class LoginScreenState : LoginFeatureScreenState()
    class OtpScreenState : LoginFeatureScreenState()
}