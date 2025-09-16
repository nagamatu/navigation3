package com.gmail.nagamatu.navigation3

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.SavedStateHandleSaveableApi
import com.gmail.nagamatu.navigation3.ui.Screen

@OptIn(SavedStateHandleSaveableApi::class)
class MyViewModel() : ViewModel() {
    val backStack = mutableStateListOf<Screen>(Screen.HomeScreen)
}
