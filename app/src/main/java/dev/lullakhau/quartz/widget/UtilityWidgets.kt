package dev.lullakhau.quartz.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.RemoteViews
import dev.lullakhau.quartz.R

class GlassSearchWidget : QuartzGlassWidgetProvider() {
    override val layoutResId = R.layout.widget_glass_search
    override val defaultWidthDp = 320
    override val defaultHeightDp = 64
    override val cornerRadiusDp = 32f

    override fun bindWidget(
        context: Context,
        manager: AppWidgetManager,
        widgetId: Int,
        views: RemoteViews,
        options: Bundle,
    ) {
        val searchIntent = Intent(Intent.ACTION_WEB_SEARCH).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }
        val pi = PendingIntent.getActivity(
            context,
            501,
            searchIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
        views.setOnClickPendingIntent(android.R.id.background, pi)
    }
}

class GlassPhotoFrameWidget : QuartzGlassWidgetProvider() {
    override val layoutResId = R.layout.widget_glass_photo_frame
    override val defaultWidthDp = 180
    override val defaultHeightDp = 180

    override fun bindWidget(
        context: Context,
        manager: AppWidgetManager,
        widgetId: Int,
        views: RemoteViews,
        options: Bundle,
    ) {
        views.setOnClickPendingIntent(android.R.id.background, openAppPendingIntent(context, 502))
    }
}
