package dev.lullakhau.quartz.widget

import android.app.ActivityManager
import android.appwidget.AppWidgetManager
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.os.StatFs
import android.os.SystemClock
import android.widget.RemoteViews
import dev.lullakhau.quartz.R

class GlassBatteryWidget : QuartzGlassWidgetProvider() {
    override val layoutResId = R.layout.widget_glass_battery
    override val defaultWidthDp = 180
    override val defaultHeightDp = 180

    override fun bindWidget(
        context: Context,
        manager: AppWidgetManager,
        widgetId: Int,
        views: RemoteViews,
        options: Bundle,
    ) {
        val batteryIntent = context.registerReceiver(
            null,
            IntentFilter(Intent.ACTION_BATTERY_CHANGED),
        )
        val level = batteryIntent?.getIntExtra(BatteryManager.EXTRA_LEVEL, -1) ?: -1
        val scale = batteryIntent?.getIntExtra(BatteryManager.EXTRA_SCALE, 100) ?: 100
        val pct = if (level >= 0 && scale > 0) (level * 100) / scale else 0
        val status = batteryIntent?.getIntExtra(BatteryManager.EXTRA_STATUS, -1) ?: -1
        val isCharging = status == BatteryManager.BATTERY_STATUS_CHARGING ||
            status == BatteryManager.BATTERY_STATUS_FULL

        views.setTextViewText(R.id.battery_percent, "$pct%")
        views.setTextViewText(
            R.id.battery_status,
            when (status) {
                BatteryManager.BATTERY_STATUS_FULL -> "Full"
                BatteryManager.BATTERY_STATUS_CHARGING -> "Charging"
                else -> "Discharging"
            },
        )
        views.setProgressBar(R.id.battery_progress, 100, pct, false)
        if (isCharging) {
            views.setTextViewText(R.id.battery_label, "BATTERY ⚡")
        } else {
            views.setTextViewText(R.id.battery_label, "BATTERY")
        }
        views.setOnClickPendingIntent(android.R.id.background, openAppPendingIntent(context, 104))
    }
}

class GlassDeviceInfoWidget : QuartzGlassWidgetProvider() {
    override val layoutResId = R.layout.widget_glass_device_info
    override val defaultWidthDp = 180
    override val defaultHeightDp = 180

    override fun bindWidget(
        context: Context,
        manager: AppWidgetManager,
        widgetId: Int,
        views: RemoteViews,
        options: Bundle,
    ) {
        val am = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        val memInfo = ActivityManager.MemoryInfo()
        am.getMemoryInfo(memInfo)
        val usedRamGb = (memInfo.totalMem - memInfo.availMem) / (1024.0 * 1024.0 * 1024.0)
        val totalRamGb = memInfo.totalMem / (1024.0 * 1024.0 * 1024.0)

        val stat = StatFs(Environment.getDataDirectory().path)
        val totalStorageGb = (stat.blockCountLong * stat.blockSizeLong) / (1024.0 * 1024.0 * 1024.0)
        val availStorageGb = (stat.availableBlocksLong * stat.blockSizeLong) / (1024.0 * 1024.0 * 1024.0)
        val usedStorageGb = totalStorageGb - availStorageGb

        val uptimeHours = SystemClock.elapsedRealtime() / (1000 * 60 * 60)

        views.setTextViewText(R.id.device_model, "${Build.MODEL} • Android ${Build.VERSION.RELEASE}")
        views.setTextViewText(R.id.device_ram, String.format("RAM: %.1f / %.1f GB", usedRamGb, totalRamGb))
        views.setTextViewText(R.id.device_storage, String.format("Storage: %.0f / %.0f GB", usedStorageGb, totalStorageGb))
        views.setTextViewText(R.id.device_uptime, "Uptime: ${uptimeHours}h")
        views.setOnClickPendingIntent(android.R.id.background, openAppPendingIntent(context, 105))
    }
}
