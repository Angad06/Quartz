package dev.lullakhau.quartz.widget

import android.appwidget.AppWidgetManager
import android.content.Context
import android.os.Bundle
import android.widget.RemoteViews
import dev.lullakhau.quartz.R
import java.util.Calendar

class GlassYearProgressWidget : QuartzGlassWidgetProvider() {
    override val layoutResId = R.layout.widget_glass_year_progress
    override val defaultWidthDp = 180
    override val defaultHeightDp = 180

    override fun bindWidget(
        context: Context,
        manager: AppWidgetManager,
        widgetId: Int,
        views: RemoteViews,
        options: Bundle,
    ) {
        val cal = Calendar.getInstance()
        val year = cal.get(Calendar.YEAR)
        val dayOfYear = cal.get(Calendar.DAY_OF_YEAR)
        val totalDays = cal.getActualMaximum(Calendar.DAY_OF_YEAR)
        val pct = ((dayOfYear.toFloat() / totalDays.toFloat()) * 100f).toInt().coerceIn(0, 100)

        views.setTextViewText(R.id.year_label, "$year PROGRESS")
        views.setTextViewText(R.id.year_percent, "$pct%")
        views.setTextViewText(R.id.year_days, "Day $dayOfYear / $totalDays")
        views.setProgressBar(R.id.year_progress_bar, 100, pct, false)
        views.setOnClickPendingIntent(android.R.id.background, openAppPendingIntent(context, 401))
    }
}

class GlassCalendarTodoWidget : QuartzGlassWidgetProvider() {
    override val layoutResId = R.layout.widget_glass_calendar_todo
    override val defaultWidthDp = 180
    override val defaultHeightDp = 180

    override fun bindWidget(
        context: Context,
        manager: AppWidgetManager,
        widgetId: Int,
        views: RemoteViews,
        options: Bundle,
    ) {
        val cal = Calendar.getInstance()
        val month = cal.getDisplayName(Calendar.MONTH, Calendar.SHORT, java.util.Locale.getDefault()) ?: ""
        val day = cal.get(Calendar.DAY_OF_MONTH)
        views.setTextViewText(R.id.todo_date, "TODAY • $month $day".uppercase())
        views.setOnClickPendingIntent(android.R.id.background, openAppPendingIntent(context, 402))
    }
}
