import org.apache.tools.ant.filters.ReplaceTokens

plugins {
    `java-library`
    id("com.gradleup.shadow") version "9.6.1"
}

// Resolved at configuration time: reading project state inside a task action is deprecated.
val projectVersion = project.version.toString()

dependencies {
    implementation(project(":AuxProtect_Core"))
    implementation(project(":AuxProtect_Spigot"))
    implementation(project(":AuxProtect_Folia"))
    implementation(project(":AuxProtect_Velocity"))
}

// plugin.yml carries ${revision}; the shaded jar is the only artifact produced.
tasks.processResources {
    filesMatching("plugin.yml") {
        filter(
            mapOf(
                "tokens" to mapOf("revision" to projectVersion),
                "beginToken" to "\${",
                "endToken" to "}",
            ),
            ReplaceTokens::class.java,
        )
    }
}

tasks.jar {
    enabled = false
}

tasks.shadowJar {
    archiveBaseName.set("AuxProtect")
    archiveClassifier.set("")
    archiveVersion.set(projectVersion)

    relocate("dev.kshl.kshlib", "dev.kshl.auxprotect.kshlib")
    relocate("org.yaml.snakeyaml", "dev.kshl.auxprotect.snakeyaml")

    dependencies {
        include(dependency("dev.heliosares:.*"))
        include(dependency("org.json:json"))
        include(dependency("org.yaml:snakeyaml"))
        include(dependency("dev.kshl:KshLib"))
    }
}

// Replaces the Ant hook that ran deploy.bat during `package`. Deploying is now explicit.
tasks.register<Exec>("deployLocal") {
    group = "deployment"
    description = "Deploys the shaded jar with a local deploy.bat (only when the file exists)."
    dependsOn(tasks.shadowJar)

    onlyIf {
        System.getProperty("os.name").lowercase().contains("windows") &&
            layout.projectDirectory.file("deploy.bat").asFile.exists()
    }

    workingDir = projectDir
    commandLine("cmd.exe", "/c", "deploy.bat", "AuxProtect", projectVersion)
}
