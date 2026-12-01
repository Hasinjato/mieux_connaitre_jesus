package mg.sakaaiza.connaitrejesus.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Entité représentant un marque-page utilisateur associé à une méditation,
 * avec support de note personnelle et de position de paragraphe.
 */
@Entity(
    tableName = "bookmarks",
    foreignKeys = [
        ForeignKey(
            entity = MeditationEntity::class,
            parentColumns = ["id"],
            childColumns = ["meditationId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["meditationId"])
    ]
)
data class BookmarkEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val meditationId: String,
    val paragraphIndex: Int = 0,
    val note: String = "",
    val snippet: String = "",
    val createdAt: Long = System.currentTimeMillis()
)
