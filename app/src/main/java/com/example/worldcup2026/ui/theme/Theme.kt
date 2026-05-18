// ui/theme/Theme.kt
package com.example.worldcup2026.ui.theme

import android.app.Activity
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import com.example.worldcup2026.R

private val WC26ColorScheme = darkColorScheme(
    primary                = GoldPrimary,
    onPrimary              = NavyDeep,
    primaryContainer       = GoldDim,
    onPrimaryContainer     = GoldLight,
    secondary              = White87,
    onSecondary            = NavyDeep,
    secondaryContainer     = NavyLight,
    onSecondaryContainer   = White87,
    tertiary               = OwnedGreen,
    onTertiary             = NavyDeep,
    tertiaryContainer      = OwnedGreenDim,
    onTertiaryContainer    = OwnedGreen,
    background             = NavyDeep,
    onBackground           = White87,
    surface                = NavyDark,
    onSurface              = White87,
    surfaceVariant         = NavyMid,
    onSurfaceVariant       = White60,
    outline                = OutlineSubtle,
    outlineVariant         = OutlineMid,
    error                  = MissingRed,
    onError                = White100,
)

@Composable
fun WorldCup2026Theme(content: @Composable () -> Unit) {
    val view = LocalView.current
    val context = LocalContext.current

    // ── Proveri da li slika postoji ──────────────────────────
    val hasBackground = remember {
        try {
            context.resources.getDrawable(R.drawable.background_wc26, null)
            true
        } catch (e: Exception) {
            false
        }
    }

    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            @Suppress("DEPRECATION")
            window.statusBarColor = Color.Transparent.toArgb()
            @Suppress("DEPRECATION")
            window.navigationBarColor = NavyDeep.toArgb()
        }
    }

    MaterialTheme(
        colorScheme = WC26ColorScheme,
        typography = Typography()
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            if (hasBackground) {
                Image(
                    painter = painterResource(id = R.drawable.background_wc26),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }
            content()
        }
    }
}