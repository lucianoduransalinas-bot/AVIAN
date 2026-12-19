package cl.nexus.avian.presentation.identify

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import cl.nexus.avian.domain.identify.NoIdentifier
import coil.compose.AsyncImage

@Composable
fun IdentifyScreen() {
    var uri by remember { mutableStateOf<Uri?>(null) }
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri = it }
    val engine = NoIdentifier

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp)) {
        Text("Identificación", style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary)
        Card(
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Column(Modifier.padding(16.dp)) {
                Text("Reconocimiento automático: no disponible", style = MaterialTheme.typography.titleMedium)
                Text(
                    engine.statusMessage + " Por ahora la app no identifica aves ni muestra resultados simulados. " +
                        "Puedes elegir una fotografía para verla aquí y compararla con las fichas de la enciclopedia.",
                    style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
        Button(
            onClick = { picker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) },
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
        ) { Text("Seleccionar fotografía") }
        OutlinedButton(onClick = {}, enabled = false, modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) {
            Text("Cámara (próximamente)")
        }
        uri?.let {
            AsyncImage(
                model = it, contentDescription = "Fotografía seleccionada", contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth().height(260.dp).padding(top = 16.dp).clip(MaterialTheme.shapes.large)
            )
        }
    }
}
