rootProject.name = "Keystonekmp"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
    }
}

include(":composeApp")
include(":featureLoginEntryApi")
project(":featureLoginEntryApi").projectDir = file("featureLogin/featureLoginEntryApi")
include(":featureLoginImpl")
project(":featureLoginImpl").projectDir = file("featureLogin/featureLoginImpl")
include(":designSystem")
include(":network")
include(":localStorage")
include(":analyticsImpl")
project(":analyticsImpl").projectDir = file("analytics/analyticsImpl")
include(":core")
include(":loggerImpl")
project(":loggerImpl").projectDir = file("logger/loggerImpl")
include(":loggerDefination")
project(":loggerDefination").projectDir = file("logger/loggerDefination")
include(":analyticsDefination")
project(":analyticsDefination").projectDir = file("analytics/analyticsDefination")
