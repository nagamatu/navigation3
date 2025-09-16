package com.gmail.nagamatu.navigation3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.gmail.nagamatu.navigation3.ui.MyTopAppBar

@Suppress("RedundantCompanionReference")
open class MainActivity: ComponentActivity() {
    private lateinit var viewModel: MyViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        viewModel = MyViewModel()

        setContent {
            MyTopAppBar(
                viewModel = viewModel
            )
        }
    }
}
