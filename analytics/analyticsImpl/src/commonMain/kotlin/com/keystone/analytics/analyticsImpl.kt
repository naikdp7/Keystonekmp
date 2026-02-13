package com.keystone.analytics

import com.keystone.analyticsdefination.Analytics
import com.keystone.loggerdefination.Logger

/**
 * Default analytics implementation.
 *
 * Currently logs events via Logger.
 * Can be replaced by Firebase / Mixpanel / Amplitude implementation
 * at the app layer without changing feature modules.
 */
class AnalyticsImpl(
    private val logger: Logger
) : Analytics {

    override fun trackEvent(
        name: String,
        properties: Map<String, Any?>
    ) {
        logger.d(
            tag = "Analytics",
            message = "Event: $name | properties=$properties"
        )
    }

    override fun trackScreen(
        screenName: String,
        properties: Map<String, Any?>
    ) {
        logger.d(
            tag = "Analytics",
            message = "Screen: $screenName | properties=$properties"
        )
    }

    override fun setUserId(userId: String?) {
        logger.i(
            tag = "Analytics",
            message = "SetUserId: $userId"
        )
    }

    override fun setUserProperty(
        key: String,
        value: String?
    ) {
        logger.d(
            tag = "Analytics",
            message = "UserProperty: $key=$value"
        )
    }
}
