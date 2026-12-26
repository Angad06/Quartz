package dev.lullakhau.quartz.ui

import android.os.Bundle
import dev.lullakhau.quartz.R
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import dev.lullakhau.quartz.ui.glass.backdrop.backdrops.layerBackdrop
import dev.lullakhau.quartz.ui.glass.backdrop.backdrops.rememberLayerBackdrop
import dev.lullakhau.quartz.ui.settings.WidgetSettingsSection
import dev.lullakhau.quartz.ui.theme.Ink
import dev.lullakhau.quartz.ui.theme.InkDim
import dev.lullakhau.quartz.ui.theme.QuartzTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QuartzTheme {
                QuartzHomeScreen()
            }
        }
    }
}

@Composable
private fun QuartzHomeScreen() {
    val dark = isSystemInDarkTheme()
    val backdrop = rememberLayerBackdrop()
    val scroll = rememberScrollState()
    val bgBrush = if (dark) {
        Brush.verticalGradient(listOf(Color(0xFF171922), Color(0xFF0E1015), Color(0xFF090A0D)))
    } else {
        Brush.verticalGradient(listOf(Color(0xFFE7EAF2), Color(0xFFF1F3F8), Color(0xFFE5E9F1)))
    }

    Box(Modifier.fillMaxSize()) {
        Box(
            Modifier
                .fillMaxSize()
                .layerBackdrop(backdrop)
                .background(bgBrush),
        )
        Column(
            Modifier
                .fillMaxSize()
                .verticalScroll(scroll)
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(top = 18.dp, bottom = 32.dp),
        ) {
            Column(Modifier.padding(horizontal = 24.dp)) {
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.displayLarge,
                    color = Ink,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Liquid Glass widgets & live controls",
                    style = MaterialTheme.typography.bodyMedium,
                    color = InkDim,
                )
            }
            Spacer(Modifier.height(10.dp))
            WidgetSettingsSection(backdrop = backdrop)
        }
    }
}
