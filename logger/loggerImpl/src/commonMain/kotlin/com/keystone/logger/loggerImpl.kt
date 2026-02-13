package com.keystone.logger

import com.keystone.loggerdefination.Logger

class LoggerImpl(private val isDebug: Boolean = true) : Logger {
    override fun d(tag: String, message: String) {
        if(isDebug)
        println("DEBUG: [$tag] $message")
    }

    override fun i(tag: String, message: String) {
        println("INFO: [$tag] $message")
    }

    override fun w(tag: String, message: String, throwable: Throwable?) {
        println("WARN: [$tag] $message")
        throwable?.printStackTrace()
    }

    override fun e(tag: String, message: String, throwable: Throwable?) {
        println("ERROR: [$tag] $message")
        throwable?.printStackTrace()
    }
}