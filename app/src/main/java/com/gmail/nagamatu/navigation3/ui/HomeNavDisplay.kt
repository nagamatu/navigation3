package com.gmail.nagamatu.navigation3.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entry
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.gmail.nagamatu.navigation3.MyViewModel

@Composable
fun HomeNavDisplay(
    modifier: Modifier,
    viewModel: MyViewModel
) {
    NavDisplay(
        backStack = viewModel.backStack,
        entryProvider = entryProvider {
            entry<Screen.HomeScreen> {
                Home(
                    modifier = modifier,
                    viewModel = viewModel
                )
            }
            entry<Screen.SecondScreen> {
                Second(
                    modifier = modifier,
                    viewModel = viewModel
                )
            }
            entry<Screen.ThirdScreen> {
                Third(
                    modifier = modifier
                )
            }
        }
    )
}
