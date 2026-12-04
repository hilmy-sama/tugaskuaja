package id.ac.uii.tugasku.data

data class Tugas(
    val id: Int,
    val judul: String,
    val mataKuliah: String,
    val tenggat: String,
    val selesai: Boolean = false
)

val tugasAwal = listOf(
    Tugas(1, "Laporan Praktikum", "Pengembangan Aplikasi Bergerak",
        "28 Nov 2026"),
    Tugas(2, "Kuis MVVM", "Pengembangan Aplikasi Bergerak",
        "30 Nov 2026"),
    Tugas(3, "Revisi Proposal TA", "Metodologi Penelitian",
        "2 Des 2026", selesai = true),
    Tugas(4, "Tugas Normalisasi", "Basis Data", "5 Des 2026"),
    Tugas(5, "Rangkuman Jurnal", "Metodologi Penelitian",
        "8 Des 2026", selesai = true),
    Tugas(6, "Latihan Soal UTS", "Statistika", "10 Des 2026")
)
