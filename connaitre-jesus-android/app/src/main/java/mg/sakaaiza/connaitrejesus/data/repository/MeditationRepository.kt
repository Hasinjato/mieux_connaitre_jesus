package mg.sakaaiza.connaitrejesus.data.repository

import android.content.Context
import mg.sakaaiza.connaitrejesus.data.local.AppDatabase
import mg.sakaaiza.connaitrejesus.data.local.entity.BookmarkEntity
import mg.sakaaiza.connaitrejesus.data.local.entity.MeditationEntity
import mg.sakaaiza.connaitrejesus.utils.DateUtils
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

class MeditationRepository(
    private val database: AppDatabase,
    private val context: Context
) {

    private val meditationDao = database.meditationDao()
    private val bookmarkDao = database.bookmarkDao()

    fun getAllMeditations(): Flow<List<MeditationEntity>> = meditationDao.getAllMeditations()

    suspend fun getMeditationById(id: String): MeditationEntity? = meditationDao.getMeditationById(id)

    fun observeMeditationById(id: String): Flow<MeditationEntity?> = meditationDao.observeMeditationById(id)

    suspend fun getTodayMeditation(leapYearRule: String = "FEB_28"): MeditationEntity? {
        val todayKey = DateUtils.getTodayKey(leapYearRule)
        return meditationDao.getMeditationById(todayKey)
    }

    suspend fun getMeditationByDate(month: Int, day: Int): MeditationEntity? {
        return meditationDao.getMeditationByDate(month, day)
    }

    fun getMeditationsByMonth(month: Int): Flow<List<MeditationEntity>> = meditationDao.getMeditationsByMonth(month)

    fun getFavorites(): Flow<List<MeditationEntity>> = meditationDao.getFavoriteMeditations()

    fun getReadMeditations(): Flow<List<MeditationEntity>> = meditationDao.getReadMeditations()

    fun getReadCount(): Flow<Int> = meditationDao.getReadCount()

    fun getFavoriteCount(): Flow<Int> = meditationDao.getFavoriteCount()

    fun search(query: String): Flow<List<MeditationEntity>> = meditationDao.searchMeditations(query)

    suspend fun toggleFavorite(id: String, currentStatus: Boolean) {
        meditationDao.setFavorite(id, !currentStatus)
    }

    suspend fun toggleRead(id: String, currentStatus: Boolean) {
        val newStatus = !currentStatus
        val timestamp = if (newStatus) System.currentTimeMillis() else null
        meditationDao.setRead(id, newStatus, timestamp)
    }

    // --- Marque-pages ---
    fun getAllBookmarks(): Flow<List<BookmarkEntity>> = bookmarkDao.getAllBookmarks()

    fun getBookmarksForMeditation(meditationId: String): Flow<List<BookmarkEntity>> =
        bookmarkDao.getBookmarksForMeditation(meditationId)

    suspend fun addBookmark(meditationId: String, paragraphIndex: Int, note: String, snippet: String): Long {
        val bookmark = BookmarkEntity(
            meditationId = meditationId,
            paragraphIndex = paragraphIndex,
            note = note,
            snippet = snippet,
            createdAt = System.currentTimeMillis()
        )
        return bookmarkDao.insertBookmark(bookmark)
    }

    suspend fun deleteBookmark(bookmark: BookmarkEntity) {
        bookmarkDao.deleteBookmark(bookmark)
    }

    suspend fun deleteBookmarkById(id: Long) {
        bookmarkDao.deleteById(id)
    }

    suspend fun getTotalCount(): Int = meditationDao.getCount()
}
