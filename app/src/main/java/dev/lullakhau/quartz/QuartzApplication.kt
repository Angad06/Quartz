package dev.lullakhau.quartz

import android.app.Application
import dev.lullakhau.quartz.data.QuartzPreferences
import dev.lullakhau.quartz.widget.WidgetPlaylists
import timber.log.Timber

class QuartzApplication : Application() {
    lateinit var preferences: QuartzPreferences
        private set

    lateinit var widgetPlaylists: WidgetPlaylists
        private set

    override fun onCreate() {
        super.onCreate()
        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree())
        }
        preferences = QuartzPreferences(this)
        widgetPlaylists = WidgetPlaylists(this)
    }
}
