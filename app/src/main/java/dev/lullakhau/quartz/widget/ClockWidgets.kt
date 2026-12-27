package dev.lullakhau.quartz.widget

import android.appwidget.AppWidgetManager
import android.content.Context
import android.os.Bundle
import android.widget.RemoteViews
import dev.lullakhau.quartz.R

class GlassDigitalClockWidget : QuartzGlassWidgetProvider() {
    override val layoutResId = R.layout.widget_glass_digital_clock
    override val defaultWidthDp = 180
    override val defaultHeightDp = 180

    override fun bindWidget(
        context: Context,
        manager: AppWidgetManager,
        widgetId: Int,
        views: RemoteViews,
        options: Bundle,
    ) {
        views.setOnClickPendingIntent(android.R.id.background, openAppPendingIntent(context, 101))
    }
}

class GlassWorldClockWidget : QuartzGlassWidgetProvider() {
    override val layoutResId = R.layout.widget_glass_world_clock
    override val defaultWidthDp = 320
    override val defaultHeightDp = 120

    override fun bindWidget(
        context: Context,
        manager: AppWidgetManager,
        widgetId: Int,
        views: RemoteViews,
        options: Bundle,
    ) {
        views.setOnClickPendingIntent(android.R.id.background, openAppPendingIntent(context, 102))
    }
}

class GlassAnalogClockWidget : QuartzGlassWidgetProvider() {
    override val layoutResId = R.layout.widget_glass_analog_clock
    override val defaultWidthDp = 180
    override val defaultHeightDp = 180

    override fun bindWidget(
        context: Context,
        manager: AppWidgetManager,
        widgetId: Int,
        views: RemoteViews,
        options: Bundle,
    ) {
        views.setOnClickPendingIntent(android.R.id.background, openAppPendingIntent(context, 103))
    }
}
