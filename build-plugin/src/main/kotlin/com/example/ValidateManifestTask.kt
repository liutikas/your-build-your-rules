package com.example

import org.gradle.api.DefaultTask
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.tasks.InputFile
import org.gradle.api.tasks.TaskAction

abstract class ValidateManifestTask : DefaultTask() {
    @get:InputFile
    abstract val manifest: RegularFileProperty

    @TaskAction
    fun validate() {
        if (!manifest.get().asFile.readText().contains(
                """<uses-sdk android:minSdkVersion="24" />"""
        )) throw Exception("minSdkVersion was not set to 24")
    }
}