package com.example

import com.android.build.api.artifact.SingleArtifact
import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.variant.ApplicationAndroidComponentsExtension
import com.android.build.api.variant.LibraryAndroidComponentsExtension
import com.android.build.gradle.AppPlugin
import com.android.build.gradle.LibraryPlugin
import org.gradle.api.JavaVersion
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.plugins.JavaPlugin
import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.api.provider.Property
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinAndroidExtension
import org.jetbrains.kotlin.gradle.plugin.KotlinBasePluginWrapper

@Suppress("unused")
class BananaPlugin: Plugin<Project> {
    override fun apply(project: Project) {
        project.plugins.configureEach { plugin ->
            when (plugin) {
                is JavaPlugin -> {}
                is AppPlugin -> project.configureAppPlugin()
                is LibraryPlugin -> project.configureAndroidLibraryPlugin()
                is KotlinBasePluginWrapper -> project.configureKotlin()
            }
        }
        project.tasks.register("validateBuildGradle", ValidateBuildGradleTask::class.java) { task ->
            task.buildGradle.set(project.layout.projectDirectory.file("build.gradle.kts"))
        }
    }

    private fun Project.configureJavaPlugin() {
        val java = extensions.getByType(JavaPluginExtension::class.java)
        afterEvaluate {
            java.sourceCompatibility = JavaVersion.VERSION_1_8
            java.targetCompatibility = JavaVersion.VERSION_1_8
        }
    }
    private fun Project.configureAppPlugin() {
        val android = extensions.getByType(ApplicationAndroidComponentsExtension::class.java)
        android.finalizeDsl { extension ->
            extension.compileSdk = 36
            if (extension.defaultConfig.minSdk!! < 21) throw Exception("minSdk needs to be at least 21")
        }
        val androidDsl = extensions.getByType(ApplicationExtension::class.java)
        val testRunner = provider { androidDsl.defaultConfig.testInstrumentationRunner }
        tasks.register("validateDsl", DslValidationTask::class.java) { task ->
            task.androidTestRunner.set(testRunner)
        }
    }

    private fun Project.configureAndroidLibraryPlugin() {
        val android = extensions.getByType(LibraryAndroidComponentsExtension::class.java)
        android.onVariants { variant ->
            tasks.register("validateManifest${variant.name}", ValidateManifestTask::class.java) { task ->
                task.manifest.set(variant.artifacts.get(SingleArtifact.MERGED_MANIFEST))
            }
        }
    }

    private fun Project.configureKotlin() {
        val kotlin = extensions.getByType(KotlinAndroidExtension::class.java)
        kotlin.compilerOptions.jvmTarget.setAndDisallow(JvmTarget.JVM_1_8)
    }

    private fun <T : Any> Property<T>.setAndDisallow(newValue: T) {
        set(newValue)
        disallowChanges()
    }
}
