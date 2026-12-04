package id.ac.uii.tugasku

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import id.ac.uii.tugasku.data.tugasAwal
import id.ac.uii.tugasku.ui.DaftarTugasScreen
import id.ac.uii.tugasku.ui.TugasApp
import id.ac.uii.tugasku.ui.TugasUiState
import id.ac.uii.tugasku.ui.theme.TugasKuTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TugasKuTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { pad ->
                    TugasApp(modifier = Modifier.padding(pad))
                }
            }
        }
    }
}

//@Preview(showBackground = true, name = "Ada kesalahan")
//@Composable
//fun PreviewAdaKesalahan() {
//    TugasKuTheme {
//        DaftarTugasScreen(
//            uiState = TugasUiState(
//                daftarTugas = tugasAwal,
//                saringan = "Belum",
//                pesanKesalahan = "Judul tugas belum diisi."
//            ),
//            onDrafBerubah = {},
//            onTambah = {},
//            onToggleSelesai = {},
//            onSaringanBerubah = {}
//        )
//    }
//}
