package cl.nexus.avian.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

fun conservationLabel(code: String) = when (code) {
    "LC" -> "Preocupación menor"
    "NT" -> "Casi amenazada"
    "VU" -> "Vulnerable"
    "EN" -> "En peligro"
    "CR" -> "En peligro crítico"
    else -> "No documentado"
}

@Composable
fun ConservationBadge(code: String) {
    val color = when (code) {
        "LC" -> Color(0xFF2E7D4F)
        "NT" -> Color(0xFFB8860B)
        "VU" -> Color(0xFFD2691E)
        "EN", "CR" -> Color(0xFFB3261E)
        else -> Color(0xFF6B7370)
    }
    Text(
        "${conservationLabel(code)} ($code)",
        style = MaterialTheme.typography.labelMedium,
        color = Color.White,
        modifier = Modifier.background(color, RoundedCornerShape(50)).padding(horizontal = 10.dp, vertical = 4.dp)
    )
}
