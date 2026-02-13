package com.keystone.analyticsdefination

/**
 * Analytics contract used across all feature modules.
 * Features should depend only on this interface.
 */
interface Analytics {

    /**
     * Track a generic event
     */
    fun trackEvent(
        name: String,
        properties: Map<String, Any?> = emptyMap()
    )

    /**
     * Track a screen view
     */
    fun trackScreen(
        screenName: String,
        properties: Map<String, Any?> = emptyMap()
    )

    /**
     * Set user identifier
     */
    fun setUserId(userId: String?)

    /**
     * Set global user properties
     */
    fun setUserProperty(
        key: String,
        value: String?
    )
}
