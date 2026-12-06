import io.spring.gradle.dependencymanagement.dsl.DependencyManagementExtension

plugins {
    `maven-publish`
}

configure<DependencyManagementExtension> {
    generatedPomCustomization {
        enabled(false)
    }
}

publishing {
    publications {
        create<MavenPublication>("courseEvents") {
            from(components["java"])
            artifactId = "courses-integration-events"
            version = "0.1.0"
            pom {
                name.set("Educational Platform course integration events")
                description.set("Course event contracts shared with other components.")
            }
        }
    }
    repositories {
        maven {
            name = "contractReleases"
            url = layout.buildDirectory.dir("contract-releases").get().asFile.toURI()
        }
    }
}
