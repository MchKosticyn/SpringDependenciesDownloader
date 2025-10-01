plugins {
    java
    id("java")
    id("org.springframework.boot") version "3.5.5"
    id("io.spring.dependency-management") version "1.1.7"
}

repositories {
    mavenCentral()
}

val starterTestToCopy by configurations.creating

val securityTestToCopy by configurations.creating

val jpaDepsToCopy by configurations.creating

val validationDepsToCopy by configurations.creating

val testcontainersDepsToCopy by configurations.creating

val kafkaDepsToCopy by configurations.creating

dependencies {
    starterTestToCopy("org.springframework.boot:spring-boot-starter-test")
    securityTestToCopy("org.springframework.security:spring-security-test")
    jpaDepsToCopy("org.springframework.boot:spring-boot-starter-data-jpa")
    validationDepsToCopy("org.springframework.boot:spring-boot-starter-validation")
    testcontainersDepsToCopy("org.springframework.boot:spring-boot-testcontainers")
    testcontainersDepsToCopy("org.testcontainers:testcontainers")
    testcontainersDepsToCopy("org.testcontainers:postgresql")
    testcontainersDepsToCopy("org.testcontainers:junit-jupiter")
    testcontainersDepsToCopy("org.testcontainers:clickhouse")
    kafkaDepsToCopy("org.springframework.kafka:spring-kafka-test")
}

fun createOrClearDir(path: String) {
    val file = File(path)
    if (file.exists()) {
        file.listFiles()?.forEach { it.deleteRecursively() }
    } else {
        file.mkdirs()
    }
}

val downloadStarterTest = tasks.register<Copy>("downloadStarterTest") {
    from(starterTestToCopy)
    val path = "lib/starter-test"
    createOrClearDir(path)
    into(path)
}

val downloadSecurityTest = tasks.register<Copy>("downloadSecurityTest") {
    from(securityTestToCopy)
    val path = "lib/security-test"
    createOrClearDir(path)
    into(path)
}

val downloadJpa = tasks.register<Copy>("downloadJpa") {
    from(jpaDepsToCopy)
    val path = "lib/jpa-test"
    createOrClearDir(path)
    into(path)
}

val downloadValidationDeps = tasks.register<Copy>("downloadValidationDeps") {
    from(validationDepsToCopy)
    val path = "lib/validation-test"
    createOrClearDir(path)
    into(path)
}

val downloadTestcontainersDeps = tasks.register<Copy>("downloadTestcontainersDeps") {
    from(testcontainersDepsToCopy)
    val path = "lib/testcontainers-deps"
    createOrClearDir(path)
    into(path)
}

val downloadKafkaDeps = tasks.register<Copy>("downloadKafkaDeps") {
    from(kafkaDepsToCopy)
    val path = "lib/kafka-deps"
    createOrClearDir(path)
    into(path)
}

tasks.register<Copy>("download") {
    dependsOn(downloadStarterTest)
    dependsOn(downloadSecurityTest)
    dependsOn(downloadJpa)
    dependsOn(downloadValidationDeps)
    dependsOn(downloadTestcontainersDeps)
    dependsOn(downloadKafkaDeps)
}
