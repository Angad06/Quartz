package dev.lullakhau.quartz.widget

import android.appwidget.AppWidgetManager
import android.content.Context
import android.os.Bundle
import android.widget.RemoteViews
import dev.lullakhau.quartz.R

class GlassWeatherWidget : QuartzGlassWidgetProvider() {
    override val layoutResId = R.layout.widget_glass_weather
    override val defaultWidthDp = 180
    override val defaultHeightDp = 180

    override fun bindWidget(
        context: Context,
        manager: AppWidgetManager,
        widgetId: Int,
        views: RemoteViews,
        options: Bundle,
    ) {
        // Placeholder weather data until live weather API & location permission are wired up.
        views.setTextViewText(R.id.weather_city, "San Francisco")
        views.setTextViewText(R.id.weather_temp, "22°")
        views.setTextViewText(R.id.weather_condition, "Partly Cloudy")
        views.setTextViewText(R.id.weather_high_low, "H: 24°  L: 14°")
        views.setOnClickPendingIntent(android.R.id.background, openAppPendingIntent(context, 301))
    }
}

class GlassWeatherForecastWidget : QuartzGlassWidgetProvider() {
    override val layoutResId = R.layout.widget_glass_weather_forecast
    override val defaultWidthDp = 320
    override val defaultHeightDp = 120

    override fun bindWidget(
        context: Context,
        manager: AppWidgetManager,
        widgetId: Int,
        views: RemoteViews,
        options: Bundle,
    ) {
        // Placeholder forecast data until live weather API & location permission are wired up.
        views.setTextViewText(R.id.forecast_header, "3-DAY FORECAST • UV 3 • AQI 28")
        views.setTextViewText(R.id.forecast_day1, "Mon\n22° / 14°")
        views.setTextViewText(R.id.forecast_day2, "Tue\n20° / 13°")
        views.setTextViewText(R.id.forecast_day3, "Wed\n23° / 15°")
        views.setOnClickPendingIntent(android.R.id.background, openAppPendingIntent(context, 302))
    }
}
