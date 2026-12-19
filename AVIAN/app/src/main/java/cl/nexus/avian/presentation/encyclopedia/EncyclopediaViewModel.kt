package cl.nexus.avian.presentation.encyclopedia

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import cl.nexus.avian.core.common.ZONES
import cl.nexus.avian.data.local.AvianDatabase
import cl.nexus.avian.data.repository.BirdRepository
import cl.nexus.avian.data.repository.CollectionRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

private data class Filters(val q: String, val family: String, val zone: String, val threatened: Boolean)

private val THREATENED = setOf("NT", "VU", "EN", "CR")

@OptIn(ExperimentalCoroutinesApi::class)
class EncyclopediaViewModel(app: Application) : AndroidViewModel(app) {
    private val db = AvianDatabase.get(app)
    private val repo = BirdRepository(db.birdDao())
    private val collection = CollectionRepository(db.collectionDao())

    val query = MutableStateFlow("")
    val family = MutableStateFlow("")
    val zone = MutableStateFlow("")
    val threatened = MutableStateFlow(false)

    val families = repo.families()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val seenIds = collection.seenIds
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val birds = combine(query, family, zone, threatened) { q, f, z, t -> Filters(q, f, z, t) }
        .flatMapLatest { fl ->
            repo.search(fl.q, fl.family).map { list ->
                list.filter {
                    (fl.zone.isEmpty() || it.id in (ZONES[fl.zone] ?: emptySet())) &&
                        (!fl.threatened || it.conservation in THREATENED)
                }
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init { viewModelScope.launch { repo.seedIfEmpty() } }
}
