package cl.nexus.avian.presentation.home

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
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import cl.nexus.avian.core.common.formatDate
import cl.nexus.avian.core.navigation.Dest
import cl.nexus.avian.presentation.collection.CollectionViewModel

@Composable
fun HomeScreen(onNavigate: (String) -> Unit, vm: CollectionViewModel = viewModel()) {
    val latest by vm.latest.collectAsState()
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp)) {
        Text("AVIAN", style = MaterialTheme.typography.displaySmall, color = MaterialTheme.colorScheme.primary)
        Text("Enciclopedia científica de las aves de Chile", style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(top = 4.dp))
        Text("Bienvenido. Consulta especies, estudia sus características y registra tus observaciones, todo sin Internet.",
            style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(top = 16.dp))

        Button(onClick = { onNavigate(Dest.Encyclopedia.route) },
            modifier = Modifier.fillMaxWidth().padding(top = 24.dp)) { Text("Explorar la enciclopedia") }
        OutlinedButton(onClick = { onNavigate(Dest.Collection.route) },
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) { Text("Mi colección") }
        OutlinedButton(onClick = { onNavigate(Dest.Identify.route) },
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) { Text("Identificación") }

        Card(
            modifier = Modifier.fillMaxWidth().padding(top = 24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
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
