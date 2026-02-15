import java.time.temporal.ChronoUnit

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "0.8.0"
    id("com.gradleup.nmcp.settings") version "1.4.4"
}

rootProject.name = "jfstore"

nmcpSettings {
    centralPortal {
        username = System.getenv("MAVEN_CENTRAL_JFSTORE_USERNAME")
        password = System.getenv("MAVEN_CENTRAL_JFSTORE_PASSWORD")

        // optional: configure the name of your publication in the portal UI
        publicationName = "JSON FileSystem Store"

        // optional: increase the validation timeout to 30 minutes
        validationTimeout = java.time.Duration.of(30, ChronoUnit.MINUTES)

        // optional: disable waiting for publishing
        publishingTimeout = java.time.Duration.ZERO

        // optional: send publications serially instead of in parallel (might be slower)
        uploadSnapshotsParallelism.set(1)
    }
}
