package mg.sakaaiza.connaitrejesus.data.local.dao

import androidx.room.*
import mg.sakaaiza.connaitrejesus.data.local.entity.MeditationEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MeditationDao {

    @Query("SELECT * FROM meditations ORDER BY dayOfYear ASC")
    fun getAllMeditations(): Flow<List<MeditationEntity>>

    @Query("SELECT * FROM meditations WHERE id = :id LIMIT 1")
    suspend fun getMeditationById(id: String): MeditationEntity?

    @Query("SELECT * FROM meditations WHERE id = :id LIMIT 1")
    fun observeMeditationById(id: String): Flow<MeditationEntity?>

    @Query("SELECT * FROM meditations WHERE month = :month AND day = :day LIMIT 1")
    suspend fun getMeditationByDate(month: Int, day: Int): MeditationEntity?

    @Query("SELECT * FROM meditations WHERE dayOfYear = :dayOfYear LIMIT 1")
    suspend fun getMeditationByDayOfYear(dayOfYear: Int): MeditationEntity?

    @Query("SELECT * FROM meditations WHERE month = :month ORDER BY day ASC")
    fun getMeditationsByMonth(month: Int): Flow<List<MeditationEntity>>

    @Query("SELECT * FROM meditations WHERE isFavorite = 1 ORDER BY month ASC, day ASC")
    fun getFavoriteMeditations(): Flow<List<MeditationEntity>>

    @Query("SELECT * FROM meditations WHERE isRead = 1 ORDER BY lastReadTimestamp DESC")
    fun getReadMeditations(): Flow<List<MeditationEntity>>

    @Query("SELECT COUNT(*) FROM meditations")
    suspend fun getCount(): Int

    @Query("SELECT COUNT(*) FROM meditations WHERE isRead = 1")
    fun getReadCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM meditations WHERE isFavorite = 1")
    fun getFavoriteCount(): Flow<Int>

    @Query("""
        SELECT * FROM meditations 
        WHERE title LIKE '%' || :query || '%' 
           OR verse LIKE '%' || :query || '%' 
           OR reference LIKE '%' || :query || '%' 
           OR content LIKE '%' || :query || '%'
        ORDER BY month ASC, day ASC
    """)
    fun searchMeditations(query: String): Flow<List<MeditationEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(meditations: List<MeditationEntity>)

    @Update
    suspend fun update(meditation: MeditationEntity)

    @Query("UPDATE meditations SET isFavorite = :isFavorite WHERE id = :id")
    suspend fun setFavorite(id: String, isFavorite: Boolean)

    @Query("UPDATE meditations SET isRead = :isRead, lastReadTimestamp = :timestamp WHERE id = :id")
    suspend fun setRead(id: String, isRead: Boolean, timestamp: Long?)
}
