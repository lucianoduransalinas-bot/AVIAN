package cl.nexus.avian.data.repository

import cl.nexus.avian.data.local.BirdDao
import cl.nexus.avian.data.local.SeedData

class BirdRepository(private val dao: BirdDao) {
    fun search(q: String, family: String) = dao.search(q.trim(), family)
    fun families() = dao.families()
    fun byId(id: Int) = dao.byId(id)
    suspend fun seedIfEmpty() { if (dao.count() < SeedData.species.size) dao.insertAll(SeedData.species) }
}
