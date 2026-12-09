pluginManagement {
    repositories {
        maven("https://maven.fabricmc.net/")
        maven("https://maven.minecraftforge.net/")
        maven("https://maven.neoforged.net/releases/")
        maven("https://maven.kikugie.dev/releases")
        maven("https://maven.kikugie.dev/snapshots")
        gradlePluginPortal()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0" // https://plugins.gradle.org/plugin/org.gradle.toolchains.foojay-resolver-convention
    id("dev.kikugie.stonecutter") version "0.9.+" // https://stonecutter.kikugie.dev/
}

val versions = listOf(
    "1.20.1", // most popular version for us atm... why?
//    "1.20.4", // basically unused.
    "1.21.1", // makes sense, Aeronautics.
    "1.21.4", // still decently high, it's below 26.1.
    "1.21.5", // somehow still makes the cut. below 1.21.8.
    "1.21.8", // below 1.21.4
    "1.21.10", // this guy's below 1.21.5.
    "1.21.11", // right below 1.20.1, apparently.
    "26.1.2", // and just below 26.2
    "26.2", // and below 26.3
    "26.3", // still pretty high
    "26.4"
)

stonecutter {
    centralScript = "build.gradle.kts"
    kotlinController = true

    create(rootProject) {
        versions(versions)
        vcsVersion = "1.20.1"

        branch("common")
        branch("fabric")
        branch("forge") {
            versions(versions.filter { stonecutter.eval(it, "<=1.20.1") })
        }
        branch("neoforge") {
            versions(versions.filter { stonecutter.eval(it, ">=1.20.4") && stonecutter.eval(it, "<26.4") })
        }
    }
}

includeBuild("build-logic")

rootProject.name = "TalkBalloons"
