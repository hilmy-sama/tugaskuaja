package id.ac.uii.tugasku.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.ac.uii.tugasku.data.Tugas
import id.ac.uii.tugasku.data.tugasAwal
import id.ac.uii.tugasku.ui.theme.TugasKuTheme

@Composable
fun TugasItem(
    tugas: Tugas,
    onToggleSelesai: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Checkbox(
                checked = tugas.selesai,
                onCheckedChange = { onToggleSelesai() }
            )
            Column(modifier = Modifier.padding(start = 4.dp)) {
                Text(
                    text = tugas.judul,
                    style = MaterialTheme.typography.titleMedium,
                    textDecoration = if (tugas.selesai) {
                        TextDecoration.LineThrough
                    } else {
                        TextDecoration.None
                    }
                )
                Text(
                    text = tugas.mataKuliah,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                // Peran warna, bukan warna yang ditulis langsung.
                Text(
                    text = if (tugas.selesai) "Selesai" else "Belum selesai",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Preview(showBackground = true, name = "Terang")
@Composable
fun PreviewTerang() {
    TugasKuTheme(darkTheme = false) {
        TugasItem(tugas = tugasAwal.first(), onToggleSelesai = {})
    }
}

@Preview(showBackground = true, name = "Gelap")
@Composable
fun PreviewGelap() {
    TugasKuTheme(darkTheme = true) {
        TugasItem(tugas = tugasAwal.first(), onToggleSelesai = {})
    }
}
