package id.ac.uii.tugasku.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import id.ac.uii.tugasku.data.TugasRepository
import id.ac.uii.tugasku.data.TugasRepositoryMemori

class TugasViewModel(
    private val repository: TugasRepository
) : ViewModel() {

    var uiState by mutableStateOf(
        TugasUiState(daftarTugas = repository.ambilSemua())
    )
        private set

    fun onDrafBerubah(nilai: String) {
        uiState = uiState.copy(draf = nilai, pesanKesalahan = null)
    }

    fun tambahTugas() {
        val judul = uiState.draf.trim()
        if (judul.isEmpty()) {
            uiState = uiState.copy(
                pesanKesalahan = "Judul tugas belum diisi."
            )
            return
        }
        repository.tambah(judul, "Belum diisi", "Belum dijadwalkan")
        uiState = uiState.copy(
            draf = "",
            daftarTugas = repository.ambilSemua(),
            pesanKesalahan = null
        )
    }

    fun onToggleSelesai(id: Int) {
        repository.ubahStatus(id)
        uiState = uiState.copy(daftarTugas = repository.ambilSemua())
    }

    fun onSaringanBerubah(pilihan: String) {
        uiState = uiState.copy(saringan = pilihan)
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                TugasViewModel(TugasRepositoryMemori())
            }
        }
    }
}
