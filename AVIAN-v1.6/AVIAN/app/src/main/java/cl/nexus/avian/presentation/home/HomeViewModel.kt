package cl.nexus.avian.presentation.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import cl.nexus.avian.data.local.AvianDatabase
import cl.nexus.avian.data.repository.BirdRepository
import cl.nexus.avian.data.repository.CollectionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HomeViewModel(app: Application) : AndroidViewModel(app) {
    private val db = AvianDatabase.get(app)
    private val birds = BirdRepository(db.birdDao())
    private val collection = CollectionRepository(db.collectionDao())

    private fun <T> Flow<T>.state(init: T) =
        stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), init)

    val all = birds.search("", "").state(emptyList())
    val seen = collection.seenCount.state(0)
    val latest = collection.latest.state(emptyList())

    init { viewModelScope.launch { birds.seedIfEmpty() } }
}
