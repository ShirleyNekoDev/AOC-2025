plugins {
    kotlin("jvm") version "2.3.0-RC"
    idea
}

dependencies {
    implementation(kotlin("stdlib"))

    testImplementation(platform("org.junit:junit-bom:6.0.1"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testImplementation(kotlin("test"))
}

tasks {
    wrapper {
        gradleVersion = "9.2.1"
    }
    kotlin {
        jvmToolchain(25)
    }
    test {
        jvmArgs = listOf("-ea")
        enableAssertions = true
        testLogging {
            showStandardStreams = true
        }
        useJUnitPlatform()
    }
}

idea {
    module {
        isDownloadJavadoc = true
        isDownloadSources = true
    }
}
