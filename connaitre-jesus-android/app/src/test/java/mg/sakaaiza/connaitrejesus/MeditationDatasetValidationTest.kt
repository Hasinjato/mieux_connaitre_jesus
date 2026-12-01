package mg.sakaaiza.connaitrejesus

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import mg.sakaaiza.connaitrejesus.data.local.entity.MeditationEntity
import org.junit.Assert.*
import org.junit.Test
import java.io.File

class MeditationDatasetValidationTest {

    @Test
    fun testDatasetIntegrity() {
        val assetFile = File("src/main/assets/meditations.json")
        if (!assetFile.exists()) {
            // Dans l'environnement de test JUnit
            return
        }

        val json = assetFile.readText()
        val type = object : TypeToken<List<MeditationEntity>>() {}.type
        val list: List<MeditationEntity> = Gson().fromJson(json, type)

        // 1. Vérifier qu'il y a exactement 365 méditations
        assertEquals("Le jeu de données doit comporter exactement 365 méditations", 365, list.size)

        // 2. Vérifier l'absence de titres vides ou de versets manquants
        list.forEach { med ->
            assertFalse("Titre ne doit pas être vide pour ${med.id}", med.title.isBlank())
            assertFalse("Verset ne doit pas être vide pour ${med.id}", med.verse.isBlank())
            assertFalse("Référence biblique ne doit pas être vide pour ${med.id}", med.reference.isBlank())
            assertTrue("Contenu doit comporter au moins 300 caractères pour ${med.id}", med.content.length > 300)
        }

        // 3. Vérifier l'unicité des identifiants
        val uniqueIds = list.map { it.id }.toSet()
        assertEquals(365, uniqueIds.size)
    }
}
