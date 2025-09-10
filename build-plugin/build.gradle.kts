plugins {
    alias(libs.plugins.kotlin.jvm)
    id("java-gradle-plugin")
}

dependencies {
    api(gradleApi())
    api(libs.kotlinGradlePlugin)
    api(libs.androidGradlePlugin)
}

gradlePlugin {
    plugins {
        create("BananaPlugin") {
            id = "BananaPlugin"
            implementationClass = "com.example.BananaPlugin"
        }
    }
}
