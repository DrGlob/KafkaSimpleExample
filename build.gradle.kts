plugins {
    kotlin("jvm") version "2.1.10"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    // Используем последнюю стабильную версию Kafka без уязвимостей
    implementation("org.apache.kafka:kafka-clients:3.7.0")  // Обновлено до 3.7.0

    // Для JSON сериализации (опционально)
    implementation("com.fasterxml.jackson.core:jackson-databind:2.15.3")
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin:2.15.3")

    // Для логирования (опционально)
    implementation("org.slf4j:slf4j-simple:2.0.12")

    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}

kotlin {
    jvmToolchain(21)
}