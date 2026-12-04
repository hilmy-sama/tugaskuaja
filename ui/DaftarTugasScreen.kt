package id.ac.uii.tugasku.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.ac.uii.tugasku.data.Tugas
import id.ac.uii.tugasku.data.tugasAwal

val pilihanSaringan = listOf("Semua", "Belum", "Selesai")

//@Composable
//fun DaftarTugasScreen(modifier: Modifier = Modifier) {
//    var daftar by remember { mutableStateOf(tugasAwal) }
//    var saringan by remember { mutableStateOf("Semua") }
//    var draf by remember { mutableStateOf("") }
//    var pesanKesalahan by remember { mutableStateOf<String?>(null) }
//    var petak by remember { mutableStateOf(false) }
//
//    val tugasTampil = when (saringan) {
//        "Belum" -> daftar.filter { !it.selesai }
//        "Selesai" -> daftar.filter { it.selesai }
//        else -> daftar
//    }
//
//    val toggle: (Int) -> Unit = { id ->
//        daftar = daftar.map {
//            if (it.id == id) it.copy(selesai = !it.selesai) else it
//        }
//    }
//
//    Column(modifier = modifier.fillMaxSize().padding(horizontal = 16.dp)) {
//
//        Row(
//            modifier = Modifier.padding(vertical = 12.dp),
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            Text(
//                text = "TugasKu",
//                style = MaterialTheme.typography.headlineSmall,
//                modifier = Modifier.weight(1f)
//            )
//            TextButton(onClick = { petak = !petak }) {
//                Text(if (petak) "Tampilan daftar" else "Tampilan petak")
//            }
//        }
//
//        BarisTambah(
//            draf = draf,
//            pesanKesalahan = pesanKesalahan,
//            onDrafBerubah = {
//                draf = it
//                pesanKesalahan = null
//            },
//            onTambah = {
//                val judul = draf.trim()
//                if (judul.isEmpty()) {
//                    pesanKesalahan = "Judul tugas belum diisi."
//                } else {
//                    val idBaru = (daftar.maxOfOrNull { it.id } ?: 0) + 1
//                    daftar = daftar + Tugas(
//                        id = idBaru,
//                        judul = judul,
//                        mataKuliah = "Belum diisi",
//                        tenggat = "Belum dijadwalkan"
//                    )
//                    draf = ""
//                }
//            }
//        )
//
//        Row(
//            horizontalArrangement = Arrangement.spacedBy(8.dp),
//            modifier = Modifier.padding(top = 12.dp)
//        ) {
//            pilihanSaringan.forEach { pilihan ->
//                FilterChip(
//                    selected = pilihan == saringan,
//                    onClick = { saringan = pilihan },
//                    label = { Text(pilihan) }
//                )
//            }
//        }
//
//        if (petak) {
//            PetakTugas(daftar = tugasTampil, onToggleSelesai = toggle)
//        } else {
//            LazyColumn(
//                verticalArrangement = Arrangement.spacedBy(8.dp),
//                contentPadding = PaddingValues(vertical = 12.dp)
//            ) {
//                items(tugasTampil, key = { it.id }) { tugas ->
//                    TugasItem(
//                        tugas = tugas,
//                        onToggleSelesai = { toggle(tugas.id) }
//                    )
//                }
//            }
//        }
//    }
//}

@Composable
fun DaftarTugasScreen(
    uiState: TugasUiState,
    onDrafBerubah: (String) -> Unit,
    onTambah: () -> Unit,
    onToggleSelesai: (Int) -> Unit,
    onSaringanBerubah: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Text(
            text = "TugasKu",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(vertical = 12.dp)
        )

        BarisTambah(
            draf = uiState.draf,
            pesanKesalahan = uiState.pesanKesalahan,
            onDrafBerubah = onDrafBerubah,
            onTambah = onTambah
        )

        BarisSaringan(
            saringan = uiState.saringan,
            onSaringanBerubah = onSaringanBerubah
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            items(uiState.tugasTampil, key = { it.id }) { tugas ->
                TugasItem(
                    tugas = tugas,
                    onToggleSelesai = { onToggleSelesai(tugas.id) }
                )
            }
        }
    }
}
