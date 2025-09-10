package com.example

import org.gradle.api.DefaultTask
import org.gradle.api.provider.Property
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.TaskAction

abstract class DslValidationTask : DefaultTask() {
    @get:Input
    abstract val androidTestRunner: Property<String>
    @TaskAction
    fun validate() {
        if (androidTestRunner.get() != EXPECTED_TEST_RUNNER)
            throw Exception("Changing test runner is unsupported. Please use $EXPECTED_TEST_RUNNER")
    }
}

private const val EXPECTED_TEST_RUNNER = "androidx.test.runner.AndroidJUnitRunner"