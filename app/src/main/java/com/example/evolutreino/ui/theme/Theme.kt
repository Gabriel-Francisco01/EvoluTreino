package com.example.evolutreino.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val TemaClaro = lightColorScheme(
    primary = VerdeClaro,
    onPrimary = Color.White,
    secondary = VerdeClaro,
    onSecondary = Color.White,
    background = FundoClaro,
    onBackground = TextoClaro,
    surface = FundoClaro,
    onSurface = TextoClaro,
    surfaceVariant = CardClaro,
    surfaceContainerHighest = CardClaro,
    onSurfaceVariant = TextoSecundarioClaro
)

private val TemaEscuro = darkColorScheme(
    primary = VerdeEscuro,
    onPrimary = FundoEscuro,
    secondary = VerdeEscuro,
    onSecondary = FundoEscuro,
    background = FundoEscuro,
    onBackground = TextoEscuro,
    surface = FundoEscuro,
    onSurface = TextoEscuro,
    surfaceVariant = CardEscuro,
    surfaceContainerHighest = CardEscuro,
    onSurfaceVariant = TextoSecundarioEscuro
)

@Composable
fun EvoluTreinoTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        TemaEscuro
    } else {
        TemaClaro
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}