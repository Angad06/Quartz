package dev.lullakhau.quartz.widget

import android.content.Context
import timber.log.Timber

/**
 * Decoupled playback bridge for Quartz's standalone widgets.
 *
 * TexaGun wired widget buttons straight to its internal Media3 `PlaybackService`.
 * Quartz is widgets-only, so widget taps route through this seam until a system
 * `MediaSessionManager` / `NotificationListenerService` bridge is attached.
 */
object WidgetPlaybackBridge {
    const val ACTION_OPEN_PLAYER = "dev.lullakhau.quartz.OPEN_PLAYER"
    const val ACTION_OPEN_LYRICS = "dev.lullakhau.quartz.OPEN_LYRICS"
    const val ACTION_OPEN_PLAYLIST = "dev.lullakhau.quartz.OPEN_PLAYLIST"

    enum class Command {
        PREVIOUS,
        TOGGLE,
        NEXT,
        SHUFFLE,
        LIKE,
    }

    @Volatile
    var handler: ((Context, Command) -> Unit)? = null

    fun dispatch(context: Context, command: Command) {
        val active = handler
        if (active != null) {
            active(context.applicationContext, command)
        } else {
            Timber.d("Quartz widget command %s received (no playback bridge attached yet)", command)
        }
    }
}
