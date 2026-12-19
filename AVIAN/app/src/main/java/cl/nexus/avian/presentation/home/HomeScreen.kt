package cl.nexus.avian.presentation.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import cl.nexus.avian.core.common.Settings
import cl.nexus.avian.core.common.formatDate
import cl.nexus.avian.core.common.todayUtcMillis
import cl.nexus.avian.core.navigation.Dest
import cl.nexus.avian.presentation.components.ConservationBadge

@Composable
fun HomeScreen(onNavigate: (String) -> Unit, onOpenSpecies: (Int) -> Unit, vm: HomeViewModel = viewModel()) {
    val all by vm.all.collectAsState()
    val seen by vm.seen.collectAsState()
    val latest by vm.latest.collectAsState()
    val para by Settings.para.collectAsState()
    val de by Settings.de.collectAsState()
    val mensaje by Settings.mensaje.collectAsState()
    val gray = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp)) {
        Text("AVIAN", style = MaterialTheme.typography.displaySmall, color = MaterialTheme.colorScheme.primary)
        Text("Enciclopedia científica de las aves de Chile", style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(top = 4.dp))

        if (mensaje.isNotBlank()) {
            Card(
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Column(Modifier.padding(16.dp)) {
                    if (para.isNotBlank()) Text("Para ${para}",
                        style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                    Text(mensaje, style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(top = 4.dp))
                    if (de.isNotBlank()) Text("— ${de}",
                        style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 8.dp))
                }
            }
        }

        if (all.isNotEmpty()) {
            val bird = all[((todayUtcMillis() / 86_400_000L) % all.size).toInt()]
            Card(
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp).clickable { onOpenSpecies(bird.id) },
                colors = gray
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("Ave del día", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                    Text(bird.commonName, style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(top = 4.dp))
                    Text(bird.scientificName, style = MaterialTheme.typography.bodyMedium, fontStyle = FontStyle.Italic)
                    Text(bird.description, style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(top = 8.dp, bottom = 10.dp))
                    ConservationBadge(bird.conservation)
                }
            }
            Card(Modifier.fillMaxWidth().padding(top = 12.dp), colors = gray) {
                Column(Modifier.padding(16.dp)) {
                    Text("Has observado $seen de ${all.size} especies", style = MaterialTheme.typography.titleMedium)
                    LinearProgressIndicator(
                        progress = { (seen.toFloat() / all.size).coerceIn(0f, 1f) },
                        modifier = Modifier.fillMaxWidth().padding(top = 10.dp)
                    )
                }
            }
        }

        Button(onClick = { onNavigate(Dest.Encyclopedia.route) },
            modifier = Modifier.fillMaxWidth().padding(top = 20.dp)) { Text("Explorar la enciclopedia") }
        OutlinedButton(onClick = { onNavigate("quiz") },
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) { Text("Trivia: ¿qué ave es?") }
        OutlinedButton(onClick = { onNavigate(Dest.Collection.route) },
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) { Text("Mi colección") }
        OutlinedButton(onClick = { onNavigate(Dest.Identify.route) },
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) { Text("Identificación") }
        OutlinedButton(onClick = { onNavigate("about") },
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) { Text("Sobre AVIAN y dedicatoria") }

        Card(Modifier.fillMaxWidth().padding(top = 20.dp), colors = gray) {
            Column(Modifier.padding(16.dp)) {
                Text("Últimas observaciones", style = MaterialTheme.typography.titleMedium)
                if (latest.isEmpty()) {
                    Text("Aún no tienes observaciones registradas.", style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(top = 4.dp))
                }
                latest.forEach {
                    Text("${it.commonName} · ${formatDate(it.dateMillis)}", style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(top = 4.dp))
                }
            }
        }
    }
}
