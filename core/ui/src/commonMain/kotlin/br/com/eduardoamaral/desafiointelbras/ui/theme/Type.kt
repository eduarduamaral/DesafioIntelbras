package br.com.eduardoamaral.desafiointelbras.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import br.com.eduardoamaral.desafiointelbras.core.ui.resources.Res
import br.com.eduardoamaral.desafiointelbras.core.ui.resources.open_sans_regular
import br.com.eduardoamaral.desafiointelbras.core.ui.resources.open_sans_semibold
import org.jetbrains.compose.resources.Font

/**
 * Open Sans (Google Fonts, licença OFL), empacotada em composeResources/font. Empacotar evita depender
 * do Google Play Services para baixar a fonte e garante o visual também offline.
 * O guia usa só dois pesos: Regular (400) e SemiBold (600).
 */
@Composable
fun appTypography(): Typography {
    // Font(Res.font...) é @Composable no Compose Resources: a tipografia nasce dentro da composição.
    val openSans = FontFamily(
        Font(Res.font.open_sans_regular, FontWeight.Normal),
        Font(Res.font.open_sans_semibold, FontWeight.SemiBold),
    )
    return remember(openSans) { buildTypography(openSans) }
}

private fun TextStyle.withFont(family: FontFamily, weight: FontWeight = FontWeight.Normal) =
    copy(fontFamily = family, fontWeight = weight)

private fun buildTypography(openSans: FontFamily) = headingTypography(openSans).copy(
    bodyLarge = TextStyle(
        fontFamily = openSans,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 22.sp,
    ),
    bodyMedium = TextStyle(
        fontFamily = openSans,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
    ),
    // Subtítulos: "3 dispositivos", serial/MAC na lista
    bodySmall = TextStyle(
        fontFamily = openSans,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    ),
    labelLarge = TextStyle(
        fontFamily = openSans,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 20.sp,
    ),
    labelMedium = TextStyle(
        fontFamily = openSans,
        fontWeight = FontWeight.Normal,
        fontSize = 13.sp,
        lineHeight = 18.sp,
    ),
    labelSmall = TextStyle(
        fontFamily = openSans,
        fontWeight = FontWeight.Normal,
        fontSize = 11.sp,
        lineHeight = 16.sp,
    ),
)

/** Estilos de título (display a title); o texto corrido e os rótulos ficam em buildTypography. */
private fun headingTypography(openSans: FontFamily, default: Typography = Typography()) = Typography(
    displayLarge = default.displayLarge.withFont(openSans),
    displayMedium = default.displayMedium.withFont(openSans),
    displaySmall = default.displaySmall.withFont(openSans),
    headlineLarge = default.headlineLarge.withFont(openSans, FontWeight.SemiBold),
    headlineMedium = default.headlineMedium.withFont(openSans, FontWeight.SemiBold),
    // "Meus dispositivos"
    headlineSmall = TextStyle(
        fontFamily = openSans,
        fontWeight = FontWeight.SemiBold,
        fontSize = 22.sp,
        lineHeight = 28.sp,
    ),
    // Títulos das barras: "Novo dispositivo", "Informações"
    titleLarge = TextStyle(
        fontFamily = openSans,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 26.sp,
    ),
    // Nome do dispositivo na lista e nos cards
    titleMedium = TextStyle(
        fontFamily = openSans,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 22.sp,
    ),
    titleSmall = TextStyle(
        fontFamily = openSans,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 20.sp,
    ),
)
