package id.ac.uii.tugasku.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun TugasApp(
    modifier: Modifier = Modifier,
    viewModel: TugasViewModel = viewModel(
        factory = TugasViewModel.Factory
    )
) {
    DaftarTugasScreen(
        uiState = viewModel.uiState,
        onDrafBerubah = viewModel::onDrafBerubah,
        onTambah = viewModel::tambahTugas,
        onToggleSelesai = viewModel::onToggleSelesai,
        onSaringanBerubah = viewModel::onSaringanBerubah,
        modifier = modifier
    )
}

//@Composable
//fun TugasApp(modifier: Modifier = Modifier) {
//    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
//        val lebarDp = maxWidth.value.toInt()
//        val duaPanel = lebarDp >= 600
//
//        Column {
//            Text(
//                text = "Lebar tersedia: $lebarDp dp, " +
//                        if (duaPanel) "dua panel" else "satu panel",
//                style = MaterialTheme.typography.bodySmall,
//                color = MaterialTheme.colorScheme.primary,
//                modifier = Modifier.padding(start = 16.dp, top = 8.dp)
//            )
//
//            if (duaPanel) {
//                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
//                    DaftarTugasScreen(modifier = Modifier.weight(1f))
//                    PanelBantuan(modifier = Modifier.weight(1f))
//                }
//            } else {
//                DaftarTugasScreen()
//            }
//        }
//    }
//}
//
//@Composable
//fun PanelBantuan(modifier: Modifier = Modifier) {
//    Card(modifier = modifier.fillMaxWidth().padding(16.dp)) {
//        Column(modifier = Modifier.padding(16.dp)) {
//            Text(
//                text = "Panel kedua",
//                style = MaterialTheme.typography.titleMedium
//            )
//            Text(
//                text = "Panel ini hanya muncul ketika lebar yang " +
//                        "tersedia mencapai 600 dp. Yang menentukan adalah " +
//                        "lebar, bukan orientasi perangkat.",
//                style = MaterialTheme.typography.bodySmall,
//                modifier = Modifier.padding(top = 8.dp)
//            )
//        }
//    }
//}
