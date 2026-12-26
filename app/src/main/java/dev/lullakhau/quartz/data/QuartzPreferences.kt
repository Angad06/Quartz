package dev.lullakhau.quartz.data

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Widget appearance and behavior preferences extracted directly from TexaGun's
 * PreferencesStore with identical keys, defaults, and clamping ranges.
 */
class QuartzPreferences(context: Context) {

    private val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    /** Lyric ink & glow color mode for the Liquid Glass home-screen widgets. */
    enum class WidgetLyricColorMode { APP, WHITE, DYNAMIC, CUSTOM }

    /** App-level lyrics color mode used when [WidgetLyricColorMode.APP] is selected. */
    enum class LyricsColorMode { WHITE, DYNAMIC, CUSTOM }

    /** Placement preset for the control buttons on Liquid Glass player widgets. */
    enum class WidgetButtonPlacement { ROW, SPLIT, RIGHT_CLUSTER }

    private val _lyricsColorMode = MutableStateFlow(
        LyricsColorMode.entries.firstOrNull { it.name == prefs.getString(KEY_LYRICS_COLOR_MODE, null) }
            ?: LyricsColorMode.DYNAMIC,
    )
    val lyricsColorMode: StateFlow<LyricsColorMode> = _lyricsColorMode.asStateFlow()
    fun setLyricsColorMode(value: LyricsColorMode) {
        _lyricsColorMode.value = value
        prefs.edit().putString(KEY_LYRICS_COLOR_MODE, value.name).apply()
    }

    private val _lyricsCustomColor = MutableStateFlow(
        prefs.getInt(KEY_LYRICS_CUSTOM_COLOR, DEFAULT_LYRICS_CUSTOM_COLOR),
    )
    val lyricsCustomColor: StateFlow<Int> = _lyricsCustomColor.asStateFlow()
    fun setLyricsCustomColor(argb: Int) {
        val opaque = argb or 0xFF000000.toInt()
        _lyricsCustomColor.value = opaque
        prefs.edit().putInt(KEY_LYRICS_CUSTOM_COLOR, opaque).apply()
    }

    private val _widgetTintOpacity = MutableStateFlow(prefs.getFloat(KEY_WIDGET_TINT_OPACITY, 0.22f))
    val widgetTintOpacity: StateFlow<Float> = _widgetTintOpacity.asStateFlow()
    fun setWidgetTintOpacity(value: Float) {
        val v = value.coerceIn(0.05f, 0.65f)
        _widgetTintOpacity.value = v
        prefs.edit().putFloat(KEY_WIDGET_TINT_OPACITY, v).apply()
    }

    private val _widgetRimIntensity = MutableStateFlow(prefs.getFloat(KEY_WIDGET_RIM_INTENSITY, 1.15f))
    val widgetRimIntensity: StateFlow<Float> = _widgetRimIntensity.asStateFlow()
    fun setWidgetRimIntensity(value: Float) {
        val v = value.coerceIn(0f, 1.6f)
        _widgetRimIntensity.value = v
        prefs.edit().putFloat(KEY_WIDGET_RIM_INTENSITY, v).apply()
    }

    private val _widgetDispersion = MutableStateFlow(prefs.getFloat(KEY_WIDGET_DISPERSION, 1.2f))
    val widgetDispersion: StateFlow<Float> = _widgetDispersion.asStateFlow()
    fun setWidgetDispersion(value: Float) {
        val v = value.coerceIn(0f, 2.0f)
        _widgetDispersion.value = v
        prefs.edit().putFloat(KEY_WIDGET_DISPERSION, v).apply()
    }

    private val _widgetCornerRadiusDp = MutableStateFlow(prefs.getFloat(KEY_WIDGET_CORNER_DP, 28f))
    val widgetCornerRadiusDp: StateFlow<Float> = _widgetCornerRadiusDp.asStateFlow()
    fun setWidgetCornerRadiusDp(value: Float) {
        val v = value.coerceIn(14f, 36f)
        _widgetCornerRadiusDp.value = v
        prefs.edit().putFloat(KEY_WIDGET_CORNER_DP, v).apply()
    }

    private val _widgetTextScale = MutableStateFlow(prefs.getFloat(KEY_WIDGET_TEXT_SCALE, 1.0f))
    val widgetTextScale: StateFlow<Float> = _widgetTextScale.asStateFlow()
    fun setWidgetTextScale(value: Float) {
        val v = value.coerceIn(0.65f, 1.45f)
        _widgetTextScale.value = v
        prefs.edit().putFloat(KEY_WIDGET_TEXT_SCALE, v).apply()
    }

    private val _widgetShowLyrics = MutableStateFlow(prefs.getBoolean(KEY_WIDGET_SHOW_LYRICS, true))
    val widgetShowLyrics: StateFlow<Boolean> = _widgetShowLyrics.asStateFlow()
    fun setWidgetShowLyrics(value: Boolean) {
        _widgetShowLyrics.value = value
        prefs.edit().putBoolean(KEY_WIDGET_SHOW_LYRICS, value).apply()
    }

    private val _widgetLyricGlow = MutableStateFlow(prefs.getFloat(KEY_WIDGET_LYRIC_GLOW, 1.15f))
    val widgetLyricGlow: StateFlow<Float> = _widgetLyricGlow.asStateFlow()
    fun setWidgetLyricGlow(value: Float) {
        val v = value.coerceIn(0f, 2.0f)
        _widgetLyricGlow.value = v
        prefs.edit().putFloat(KEY_WIDGET_LYRIC_GLOW, v).apply()
    }

    private val _widgetLyricAnimate = MutableStateFlow(prefs.getBoolean(KEY_WIDGET_LYRIC_ANIMATE, true))
    val widgetLyricAnimate: StateFlow<Boolean> = _widgetLyricAnimate.asStateFlow()
    fun setWidgetLyricAnimate(value: Boolean) {
        _widgetLyricAnimate.value = value
        prefs.edit().putBoolean(KEY_WIDGET_LYRIC_ANIMATE, value).apply()
    }

    private val _widgetLyricColorMode = MutableStateFlow(
        WidgetLyricColorMode.entries.firstOrNull { it.name == prefs.getString(KEY_WIDGET_LYRIC_COLOR_MODE, null) }
            ?: WidgetLyricColorMode.APP,
    )
    val widgetLyricColorMode: StateFlow<WidgetLyricColorMode> = _widgetLyricColorMode.asStateFlow()
    fun setWidgetLyricColorMode(value: WidgetLyricColorMode) {
        _widgetLyricColorMode.value = value
        prefs.edit().putString(KEY_WIDGET_LYRIC_COLOR_MODE, value.name).apply()
    }

    private val _widgetLyricCustomColor = MutableStateFlow(
        prefs.getInt(KEY_WIDGET_LYRIC_CUSTOM_COLOR, DEFAULT_LYRICS_CUSTOM_COLOR),
    )
    val widgetLyricCustomColor: StateFlow<Int> = _widgetLyricCustomColor.asStateFlow()
    fun setWidgetLyricCustomColor(argb: Int) {
        val opaque = argb or 0xFF000000.toInt()
        _widgetLyricCustomColor.value = opaque
        prefs.edit().putInt(KEY_WIDGET_LYRIC_CUSTOM_COLOR, opaque).apply()
    }

    private val _widgetShowProgress = MutableStateFlow(prefs.getBoolean(KEY_WIDGET_SHOW_PROGRESS, true))
    val widgetShowProgress: StateFlow<Boolean> = _widgetShowProgress.asStateFlow()
    fun setWidgetShowProgress(value: Boolean) {
        _widgetShowProgress.value = value
        prefs.edit().putBoolean(KEY_WIDGET_SHOW_PROGRESS, value).apply()
    }

    private val _widgetShowCover = MutableStateFlow(prefs.getBoolean(KEY_WIDGET_SHOW_COVER, true))
    val widgetShowCover: StateFlow<Boolean> = _widgetShowCover.asStateFlow()
    fun setWidgetShowCover(value: Boolean) {
        _widgetShowCover.value = value
        prefs.edit().putBoolean(KEY_WIDGET_SHOW_COVER, value).apply()
    }

    private val _widgetButtonCircles = MutableStateFlow(prefs.getBoolean(KEY_WIDGET_BUTTON_CIRCLES, true))
    val widgetButtonCircles: StateFlow<Boolean> = _widgetButtonCircles.asStateFlow()
    fun setWidgetButtonCircles(value: Boolean) {
        _widgetButtonCircles.value = value
        prefs.edit().putBoolean(KEY_WIDGET_BUTTON_CIRCLES, value).apply()
    }

    private val _widgetShowShuffle = MutableStateFlow(prefs.getBoolean(KEY_WIDGET_SHOW_SHUFFLE, true))
    val widgetShowShuffle: StateFlow<Boolean> = _widgetShowShuffle.asStateFlow()
    fun setWidgetShowShuffle(value: Boolean) {
        _widgetShowShuffle.value = value
        prefs.edit().putBoolean(KEY_WIDGET_SHOW_SHUFFLE, value).apply()
    }

    private val _widgetShowSkip = MutableStateFlow(prefs.getBoolean(KEY_WIDGET_SHOW_SKIP, true))
    val widgetShowSkip: StateFlow<Boolean> = _widgetShowSkip.asStateFlow()
    fun setWidgetShowSkip(value: Boolean) {
        _widgetShowSkip.value = value
        prefs.edit().putBoolean(KEY_WIDGET_SHOW_SKIP, value).apply()
    }

    private val _widgetShowOpenLyrics = MutableStateFlow(prefs.getBoolean(KEY_WIDGET_SHOW_OPEN_LYRICS, true))
    val widgetShowOpenLyrics: StateFlow<Boolean> = _widgetShowOpenLyrics.asStateFlow()
    fun setWidgetShowOpenLyrics(value: Boolean) {
        _widgetShowOpenLyrics.value = value
        prefs.edit().putBoolean(KEY_WIDGET_SHOW_OPEN_LYRICS, value).apply()
    }

    private val _widgetButtonPlacement = MutableStateFlow(
        WidgetButtonPlacement.entries.firstOrNull { it.name == prefs.getString(KEY_WIDGET_BUTTON_PLACEMENT, null) }
            ?: WidgetButtonPlacement.ROW,
    )
    val widgetButtonPlacement: StateFlow<WidgetButtonPlacement> = _widgetButtonPlacement.asStateFlow()
    fun setWidgetButtonPlacement(value: WidgetButtonPlacement) {
        _widgetButtonPlacement.value = value
        prefs.edit().putString(KEY_WIDGET_BUTTON_PLACEMENT, value.name).apply()
    }

    fun resetWidgetSettings() {
        setWidgetTintOpacity(0.22f)
        setWidgetRimIntensity(1.15f)
        setWidgetDispersion(1.2f)
        setWidgetCornerRadiusDp(28f)
        setWidgetTextScale(1.0f)
        setWidgetShowLyrics(true)
        setWidgetLyricGlow(1.15f)
        setWidgetLyricAnimate(true)
        setWidgetLyricColorMode(WidgetLyricColorMode.APP)
        setWidgetLyricCustomColor(DEFAULT_LYRICS_CUSTOM_COLOR)
        setWidgetShowProgress(true)
        setWidgetShowCover(true)
        setWidgetButtonCircles(true)
        setWidgetShowShuffle(true)
        setWidgetShowSkip(true)
        setWidgetShowOpenLyrics(true)
        setWidgetButtonPlacement(WidgetButtonPlacement.ROW)
    }

    companion object {
        private const val PREFS_NAME = "quartz_preferences"
        const val KEY_LYRICS_COLOR_MODE = "lyrics_color_mode"
        const val KEY_LYRICS_CUSTOM_COLOR = "lyrics_custom_color"
        const val DEFAULT_LYRICS_CUSTOM_COLOR = 0xFF7DD3FC.toInt()
        const val KEY_WIDGET_TINT_OPACITY = "widget_lg_tint_opacity"
        const val KEY_WIDGET_RIM_INTENSITY = "widget_lg_rim_intensity"
        const val KEY_WIDGET_DISPERSION = "widget_lg_dispersion"
        const val KEY_WIDGET_CORNER_DP = "widget_lg_corner_dp"
        const val KEY_WIDGET_TEXT_SCALE = "widget_lg_text_scale"
        const val KEY_WIDGET_SHOW_LYRICS = "widget_lg_show_lyrics"
        const val KEY_WIDGET_LYRIC_GLOW = "widget_lg_lyric_glow"
        const val KEY_WIDGET_LYRIC_ANIMATE = "widget_lg_lyric_animate"
        const val KEY_WIDGET_LYRIC_COLOR_MODE = "widget_lg_lyric_color_mode"
        const val KEY_WIDGET_LYRIC_CUSTOM_COLOR = "widget_lg_lyric_custom_color"
        const val KEY_WIDGET_SHOW_PROGRESS = "widget_lg_show_progress"
        const val KEY_WIDGET_SHOW_COVER = "widget_lg_show_cover"
        const val KEY_WIDGET_BUTTON_CIRCLES = "widget_lg_button_circles"
        const val KEY_WIDGET_SHOW_SHUFFLE = "widget_lg_show_shuffle"
        const val KEY_WIDGET_SHOW_SKIP = "widget_lg_show_skip"
        const val KEY_WIDGET_SHOW_OPEN_LYRICS = "widget_lg_show_open_lyrics"
        const val KEY_WIDGET_BUTTON_PLACEMENT = "widget_lg_button_placement"
    }
}
