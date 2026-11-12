package com.kwbs.encomendou.ui.util

import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object FormatUtils {
    private val localePtBr = Locale.Builder().setLanguage("pt").setRegion("BR").build()

    fun formatarMoeda(valor: Double): String {
        val formatter = NumberFormat.getCurrencyInstance(localePtBr)
        return formatter.format(valor)
    }

    fun formatarData(epochMillis: Long): String {
        if (epochMillis <= 0) return ""
        val formatter = SimpleDateFormat("dd/MM/yyyy", localePtBr)
        return formatter.format(Date(epochMillis))
    }

    fun formatarDataExtensa(epochMillis: Long): String {
        if (epochMillis <= 0) return ""
        val formatter = SimpleDateFormat("EEEE, dd 'de' MMMM", localePtBr)
        return formatter.format(Date(epochMillis)).replaceFirstChar { it.uppercase() }
    }
}
