package cl.nexus.avian.data.repository

import cl.nexus.avian.data.local.CollectionDao
import cl.nexus.avian.data.local.Favorite
import cl.nexus.avian.data.local.Observation

class CollectionRepository(private val dao: CollectionDao) {
    val favorites = dao.favoriteSpecies()
    val favoriteIds = dao.favoriteIds()
    val observations = dao.observations()
    val latest = dao.latest()
    val seenCount = dao.seenCount()
    val seenIds = dao.seenIds()

    suspend fun toggleFavorite(speciesId: Int, isFavorite: Boolean) {
        if (isFavorite) dao.deleteFavorite(speciesId) else dao.insertFavorite(Favorite(speciesId))
    }

    suspend fun addObservation(speciesId: Int, dateMillis: Long, notes: String) =
        dao.insertObservation(Observation(speciesId = speciesId, dateMillis = dateMillis, notes = notes.trim()))

    suspend fun deleteObservation(id: Int) = dao.deleteObservation(id)
}
