package com.example.testingg.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import com.example.testingg.R

@Composable
fun fontKonfiguration(): Map<String, FontFamily> {
    return remember {
        mapOf(
            "poppins_bold" to FontFamily(Font(R.font.poppins_bold)),
            "poppins_semibold" to FontFamily(Font(R.font.poppins_semibold)),
            "inter_bold" to FontFamily(Font(R.font.inter_bold)),
            "inter_ekstrabold" to FontFamily(Font(R.font.inter_ekstrabold)),
            "inter_light" to FontFamily(Font(R.font.inter_light)),
            "inter_medium" to FontFamily(Font(R.font.inter_medium)),
            "inter_regular" to FontFamily(Font(R.font.inter_regular)),
            "inter_semibold" to FontFamily(Font(R.font.inter_semibold)),
            "inter_italic" to FontFamily(Font(R.font.inter_italic)),
            "amiri_bold" to FontFamily(Font(R.font.amiri_bold)),
            "amiri_bolditalic" to FontFamily(Font(R.font.amiri_bolditalic)),
            "amiri_italic" to FontFamily(Font(R.font.amiri_italic)),
            "amiri_regular" to FontFamily(Font(R.font.amiri_regular))
        )
    }
}