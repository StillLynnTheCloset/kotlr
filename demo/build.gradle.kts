import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    alias(libs.plugins.org.jetbrains.kotlin.jvm)
    alias(libs.plugins.org.jetbrains.kotlin.kapt)
    alias(libs.plugins.org.jlleitschuh.gradle.ktlint)
}

buildscript {
    repositories {
        mavenCentral()
        jcenter()
    }
}

group = properties["ARTIFACT_PACKAGE"] as String
version = properties["ARTIFACT_VERSION"] as String

java {
    sourceCompatibility = JavaVersion.VERSION_1_8
    targetCompatibility = JavaVersion.VERSION_1_8
}

tasks.withType<KotlinCompile> {
    kotlinOptions.jvmTarget = "1.8"
}

repositories {
    mavenCentral()
    jcenter()
}

dependencies {
    implementation(project(":lib"))

    implementation(libs.kotlin.stdlib)
    implementation(libs.kotlinx.coroutines.core)

    kapt(libs.moshi.codegen)
    implementation(libs.moshi)
}

ktlint {
    version.set("0.42.1")
    debug.set(false)
    verbose.set(true)
    android.set(false)
    outputToConsole.set(true)
    ignoreFailures.set(false)
    enableExperimentalRules.set(true)
    disabledRules.set(
        setOf(
            "experimental:argument-list-wrapping"
        )
    )

    filter {
        include("src/**")
    }
}

tasks.withType<Wrapper> {
    distributionType = Wrapper.DistributionType.ALL
    gradleVersion = "6.8.2"
}
