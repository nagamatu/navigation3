package com.gmail.nagamatu.navigation3.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Transgender
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.gmail.nagamatu.navigation3.R
import com.gmail.nagamatu.navigation3.MyViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyTopAppBar(
    viewModel: MyViewModel
) {
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior(rememberTopAppBarState())

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                navigationIcon = {
                    if (viewModel.backStack.size > 1) {
                        IconButton(onClick = { viewModel.backStack.navigateUp() }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = stringResource(R.string.back_button)
                            )
                        }
                    }
                },
                title = {
                    Text(viewModel.backStack.lastOrNull()?.toString() ?: "title")
                },
                actions = {
                    if (viewModel.backStack.size == 1) {
                        IconButton(
                            onClick = {
                                viewModel.backStack.navigate(Screen.SecondScreen)
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Transgender,
                                contentDescription = "Second Screen"
                            )
                        }
                    }
                    if (viewModel.backStack.lastOrNull() == Screen.SecondScreen) {
                        IconButton(
                            onClick = {
                                viewModel.backStack.navigateUpUntilRoot()
                                viewModel.backStack.navigate(Screen.ThirdScreen)
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Error,
                                contentDescription = "Third Screen"
                            )
                        }
                    }
                },
                scrollBehavior = scrollBehavior,
            )
        }
    ) { innerPadding ->
        HomeNavDisplay(
            modifier = Modifier.padding(innerPadding),
            viewModel = viewModel
        )
    }
}