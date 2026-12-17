import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

buildscript {
    repositories {
        mavenCentral()
        jcenter()
    }
}

plugins {
    alias(libs.plugins.org.jetbrains.kotlin.jvm)
    alias(libs.plugins.org.jetbrains.kotlin.kapt)
    alias(libs.plugins.org.jlleitschuh.gradle.ktlint)
    id("idea")
    id("maven-publish")
}

group = properties["ARTIFACT_PACKAGE"] as String
version = properties["ARTIFACT_VERSION"] as String

java {
    sourceCompatibility = JavaVersion.VERSION_1_8
    targetCompatibility = JavaVersion.VERSION_1_8
    withJavadocJar()
    withSourcesJar()
}

tasks.withType<KotlinCompile> {
    kotlinOptions.jvmTarget = "1.8"
}

repositories {
    mavenCentral()
    jcenter()
}

dependencies {
    implementation(libs.kotlinx.coroutines.core)

    kapt(libs.moshi.codegen)
    implementation(libs.moshi)
    implementation(libs.shimo)
    implementation(libs.moshi.adapters)

    implementation(libs.retrofit)
    implementation(libs.retrofit.scalars)
    implementation(libs.retrofit.moshi)

    implementation(libs.okhttp)
    implementation(libs.okhttp.logging)
    implementation(libs.okhttp.signpost)
    implementation(libs.signpost.core)

    testImplementation(libs.junit)
}

idea {
    module {
        sourceDirs.addAll(files("build/generated/source/kapt/main", "build/generated/source/kaptKotlin/main"))
        generatedSourceDirs.addAll(files("build/generated/source/kapt/main", "build/generated/source/kaptKotlin/main"))
    }
}

kotlin {
    explicitApi()
}

ktlint {
    version.set("0.45.2")
    debug.set(false)
    verbose.set(true)
    android.set(false)
    outputToConsole.set(true)
    ignoreFailures.set(false)
    enableExperimentalRules.set(true)
    disabledRules.set(setOf("experimental:argument-list-wrapping"))

    filter {
        include("src/**")
    }
}

publishing {
    repositories {
        maven {
            name = "GitHubPackages"
            url = uri("https://maven.pkg.github.com/stilllynnthecloset/kotlr")
            credentials {
                username = (project.findProperty("gpr.user") ?: System.getenv("GITHUB_USERNAME"))?.toString()
                password = (project.findProperty("gpr.key") ?: System.getenv("GITHUB_TOKEN"))?.toString()
            }
        }
    }
    publications {
        create<MavenPublication>("gpr") {
            groupId = properties["ARTIFACT_PACKAGE"] as String
            artifactId = properties["ARTIFACT_NAME"] as String
            version = properties["ARTIFACT_VERSION"] as String

            from(components["java"])
        }
    }
}

tasks.withType<Wrapper> {
    distributionType = Wrapper.DistributionType.ALL
    gradleVersion = "8.0.1"
}
