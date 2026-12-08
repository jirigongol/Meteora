package com.jirigongol.meteora

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.jirigongol.meteora.app.App

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Meteora",
    ) {
        App()
    }
}
