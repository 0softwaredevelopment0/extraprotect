plugins {
    `java-library`
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:1.20.1-R0.1-SNAPSHOT")
    compileOnly(project(":AuxProtect_Spigot"))

    testImplementation("org.junit.jupiter:junit-jupiter:5.11.4")
    // Gradle 9 no longer provides the JUnit Platform launcher implicitly.
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.11.4")
    testImplementation("io.papermc.paper:paper-api:1.20.1-R0.1-SNAPSHOT")
    testImplementation(project(":AuxProtect_Spigot"))
}
