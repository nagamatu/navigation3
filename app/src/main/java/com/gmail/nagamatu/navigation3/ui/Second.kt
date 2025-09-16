package com.gmail.nagamatu.navigation3.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.unit.dp
import com.gmail.nagamatu.navigation3.MyViewModel

data class TabInfo(
    val title: String
)

@Composable
fun Second(
    modifier: Modifier,
    viewModel: MyViewModel
) {
    val targetTabs = listOf(
        TabInfo("1stTab"),
        TabInfo("2ndTab"),
        // If there are more tabs, fix exception on third screen. ex: TabInfo("3rdTab"),
    )
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }

    Column(modifier = modifier) {
        SecondaryTabRow(
            selectedTabIndex = selectedTab,
            tabs = @Composable {
                targetTabs.forEachIndexed { index, targetInfo ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(targetInfo.title) },
                    )
                }
            })
        TabItem(tabInfo = targetTabs[selectedTab], viewModel = viewModel)
    }
}

@Composable
fun TabItem(
    modifier: Modifier = Modifier,
    tabInfo: TabInfo,
    viewModel: MyViewModel
) {
    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

    Column(modifier = modifier.fillMaxSize()) {
        TextField(
            value = tabInfo.title,
            readOnly = false,
            onValueChange = {},
            modifier = Modifier
                .fillMaxWidth()
                .focusRequester(focusRequester),
        )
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
