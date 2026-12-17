package cl.nexus.avian.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite")
data class Favorite(@PrimaryKey val speciesId: Int)

@Entity(tableName = "observation")
data class Observation(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val speciesId: Int,
    val dateMillis: Long,
    val notes: String
)

/** Observación unida al nombre de la especie, para mostrar en listas. */
data class ObservationItem(
    val id: Int,
    val speciesId: Int,
    val dateMillis: Long,
    val notes: String,
    val commonName: String,
    val scientificName: String
)
