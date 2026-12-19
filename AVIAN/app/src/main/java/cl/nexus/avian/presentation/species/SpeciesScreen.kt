package cl.nexus.avian.presentation.species

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import cl.nexus.avian.core.common.formatDate
import cl.nexus.avian.core.common.todayUtcMillis
import cl.nexus.avian.data.local.AvianDatabase
import cl.nexus.avian.data.local.BirdSpecies
import cl.nexus.avian.presentation.collection.CollectionViewModel
import cl.nexus.avian.core.common.shareText
import androidx.compose.material3.OutlinedButton
import cl.nexus.avian.presentation.components.ConservationBadge
import cl.nexus.avian.presentation.components.conservationLabel
import coil.compose.AsyncImage

@Composable
fun SpeciesScreen(id: Int, onBack: () -> Unit) {
    val dao = AvianDatabase.get(LocalContext.current).birdDao()
    val bird by remember(id) { dao.byId(id) }.collectAsState(initial = null)
    bird?.let { SpeciesContent(it, onBack) }
}

@Composable
private fun SpeciesContent(b: BirdSpecies, onBack: () -> Unit, vm: CollectionViewModel = viewModel()) {
    val favIds by vm.favoriteIds.collectAsState()
    val isFav = b.id in favIds
    var showDialog by remember { mutableStateOf(false) }
    val ctx = LocalContext.current
    // Foto local opcional: app/src/main/assets/birds/<id>.jpg
    val hasPhoto = remember(b.id) {
        try { ctx.assets.open("birds/${b.id}.jpg").close(); true } catch (e: Exception) { false }
    }

    if (showDialog) {
        ObservationDialog(
            speciesName = b.commonName,
            onDismiss = { showDialog = false },
            onSave = { date, notes -> vm.addObservation(b.id, date, notes); showDialog = false }
        )
    }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = onBack) { Text("← Volver") }
            IconButton(onClick = { vm.toggleFavorite(b.id) }) {
                Icon(Icons.Filled.Favorite,
                    contentDescription = if (isFav) "Quitar de favoritas" else "Guardar en favoritas",
                    tint = if (isFav) MaterialTheme.colorScheme.primary else Color(0xFFB9BFBC))
            }
        }
        if (hasPhoto) {
            AsyncImage(
                model = "file:///android_asset/birds/${b.id}.jpg",
                contentDescription = b.commonName,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth().height(200.dp).padding(horizontal = 16.dp).clip(MaterialTheme.shapes.large)
            )
        } else {
            Box(
                Modifier.fillMaxWidth().height(160.dp).padding(horizontal = 16.dp)
                    .background(MaterialTheme.colorScheme.primaryContainer, MaterialTheme.shapes.large),
                contentAlignment = Alignment.Center
            ) {
                Text("Fotografía pendiente", style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary)
            }
        }
        Column(Modifier.padding(16.dp)) {
            Text(b.commonName, style = MaterialTheme.typography.headlineMedium)
            Text(b.scientificName, style = MaterialTheme.typography.titleMedium, fontStyle = FontStyle.Italic)
            Text("${b.family} · ${b.order}", style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 2.dp, bottom = 10.dp))
            ConservationBadge(b.conservation)
            Button(onClick = { showDialog = true }, modifier = Modifier.fillMaxWidth().padding(top = 16.dp)) {
                Text("Registrar observación")
            }
            OutlinedButton(
                onClick = {
                    shareText(ctx, "${b.commonName} (${b.scientificName})\n${b.family} · ${b.order}\n\n" +
                        "${b.description}\nHábitat: ${b.habitat}\n" +
                        "Estado de conservación: ${conservationLabel(b.conservation)} (${b.conservation})\n\n— Enviado desde AVIAN")
                },
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
            ) { Text("Compartir ficha") }
            Section("Descripción", b.description)
            Section("Tamaño aproximado", b.size)
            Section("Alimentación", b.diet)
            Section("Hábitat", b.habitat)
            Section("Distribución en Chile", b.distribution)
            Section("Comportamiento", b.behavior)
            Section("Reproducción", b.reproduction)
            Section("Fuente y estado del dato", "${b.source}. Estado: ${b.dataStatus}.")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ObservationDialog(speciesName: String, onDismiss: () -> Unit, onSave: (Long, String) -> Unit) {
    var notes by remember { mutableStateOf("") }
    var showPicker by remember { mutableStateOf(false) }
    val state = rememberDatePickerState(initialSelectedDateMillis = todayUtcMillis())
    val date = state.selectedDateMillis ?: todayUtcMillis()

    if (showPicker) {
        DatePickerDialog(
            onDismissRequest = { showPicker = false },
            confirmButton = { TextButton(onClick = { showPicker = false }) { Text("Aceptar") } }
        ) { DatePicker(state = state) }
    }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Registrar observación") },
        text = {
            Column {
                Text(speciesName, style = MaterialTheme.typography.titleSmall)
                TextButton(onClick = { showPicker = true }) { Text("Fecha: ${formatDate(date)}") }
                OutlinedTextField(
                    value = notes, onValueChange = { notes = it },
                    label = { Text("Notas (lugar, cantidad, conducta)") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = { TextButton(onClick = { onSave(date, notes) }) { Text("Guardar") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancelar") } }
    )
}

@Composable
private fun Section(title: String, body: String) {
    Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(top = 16.dp))
    Text(body, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(top = 2.dp))
}
