package com.closera.app.domain.model

import androidx.compose.ui.unit.LayoutDirection
import java.util.Locale

enum class AppLanguage(
    val code: String,
    val layoutDirection: LayoutDirection,
) {
    ARABIC(code = "ar", layoutDirection = LayoutDirection.Rtl),
    ENGLISH(code = "en", layoutDirection = LayoutDirection.Ltr);

    fun toLocale(): Locale = Locale.forLanguageTag(code)

    companion object {
        val DEFAULT: AppLanguage = ARABIC

        fun fromCode(code: String?): AppLanguage =
            entries.firstOrNull { it.code == code } ?: DEFAULT
    }
}
