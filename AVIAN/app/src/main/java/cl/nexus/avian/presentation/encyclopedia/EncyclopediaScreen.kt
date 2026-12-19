package cl.nexus.avian.presentation.encyclopedia

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import cl.nexus.avian.core.common.ZONES
import cl.nexus.avian.presentation.components.ConservationBadge

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EncyclopediaScreen(onOpen: (Int) -> Unit, vm: EncyclopediaViewModel = viewModel()) {
    val birds by vm.birds.collectAsState()
    val families by vm.families.collectAsState()
    val query by vm.query.collectAsState()
    val family by vm.family.collectAsState()
    val zone by vm.zone.collectAsState()
    val threatened by vm.threatened.collectAsState()
    val seen by vm.seenIds.collectAsState()

    Column(Modifier.fillMaxSize()) {
        Text("Enciclopedia", style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(start = 16.dp, top = 16.dp))
        OutlinedTextField(
            value = query, onValueChange = { vm.query.value = it }, singleLine = true,
            label = { Text("Buscar por nombre común o científico") },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)
        )
        LazyRow(contentPadding = PaddingValues(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(selected = threatened, onClick = { vm.threatened.value = !threatened },
                    label = { Text("Amenazadas") })
            }
            items(ZONES.keys.toList()) { z ->
                FilterChip(selected = zone == z, onClick = { vm.zone.value = if (zone == z) "" else z }, label = { Text(z) })
            }
            item { FilterChip(selected = family.isEmpty(), onClick = { vm.family.value = "" }, label = { Text("Todas") }) }
            items(families) { f ->
                FilterChip(selected = family == f, onClick = { vm.family.value = if (family == f) "" else f }, label = { Text(f) })
            }
        }
        if (birds.isEmpty()) {
            Text("No hay especies que coincidan con la búsqueda.", modifier = Modifier.padding(16.dp))
        }
        LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(birds, key = { it.id }) { b ->
                Card(
                    modifier = Modifier.fillMaxWidth().clickable { onOpen(b.id) },
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Column(Modifier.padding(14.dp)) {
                        Text(b.commonName, style = MaterialTheme.typography.titleMedium)
                        Text(b.scientificName, style = MaterialTheme.typography.bodyMedium, fontStyle = FontStyle.Italic)
                        Text("${b.family} · ${b.order}", style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(top = 2.dp, bottom = 8.dp))
                        Row {
                            ConservationBadge(b.conservation)
                            if (b.id in seen) Text("  ✓ Vista", style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
            }
        }
    }
}
