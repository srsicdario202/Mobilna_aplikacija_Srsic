package hr.ferit.dnevnik_troskova

import java.time.LocalDate

fun primjeriTroskova(): List {
    val danas = LocalDate.now()
    val prviUMjesecu = danas.withDayOfMonth(1)
    fun prije(dana: Long): LocalDate = maxOf(danas.minusDays(dana), prviUMjesecu)

    return listOf(
        Trosak(1, 4.50, Kategorija.HRANA, prije(0), "Doručak u pekari"),
        Trosak(2, 1.20, Kategorija.PRIJEVOZ, prije(0), "Autobusna karta"),
        Trosak(3, 12.99, Kategorija.ZABAVA, prije(1), "Kino s ekipom"),
        Trosak(4, 35.00, Kategorija.RACUNI, prije(1), "Račun za mobitel"),
        Trosak(5, 8.40, Kategorija.HRANA, prije(2)),
        Trosak(6, 29.90, Kategorija.ODJECA, prije(3), "Majica"),
        Trosak(7, 15.00, Kategorija.OSTALO, prije(4), "Poklon za rođendan"),
        Trosak(8, 22.60, Kategorija.HRANA, prije(5), "Tjedna kupnja")
    )
}