package com.example

import org.gradle.api.provider.Property

internal fun <T : Any> Property<T>.setAndDisallow(newValue: T) {
    set(newValue)
    disallowChanges()
}