package com.example.hrms.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.googlefonts.GoogleFont
import androidx.compose.ui.unit.sp
import com.example.hrms.R

// ── Google Fonts provider ─────────────────────────────────────────────────────
// Downloads Poppins at runtime from Google's font CDN via GMS.
// Requires: implementation("androidx.compose.ui:ui-text-google-fonts:1.7.8") in build.gradle.kts
// and the font_certs.xml file in res/values/.
private val provider = GoogleFont.Provider(
    providerAuthority = "com.google.android.gms.fonts",
    providerPackage   = "com.google.android.gms",
    certificates      = R.array.com_google_android_gms_fonts_certs
)

private val poppinsFont = GoogleFont("Poppins")

// ── Poppins FontFamily ────────────────────────────────────────────────────────
val PoppinsFontFamily = FontFamily(
    Font(googleFont = poppinsFont, fontProvider = provider, weight = FontWeight.Light),
    Font(googleFont = poppinsFont, fontProvider = provider, weight = FontWeight.Light,   style = FontStyle.Italic),
    Font(googleFont = poppinsFont, fontProvider = provider, weight = FontWeight.Normal),
    Font(googleFont = poppinsFont, fontProvider = provider, weight = FontWeight.Medium),
    Font(googleFont = poppinsFont, fontProvider = provider, weight = FontWeight.SemiBold),
    Font(googleFont = poppinsFont, fontProvider = provider, weight = FontWeight.Bold),
)

// ── Material 3 Typography using Poppins ──────────────────────────────────────
val Typography = Typography(
    // Heading – 24sp / SemiBold
    headlineMedium = TextStyle(
        fontFamily    = PoppinsFontFamily,
        fontWeight    = FontWeight.SemiBold,
        fontSize      = 24.sp,
        lineHeight    = 32.sp,
        letterSpacing = 0.sp
    ),
    // Sub-heading – 15sp / Light Italic
    bodyMedium = TextStyle(
        fontFamily    = PoppinsFontFamily,
        fontWeight    = FontWeight.Light,
        fontStyle     = FontStyle.Italic,
        fontSize      = 15.sp,
        lineHeight    = 22.sp,
        letterSpacing = 0.25.sp
    ),
    // Normal body copy
    bodyLarge = TextStyle(
        fontFamily    = PoppinsFontFamily,
        fontWeight    = FontWeight.Normal,
        fontSize      = 16.sp,
        lineHeight    = 24.sp,
        letterSpacing = 0.5.sp
    ),
    // Labels / captions
    labelSmall = TextStyle(
        fontFamily    = PoppinsFontFamily,
        fontWeight    = FontWeight.Medium,
        fontSize      = 12.sp,
        lineHeight    = 16.sp,
        letterSpacing = 0.4.sp
    ),
    // Card titles
    titleMedium = TextStyle(
        fontFamily    = PoppinsFontFamily,
        fontWeight    = FontWeight.SemiBold,
        fontSize      = 18.sp,
        lineHeight    = 26.sp,
        letterSpacing = 0.15.sp
    )
)