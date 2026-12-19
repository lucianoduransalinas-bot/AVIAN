package cl.nexus.avian.presentation.collection

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import cl.nexus.avian.data.local.AvianDatabase
import cl.nexus.avian.data.repository.CollectionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CollectionViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = CollectionRepository(AvianDatabase.get(app).collectionDao())

    private fun <T> Flow<T>.state(init: T) =
        stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), init)

    val favorites = repo.favorites.state(emptyList())
    val favoriteIds = repo.favoriteIds.state(emptyList())
    val observations = repo.observations.state(emptyList())
    val latest = repo.latest.state(emptyList())

    fun toggleFavorite(id: Int) {
        viewModelScope.launch { repo.toggleFavorite(id, id in favoriteIds.value) }
    }

    fun addObservation(speciesId: Int, dateMillis: Long, notes: String) {
        viewModelScope.launch { repo.addObservation(speciesId, dateMillis, notes) }
    }

    fun deleteObservation(id: Int) {
        viewModelScope.launch { repo.deleteObservation(id) }
    }
}
