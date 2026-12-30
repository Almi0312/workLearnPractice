plugins {
    id("java")
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {

    implementation(libs.bundles.jUnit)
    implementation(libs.selenide)
    implementation(libs.spotbug)
    implementation(libs.password4j)
}

tasks.test {
    useJUnitPlatform()
}