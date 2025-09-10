package com.example

import org.gradle.api.DefaultTask
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.tasks.InputFile
import org.gradle.api.tasks.TaskAction

abstract class ValidateBuildGradleTask : DefaultTask() {
    @get:InputFile
    abstract val buildGradle: RegularFileProperty

    @TaskAction
    fun validate() {
        if (buildGradle.get().asFile.readText().contains("kotlin {"))
            throw Exception("Do not configure Kotlin plugin directly.")
    }
}