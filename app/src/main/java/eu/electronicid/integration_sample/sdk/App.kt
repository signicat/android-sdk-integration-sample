package eu.electronicid.integration_sample.sdk

import android.app.Application
import eu.electronicid.sdk.ExtraModulesProvider.Companion.loadEidKoinModules


class App: Application() {
    override fun onCreate() {
        super.onCreate()
        loadEidKoinModules(this)
    }
}