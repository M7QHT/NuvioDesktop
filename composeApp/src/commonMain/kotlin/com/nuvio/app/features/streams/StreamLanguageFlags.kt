package com.nuvio.app.features.streams

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.nuvio.app.core.ui.NuvioTokens
import com.nuvio.app.core.ui.nuvio
import com.nuvio.app.features.debrid.DebridStreamLanguage
import kotlin.io.encoding.Base64
import kotlin.io.encoding.ExperimentalEncodingApi

/**
 * Compact badge showing a language's flag icon and short uppercase code (e.g. AR, EN).
 */
@Composable
internal fun StreamLanguageBadge(
    language: DebridStreamLanguage,
    isSubtitle: Boolean = false,
    modifier: Modifier = Modifier,
) {
    val tokens = MaterialTheme.nuvio
    val badgeShape = StreamBadgeChipDefaults.shape
    val codeText = if (language == DebridStreamLanguage.MULTI) "MULTI" else language.code.uppercase()
    Row(
        modifier = modifier
            .height(StreamBadgeChipSize.STREAM.containerHeight)
            .clip(badgeShape)
            .background(tokens.colors.surfacePopover)
            .border(tokens.borders.thin, tokens.colors.borderSubtle, badgeShape)
            .padding(horizontal = StreamBadgeChipDefaults.fileSizeHorizontalPadding),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        LanguageFlagIcon(language = language)
        Text(
            text = if (isSubtitle) "SUB $codeText" else codeText,
            style = MaterialTheme.typography.labelSmall.copy(
                fontSize = StreamBadgeChipDefaults.fileSizeFontSize,
                lineHeight = StreamBadgeChipDefaults.fileSizeLineHeight,
                fontWeight = FontWeight.Bold,
                letterSpacing = StreamBadgeChipDefaults.fileSizeLetterSpacing,
            ),
            color = tokens.colors.textPrimary,
        )
    }
}

/**
 * Crisp vector-drawn flag icon so flags render consistently on Windows regardless of emoji font support.
 */
@Composable
internal fun LanguageFlagIcon(
    language: DebridStreamLanguage,
    width: Dp = 16.dp,
    height: Dp = 11.dp,
    modifier: Modifier = Modifier,
) {
    val shape = RoundedCornerShape(2.dp)
    Canvas(
        modifier = modifier
            .size(width = width, height = height)
            .clip(shape)
            .border(0.5.dp, Color.White.copy(alpha = 0.25f), shape),
    ) {
        when (language) {
            DebridStreamLanguage.AR -> drawSaudiFlag()
            DebridStreamLanguage.EN -> drawUsFlag()
            DebridStreamLanguage.FR -> drawVerticalTricolor(Color(0xFF0055A4), Color.White, Color(0xFFEF4135))
            DebridStreamLanguage.IT -> drawVerticalTricolor(Color(0xFF009246), Color.White, Color(0xFFCE2B37))
            DebridStreamLanguage.DE -> drawHorizontalTricolor(Color(0xFF1A1A1A), Color(0xFFDD0000), Color(0xFFFFCE00))
            DebridStreamLanguage.ES -> drawSpainFlag()
            DebridStreamLanguage.PT -> drawPortugalFlag()
            DebridStreamLanguage.PL -> drawHorizontalBicolor(Color.White, Color(0xFFDC143C))
            DebridStreamLanguage.CS -> drawCzechFlag()
            DebridStreamLanguage.LA -> drawVerticalTricolor(Color(0xFF006847), Color.White, Color(0xFFCE1126))
            DebridStreamLanguage.JA -> drawJapanFlag()
            DebridStreamLanguage.KO -> drawKoreaFlag()
            DebridStreamLanguage.ZH -> drawChinaFlag()
            DebridStreamLanguage.HI -> drawIndiaFlag()
            DebridStreamLanguage.MULTI,
            DebridStreamLanguage.UNKNOWN,
            -> drawMultiGlobe()
        }
    }
}

private fun DrawScope.drawSaudiFlag() {
    drawRect(Color(0xFF006C35))
    // Stylized white shahada script + sword bar
    drawRect(
        color = Color.White,
        topLeft = Offset(size.width * 0.22f, size.height * 0.30f),
        size = Size(size.width * 0.56f, size.height * 0.16f),
    )
    drawRect(
        color = Color.White,
        topLeft = Offset(size.width * 0.24f, size.height * 0.62f),
        size = Size(size.width * 0.52f, size.height * 0.10f),
    )
}

private fun DrawScope.drawUsFlag() {
    val stripeH = size.height / 7f
    for (i in 0 until 7) {
        drawRect(
            color = if (i % 2 == 0) Color(0xFFB22234) else Color.White,
            topLeft = Offset(0f, i * stripeH),
            size = Size(size.width, stripeH + 0.5f),
        )
    }
    drawRect(
        color = Color(0xFF3C3B6E),
        topLeft = Offset.Zero,
        size = Size(size.width * 0.45f, size.height * 0.57f),
    )
}

private fun DrawScope.drawVerticalTricolor(left: Color, mid: Color, right: Color) {
    val w = size.width / 3f
    drawRect(left, Offset(0f, 0f), Size(w + 0.5f, size.height))
    drawRect(mid, Offset(w, 0f), Size(w + 0.5f, size.height))
    drawRect(right, Offset(w * 2f, 0f), Size(w + 0.5f, size.height))
}

private fun DrawScope.drawHorizontalTricolor(top: Color, mid: Color, bottom: Color) {
    val h = size.height / 3f
    drawRect(top, Offset(0f, 0f), Size(size.width, h + 0.5f))
    drawRect(mid, Offset(0f, h), Size(size.width, h + 0.5f))
    drawRect(bottom, Offset(0f, h * 2f), Size(size.width, h + 0.5f))
}

private fun DrawScope.drawHorizontalBicolor(top: Color, bottom: Color) {
    val h = size.height / 2f
    drawRect(top, Offset(0f, 0f), Size(size.width, h + 0.5f))
    drawRect(bottom, Offset(0f, h), Size(size.width, h + 0.5f))
}

private fun DrawScope.drawSpainFlag() {
    drawRect(Color(0xFFAA151B), Offset(0f, 0f), Size(size.width, size.height * 0.25f))
    drawRect(Color(0xFFF1BF00), Offset(0f, size.height * 0.25f), Size(size.width, size.height * 0.50f))
    drawRect(Color(0xFFAA151B), Offset(0f, size.height * 0.75f), Size(size.width, size.height * 0.25f))
}

private fun DrawScope.drawPortugalFlag() {
    drawRect(Color(0xFF006600), Offset(0f, 0f), Size(size.width * 0.4f, size.height))
    drawRect(Color(0xFFFF0000), Offset(size.width * 0.4f, 0f), Size(size.width * 0.6f, size.height))
    drawCircle(Color(0xFFFFCC00), radius = size.height * 0.22f, center = Offset(size.width * 0.4f, size.height * 0.5f))
}

private fun DrawScope.drawCzechFlag() {
    drawHorizontalBicolor(Color.White, Color(0xFFD7141A))
    val triangle = Path().apply {
        moveTo(0f, 0f)
        lineTo(size.width * 0.5f, size.height * 0.5f)
        lineTo(0f, size.height)
        close()
    }
    drawPath(triangle, Color(0xFF11457E))
}

private fun DrawScope.drawJapanFlag() {
    drawRect(Color.White)
    drawCircle(Color(0xFFBC002D), radius = size.height * 0.30f, center = Offset(size.width * 0.5f, size.height * 0.5f))
}

private fun DrawScope.drawKoreaFlag() {
    drawRect(Color.White)
    val c = Offset(size.width * 0.5f, size.height * 0.5f)
    val r = size.height * 0.28f
    drawArc(Color(0xFFCD2E3A), startAngle = 180f, sweepAngle = 180f, useCenter = true, topLeft = Offset(c.x - r, c.y - r), size = Size(r * 2f, r * 2f))
    drawArc(Color(0xFF0047A0), startAngle = 0f, sweepAngle = 180f, useCenter = true, topLeft = Offset(c.x - r, c.y - r), size = Size(r * 2f, r * 2f))
}

private fun DrawScope.drawChinaFlag() {
    drawRect(Color(0xFFDE2910))
    drawCircle(Color(0xFFFFDE00), radius = size.height * 0.18f, center = Offset(size.width * 0.22f, size.height * 0.32f))
}

private fun DrawScope.drawIndiaFlag() {
    drawHorizontalTricolor(Color(0xFFFF9933), Color.White, Color(0xFF138808))
    drawCircle(Color(0xFF000080), radius = size.height * 0.12f, center = Offset(size.width * 0.5f, size.height * 0.5f))
}

private fun DrawScope.drawMultiGlobe() {
    drawRect(Color(0xFF1E3A5F))
    val c = Offset(size.width * 0.5f, size.height * 0.5f)
    val r = size.height * 0.36f
    drawCircle(Color(0xFF60A5FA), radius = r, center = c, style = Stroke(width = 1.2f))
    drawLine(Color(0xFF60A5FA), Offset(c.x - r, c.y), Offset(c.x + r, c.y), strokeWidth = 1.0f)
    drawLine(Color(0xFF60A5FA), Offset(c.x, c.y - r), Offset(c.x, c.y + r), strokeWidth = 1.0f)
}

/**
 * Generates an inline SVG pill data URI (flag + code / SUB code) for the HTML player HUD.
 */
@OptIn(ExperimentalEncodingApi::class)
internal fun languageBadgeSvgDataUri(
    language: DebridStreamLanguage,
    isSubtitle: Boolean = false,
): String {
    val code = if (language == DebridStreamLanguage.MULTI) "MULTI" else language.code.uppercase()
    val text = if (isSubtitle) "SUB $code" else code
    val pillWidth = when {
        isSubtitle && language == DebridStreamLanguage.MULTI -> 76
        isSubtitle -> 62
        language == DebridStreamLanguage.MULTI -> 54
        else -> 40
    }
    val flagSvg = when (language) {
        DebridStreamLanguage.AR ->
            "<rect width='16' height='11' fill='#006C35'/>" +
                "<rect x='3.5' y='3.2' width='9' height='1.8' fill='#FFFFFF'/>" +
                "<rect x='3.8' y='6.8' width='8.4' height='1.1' fill='#FFFFFF'/>"
        DebridStreamLanguage.EN ->
            "<rect width='16' height='11' fill='#FFFFFF'/>" +
                "<rect y='0' width='16' height='1.6' fill='#B22234'/>" +
                "<rect y='3.1' width='16' height='1.6' fill='#B22234'/>" +
                "<rect y='6.3' width='16' height='1.6' fill='#B22234'/>" +
                "<rect y='9.4' width='16' height='1.6' fill='#B22234'/>" +
                "<rect width='7.2' height='6.3' fill='#3C3B6E'/>"
        DebridStreamLanguage.FR ->
            "<rect x='0' width='5.4' height='11' fill='#0055A4'/>" +
                "<rect x='5.3' width='5.4' height='11' fill='#FFFFFF'/>" +
                "<rect x='10.6' width='5.4' height='11' fill='#EF4135'/>"
        DebridStreamLanguage.IT ->
            "<rect x='0' width='5.4' height='11' fill='#009246'/>" +
                "<rect x='5.3' width='5.4' height='11' fill='#FFFFFF'/>" +
                "<rect x='10.6' width='5.4' height='11' fill='#CE2B37'/>"
        DebridStreamLanguage.DE ->
            "<rect y='0' width='16' height='3.7' fill='#1A1A1A'/>" +
                "<rect y='3.6' width='16' height='3.7' fill='#DD0000'/>" +
                "<rect y='7.3' width='16' height='3.7' fill='#FFCE00'/>"
        DebridStreamLanguage.ES ->
            "<rect y='0' width='16' height='2.8' fill='#AA151B'/>" +
                "<rect y='2.7' width='16' height='5.6' fill='#F1BF00'/>" +
                "<rect y='8.2' width='16' height='2.8' fill='#AA151B'/>"
        DebridStreamLanguage.PT ->
            "<rect x='0' width='6.4' height='11' fill='#006600'/>" +
                "<rect x='6.4' width='9.6' height='11' fill='#FF0000'/>" +
                "<circle cx='6.4' cy='5.5' r='2.4' fill='#FFCC00'/>"
        DebridStreamLanguage.PL ->
            "<rect y='0' width='16' height='5.5' fill='#FFFFFF'/>" +
                "<rect y='5.5' width='16' height='5.5' fill='#DC143C'/>"
        DebridStreamLanguage.CS ->
            "<rect y='0' width='16' height='5.5' fill='#FFFFFF'/>" +
                "<rect y='5.5' width='16' height='5.5' fill='#D7141A'/>" +
                "<polygon points='0,0 8,5.5 0,11' fill='#11457E'/>"
        DebridStreamLanguage.LA ->
            "<rect x='0' width='5.4' height='11' fill='#006847'/>" +
                "<rect x='5.3' width='5.4' height='11' fill='#FFFFFF'/>" +
                "<rect x='10.6' width='5.4' height='11' fill='#CE1126'/>"
        DebridStreamLanguage.JA ->
            "<rect width='16' height='11' fill='#FFFFFF'/>" +
                "<circle cx='8' cy='5.5' r='3.3' fill='#BC002D'/>"
        DebridStreamLanguage.KO ->
            "<rect width='16' height='11' fill='#FFFFFF'/>" +
                "<path d='M5,5.5 A3,3 0 0,1 11,5.5 Z' fill='#CD2E3A'/>" +
                "<path d='M5,5.5 A3,3 0 0,0 11,5.5 Z' fill='#0047A0'/>"
        DebridStreamLanguage.ZH ->
            "<rect width='16' height='11' fill='#DE2910'/>" +
                "<circle cx='3.5' cy='3.5' r='2' fill='#FFDE00'/>"
        DebridStreamLanguage.HI ->
            "<rect y='0' width='16' height='3.7' fill='#FF9933'/>" +
                "<rect y='3.6' width='16' height='3.7' fill='#FFFFFF'/>" +
                "<rect y='7.3' width='16' height='3.7' fill='#138808'/>" +
                "<circle cx='8' cy='5.5' r='1.3' fill='#000080'/>"
        DebridStreamLanguage.MULTI,
        DebridStreamLanguage.UNKNOWN,
        ->
            "<rect width='16' height='11' fill='#1E3A5F'/>" +
                "<circle cx='8' cy='5.5' r='4' fill='none' stroke='#60A5FA' stroke-width='1.1'/>" +
                "<line x1='4' y1='5.5' x2='12' y2='5.5' stroke='#60A5FA' stroke-width='1'/>" +
                "<line x1='8' y1='1.5' x2='8' y2='9.5' stroke='#60A5FA' stroke-width='1'/>"
    }
    val svg = "<svg xmlns='http://www.w3.org/2000/svg' width='$pillWidth' height='16' viewBox='0 0 $pillWidth 16'>" +
        "<rect x='0.5' y='0.5' width='${pillWidth - 1}' height='15' rx='3' fill='#1A1E24' stroke='rgba(255,255,255,0.22)'/>" +
        "<g transform='translate(4, 2.5)'>" +
        "<clipPath id='c'><rect width='16' height='11' rx='1.5'/></clipPath>" +
        "<g clip-path='url(#c)'>$flagSvg</g>" +
        "<rect width='16' height='11' rx='1.5' fill='none' stroke='rgba(255,255,255,0.25)' stroke-width='0.5'/>" +
        "</g>" +
        "<text x='23.5' y='11.3' fill='#FFFFFF' font-family='Segoe UI,Arial,sans-serif' font-size='9.2' font-weight='700'>$text</text>" +
        "</svg>"
    return "data:image/svg+xml;base64," + Base64.encode(svg.encodeToByteArray())
}
