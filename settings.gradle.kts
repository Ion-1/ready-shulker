pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()
		maven("https://maven.fabricmc.net/") { name = "Fabric" }
        maven("https://maven.kikugie.dev/releases") { name = "KikuGie Releases" }
        maven("https://maven.kikugie.dev/snapshots") { name = "KikuGie Snapshots" }
    }
}

plugins {
    id("dev.kikugie.stonecutter") version "0.10"
    id("dev.kikugie.loom-back-compat") version "0.4.3"
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
    id("me.modmuss50.mod-publish-plugin") version "2.2.1"
}

stonecutter {
	create(rootProject) {
        // See https://stonecutter.kikugie.dev/wiki/start/#choosing-minecraft-versions
        versions("26.1", "26.2", "26.3", "26.4")
        vcsVersion = "26.4"
    }
}

rootProject.name = "Ready Shulker"