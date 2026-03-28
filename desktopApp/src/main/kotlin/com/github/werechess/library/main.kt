package com.github.werechess.library

import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import com.github.werechess.library.app.App
import com.github.werechess.library.di.initKoin

fun main() {
    initKoin {
        printLogger()
    }
    application {
        val state = rememberWindowState(
            size = DpSize(400.dp, 800.dp),
            position = WindowPosition(Alignment.Center),
        )
        Window(
            title = "Library App",
            onCloseRequest = ::exitApplication,
            state = state,
        ) {
            App()
        }
    }
}
