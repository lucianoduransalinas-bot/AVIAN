package cl.nexus.avian.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [BirdSpecies::class, Favorite::class, Observation::class], version = 2, exportSchema = false)
abstract class AvianDatabase : RoomDatabase() {
    abstract fun birdDao(): BirdDao
    abstract fun collectionDao(): CollectionDao

    companion object {
        @Volatile private var instance: AvianDatabase? = null
        fun get(context: Context): AvianDatabase = instance ?: synchronized(this) {
            instance ?: Room.databaseBuilder(
                context.applicationContext, AvianDatabase::class.java, "avian.db"
            ).fallbackToDestructiveMigrationFrom(1).build().also { instance = it }
        }
    }
}
