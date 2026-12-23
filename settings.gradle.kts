pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        mavenCentral()

        // PaperMC (Paper API, Velocity API)
        maven("https://repo.papermc.io/repository/maven-public/") { name = "papermc" }

        // Spigot API snapshots
        maven("https://hub.spigotmc.org/nexus/content/repositories/snapshots/") { name = "spigot-repo" }

        // JitPack (VaultAPI, ShopGUI, EconomyShopGUI, Jobs, AuctionHouseAPI)
        maven("https://jitpack.io") { name = "jitpack" }

        // KshLib
        maven("https://maven.atownyserver.com/") { name = "kshl-repo" }

        // WorldEdit/WorldGuard snapshots, pulled in transitively by the Jobs API.
        // Maven reads repositories from the dependency POM, Gradle does not.
        maven("https://maven.enginehub.org/repo/") { name = "enginehub" }

        // Plugin APIs
        maven("https://repo.minebench.de/") { name = "chestshop-repo" }
        maven("https://maven.playpro.com") { name = "playpro-repo" }
        maven("https://repo.essentialsx.net/releases/") { name = "essentials-repo" }
        maven("https://repo.glaremasters.me/repository/towny/") { name = "glaremasters" }
        maven("https://repo.olziedev.com/") { name = "olzie-repo" }
        maven("https://repo.nightexpressdev.com/releases") { name = "nightexpress-releases" }
    }
}

rootProject.name = "AuxProtect"

include(
    "AuxProtect_Core",
    "AuxProtect_Spigot_20",
    "AuxProtect_Spigot_21",
    "AuxProtect_Spigot",
    "AuxProtect_Folia",
    "AuxProtect_Velocity",
    "AuxProtect_Package",
)

// The directories keep their historical names; the project names match the Maven artifact ids.
project(":AuxProtect_Spigot_20").projectDir = file("AuxProtect_Spigot_1.20")
project(":AuxProtect_Spigot_21").projectDir = file("AuxProtect_Spigot_1.21")

// Mirrors the Maven `include-auxprotect-private` profile: the module lives in a private checkout.
if (providers.gradleProperty("includeAuxProtectPrivate").isPresent) {
    include("AuxProtect_PrivateModule")
}
