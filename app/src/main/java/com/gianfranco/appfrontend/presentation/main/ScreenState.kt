package com.gianfranco.appfrontend.presentation.main

sealed interface ScreenState {
    data object Auth : ScreenState
    data object Programs : ScreenState
}
