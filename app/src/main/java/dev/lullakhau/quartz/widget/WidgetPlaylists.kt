package dev.lullakhau.quartz.widget

import android.content.Context
import kotlinx.serialization.Serializable
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.json.Json

/**
 * The playlists last opened, kept on disk so classic widgets can draw them
 * even when the app process is not running.
 */
class WidgetPlaylists(context: Context) {
    @Serializable
    data class Entry(
        val uri: String,
        val name: String,
        val artworkUrl: String? = null,
        val source: String = DEFAULT_SOURCE,
    )

    private val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val json = Json { ignoreUnknownKeys = true }
    private val serializer = ListSerializer(Entry.serializer())

    fun record(uri: String, name: String, artworkUrl: String?, source: String = DEFAULT_SOURCE) {
        if (name.isBlank()) return
        val entry = Entry(uri, name, artworkUrl, source)
        save(source, listOf(entry) + recent(source).filterNot { it.uri == uri })
    }

    fun recent(source: String? = null): List<Entry> =
        if (source == null) all() else all().filter { it.source == source }

    fun forget(uri: String, source: String = DEFAULT_SOURCE) =
        save(source, recent(source).filterNot { it.uri == uri })

    fun clear(source: String? = null) {
        if (source == null) {
            prefs.edit().remove(KEY).apply()
        } else {
            save(source, emptyList())
        }
    }

    private fun save(source: String, entries: List<Entry>) {
        val updated = all().filter { it.source != source } + entries.take(LIMIT)
        prefs.edit().putString(KEY, json.encodeToString(serializer, updated)).apply()
    }

    private fun all(): List<Entry> =
        runCatching { json.decodeFromString(serializer, prefs.getString(KEY, null) ?: "[]") }
            .getOrDefault(emptyList())

    companion object {
        const val DEFAULT_SOURCE = "default"
        private const val PREFS_NAME = "quartz_widget_playlists"
        private const val KEY = "entries"
        private const val LIMIT = 12
    }
}
