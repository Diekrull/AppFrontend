package com.gianfranco.appfrontend

import android.app.Application
import com.gianfranco.appfrontend.di.AppContainer

class AppFrontendApplication : Application() {
    val container: AppContainer by lazy { AppContainer() }
}
