package com.example.bookjournal.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
//    primary = Purple40,
//    secondary = PurpleGrey40,
//    tertiary = Pink40
    primary = Beige,

    // Color secundario: Para elementos menos prominentes como filtros o iconos secundarios.
    secondary = Verde,

    // Color terciario: Para acentos o destacar elementos.
    tertiary = MarronClaro,

    background = Verde,

    // Color de superficie: El color de los componentes que van sobre el fondo, como las Cards.
    surface = Beige, // #e7d0a7
    surfaceVariant = MarronClaro,
    surfaceTint = Beige,

    // Color del texto/iconos SOBRE el color primario
    // Un blanco o un beige muy claro funcionará bien.
    onPrimary = Beige,

    // Color del texto/iconos SOBRE el color secundario
    onSecondary = Beige,

    // Color del texto/iconos SOBRE el color terciario
    onTertiary = Beige,

    // Color del texto/iconos SOBRE el color de fondo
    // Aquí es crucial el contraste. El marrón oscuro es perfecto.
    onBackground = MarronRojizo,

    // Color del texto/iconos SOBRE el color de superficie (Beige).
    // También usamos el marrón oscuro para la legibilidad.
    onSurface = MarrronOscuro, // #452e1d

    onTertiaryContainer = Beige,
    onSecondaryContainer = Verde,
    onPrimaryContainer = MarrronOscuro,
    secondaryContainer = MarronClaro

    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

@Composable
fun BookJournalTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}