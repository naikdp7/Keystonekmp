package com.keystone.loggerdefination


/**
 * Logging contract used across all feature modules.
 * Features should depend only on this interface.
 */
interface Logger {

    fun d(tag: String, message: String)
    fun i(tag: String, message: String)
    fun w(tag: String, message: String, throwable: Throwable? = null)
    fun e(tag: String, message: String, throwable: Throwable? = null)
}