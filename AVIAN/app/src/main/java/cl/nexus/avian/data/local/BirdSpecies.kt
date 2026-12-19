package cl.nexus.avian.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/** Ficha científica. dataStatus indica si el dato fue contrastado con una fuente. */
@Entity(tableName = "bird_species")
data class BirdSpecies(
    @PrimaryKey val id: Int,
    val commonName: String,
    val scientificName: String,
    val family: String,
    val order: String,
    val size: String,
    val description: String,
    val diet: String,
    val habitat: String,
    val distribution: String,
    val behavior: String,
    val reproduction: String,
    val conservation: String,   // código UICN: LC, NT, VU...
    val source: String,
    val dataStatus: String,     // "Por verificar" | "Verificado"
    val photoAsset: String? = null
)
