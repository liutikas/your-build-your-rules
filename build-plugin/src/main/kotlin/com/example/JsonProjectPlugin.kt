package com.example

import com.android.build.api.dsl.CommonExtension
import com.squareup.moshi.JsonAdapter
import com.squareup.moshi.JsonClass
import com.squareup.moshi.Moshi
import com.squareup.moshi.adapter
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinAndroidExtension

class JsonProjectPlugin : Plugin<Project> {
    @OptIn(ExperimentalStdlibApi::class)
    override fun apply(project: Project) {
        val buildJsonFile = project.layout.projectDirectory.file("build.json").asFile
        val json = buildJsonFile.readText()
        val moshi: Moshi = Moshi.Builder().build()
        val jsonAdapter: JsonAdapter<BuildFile> = moshi.adapter<BuildFile>()
        val build = jsonAdapter.fromJson(json)!!

        when (build.type) {
            ProjectType.androidLibrary -> project.configureAndroidLibrary(build)
            ProjectType.androidApplication -> project.configureAndroidApplication(build)
        }
    }

    private fun Project.configureAndroidLibrary(build: BuildFile) {
        configureKotlin()
        plugins.apply("com.android.library")
        configureAndroidCommon()
        build.dependencies.implementation.forEach { dep ->
            dependencies.add("implementation", dep)
        }
    }

    private fun Project.configureAndroidApplication(build: BuildFile) {
        configureKotlin()
        plugins.apply("com.android.application")
        configureAndroidCommon()
        build.dependencies.implementation.forEach { dep ->
            dependencies.add("implementation", dep)
        }
    }

    private fun Project.configureAndroidCommon() {
        val android = extensions.getByType(CommonExtension::class.java)
        android.compileSdk = 35
        android.namespace = "com.example${path.replace(":", ".")}"
    }

    private fun Project.configureKotlin() {
        project.plugins.apply("org.jetbrains.kotlin.android")
        val kotlin = extensions.getByType(KotlinAndroidExtension::class.java)
        kotlin.compilerOptions.jvmTarget.set(JvmTarget.JVM_1_8)
    }
}

@JsonClass(generateAdapter = true)
data class BuildFile(
    val type: ProjectType,
    val dependencies: Dependencies,
)

enum class ProjectType {
    androidLibrary,
    androidApplication
}

@JsonClass(generateAdapter = true)
data class Dependencies(
    val implementation: List<String>
)