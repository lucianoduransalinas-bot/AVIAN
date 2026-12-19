package cl.nexus.avian.presentation.collection

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import cl.nexus.avian.core.common.formatDate
import cl.nexus.avian.core.common.shareText
import androidx.compose.material3.OutlinedButton
import androidx.compose.ui.platform.LocalContext

@Composable
fun CollectionScreen(onOpen: (Int) -> Unit, vm: CollectionViewModel = viewModel()) {
    val favs by vm.favorites.collectAsState()
    val obs by vm.observations.collectAsState()
    var tab by remember { mutableIntStateOf(0) }
    val ctx = LocalContext.current
    val cardColors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)

    Column(Modifier.fillMaxSize()) {
        Text("Mi colección", style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 8.dp))
        TabRow(selectedTabIndex = tab) {
            Tab(selected = tab == 0, onClick = { tab = 0 }, text = { Text("Favoritas (${favs.size})") })
            Tab(selected = tab == 1, onClick = { tab = 1 }, text = { Text("Observaciones (${obs.size})") })
        }
        if (tab == 0) {
            if (favs.isEmpty()) Text("Aún no tienes favoritas. Toca el corazón en la ficha de una especie.",
                modifier = Modifier.padding(16.dp))
            LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(favs, key = { it.id }) { b ->
                    Card(Modifier.fillMaxWidth().clickable { onOpen(b.id) }, colors = cardColors) {
                        Row(Modifier.padding(start = 14.dp, top = 6.dp, bottom = 6.dp, end = 4.dp),
                            verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f)) {
                                Text(b.commonName, style = MaterialTheme.typography.titleMedium)
                                Text(b.scientificName, style = MaterialTheme.typography.bodyMedium, fontStyle = FontStyle.Italic)
                            }
                            TextButton(onClick = { vm.toggleFavorite(b.id) }) { Text("Quitar") }
                        }
                    }
                }
            }
        } else {
            if (obs.isEmpty()) Text("Aún no tienes observaciones. Regístralas desde la ficha de una especie.",
                modifier = Modifier.padding(16.dp))
            else OutlinedButton(
                onClick = {
                    val lines = obs.joinToString("\n") {
                        "${formatDate(it.dateMillis)} — ${it.commonName} (${it.scientificName})" +
                            if (it.notes.isNotBlank()) ": ${it.notes}" else ""
                    }
                    shareText(ctx, "Mis observaciones de aves (AVIAN):\n$lines")
                },
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)
            ) { Text("Compartir mis observaciones") }
            LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(obs, key = { it.id }) { o ->
                    Card(Modifier.fillMaxWidth().clickable { onOpen(o.speciesId) }, colors = cardColors) {
                        Column(Modifier.padding(14.dp)) {
                            Text(o.commonName, style = MaterialTheme.typography.titleMedium)
                            Text(formatDate(o.dateMillis), style = MaterialTheme.typography.bodySmall)
                            if (o.notes.isNotBlank()) Text(o.notes, style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.padding(top = 6.dp))
                            TextButton(onClick = { vm.deleteObservation(o.id) }) { Text("Eliminar registro") }
                        }
                    }
                }
            }
        }
    }
}
