package dev.lullakhau.quartz.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.content.Context
import android.content.Intent
import android.hardware.camera2.CameraManager
import android.os.Bundle
import android.provider.Settings
import android.widget.RemoteViews
import dev.lullakhau.quartz.R

class GlassQuickTogglesWidget : QuartzGlassWidgetProvider() {
    override val layoutResId = R.layout.widget_glass_quick_toggles
    override val defaultWidthDp = 320
    override val defaultHeightDp = 120

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == ACTION_TOGGLE_TORCH) {
            toggleTorch(context)
        } else {
            super.onReceive(context, intent)
        }
    }

    override fun bindWidget(
        context: Context,
        manager: AppWidgetManager,
        widgetId: Int,
        views: RemoteViews,
        options: Bundle,
    ) {
        views.setOnClickPendingIntent(
            R.id.toggle_wifi,
            settingsPendingIntent(context, Settings.ACTION_WIFI_SETTINGS, 201),
        )
        views.setOnClickPendingIntent(
            R.id.toggle_bluetooth,
            settingsPendingIntent(context, Settings.ACTION_BLUETOOTH_SETTINGS, 202),
        )
        views.setOnClickPendingIntent(
            R.id.toggle_torch,
            PendingIntent.getBroadcast(
                context,
                203,
                Intent(context, GlassQuickTogglesWidget::class.java).setAction(ACTION_TOGGLE_TORCH),
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
            ),
        )
        views.setOnClickPendingIntent(
            R.id.toggle_sound,
            settingsPendingIntent(context, Settings.ACTION_SOUND_SETTINGS, 204),
        )
    }

    private fun settingsPendingIntent(context: Context, action: String, reqCode: Int): PendingIntent {
        val intent = Intent(action).apply { flags = Intent.FLAG_ACTIVITY_NEW_TASK }
        return PendingIntent.getActivity(
            context,
            reqCode,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
    }

    private fun toggleTorch(context: Context) {
        runCatching {
            val cm = context.getSystemService(Context.CAMERA_SERVICE) as CameraManager
            val cameraId = cm.cameraIdList.firstOrNull() ?: return
            torchEnabled = !torchEnabled
            cm.setTorchMode(cameraId, torchEnabled)
        }
    }

    companion object {
        private const val ACTION_TOGGLE_TORCH = "dev.lullakhau.quartz.widget.ACTION_TOGGLE_TORCH"
        private var torchEnabled = false
    }
}
