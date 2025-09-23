plugins {
    id("java")
    id("org.barfuin.gradle.taskinfo") version "2.2.0"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    implementation(libs.google.http.client)
    implementation(libs.guava)
}

tasks.test {
    useJUnitPlatform()
}

tasks.compileJava {
    //this.options.isDebug = false
}