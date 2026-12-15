package hr.ferit.dnevnik_troskova

import androidx.compose.ui.graphics.Color
import java.time.LocalDate


enum class Kategorija(val naziv: String, val ikona: String, val boja: Color) {
    HRANA("Hrana", "🍔", Color(0xFFEF6C00)),
    PRIJEVOZ("Prijevoz", "🚌", Color(0xFF1E88E5)),
    RACUNI("Računi", "🧾", Color(0xFF8E24AA)),
    ZABAVA("Zabava", "🎬", Color(0xFFD81B60)),
    ODJECA("Odjeća", "👕", Color(0xFF00897B)),
    OSTALO("Ostalo", "📦", Color(0xFF6D4C41))
}


data class Trosak(
    val id: Int,
    val iznos: Double,
    val kategorija: Kategorija,
    val datum: LocalDate,
    val biljeska: String? = null
)