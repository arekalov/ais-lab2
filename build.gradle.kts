plugins {
    id("java")
    kotlin("jvm")
    application
}

group = "com.arekalov.aislab2"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    implementation(kotlin("stdlib-jdk8"))
    implementation("net.sourceforge.owlapi:owlapi-distribution:5.5.1")
}

application {
    mainClass.set("com.arekalov.MainKt")
}

tasks.test {
    useJUnitPlatform()
}

kotlin {
    jvmToolchain(17)
}

tasks.register("runApp") {
    group = "application"
    description = "Runs the car recommendation system"
    dependsOn("run")
}