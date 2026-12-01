package mg.sakaaiza.connaitrejesus.ui.reader

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.BookmarkAdd
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import mg.sakaaiza.connaitrejesus.data.local.entity.MeditationEntity
import mg.sakaaiza.connaitrejesus.data.preferences.UserPreferencesRepository
import mg.sakaaiza.connaitrejesus.data.repository.MeditationRepository
import mg.sakaaiza.connaitrejesus.utils.DateUtils
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReaderScreen(
    meditationId: String,
    repository: MeditationRepository,
    preferencesRepository: UserPreferencesRepository,
    onNavigateBack: () -> Unit,
    onNavigateToMeditation: (String) -> Unit
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    var meditation by remember { mutableStateOf<MeditationEntity?>(null) }
    var showBookmarkDialog by remember { mutableStateOf(false) }
    var showTypographySheet by remember { mutableStateOf(false) }
    var bookmarkNote by remember { mutableStateOf("") }

    val userPreferences by preferencesRepository.userPreferencesFlow.collectAsState(
        initial = mg.sakaaiza.connaitrejesus.data.preferences.UserPreferences()
    )

    LaunchedEffect(meditationId) {
        meditation = repository.getMeditationById(meditationId)
        preferencesRepository.setLastOpenedMeditationId(meditationId)
    }

    // Dialogue d'ajout de marque-page
    if (showBookmarkDialog && meditation != null) {
        AlertDialog(
            onDismissRequest = { showBookmarkDialog = false },
            title = { Text("Ajouter un marque-page") },
            text = {
                Column {
                    Text(
                        text = "Ajoutez une note personnelle pour cette méditation :",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = bookmarkNote,
                        onValueChange = { bookmarkNote = it },
                        label = { Text("Note facultative") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        coroutineScope.launch {
                            repository.addBookmark(
                                meditationId = meditation!!.id,
                                paragraphIndex = 0,
                                note = bookmarkNote,
                                snippet = meditation!!.content.take(120)
                            )
                            Toast.makeText(context, "Marque-page enregistré !", Toast.LENGTH_SHORT).show()
                            showBookmarkDialog = false
                            bookmarkNote = ""
                        }
                    }
                ) {
                    Text("Enregistrer")
                }
            },
            dismissButton = {
                TextButton(onClick = { showBookmarkDialog = false }) {
                    Text("Annuler")
                }
            }
        )
    }

    // Modal Bottom Sheet pour la taille du texte (tT) et la typographie
    if (showTypographySheet) {
        ModalBottomSheet(
            onDismissRequest = { showTypographySheet = false },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .padding(bottom = 32.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Taille du texte & Lecture",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "${userPreferences.fontSizeSp.roundToInt()} sp",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }

                // Boutons A- et A+ avec affichage de la taille
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FilledTonalButton(
                        onClick = {
                            val newSize = (userPreferences.fontSizeSp - 1.5f).coerceAtLeast(13f)
                            coroutineScope.launch { preferencesRepository.updateFontSize(newSize) }
                        }
                    ) {
                        Text("A -", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    }

                    // Curseur de taille
                    Slider(
                        value = userPreferences.fontSizeSp,
                        onValueChange = { newSize ->
                            coroutineScope.launch { preferencesRepository.updateFontSize(newSize) }
                        },
                        valueRange = 13f..30f,
                        modifier = Modifier.weight(1f).padding(horizontal = 12.dp)
                    )

                    FilledTonalButton(
                        onClick = {
                            val newSize = (userPreferences.fontSizeSp + 1.5f).coerceAtMost(30f)
                            coroutineScope.launch { preferencesRepository.updateFontSize(newSize) }
                        }
                    ) {
                        Text("A +", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                }

                // Raccourcis de taille
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf("Compact" to 15f, "Normal" to 17f, "Grand" to 20f, "Maxi" to 24f).forEach { (label, sz) ->
                        FilterChip(
                            selected = (userPreferences.fontSizeSp - sz).let { it >= -0.5f && it <= 0.5f },
                            onClick = {
                                coroutineScope.launch { preferencesRepository.updateFontSize(sz) }
                            },
                            label = { Text(label) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                // Interligne
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Espacement des lignes", style = MaterialTheme.typography.bodyMedium)
                        Text(
                            String.format(java.util.Locale.ROOT, "%.1fx", userPreferences.lineHeightMultiplier),
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Slider(
                        value = userPreferences.lineHeightMultiplier,
                        onValueChange = { mult ->
                            coroutineScope.launch { preferencesRepository.updateLineHeight(mult) }
                        },
                        valueRange = 1.3f..2.2f
                    )
                }

                Button(
                    onClick = { showTypographySheet = false },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Terminer")
                }
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = meditation?.let { DateUtils.formatFrenchDate(it.month, it.day) } ?: "Lecture",
                        style = MaterialTheme.typography.titleMedium
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBackIos, contentDescription = "Retour")
                    }
                },
                actions = {
                    // Bouton Marque-page
                    IconButton(onClick = { showBookmarkDialog = true }) {
                        Icon(
                            imageVector = Icons.Outlined.BookmarkAdd,
                            contentDescription = "Ajouter un marque-page"
                        )
                    }
                    // Bouton Favori
                    IconButton(
                        onClick = {
                            meditation?.let { med ->
                                coroutineScope.launch {
                                    repository.toggleFavorite(med.id, med.isFavorite)
                                    meditation = med.copy(isFavorite = !med.isFavorite)
                                }
                            }
                        }
                    ) {
                        Icon(
                            imageVector = if (meditation?.isFavorite == true) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = "Favori",
                            tint = if (meditation?.isFavorite == true) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurface
                        )
                    }
                    // Bouton Réglages typographiques "tT" (ouvre la feuille et permet d'ajuster)
                    IconButton(
                        onClick = {
                            showTypographySheet = true
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.FormatSize,
                            contentDescription = "Taille du texte",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        bottomBar = {
            Surface(
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 3.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Jour précédent en icône seule (propre et compact)
                    FilledTonalIconButton(
                        onClick = {
                            meditation?.let { med ->
                                val prevKey = DateUtils.getPreviousDayKey(med.id)
                                onNavigateToMeditation(prevKey)
                            }
                        }
                    ) {
                        Icon(Icons.Default.ChevronLeft, contentDescription = "Jour précédent")
                    }

                    // Marquer comme lu
                    FilledTonalButton(
                        onClick = {
                            meditation?.let { med ->
                                coroutineScope.launch {
                                    repository.toggleRead(med.id, med.isRead)
                                    meditation = med.copy(isRead = !med.isRead)
                                }
                            }
                        }
                    ) {
                        Icon(
                            imageVector = if (meditation?.isRead == true) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircle,
                            contentDescription = null
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(if (meditation?.isRead == true) "Lu" else "Marquer lu")
                    }

                    // Jour suivant en icône seule (propre et compact)
                    FilledTonalIconButton(
                        onClick = {
                            meditation?.let { med ->
                                val nextKey = DateUtils.getNextDayKey(med.id)
                                onNavigateToMeditation(nextKey)
                            }
                        }
                    ) {
                        Icon(Icons.Default.ChevronRight, contentDescription = "Jour suivant")
                    }
                }
            }
        }
    ) { paddingValues ->
        if (meditation == null) {
            Box(
                modifier = Modifier.fillMaxSize().padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            val med = meditation!!
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = userPreferences.marginPaddingDp.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                // En-tête date de la méditation
                Text(
                    text = "${med.monthName.uppercase()} ${med.day}",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.secondary
                )

                // Titre
                Text(
                    text = med.title,
                    style = MaterialTheme.typography.displayLarge.copy(fontSize = (userPreferences.fontSizeSp + 6).sp),
                    color = MaterialTheme.colorScheme.onBackground
                )

                // Carte du verset biblique
                Surface(
                    color = MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(16.dp),
                    tonalElevation = 2.dp
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text(
                            text = "« ${med.verse} »",
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontStyle = FontStyle.Italic,
                                fontSize = (userPreferences.fontSizeSp + 1).sp,
                                lineHeight = ((userPreferences.fontSizeSp + 1) * userPreferences.lineHeightMultiplier).sp
                            ),
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = med.reference,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Row {
                                // Bouton Copier verset
                                IconButton(
                                    onClick = {
                                        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                        val clip = ClipData.newPlainText("Verset", "« ${med.verse} » — ${med.reference}")
                                        clipboard.setPrimaryClip(clip)
                                        Toast.makeText(context, "Verset copié !", Toast.LENGTH_SHORT).show()
                                    }
                                ) {
                                    Icon(Icons.Default.ContentCopy, contentDescription = "Copier verset", tint = MaterialTheme.colorScheme.primary)
                                }
                                // Bouton Partager
                                IconButton(
                                    onClick = {
                                        val sendIntent: Intent = Intent().apply {
                                            action = Intent.ACTION_SEND
                                            putExtra(
                                                Intent.EXTRA_TEXT,
                                                "« ${med.verse} »\n${med.reference}\n\nMéditation : ${med.title}\n(Connaître Jésus - Ellen G. White)"
                                            )
                                            type = "text/plain"
                                        }
                                        context.startActivity(Intent.createChooser(sendIntent, "Partager la réflexion"))
                                    }
                                ) {
                                    Icon(Icons.Default.Share, contentDescription = "Partager", tint = MaterialTheme.colorScheme.primary)
                                }
                            }
                        }
                    }
                }

                HorizontalDivider(color = MaterialTheme.colorScheme.outline)

                // Texte complet avec paragraphes
                val paragraphs = med.content.split("\n\n")
                paragraphs.forEach { paragraph ->
                    Text(
                        text = paragraph.trim(),
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontSize = userPreferences.fontSizeSp.sp,
                            lineHeight = (userPreferences.fontSizeSp * userPreferences.lineHeightMultiplier).sp
                        ),
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }

                Spacer(modifier = Modifier.height(30.dp))
            }
        }
    }
}
