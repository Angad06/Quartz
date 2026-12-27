package dev.lullakhau.quartz.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.RemoteViews
import dev.lullakhau.quartz.R
import dev.lullakhau.quartz.ui.MainActivity
import kotlin.math.max
import kotlin.math.roundToInt

/**
 * Shared base [AppWidgetProvider] for Quartz's non-music Liquid Glass widget suite
 * (Clocks, Battery & Device Info, System Toggles, Weather, Productivity, Photos & Launchers).
 *
 * Every widget renders its frosted/sheen/rim backdrop into `@id/lg_glass` via [WidgetGlass.panel]
 * so it matches Quartz's music widgets.
 */
abstract class QuartzGlassWidgetProvider : AppWidgetProvider() {

    protected abstract val layoutResId: Int
    protected open val defaultWidthDp: Int = 180
    protected open val defaultHeightDp: Int = 180
    protected open val cornerRadiusDp: Float = 26f

    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        ids.forEach { id ->
            val options = manager.getAppWidgetOptions(id)
            updateOne(context, manager, id, options)
        }
    }

    override fun onAppWidgetOptionsChanged(
        context: Context,
        manager: AppWidgetManager,
        id: Int,
        options: Bundle,
    ) {
        updateOne(context, manager, id, options)
    }

    private fun updateOne(
        context: Context,
        manager: AppWidgetManager,
        widgetId: Int,
        options: Bundle,
    ) {
        val views = RemoteViews(context.packageName, layoutResId)
        val density = context.resources.displayMetrics.density
        val minW = options.getInt(AppWidgetManager.OPTION_APPWIDGET_MIN_WIDTH, defaultWidthDp)
            .coerceAtLeast(48)
        val minH = options.getInt(AppWidgetManager.OPTION_APPWIDGET_MIN_HEIGHT, defaultHeightDp)
            .coerceAtLeast(48)
        val widthPx = max(64, (minW * density).roundToInt())
        val heightPx = max(64, (minH * density).roundToInt())
        val radiusPx = cornerRadiusDp * density

        val panel = WidgetGlass.panel(
            cover = null,
            width = widthPx,
            height = heightPx,
            radius = radiusPx,
            density = density,
        )
        views.setImageViewBitmap(R.id.lg_glass, panel)
        bindWidget(context, manager, widgetId, views, options)
        manager.updateAppWidget(widgetId, views)
    }

    protected abstract fun bindWidget(
        context: Context,
        manager: AppWidgetManager,
        widgetId: Int,
        views: RemoteViews,
        options: Bundle,
    )

    protected fun openAppPendingIntent(context: Context, requestCode: Int = 0): PendingIntent {
        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        return PendingIntent.getActivity(
            context,
            requestCode,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
    }
}
