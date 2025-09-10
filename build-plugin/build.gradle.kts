plugins {
    alias(libs.plugins.kotlin.jvm)
    id("java-gradle-plugin")
}

dependencies {
    implementation(gradleApi())
    implementation(libs.kotlinGradlePlugin)
    implementation(libs.androidGradlePlugin)
}

gradlePlugin {
    plugins {
        create("BananaPlugin") {
            id = "BananaPlugin"
            implementationClass = "com.example.BananaPlugin"
        }
        create("JsonProjectPlugin") {
            id = "JsonProjectPlugin"
            implementationClass = "com.example.JsonProjectPlugin"
        }
    }
}
