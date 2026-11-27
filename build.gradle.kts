plugins {
    java
    application
    id("org.cyclonedx.bom") version "3.5.1"
}

version = "0.1.0"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

dependencyLocking {
    lockAllConfigurations()
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("com.google.protobuf:protobuf-java:4.36.0")
}

application {
    mainClass.set("TestProtobuf")
}

tasks.register("bom") {
    group = "verification"
    description = "Generate CycloneDX SBOM"

    dependsOn("cyclonedxBom")

    doLast {
        copy {
            from("build/reports/cyclonedx/bom.json")
            into(projectDir)
            rename { "bom.json" }
        }
    }
}
