plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.ksp)
    id("java-gradle-plugin")
}

dependencies {
    implementation(gradleApi())
    implementation(libs.kotlinGradlePlugin)
    implementation(libs.androidGradlePlugin)
    implementation(libs.moshi)
    ksp(libs.moshiCodegen)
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
