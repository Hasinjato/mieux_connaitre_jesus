package mg.sakaaiza.connaitrejesus.ui.settings

import android.app.TimePickerDialog
import android.os.Build
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import mg.sakaaiza.connaitrejesus.alarms.AlarmScheduler
import mg.sakaaiza.connaitrejesus.data.preferences.UserPreferencesRepository
import mg.sakaaiza.connaitrejesus.notifications.NotificationHelper
import kotlinx.coroutines.launch
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    preferencesRepository: UserPreferencesRepository
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val preferences by preferencesRepository.userPreferencesFlow.collectAsState(
        initial = mg.sakaaiza.connaitrejesus.data.preferences.UserPreferences()
    )

    var canScheduleExact by remember {
        mutableStateOf(AlarmScheduler.canScheduleExactAlarms(context))
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Paramètres", style = MaterialTheme.typography.titleLarge) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // SECTION 1 : AFFICHAGE, PLEIN ÉCRAN ET THÈME SOMBRE
            Text(
                text = "Affichage et Thème",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    // Mode Sombre
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Mode sombre", style = MaterialTheme.typography.titleMedium)
                            Text(
                                if (preferences.themeMode == "DARK") "Thème sombre activé (contraste reposant)"
                                else if (preferences.themeMode == "LIGHT") "Thème clair activé"
                                else "Suit le thème automatique du système",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Switch(
                            checked = preferences.themeMode == "DARK",
                            onCheckedChange = { isDark ->
                                coroutineScope.launch {
                                    val newMode = if (isDark) "DARK" else "LIGHT"
                                    preferencesRepository.updateThemeMode(newMode)
                                }
                            }
                        )
                    }

                    // Options du thème (Système / Clair / Sombre)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = preferences.themeMode == "SYSTEM",
                            onClick = {
                                coroutineScope.launch { preferencesRepository.updateThemeMode("SYSTEM") }
                            },
                            label = { Text("Système") }
                        )
                        FilterChip(
                            selected = preferences.themeMode == "LIGHT",
                            onClick = {
                                coroutineScope.launch { preferencesRepository.updateThemeMode("LIGHT") }
                            },
                            label = { Text("Clair") }
                        )
                        FilterChip(
                            selected = preferences.themeMode == "DARK",
                            onClick = {
                                coroutineScope.launch { preferencesRepository.updateThemeMode("DARK") }
                            },
                            label = { Text("Sombre") }
                        )
                    }

                    HorizontalDivider(color = MaterialTheme.colorScheme.outline)

                    // Mode Plein Écran
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Mode plein écran", style = MaterialTheme.typography.titleMedium)
                            Text(
                                "Masquer les barres système Android pour une immersion totale dans la lecture spirituelle",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Switch(
                            checked = preferences.isFullscreenEnabled,
                            onCheckedChange = { isFullscreen ->
                                coroutineScope.launch {
                                    preferencesRepository.updateFullscreen(isFullscreen)
                                }
                            }
                        )
                    }
                }
            }

            // SECTION 2 : ALARME ET RAPPEL QUOTIDIEN
            Text(
                text = "Rappel spirituel quotidien",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    // Activer le rappel
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Activer le rappel quotidien", style = MaterialTheme.typography.titleMedium)
                            Text(
                                "Recevoir une notification chaque matin pour lire la méditation",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Switch(
                            checked = preferences.isReminderEnabled,
                            onCheckedChange = { isEnabled ->
                                coroutineScope.launch {
                                    if (isEnabled) {
                                        val scheduled = AlarmScheduler.scheduleDailyReminder(
                                            context,
                                            preferences.reminderHour,
                                            preferences.reminderMinute,
                                            preferences.vibrateEnabled
                                        )
                                        if (scheduled) {
                                            preferencesRepository.updateReminderSettings(
                                                true,
                                                preferences.reminderHour,
                                                preferences.reminderMinute,
                                                preferences.vibrateEnabled
                                            )
                                            Toast.makeText(
                                                context,
                                                "Rappel programmé à ${String.format(Locale.ROOT, "%02dh%02d", preferences.reminderHour, preferences.reminderMinute)}",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                        }
                                    } else {
                                        AlarmScheduler.cancelDailyReminder(context)
                                        preferencesRepository.updateReminderSettings(
                                            false,
                                            preferences.reminderHour,
                                            preferences.reminderMinute,
                                            preferences.vibrateEnabled
                                        )
                                        Toast.makeText(context, "Rappel quotidien désactivé", Toast.LENGTH_SHORT).show()
                                    }
                                }
                            }
                        )
                    }

                    HorizontalDivider(color = MaterialTheme.colorScheme.outline)

                    // Sélecteur d'heure
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                TimePickerDialog(
                                    context,
                                    { _, hour, minute ->
                                        coroutineScope.launch {
                                            preferencesRepository.updateReminderSettings(
                                                preferences.isReminderEnabled,
                                                hour,
                                                minute,
                                                preferences.vibrateEnabled
                                            )
                                            if (preferences.isReminderEnabled) {
                                                AlarmScheduler.scheduleDailyReminder(
                                                    context,
                                                    hour,
                                                    minute,
                                                    preferences.vibrateEnabled
                                                )
                                                Toast.makeText(
                                                    context,
                                                    "Nouvelle heure : ${String.format(Locale.ROOT, "%02dh%02d", hour, minute)}",
                                                    Toast.LENGTH_SHORT
                                                ).show()
                                            }
                                        }
                                    },
                                    preferences.reminderHour,
                                    preferences.reminderMinute,
                                    true
                                ).show()
                            },
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("Heure du rappel", style = MaterialTheme.typography.bodyLarge)
                            Text(
                                "Appuyez pour modifier",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text(
                                text = String.format(Locale.ROOT, "%02d h %02d", preferences.reminderHour, preferences.reminderMinute),
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }

                    HorizontalDivider(color = MaterialTheme.colorScheme.outline)

                    // Vibration
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Vibration lors du rappel", style = MaterialTheme.typography.bodyLarge)
                        Checkbox(
                            checked = preferences.vibrateEnabled,
                            onCheckedChange = { vibrate ->
                                coroutineScope.launch {
                                    preferencesRepository.updateReminderSettings(
                                        preferences.isReminderEnabled,
                                        preferences.reminderHour,
                                        preferences.reminderMinute,
                                        vibrate
                                    )
                                    if (preferences.isReminderEnabled) {
                                        AlarmScheduler.scheduleDailyReminder(
                                            context,
                                            preferences.reminderHour,
                                            preferences.reminderMinute,
                                            vibrate
                                        )
                                    }
                                }
                            }
                        )
                    }

                    // Bouton Tester le rappel
                    OutlinedButton(
                        onClick = {
                            NotificationHelper.showDailyNotification(context, preferences.vibrateEnabled)
                            Toast.makeText(context, "Notification de test envoyée !", Toast.LENGTH_SHORT).show()
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Default.NotificationsActive, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Tester la notification maintenant")
                    }

                    // Statut exact alarm sur Android 12+
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = if (canScheduleExact) Icons.Default.CheckCircle else Icons.Default.Warning,
                                contentDescription = null,
                                tint = if (canScheduleExact) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (canScheduleExact) "Alarmes exactes autorisées par le système" else "Autorisation d'alarme exacte recommandée",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (canScheduleExact) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            }

            // SECTION 3 : GESTION DES ANNÉES BISSEXTILES
            Text(
                text = "Années bissextiles (29 février)",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "L'ouvrage « Connaître Jésus » contient exactement 365 méditations réparties du 1er janvier au 31 décembre (28 jours en février). Lors d'une année bissextile comptant 366 jours, choisissez la méditation à afficher le 29 février :",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.clickable {
                            coroutineScope.launch { preferencesRepository.updateLeapYearRule("FEB_28") }
                        }
                    ) {
                        RadioButton(
                            selected = preferences.leapYearRule == "FEB_28",
                            onClick = {
                                coroutineScope.launch { preferencesRepository.updateLeapYearRule("FEB_28") }
                            }
                        )
                        Text("Prolonger la méditation du 28 février", style = MaterialTheme.typography.bodyMedium)
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.clickable {
                            coroutineScope.launch { preferencesRepository.updateLeapYearRule("MAR_1") }
                        }
                    ) {
                        RadioButton(
                            selected = preferences.leapYearRule == "MAR_1",
                            onClick = {
                                coroutineScope.launch { preferencesRepository.updateLeapYearRule("MAR_1") }
                            }
                        )
                        Text("Anticiper la méditation du 1er mars", style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }

            // SECTION 4 : WIDGETS SUR L'ÉCRAN D'ACCUEIL (DEUX FORMATS DISPONIBLES)
            Text(
                text = "Widgets sur l'écran d'accueil",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "Deux formats de widgets sont disponibles sur votre écran d'accueil :",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "• Format Compact (2x2 / 3x2) : Affiche la date, le verset inspirant et sa référence.\n" +
                                "• Format Grand (4x3) : Affiche le titre complet, le verset et un extrait substantiel de la méditation avec accès direct en un geste.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "Pour les ajouter :\n" +
                                "1. Revenez sur l'écran d'accueil de votre téléphone.\n" +
                                "2. Maintenez le doigt appuyé sur un espace vide.\n" +
                                "3. Sélectionnez « Widgets » puis recherchez « Connaitre Jesus ».\n" +
                                "4. Glissez le widget de votre choix (Petit ou Grand) sur votre écran.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // SECTION 5 : INTÉGRITÉ DU LIVRE
            Text(
                text = "Intégrité du livre",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Verified, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "365 / 365 méditations intégrées",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Text(
                        text = "Source officielle : Ellen G. White Estate — Recueil de dévotion « Connaître Jésus » (That I May Know Him).",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "Toutes les dates du 1er janvier au 31 décembre sont complètes avec versets, références et textes intégraux.",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }

            // SECTION 6 : CRÉDITS ET À PROPOS
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = "À propos de « Connaître Jésus »",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Cette application est dédiée à la communion spirituelle quotidienne. Elle fonctionne à 100% hors-ligne, sans publicité, sans pistage et sans collecte de données personnelles.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
