plugins {
    java
    id("java")
    id("org.springframework.boot") version "3.2.0"
    id("io.spring.dependency-management") version "1.1.7"
}

repositories {
    mavenCentral()
}

val starterTestToCopy by configurations.creating

val securityTestToCopy by configurations.creating

val jpaDepsToCopy by configurations.creating

val validationDepsToCopy by configurations.creating

val kek by configurations.creating

dependencies {
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    starterTestToCopy("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.springframework.security:spring-security-test")
    securityTestToCopy("org.springframework.security:spring-security-test")
    testImplementation("org.springframework.boot:spring-boot-starter-data-jpa")
    jpaDepsToCopy("org.springframework.boot:spring-boot-starter-data-jpa")
    testImplementation("org.springframework.boot:spring-boot-starter-validation")
    validationDepsToCopy("org.springframework.boot:spring-boot-starter-validation")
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

tasks.register<Copy>("download") {
    dependsOn(downloadStarterTest)
    dependsOn(downloadSecurityTest)
    dependsOn(downloadJpa)
    dependsOn(downloadValidationDeps)
}
