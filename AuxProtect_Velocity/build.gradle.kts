import org.apache.tools.ant.filters.ReplaceTokens

plugins {
    `java-library`
    `maven-publish`
}

val velocityApiVersion = "3.3.0-SNAPSHOT"
// Resolved at configuration time: reading project state inside a task action is deprecated.
val projectVersion = project.version.toString()

dependencies {
    api(project(":AuxProtect_Core"))

    compileOnly("com.velocitypowered:velocity-api:$velocityApiVersion")
    // Generates velocity-plugin.json from the @Plugin annotation.
    annotationProcessor("com.velocitypowered:velocity-api:$velocityApiVersion")
}

// Replaces Maven's templating-maven-plugin: the version has to be present as a string literal in
// the @Plugin annotation, so AuxProtectVersion.java is generated from the java-templates tree.
val generateVersionSource = tasks.register<Sync>("generateVersionSource") {
    from(layout.projectDirectory.dir("src/main/java-templates"))
    into(layout.buildDirectory.dir("generated/sources/java-templates/main/java"))
    filter(
        mapOf(
            "tokens" to mapOf("project.version" to projectVersion),
            "beginToken" to "\${",
            "endToken" to "}",
        ),
        ReplaceTokens::class.java,
    )
}

sourceSets["main"].java.srcDir(generateVersionSource)

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
        }
    }
}
