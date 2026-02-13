package com.keystone.featureloginimpl.presentation.entry

sealed class LoginEntryEvent {
        class LoginDetailsEntered : LoginEntryEvent()
}