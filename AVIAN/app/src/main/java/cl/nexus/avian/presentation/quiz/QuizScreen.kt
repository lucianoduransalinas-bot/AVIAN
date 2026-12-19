package cl.nexus.avian.presentation.quiz

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import cl.nexus.avian.core.common.Settings
import cl.nexus.avian.data.local.BirdSpecies
import cl.nexus.avian.presentation.home.HomeViewModel

private data class Question(val bird: BirdSpecies, val options: List<BirdSpecies>)

@Composable
fun QuizScreen(onBack: () -> Unit, vm: HomeViewModel = viewModel()) {
    val birds by vm.all.collectAsState()
    Column(Modifier.fillMaxSize()) {
        TextButton(onClick = onBack) { Text("← Volver") }
        if (birds.size < 4) {
            Text("Se necesitan al menos 4 especies para jugar.", modifier = Modifier.padding(16.dp))
        } else {
            QuizContent(birds)
        }
    }
}

@Composable
private fun QuizContent(birds: List<BirdSpecies>) {
    var round by remember { mutableIntStateOf(0) }
    val questions = remember(birds.size, round) {
        birds.shuffled().take(8).map { b -> Question(b, (birds - b).shuffled().take(3).plus(b).shuffled()) }
    }
    var index by remember(round) { mutableIntStateOf(0) }
    var score by remember(round) { mutableIntStateOf(0) }
    var picked by remember(round, index) { mutableStateOf<BirdSpecies?>(null) }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 24.dp)) {
        Text("Trivia: ¿qué ave es?", style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary)
        if (index >= questions.size) {
            Text("Acertaste $score de ${questions.size}", style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(top = 16.dp))
            val best = remember(round) { Settings.submitScore(score) }
            Text("Tu récord: $best de ${questions.size}", style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(top = 4.dp))
            Text(
                when {
                    score == questions.size -> "¡Perfecto! Eres todo un ornitólogo."
                    score >= questions.size / 2 -> "¡Muy bien! Sigue explorando la enciclopedia."
                    else -> "Repasa las fichas y vuelve a intentarlo."
                },
                style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(top = 8.dp)
            )
            Button(onClick = { round++ }, modifier = Modifier.fillMaxWidth().padding(top = 20.dp)) {
                Text("Jugar otra vez")
            }
        } else {
            val q = questions[index]
            Text("Pregunta ${index + 1} de ${questions.size}", style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(top = 8.dp))
            Card(
                Modifier.fillMaxWidth().padding(top = 8.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("Pistas", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
                    Text(q.bird.description, modifier = Modifier.padding(top = 4.dp))
                    Text("Tamaño: ${q.bird.size}.", modifier = Modifier.padding(top = 4.dp))
                    Text("Hábitat: ${q.bird.habitat}", modifier = Modifier.padding(top = 4.dp))
                }
            }
            q.options.forEach { opt ->
                val colors = when {
                    picked == null -> ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = MaterialTheme.colorScheme.onSurface)
                    opt == q.bird -> ButtonDefaults.buttonColors()
                    opt == picked -> ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer,
                        contentColor = MaterialTheme.colorScheme.onErrorContainer)
                    else -> ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = MaterialTheme.colorScheme.onSurface)
                }
                Button(
                    onClick = { if (picked == null) { picked = opt; if (opt == q.bird) score++ } },
                    colors = colors, modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                ) { Text(opt.commonName) }
            }
            if (picked != null) {
                Text(
                    if (picked == q.bird) "¡Correcto!" else "Era ${q.bird.commonName} (${q.bird.scientificName}).",
                    style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(top = 16.dp)
                )
                Button(onClick = { index++ }, modifier = Modifier.fillMaxWidth().padding(top = 8.dp, bottom = 16.dp)) {
                    Text(if (index == questions.size - 1) "Ver resultado" else "Siguiente")
                }
            }
        }
    }
}
