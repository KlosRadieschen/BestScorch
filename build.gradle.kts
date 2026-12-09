plugins {
    kotlin("jvm") version "2.3.0"
    application
}

group = "com.klosradieschen"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    maven("https://snapshots.kord.dev")
}

dependencies {
    testImplementation(kotlin("test"))
    testImplementation("io.mockk:mockk:1.13.10")

    implementation("ch.qos.logback:logback-classic:1.6.8")

    implementation("com.github.haifengl:smile-kotlin:3.0.2")
    implementation("com.github.haifengl:smile-core:3.0.2")
    implementation("org.bytedeco:openblas-platform:0.3.26-1.5.10")

    implementation("com.openai:openai-java:4.119.0")

    implementation("io.ktor:ktor-client-core:3.6.2")
    implementation("io.ktor:ktor-client-cio:3.6.2")

    implementation("io.github.classgraph:classgraph:4.8.201")
    implementation(kotlin("reflect"))

    implementation("io.github.oshai:kotlin-logging-jvm:8.0.7")
    implementation("io.github.cdimascio:dotenv-kotlin:6.5.1")
    implementation("dev.kord:kord-core:0.18.1")

    implementation("org.jetbrains.exposed:exposed-core:1.6.1")
    implementation("org.jetbrains.exposed:exposed-dao:1.6.1")
    implementation("org.jetbrains.exposed:exposed-jdbc:1.6.1")
    implementation("org.jetbrains.exposed:exposed-kotlin-datetime:1.6.1")
    implementation("org.mariadb.jdbc:mariadb-java-client:4.0.0")
}

kotlin {
    jvmToolchain(21)
}

application {
    mainClass.set("com.klosradieschen.Main")
}

tasks.test {
    useJUnitPlatform()
}
