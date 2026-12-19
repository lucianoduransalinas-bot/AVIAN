package cl.nexus.avian.presentation.about

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import cl.nexus.avian.core.common.Settings
import cl.nexus.avian.presentation.home.HomeViewModel

@Composable
fun AboutScreen(onBack: () -> Unit, vm: HomeViewModel = viewModel()) {
    val ctx = LocalContext.current
    val all by vm.all.collectAsState()
    val version = remember {
        try { ctx.packageManager.getPackageInfo(ctx.packageName, 0).versionName ?: "" } catch (e: Exception) { "" }
    }
    var para by remember { mutableStateOf(Settings.para.value) }
    var de by remember { mutableStateOf(Settings.de.value) }
    var mensaje by remember { mutableStateOf(Settings.mensaje.value) }
    var saved by remember { mutableStateOf(false) }
    val pending = all.count { it.dataStatus.startsWith("Por verificar") }
    val gray = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        TextButton(onClick = onBack) { Text("← Volver") }
        Column(Modifier.padding(horizontal = 24.dp, vertical = 8.dp)) {
            Text("Sobre AVIAN", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.primary)
            Text("Versión $version · ${all.size} aves de Chile · funciona sin Internet",
                style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 4.dp))

            Card(Modifier.fillMaxWidth().padding(top = 16.dp), colors = gray) {
                Column(Modifier.padding(16.dp)) {
                    Text("Estado de los datos", style = MaterialTheme.typography.titleMedium)
                    Text("$pending de ${all.size} fichas aún están por verificar. Contrástalas con la Lista Roja de la UICN " +
                        "y con guías de campo antes de darlas por definitivas. Los tamaños son aproximados.",
                        style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 6.dp))
                }
            }
            Card(Modifier.fillMaxWidth().padding(top = 12.dp), colors = gray) {
                Column(Modifier.padding(16.dp)) {
                    Text("Identificación por foto", style = MaterialTheme.typography.titleMedium)
                    Text("Todavía no reconoce aves. Llegará en AVIAN 2.0 con un modelo propio que funcione sin Internet.",
                        style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 6.dp))
                }
            }

            Text("Dedicatoria", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(top = 24.dp))
            Text("Aparece en la pantalla de inicio. Déjala en blanco para ocultarla.",
                style = MaterialTheme.typography.bodySmall)
            OutlinedTextField(para, { para = it; saved = false }, label = { Text("Para") }, singleLine = true,
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp))
            OutlinedTextField(de, { de = it; saved = false }, label = { Text("De") }, singleLine = true,
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp))
            OutlinedTextField(mensaje, { mensaje = it; saved = false }, label = { Text("Mensaje") },
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp))
            Button(onClick = { Settings.saveDedication(para, de, mensaje); saved = true },
                modifier = Modifier.fillMaxWidth().padding(top = 12.dp, bottom = 8.dp)) { Text("Guardar dedicatoria") }
            if (saved) Text("Dedicatoria guardada.", style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(bottom = 24.dp))
        }
    }
}
