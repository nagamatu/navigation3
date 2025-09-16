package com.gmail.nagamatu.navigation3.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.gmail.nagamatu.navigation3.MyViewModel

@Composable
fun Home(
    modifier: Modifier = Modifier,
    viewModel: MyViewModel
) {
    Column(modifier = modifier.fillMaxSize()) {
        Button(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            onClick = {
                viewModel.backStack.navigate(Screen.SecondScreen)
            }
        ) {
            Text(text = "Second Screen")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            onClick = {
                viewModel.backStack.navigate(Screen.ThirdScreen)
            }
        ) {
            Text(text = "Third Screen")
        }
    }
}
