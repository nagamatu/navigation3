package com.gmail.nagamatu.navigation3.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.gmail.nagamatu.navigation3.R

@Composable
fun Third(
    modifier: Modifier = Modifier
) {
    // If remove Modifier.verticalScroll from Column, fix this problem.
    // Or surround Column with Box(modifier = Modifier.verticalScroll(rememberScrollState())) also OK
    Column(
        modifier = modifier
            .padding(16.dp)
            .verticalScroll(rememberScrollState()) // Here
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            OutlinedButton(
                onClick = {},
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    modifier = Modifier.widthIn(max = 320.dp),
                    text = stringResource(R.string.cancel)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            OutlinedButton(
                onClick = {},
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    modifier = Modifier.widthIn(max = 320.dp),
                    text = stringResource(R.string.ok)
                )
            }
        }
    }
}
