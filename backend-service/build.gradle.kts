plugins {
    id("java")
    id("org.springframework.boot") version "3.3.2"
}

group = "com.feature.flag"
description = "backend-service"
version = property("backend.service.version") as String
val springBootVersion = project.property("springBoot.version") as String
val lombokVersion = project.property("lombok.version") as String
val springDocVersion = project.property("springdoc.version") as String

val openFeatureSdkVersion = property("openFeatureSdk.version") as String
val openFeatureFlagdProvider = project.property("openFeatureFlagdProvider.version") as String


repositories {
    mavenCentral()
}

dependencies {
    implementation(platform("org.springframework.boot:spring-boot-dependencies:${springBootVersion}"))
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    implementation("org.springframework.boot:spring-boot-starter-actuator")
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:${springDocVersion}")

    implementation("dev.openfeature:sdk:${openFeatureSdkVersion}")
    implementation("dev.openfeature.contrib.providers:flagd:${openFeatureFlagdProvider}")


    implementation("org.projectlombok:lombok:${lombokVersion}")
    annotationProcessor("org.projectlombok:lombok:${lombokVersion}")
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
}

tasks.test {
    useJUnitPlatform()
}
