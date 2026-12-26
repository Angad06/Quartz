# Quartz

Standalone Liquid Glass home-screen music widgets extracted from [TexaGun](https://github.com/Angad06/TexaGun).

Quartz preserves the exact optical renderer, RemoteViews layouts, picker previews, animations, responsive sizing, caching, and in-app live customization controls from TexaGun — without bundling any music player backend, Rust/librespot core, or streaming dependencies.

## Included Widgets

### Liquid Glass Suite (`LiquidGlassWidget`)
- **Liquid Glass (4×2)** — resizable player (`4×2`, `5×1` strip, `2×2` tile)
- **Liquid Glass (2×2)** — compact square player
- **Liquid Glass Minimal (4×2)** — bare floating icons without glass circles
- **Liquid Glass Lyrics (5×1)** — full glowing synced lyric bar (zero ellipsis)
- **Liquid Glass Lyrics Card (4×2)** — 3-line glowing stacked synced lyrics
- **Liquid Glass Lyrics Mini (2×2)** — compact glowing lyric tile
- **Liquid Glass Frame (4×2)** — full-bleed album art inside a frosted frame
- **Liquid Glass Waveform (4×2)** — audio waveform progress bar
- **Liquid Glass Retro Pod (4×2)** — click-wheel player
- **Liquid Glass Bento (4×2)** — 2×2 tactile glass control pads
- **Liquid Glass Vinyl (4×2)** — spinning vinyl turntable with tonearm
- **Vinyl Sleeve (4×2)** — album cover sleeve paired with spinning vinyl
- **Vinyl Square (2×2)** — square turntable with large album-art disc
- **Vinyl Card (4×2)** — like/play/skip beside spinning vinyl turntable
- **Vinyl Mini (2×2)** — compact top-peeking spinning vinyl
- **Liquid Glass Disc (4×1)** — floating glass pill with pop-out spinning disc

### Classic Suite (`SquareWidget`)
- **Quartz (4×2)** — responsive now-playing + recent playlists row
- **Quartz (2×2)** — compact tile variant

## Architecture

- `widget/LiquidGlassOptics.kt` — pure-Kotlin SDF bevel slope, RGB dispersion, tinted-glass medium, vibrancy curve, directional specular lobes, accent extraction, and glowing lyric color math (with JVM unit tests in `LiquidGlassOpticsTest.kt`).
- `widget/LiquidGlassRenderer.kt` — procedural ARGB_8888 renderer with LRU caches for glass panels, rounded covers, button discs, pads, waveforms, vinyl records, tonearms, click-wheels, and multi-pass glowing lyrics.
- `widget/LiquidGlassWidget.kt` & `widget/SquareWidget.kt` — all 18 `AppWidgetProvider` receivers and responsive `RemoteViews` builders.
- `widget/WidgetPlaybackBridge.kt` — decoupled command seam (`PREVIOUS`, `TOGGLE`, `NEXT`, `SHUFFLE`, `LIKE`) ready for a system `MediaSessionManager` / `NotificationListenerService` integration.
- `data/QuartzPreferences.kt` — identical widget customization keys, defaults, and ranges as TexaGun.
- `ui/settings/WidgetSettingsSection.kt` — live off-thread preview cards and Liquid Glass sliders/toggles.

## Building & Testing

```bash
./gradlew testDebugUnitTest assembleDebug
```

## License

GPL-3.0 (see [LICENSE](LICENSE)). Optical equations, Backdrop, and Liquid Glass components retain their upstream MIT/Apache-2.0 notices.
