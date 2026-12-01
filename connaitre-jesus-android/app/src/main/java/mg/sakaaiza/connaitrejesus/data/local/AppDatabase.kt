package mg.sakaaiza.connaitrejesus.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import mg.sakaaiza.connaitrejesus.data.local.dao.BookmarkDao
import mg.sakaaiza.connaitrejesus.data.local.dao.MeditationDao
import mg.sakaaiza.connaitrejesus.data.local.entity.BookmarkEntity
import mg.sakaaiza.connaitrejesus.data.local.entity.MeditationEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.io.InputStreamReader

@Database(
    entities = [MeditationEntity::class, BookmarkEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun meditationDao(): MeditationDao
    abstract fun bookmarkDao(): BookmarkDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "connaitre_jesus.db"
                )
                    .addCallback(DatabaseCallback(context.applicationContext))
                    .build()
                INSTANCE = instance
                instance
            }
        }

        private class DatabaseCallback(
            private val context: Context
        ) : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                // Pré-remplissage de la base avec les 365 méditations depuis assets/meditations.json
                CoroutineScope(Dispatchers.IO).launch {
                    prepopulateDatabase(context)
                }
            }

            private suspend fun prepopulateDatabase(context: Context) {
                try {
                    val assetManager = context.assets
                    val inputStream = assetManager.open("meditations.json")
                    val reader = InputStreamReader(inputStream, "UTF-8")
                    val type = object : TypeToken<List<MeditationEntity>>() {}.type
                    val list: List<MeditationEntity> = Gson().fromJson(reader, type)
                    reader.close()
                    inputStream.close()

                    if (list.isNotEmpty()) {
                        getInstance(context).meditationDao().insertAll(list)
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
    }
}
