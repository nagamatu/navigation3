package com.gmail.nagamatu.navigation3.ui

import androidx.annotation.Keep
import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Keep @Serializable
sealed interface Screen: NavKey {
    @Keep @Serializable data object HomeScreen: Screen
    @Keep @Serializable data object SecondScreen: Screen
    @Keep @Serializable data object ThirdScreen: Screen
}

fun <T> MutableList<T>.navigateUp(): Boolean {
    if (this.size <= 1) {
        return false
    }
    this.removeAt(this.lastIndex)
    return true
}

fun <T> MutableList<T>.navigateUpUntilRoot() {
    while (this.size > 1) {
        navigateUp()
    }
}

fun <T> MutableList<T>.navigate(screen: T) {
    this.add(screen)
}
