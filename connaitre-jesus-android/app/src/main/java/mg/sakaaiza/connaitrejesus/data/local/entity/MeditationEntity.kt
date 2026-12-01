package mg.sakaaiza.connaitrejesus.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Entité représentant une méditation quotidienne du livre « Connaître Jésus ».
 * Gère les 365 jours de l'année.
 */
@Entity(
    tableName = "meditations",
    indices = [
        Index(value = ["calendarKey"], unique = true),
        Index(value = ["month", "day"]),
        Index(value = ["dayOfYear"])
    ]
)
data class MeditationEntity(
    @PrimaryKey
    val id: String, // format "MM-dd", ex: "01-01"
    val dayOfYear: Int, // 1 à 365
    val month: Int, // 1 à 12
    val monthName: String, // "Janvier", "Février", etc.
    val day: Int, // 1 à 31
    val calendarKey: String, // format "MM-dd"
    val title: String,
    val verse: String,
    val reference: String,
    val content: String,
    val pdfPage: Int,
    val isFavorite: Boolean = false,
    val isRead: Boolean = false,
    val lastReadTimestamp: Long? = null
)
