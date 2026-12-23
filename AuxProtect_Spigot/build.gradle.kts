plugins {
    `java-library`
    `maven-publish`
}

dependencies {
    compileOnly("org.spigotmc:spigot-api:1.21.5-R0.1-SNAPSHOT")

    api(project(":AuxProtect_Core"))
    api(project(":AuxProtect_Spigot_20"))
    api(project(":AuxProtect_Spigot_21"))
    api("dev.kshl:KshLib-Open:1.0")

    // Plugin APIs, provided at runtime by the server.
    compileOnly("com.acrobot.chestshop:chestshop:3.12.2")
    compileOnly("net.coreprotect:coreprotect:22.4")
    compileOnly("com.github.MilkBowl:VaultAPI:1.7") {
        exclude(group = "org.bukkit", module = "bukkit")
    }
    compileOnly("com.github.Zrips:Jobs:4.17.2")
    compileOnly("net.essentialsx:EssentialsX:2.20.1")
    compileOnly("com.palmergames.bukkit.towny:towny:0.101.2.0")
    compileOnly("com.github.Heliosares:AuctionHouseAPI:756e099dff")
    compileOnly("com.olziedev:playerauctions-api:1.27.3")
    compileOnly("su.nightexpress.excellentcrates:crates-api:7.2.0")
    compileOnly("su.nightexpress.nightcore:main:2.16.7")

    // These two were compile-scope in the Maven build, so consumers see them too.
    api("com.github.brcdev-minecraft:shopgui-api:3.0.0")
    api("com.github.Gypopo:EconomyShopGUI-API:1.7.1")

    testImplementation("org.junit.jupiter:junit-jupiter:5.11.4")
    // Gradle 9 no longer provides the JUnit Platform launcher implicitly.
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.11.4")
    // Maven's provided scope is on the test classpath; compileOnly is not.
    testImplementation("org.spigotmc:spigot-api:1.21.5-R0.1-SNAPSHOT")
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
        }
    }
}
