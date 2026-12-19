package cl.nexus.avian.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CollectionDao {
    @Query("SELECT speciesId FROM favorite")
    fun favoriteIds(): Flow<List<Int>>

    @Query("SELECT b.* FROM bird_species b INNER JOIN favorite f ON f.speciesId = b.id ORDER BY b.commonName")
    fun favoriteSpecies(): Flow<List<BirdSpecies>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(f: Favorite)

    @Query("DELETE FROM favorite WHERE speciesId = :speciesId")
    suspend fun deleteFavorite(speciesId: Int)

    @Query("SELECT DISTINCT speciesId FROM observation")
    fun seenIds(): Flow<List<Int>>

    @Query("SELECT COUNT(DISTINCT speciesId) FROM observation")
    fun seenCount(): Flow<Int>

    @Insert
    suspend fun insertObservation(o: Observation)

    @Query("DELETE FROM observation WHERE id = :id")
    suspend fun deleteObservation(id: Int)

    @Query(
        """SELECT o.id, o.speciesId, o.dateMillis, o.notes, b.commonName, b.scientificName
           FROM observation o INNER JOIN bird_species b ON b.id = o.speciesId
           ORDER BY o.dateMillis DESC, o.id DESC"""
    )
    fun observations(): Flow<List<ObservationItem>>

    @Query(
        """SELECT o.id, o.speciesId, o.dateMillis, o.notes, b.commonName, b.scientificName
           FROM observation o INNER JOIN bird_species b ON b.id = o.speciesId
           ORDER BY o.dateMillis DESC, o.id DESC LIMIT 3"""
    )
    fun latest(): Flow<List<ObservationItem>>
}
