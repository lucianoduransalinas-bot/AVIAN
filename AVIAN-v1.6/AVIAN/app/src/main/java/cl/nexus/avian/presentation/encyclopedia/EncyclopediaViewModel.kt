package cl.nexus.avian.presentation.encyclopedia

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import cl.nexus.avian.data.local.AvianDatabase
import cl.nexus.avian.data.repository.BirdRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import cl.nexus.avian.core.common.ZONES
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class EncyclopediaViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = BirdRepository(AvianDatabase.get(app).birdDao())
    val query = MutableStateFlow("")
    val family = MutableStateFlow("")
    val zone = MutableStateFlow("")

    val families = repo.families()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val birds = combine(query, family, zone) { q, f, z -> Triple(q, f, z) }
        .flatMapLatest { (q, f, z) ->
            repo.search(q, f).map { list ->
                if (z.isNotEmpty()) list.filter { it.id in (ZONES[z] ?: emptySet()) } else list
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init { viewModelScope.launch { repo.seedIfEmpty() } }
}
