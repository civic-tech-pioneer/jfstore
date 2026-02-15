plugins {
    kotlin("jvm") version "2.2.21"
    kotlin("plugin.serialization") version "2.2.21"

    id("org.jetbrains.dokka") version "2.1.0"
    id("com.vanniktech.maven.publish") version "0.36.0"
}

group = "io.github.mboogerd"
version = "0.0.1"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))

    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json-jvm:1.9.0")
}

kotlin {
    jvmToolchain(21)
}

tasks.test {
    useJUnitPlatform()
}

dokka {
    moduleName.set("JSON FileSystem Store")
    dokkaPublications.html {
        suppressInheritedMembers.set(true)
        failOnWarning.set(true)
    }
}

val javadocJar by tasks.registering(Jar::class) {
    dependsOn(dokka)
    archiveClassifier.set("javadoc")
    from(dokka.dokkaPublications.getByName("html").outputDirectory)
}

mavenPublishing {
    publishToMavenCentral()

    signAllPublications()

    coordinates(group.toString(), project.name, version.toString())

    pom {
        name.set("JSON FileSystem Store")
        description.set("A naive JSON Filesystem datastore")
        inceptionYear.set("2026")
        url.set("https://github.com/civic-tech-pioneer/jfstore/")

        licenses {
            license {
                name.set("The Apache License, Version 2.0")
                url.set("http://www.apache.org/licenses/LICENSE-2.0.txt")
                distribution.set("http://www.apache.org/licenses/LICENSE-2.0.txt")
            }
        }
        developers {
            developer {
                id.set("mboogerd")
                name.set("Merlijn Boogerd")
                url.set("https://github.com/mboogerd/")
            }
        }
        scm {
            url.set("https://github.com/civic-tech-pioneer/jfstore")
            connection.set("scm:git:ssh://github.com/civic-tech-pioneer/jfstore.git")
            developerConnection.set("scm:git:ssh://github.com/civic-tech-pioneer/jfstore.git")
        }
    }
}
