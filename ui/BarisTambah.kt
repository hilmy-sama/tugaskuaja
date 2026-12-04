package id.ac.uii.tugasku.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun BarisTambah(
    draf: String,
    pesanKesalahan: String?,
    onDrafBerubah: (String) -> Unit,
    onTambah: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = draf,
                onValueChange = onDrafBerubah,
                label = { Text("Judul tugas baru") },
                isError = pesanKesalahan != null,
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
            Button(onClick = onTambah) {
                Text("Tambah")
            }
        }
        if (pesanKesalahan != null) {
            Text(
                text = pesanKesalahan,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

@Composable
fun BarisSaringan(
    saringan: String,
    onSaringanBerubah: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier.padding(top = 12.dp)
    ) {
        pilihanSaringan.forEach { pilihan ->
            FilterChip(
                selected = pilihan == saringan,
                onClick = { onSaringanBerubah(pilihan) },
                label = { Text(pilihan) }
            )
        }
    }
}
