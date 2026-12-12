plugins {
    `java-library`
    `maven-publish`
}

dependencies {
    api("org.json:json:20240303")
    api("org.yaml:snakeyaml:2.3")
    api("jakarta.annotation:jakarta.annotation-api:3.0.0")
    api("org.xerial:sqlite-jdbc:3.46.0.0")
    api("dev.kshl:KshLib:2.0")

    testImplementation("junit:junit:4.13.2")
    testImplementation("ch.vorburger.mariaDB4j:mariaDB4j:3.3.1")
}

// The tests read config.yml and lang/*.yml from the classpath; Maven wired this directory in as a
// test resource, so the files are copied unfiltered, exactly as before.
sourceSets["test"].resources.srcDir("../AuxProtect_Package/src/main/resources")

tasks.test {
    // SQLManager keeps static registries, so every test class gets its own JVM.
    useJUnit()
    forkEvery = 1

    // Surefire's default includes are Test*.java / *Test.java; Gradle's defaults would skip the
    // Test*-prefixed classes. TestPlugin is a helper, not a test class.
    include("**/Test*.class")
    exclude("**/TestPlugin.class")
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
        }
    }
}
