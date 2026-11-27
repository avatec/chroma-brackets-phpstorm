plugins {
    id("java")
    id("org.jetbrains.kotlin.jvm") version "2.0.21"
    id("org.jetbrains.intellij.platform") version "2.1.0"
}

group = "pl.avatec.chromabrackets"
version = "1.0.0"

repositories {
    mavenCentral()
    intellijPlatform {
        defaultRepositories()
    }
}

dependencies {
    intellijPlatform {
        phpstorm("2024.3")
        instrumentationTools()
    }
}

kotlin {
    jvmToolchain(21)
}

intellijPlatform {
    pluginConfiguration {
        id = "pl.avatec.chromabrackets"
        name = "Chroma Brackets"
        version = "1.0.0"
        description = "Lightweight, free bracket and brace depth colorizer for PhpStorm."
        vendor {
            name = "AVATEC"
            url = "https://avatec.pl"
        }
        ideaVersion {
            sinceBuild = "241"
            untilBuild = "263.*"
        }
    }
}