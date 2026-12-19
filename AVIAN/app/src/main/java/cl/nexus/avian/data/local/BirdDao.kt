package cl.nexus.avian.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface BirdDao {
    @Query(
        """SELECT * FROM bird_species
           WHERE (commonName LIKE '%' || :q || '%' OR scientificName LIKE '%' || :q || '%')
           AND (:family = '' OR family = :family)
           ORDER BY commonName"""
    )
    fun search(q: String, family: String): Flow<List<BirdSpecies>>

    @Query("SELECT DISTINCT family FROM bird_species ORDER BY family")
    fun families(): Flow<List<String>>

    @Query("SELECT * FROM bird_species WHERE id = :id")
    fun byId(id: Int): Flow<BirdSpecies?>

    @Query("SELECT COUNT(*) FROM bird_species")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<BirdSpecies>)
}
