buildscript {
    repositories {
        mavenCentral()
        jcenter()
    }
}

plugins {
    alias(libs.plugins.org.jetbrains.kotlin.jvm) apply false
    alias(libs.plugins.org.jetbrains.kotlin.kapt) apply false
    alias(libs.plugins.org.jlleitschuh.gradle.ktlint) apply false
}
