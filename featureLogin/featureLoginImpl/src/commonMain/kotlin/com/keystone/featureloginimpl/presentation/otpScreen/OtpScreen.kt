package com.keystone.featureloginimpl.presentation.otpScreen

import androidx.compose.runtime.Composable
import com.keystone.designsystem.DSButton
import com.keystone.designsystem.DSText

@Composable
fun OtpScreen(onOtpVerified: () -> Unit) {
    DSText("OTP Screen")
    DSButton(onClick = onOtpVerified) {
        DSText("Submit")
    }
}