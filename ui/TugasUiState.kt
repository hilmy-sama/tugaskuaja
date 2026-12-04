package id.ac.uii.tugasku.ui


import id.ac.uii.tugasku.data.Tugas

data class TugasUiState(
    val daftarTugas: List<Tugas> = emptyList(),
    val saringan: String = "Semua",
    val draf: String = "",
    val pesanKesalahan: String? = null
) {
    val tugasTampil: List<Tugas>
        get() = when (saringan) {
            "Belum" -> daftarTugas.filter { !it.selesai }
            "Selesai" -> daftarTugas.filter { it.selesai }
            else -> daftarTugas
        }

    val jumlahSelesai: Int
        get() = daftarTugas.count { it.selesai }
}

//val pilihanSaringan = listOf("Semua", "Belum", "Selesai")
