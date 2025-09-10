package com.example

import org.gradle.api.Plugin
import org.gradle.api.Project

class JsonProjectPlugin : Plugin<Project> {
    override fun apply(project: Project) {
        val buildFile = project.layout.projectDirectory.file("build.json").asFile
        println(buildFile.readText())
    }
}