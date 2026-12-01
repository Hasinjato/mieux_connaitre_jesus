package mg.sakaaiza.connaitrejesus.ui.readings

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import mg.sakaaiza.connaitrejesus.data.local.entity.MeditationEntity
import mg.sakaaiza.connaitrejesus.data.repository.MeditationRepository
import mg.sakaaiza.connaitrejesus.utils.DateUtils
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReadingsScreen(
    repository: MeditationRepository,
    onNavigateToReader: (String) -> Unit
) {
    val today = remember { LocalDate.now() }
    // Se place par défaut sur le mois actuel (1..12)
    var selectedMonth by remember { mutableStateOf(today.monthValue) }
    val months = (1..12).toList()
    val meditations by repository.getMeditationsByMonth(selectedMonth).collectAsState(initial = emptyList())
    val listState = rememberLazyListState()

    // Se positionner automatiquement sur la méditation d'aujourd'hui lors de l'accès au mois actuel
    LaunchedEffect(selectedMonth, meditations.size) {
        if (selectedMonth == today.monthValue && meditations.isNotEmpty()) {
            val targetIndex = (today.dayOfMonth - 1).coerceIn(0, meditations.size - 1)
            listState.animateScrollToItem(targetIndex)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Table des lectures", style = MaterialTheme.typography.titleLarge) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Barre d'onglets pour les 12 mois
            ScrollableTabRow(
                selectedTabIndex = selectedMonth - 1,
                edgePadding = 16.dp,
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.primary
            ) {
                months.forEach { monthNum ->
                    Tab(
                        selected = selectedMonth == monthNum,
                        onClick = { selectedMonth = monthNum },
                        text = {
                            Text(
                                text = DateUtils.getMonthName(monthNum),
                                fontWeight = if (selectedMonth == monthNum) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    )
                }
            }

            // Liste des méditations du mois sélectionné
            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(meditations, key = { it.id }) { med ->
                    val isToday = (selectedMonth == today.monthValue && med.day == today.dayOfMonth)
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onNavigateToReader(med.id) }
                            .then(
                                if (isToday) Modifier.border(
                                    width = 1.5.dp,
                                    color = MaterialTheme.colorScheme.secondary,
                                    shape = RoundedCornerShape(14.dp)
                                ) else Modifier
                            ),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isToday)
                                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
                            else MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Badge jour
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = if (isToday) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primaryContainer,
                                modifier = Modifier.size(46.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = med.day.toString(),
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isToday) MaterialTheme.colorScheme.onSecondary else MaterialTheme.colorScheme.primary
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.width(14.dp))

                            // Détails
                            Column(modifier = Modifier.weight(1f)) {
                                if (isToday) {
                                    Text(
                                        text = "AUJOURD'HUI",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                }
                                Text(
                                    text = med.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = med.reference,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.secondary,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = med.verse,
                                    style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            Spacer(modifier = Modifier.width(8.dp))

                            // Indicateurs Lu et Favori
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                if (med.isFavorite) {
                                    Icon(
                                        imageVector = Icons.Default.Favorite,
                                        contentDescription = "Favori",
                                        tint = MaterialTheme.colorScheme.secondary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                }
                                Icon(
                                    imageVector = if (med.isRead) Icons.Default.CheckCircle else Icons.Outlined.CheckCircle,
                                    contentDescription = if (med.isRead) "Lu" else "Non lu",
                                    tint = if (med.isRead) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
