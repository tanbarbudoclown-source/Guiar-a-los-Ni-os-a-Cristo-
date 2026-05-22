package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.*
import com.example.ui.viewmodel.MainViewModel
import com.example.ui.viewmodel.TabDestination

// Icon mapping helper to avoid missing extended icon resource crashes
fun getIconForName(name: String): ImageVector {
    return when (name) {
        "wb_sunny" -> Icons.Default.WbSunny
        "favorite" -> Icons.Default.Favorite
        "brightness_low" -> Icons.Default.Lightbulb
        "cancel" -> Icons.Default.Cancel
        "sentiment_very_dissatisfied" -> Icons.Default.SentimentVeryDissatisfied
        "gavel" -> Icons.Default.Gavel
        "volunteer_activism" -> Icons.Default.VolunteerActivism
        "opacity" -> Icons.Default.WaterDrop
        "wb_incandescent" -> Icons.Default.EmojiObjects
        "vpn_key" -> Icons.Default.VpnKey
        "record_voice_over" -> Icons.Default.RecordVoiceOver
        "pan_tool" -> Icons.Default.PanTool
        "church" -> Icons.Default.Home
        "auto_stories" -> Icons.Default.Book
        "campaign" -> Icons.Default.Campaign
        "healing" -> Icons.Default.Healing
        else -> Icons.Default.Star
    }
}

// Color parsing helper
fun getComposeColor(hex: String, default: Color = Color.Gray): Color {
    return try {
        Color(android.graphics.Color.parseColor(hex))
    } catch (e: Exception) {
        default
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppScreen(viewModel: MainViewModel) {
    val currentDest by viewModel.currentDestination.collectAsStateWithLifecycle()
    val levelsProgress by viewModel.levelProgressList.collectAsStateWithLifecycle()
    val progressPercent by viewModel.overallProgress.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            Column(modifier = Modifier.background(MaterialTheme.colorScheme.surface)) {
                CenterAlignedTopAppBar(
                    title = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.AutoStories,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(end = 8.dp)
                            )
                            Text(
                                "Guía a un Niño a Cristo",
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                )
                // Didactic Progress Bar
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 2.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Progreso del Maestro",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = "${(progressPercent * 100).toInt()}% Completado",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    LinearProgressIndicator(
                        progress = { progressPercent },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(CircleShape)
                            .testTag("overall_progress_bar"),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = MaterialTheme.colorScheme.primaryContainer
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
            }
        },
        bottomBar = {
            NavigationBar(
                modifier = Modifier.testTag("bottom_nav_bar"),
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = 8.dp
            ) {
                NavigationBarItem(
                    selected = currentDest is TabDestination.Dashboard || currentDest is TabDestination.LevelDetail || currentDest is TabDestination.ActiveQuiz,
                    onClick = { viewModel.navigateTo(TabDestination.Dashboard) },
                    icon = { Icon(Icons.Default.Dashboard, contentDescription = "Clases") },
                    label = { Text("Clases") },
                    modifier = Modifier.testTag("nav_dashboard")
                )
                NavigationBarItem(
                    selected = currentDest is TabDestination.Simulator,
                    onClick = { viewModel.navigateTo(TabDestination.Simulator) },
                    icon = { Icon(Icons.Default.Psychology, contentDescription = "Práctica") },
                    label = { Text("Práctica") },
                    modifier = Modifier.testTag("nav_simulator")
                )
                NavigationBarItem(
                    selected = currentDest is TabDestination.MyChildren,
                    onClick = { viewModel.navigateTo(TabDestination.MyChildren) },
                    icon = { Icon(Icons.Default.People, contentDescription = "Mis Niños") },
                    label = { Text("Oración") },
                    modifier = Modifier.testTag("nav_my_children")
                )
                NavigationBarItem(
                    selected = currentDest is TabDestination.CheatSheet,
                    onClick = { viewModel.navigateTo(TabDestination.CheatSheet) },
                    icon = { Icon(Icons.Default.TableChart, contentDescription = "Ref.") },
                    label = { Text("Tabla") },
                    modifier = Modifier.testTag("nav_cheat_sheet")
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (val dest = currentDest) {
                is TabDestination.Dashboard -> DashboardScreen(
                    levelsProgress = levelsProgress,
                    onNavigateToLevel = { id -> viewModel.navigateTo(TabDestination.LevelDetail(id)) }
                )
                is TabDestination.LevelDetail -> {
                    val lvl = QuizData.levels.find { it.id == dest.levelId }
                    if (lvl != null) {
                        LevelDetailScreen(
                            level = lvl,
                            onBackToDashboard = { viewModel.navigateTo(TabDestination.Dashboard) },
                            onStartQuiz = { viewModel.startQuiz(lvl.id) }
                        )
                    }
                }
                is TabDestination.ActiveQuiz -> {
                    val lvl = QuizData.levels.find { it.id == dest.levelId }
                    if (lvl != null) {
                        ActiveQuizScreen(
                            level = lvl,
                            viewModel = viewModel,
                            onBackToDetail = { viewModel.navigateTo(TabDestination.LevelDetail(lvl.id)) }
                        )
                    }
                }
                is TabDestination.Simulator -> SimulatorScreen(viewModel = viewModel)
                is TabDestination.MyChildren -> MyChildrenScreen(viewModel = viewModel)
                is TabDestination.CheatSheet -> CheatSheetScreen()
            }
        }
    }
}

// ---------------- DASHBOARD SCREEN ----------------
@Composable
fun DashboardScreen(
    levelsProgress: List<LevelProgress>,
    onNavigateToLevel: (Int) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 8.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "¡Bienvenido, Maestro de Niños!",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        "Completa los niveles de cada color para aprender a presentar el evangelio de forma clara, sencilla y didáctica.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "Niveles del Libro Sin Palabras",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(6.dp))
        }

        items(levelsProgress) { progress ->
            val lvl = QuizData.levels.find { it.id == progress.levelId } ?: return@items
            val lvlBgColor = getComposeColor(lvl.colorHex)
            val lvlTextColor = getComposeColor(lvl.textColorHex)

            // Dynamic card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(enabled = progress.unlocked) { onNavigateToLevel(progress.levelId) }
                    .testTag("level_card_${progress.levelId}"),
                shape = RoundedCornerShape(16.dp),
                border = if (!progress.unlocked) BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)) else null,
                colors = CardDefaults.cardColors(
                    containerColor = if (progress.unlocked) lvlBgColor else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = if (progress.unlocked) 3.dp else 1.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Nivel ${lvl.id}: ${lvl.title}",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (progress.unlocked) lvlTextColor else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                        )
                        Text(
                            text = lvl.subtitle,
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Bold,
                            color = if (progress.unlocked) lvlTextColor else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = lvl.description,
                            style = MaterialTheme.typography.bodySmall,
                            color = if (progress.unlocked) lvlTextColor.copy(alpha = 0.8f) else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
                            maxLines = 2
                        )
                        if (progress.isCompleted) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = "Completado",
                                    tint = if (progress.levelId == 4) Color.DarkGray else Color.Green,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "Quiz: ${progress.score}/${progress.totalQuestions} aciertos",
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.Bold,
                                    color = if (progress.levelId == 4) Color.DarkGray else lvlTextColor
                                )
                            }
                        }
                    }

                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                            .background(
                                if (progress.unlocked) lvlTextColor.copy(alpha = 0.15f)
                                else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (progress.unlocked) {
                                if (progress.isCompleted) Icons.Default.Check else Icons.Default.ArrowForward
                            } else {
                                Icons.Default.Lock
                            },
                            contentDescription = null,
                            tint = if (progress.unlocked) lvlTextColor else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f)
                        )
                    }
                }
            }
        }

        // Classroom Sim shortcut at bottom
        item {
            Spacer(modifier = Modifier.height(16.dp))
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onNavigateToLevel(6) } // Lead to Simulation
                    .testTag("classroom_sim_shortcut")
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Psychology,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "Simulación de Chat Interactiva",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        Text(
                            "Practica guiar paso a paso a Lalo de forma activa y recibe retroalimentación en directo.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f)
                        )
                    }
                    Icon(
                        imageVector = Icons.Default.ArrowForward,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }
        }
    }
}

// ---------------- LEVEL DETAILS SCREEN ----------------
@Composable
fun LevelDetailScreen(
    level: LevelDetails,
    onBackToDashboard: () -> Unit,
    onStartQuiz: () -> Unit
) {
    val lvlBgColor = getComposeColor(level.colorHex)
    val lvlTextColor = getComposeColor(level.textColorHex)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
    ) {
        // Colored header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(lvlBgColor)
                .padding(horizontal = 16.dp, vertical = 24.dp)
        ) {
            Column {
                IconButton(
                    onClick = onBackToDashboard,
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = lvlTextColor.copy(alpha = 0.12f)
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Volver",
                        tint = lvlTextColor
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = level.title.uppercase(),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.ExtraBold,
                    color = lvlTextColor,
                    letterSpacing = 1.sp
                )
                Text(
                    text = level.subtitle,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = lvlTextColor
                )
            }
        }

        // Scrollable content
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(top = 16.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Biblical Verse Card
            item {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.MenuBook,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                "Base Bíblica (${level.verseReference})",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = level.verseText,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            // Core Truths
            item {
                Text(
                    "Verdades Clave para Enseñar:",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(6.dp))
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    level.biblicalTruths.forEach { truth ->
                        Row(
                            verticalAlignment = Alignment.Top,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Box(
                                modifier = Modifier
                                    .padding(top = 4.dp, end = 10.dp)
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(lvlBgColor)
                            )
                            Text(
                                text = truth,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            // Pedagogy Sections
            item {
                Text(
                    "Dinámica Pedagógica:",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            items(level.contentSections) { section ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(lvlBgColor.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = getIconForName(section.iconName),
                                contentDescription = null,
                                tint = if (level.colorHex == "#F5F5F5") Color.DarkGray else lvlBgColor
                            )
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column {
                            Text(
                                text = section.title,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = section.body,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Union Phrase / Transition
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = lvlBgColor.copy(alpha = 0.15f)),
                    border = BorderStroke(1.dp, lvlBgColor.copy(alpha = 0.5f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.AltRoute,
                                contentDescription = null,
                                tint = if (level.colorHex == "#F5F5F5") Color.DarkGray else lvlBgColor,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                "Frase de Unión (Transición)",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = if (level.colorHex == "#F5F5F5") Color.DarkGray else lvlBgColor
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "\"${level.unionPhrase}\"",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            // Action: Start Quiz
            item {
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = onStartQuiz,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("start_quiz_button_${level.id}"),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(imageVector = Icons.Default.Quiz, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        "Tomar Quiz de Certificación",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                }
            }
        }
    }
}

// ---------------- ACTIVE QUIZ SCREEN ----------------
@Composable
fun ActiveQuizScreen(
    level: LevelDetails,
    viewModel: MainViewModel,
    onBackToDetail: () -> Unit
) {
    val currentQuestionIdx by viewModel.currentQuestionIndex.collectAsStateWithLifecycle()
    val selectedAnsIdx by viewModel.selectedAnswerIndex.collectAsStateWithLifecycle()
    val quizScore by viewModel.quizScore.collectAsStateWithLifecycle()
    val quizFinished by viewModel.quizFinished.collectAsStateWithLifecycle()
    val showExplanation by viewModel.showExplanation.collectAsStateWithLifecycle()

    val lvlBgColor = getComposeColor(level.colorHex)

    val questions = level.quizQuestions
    val currentQuestion = questions.getOrNull(currentQuestionIdx)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
    ) {
        // Simple Top Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(onClick = onBackToDetail) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
            }
            Text(
                "Quiz de Certificación: Nivel ${level.id}",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                "Puntaje: $quizScore/${questions.size}",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
        }

        if (quizFinished || currentQuestion == null) {
            // Success Result screen
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f))
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(72.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.EmojiEvents,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(40.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            "¡Certificación Lograda!",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.ExtraBold,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            "Completaste el quiz del nivel con $quizScore de ${questions.size} aciertos.",
                            style = MaterialTheme.typography.bodyMedium,
                            textAlign = TextAlign.Center,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(20.dp))
                        Text(
                            "¡El siguiente color ha sido desbloqueado en tu panel de clases!",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(24.dp))
                        Button(
                            onClick = { viewModel.navigateTo(TabDestination.Dashboard) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("quiz_finish_back_btn"),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Volver al Inicio", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        } else {
            // Normal Question flow
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Question progress bar
                LinearProgressIndicator(
                    progress = { (currentQuestionIdx + 1).toFloat() / questions.size.toFloat() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(CircleShape),
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    "PREGUNTA ${currentQuestionIdx + 1} DE ${questions.size}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(12.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = lvlBgColor.copy(alpha = 0.12f)),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, lvlBgColor.copy(alpha = 0.4f))
                ) {
                    Text(
                        text = currentQuestion.text,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(20.dp),
                        textAlign = TextAlign.Center
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))

                // Options list
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(currentQuestion.options.size) { idx ->
                        val text = currentQuestion.options[idx]
                        val isSelected = selectedAnsIdx == idx
                        val isCorrect = idx == currentQuestion.correctAnswerIndex

                        val containerColor = when {
                            selectedAnsIdx == null -> MaterialTheme.colorScheme.surface
                            isCorrect -> Color(0xFFE8F5E9) // soft green for correct
                            isSelected -> Color(0xFFFFEBEE) // soft red for wrong marked
                            else -> MaterialTheme.colorScheme.surface
                        }

                        val borderClr = when {
                            selectedAnsIdx == null -> MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                            isCorrect -> Color(0xFF4CAF50)
                            isSelected -> Color(0xFFF44336)
                            else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
                        }

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = selectedAnsIdx == null) { viewModel.selectAnswer(idx) }
                                .testTag("quiz_option_$idx"),
                            colors = CardDefaults.cardColors(containerColor = containerColor),
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(if (isSelected || (selectedAnsIdx != null && isCorrect)) 2.dp else 1.dp, borderClr),
                            elevation = CardDefaults.cardElevation(2.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(24.dp)
                                        .clip(CircleShape)
                                        .background(
                                            if (isSelected) MaterialTheme.colorScheme.primary
                                            else MaterialTheme.colorScheme.outline.copy(alpha = 0.1f)
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (selectedAnsIdx != null && isCorrect) {
                                        Icon(
                                            imageVector = Icons.Default.Check,
                                            contentDescription = null,
                                            tint = Color(0xFF4CAF50),
                                            modifier = Modifier.size(16.dp)
                                        )
                                    } else {
                                        Text(
                                            text = ('A' + idx).toString(),
                                            style = MaterialTheme.typography.bodySmall,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = text,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Answer explanation
                if (showExplanation) {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Info,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    "Explicación:",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = currentQuestion.explanation,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = { viewModel.nextQuestion(level.id) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("quiz_next_button"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = if (currentQuestionIdx + 1 < questions.size) "Siguiente Pregunta" else "Ver Resultados",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

// ---------------- SIMULATOR SCREEN ----------------
@Composable
fun SimulatorScreen(viewModel: MainViewModel) {
    val logs by viewModel.simulatorLogs.collectAsStateWithLifecycle()
    val stage by viewModel.simulatorStage.collectAsStateWithLifecycle()
    val finished by viewModel.simulatorFinished.collectAsStateWithLifecycle()

    val logListState = rememberLazyListState()

    // Scroll to latest dialog row automatically
    LaunchedEffect(logs.size) {
        if (logs.isNotEmpty()) {
            logListState.animateScrollToItem(logs.size - 1)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
    ) {
        // Simple prompt explanation card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.InterpreterMode,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onTertiaryContainer
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        "Clase Práctica con Lalo",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                    Text(
                        "Ayuda a Lalo a comprender el evangelio. Elige las respuestas adecuadas aplicando las técnicas didácticas de los PDFs.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.8f)
                    )
                }
            }
        }

        // Dialog Panel
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 16.dp)
        ) {
            LazyColumn(
                state = logListState,
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(logs) { log ->
                    // Bubble message
                    val isChild = log.isChild
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = if (isChild) Alignment.CenterStart else Alignment.CenterEnd
                    ) {
                        Card(
                            shape = RoundedCornerShape(
                                topStart = 16.dp,
                                topEnd = 16.dp,
                                bottomStart = if (isChild) 2.dp else 16.dp,
                                bottomEnd = if (isChild) 16.dp else 2.dp
                            ),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isChild) MaterialTheme.colorScheme.surfaceVariant
                                else MaterialTheme.colorScheme.primaryContainer
                            ),
                            modifier = Modifier.fillMaxWidth(0.82f)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = log.sender,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isChild) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = log.text,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = if (isChild) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }
                    }
                }
            }
        }

        // Action / Options selector at bottom
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (finished) {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                imageVector = Icons.Default.ThumbUp,
                                contentDescription = null,
                                tint = Color(0xFF4CAF50),
                                modifier = Modifier.size(36.dp)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                "¡Excelente simulación completada!",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Button(
                                onClick = { viewModel.resetSimulator() },
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.testTag("reset_sim_btn")
                            ) {
                                Text("Volver a Practicar", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                } else {
                    Text(
                        text = "Escoge tu respuesta para guiar a Lalo:",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    // Provide Options
                    val optionTexts = when (stage) {
                        1 -> Pair(
                            "¡Esos músculos son geniales! Pero Dios también quiere que crezcas espiritual, por fe y conociéndole. ¿Sabías que Él te ama?",
                            "Dejemos de hablar de los músculos. Tienes que arrepentirte porque eres una persona pecadora."
                        )
                        2 -> Pair(
                            "El pecado es lo malo que pensamos, decimos o hacemos y que nos separa de Dios. Pero Jesús ofrece un plan de amor.",
                            "Tus malas travesuras te llevarán directo al castigo de Dios, arrepiéntete de inmediato."
                        )
                        3 -> Pair(
                            "No necesitas merecerlo; Jesús es perfecto, tomó tu lugar de castigo muriendo, derramó su sangre pura y resucitó.",
                            "Si eres el niño con mejores calificaciones de la iglesia, de seguro Jesús te dará perdón algún día."
                        )
                        4 -> Pair(
                            "Rinde tu fe, confiésale tus faltas y pídele que entre a tu vida. ¿Oramos juntos ahora?",
                            "Comprende que debes comprar una Biblia grande de inmediato para que Dios no se desilusione de ti."
                        )
                        5 -> Pair(
                            "Recuerda ir ALTO: Asiste a la iglesia, Lee la biblia y ora, Testifica, y Obedece por el Espíritu.",
                            "Solo ven de vez en cuando los domingos si no tienes partidos de fútbol, no te esfuerces demasiado."
                        )
                        else -> Pair("", "")
                    }

                    if (optionTexts.first.isNotEmpty()) {
                        Button(
                            onClick = { viewModel.advanceSimulator(1) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .testTag("sim_opt_correct"),
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                text = optionTexts.first,
                                fontSize = 12.sp,
                                modifier = Modifier.padding(vertical = 4.dp),
                                textAlign = TextAlign.Center
                            )
                        }
                        OutlinedButton(
                            onClick = { viewModel.advanceSimulator(2) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .testTag("sim_opt_wrong"),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                text = optionTexts.second,
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(vertical = 4.dp),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        }
    }
}

// ---------------- MY CHILDREN SCREEN ----------------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyChildrenScreen(viewModel: MainViewModel) {
    val children by viewModel.childrenList.collectAsStateWithLifecycle()

    var showAddDialog by remember { mutableStateOf(false) }
    var inputName by remember { mutableStateOf("") }
    var inputAge by remember { mutableStateOf("") }
    var inputStatus by remember { mutableStateOf("Orando") }
    var inputNotes by remember { mutableStateOf("") }

    val statusOptions = listOf("Orando", "Evangelizado", "En Crecimiento")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
            .padding(16.dp)
    ) {
        // Upper card instructions
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f))
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    "Mi Grupo de Oración y Guía",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    "Monitorea el estado espiritual de los niños que estás instruyendo en el evangelio. Ora por ellos y realiza anotaciones de sus avances.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Niños en Oración (${children.size})",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Button(
                onClick = {
                    inputName = ""
                    inputAge = ""
                    inputStatus = "Orando"
                    inputNotes = ""
                    showAddDialog = true
                },
                modifier = Modifier.testTag("add_child_fab"),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Registrar Niño", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        if (children.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Default.FavoriteBorder,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.4f),
                        modifier = Modifier.size(64.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "Ningún niño registrado todavía",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                    )
                    Text(
                        "Registra a tus alumnos, primos o hijos para guiarlos.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f)
                    )
                }
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .testTag("children_list")
            ) {
                items(children) { child ->
                    val statusColor = when (child.status) {
                        "Orando" -> Color(0xFFFF9800)
                        "Evangelizado" -> Color(0xFFF44336)
                        "En Crecimiento" -> Color(0xFF4CAF50)
                        else -> MaterialTheme.colorScheme.secondary
                    }

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(2.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        text = child.name,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "Edad: ${child.age}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(30.dp))
                                        .background(statusColor.copy(alpha = 0.15f))
                                        .padding(horizontal = 10.dp, vertical = 4.dp)
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Box(
                                            modifier = Modifier
                                                .size(6.dp)
                                                .clip(CircleShape)
                                                .background(statusColor)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = child.status,
                                            style = MaterialTheme.typography.bodySmall,
                                            fontWeight = FontWeight.Bold,
                                            color = statusColor
                                        )
                                    }
                                }
                            }

                            if (child.notes.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = "Notas y Avance:",
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = child.notes,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            Spacer(modifier = Modifier.height(8.dp))
                            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.1f))
                            Spacer(modifier = Modifier.height(6.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End
                            ) {
                                IconButton(
                                    onClick = { viewModel.removeChild(child.id) },
                                    modifier = Modifier
                                        .size(28.dp)
                                        .testTag("delete_child_${child.id}")
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Delete,
                                        contentDescription = "Borrar",
                                        tint = MaterialTheme.colorScheme.error.copy(alpha = 0.8f),
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // Modal dialog to Add Child
    if (showAddDialog) {
        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = {
                Text(
                    "Registrar Nuevo Alumno/Niño",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedTextField(
                        value = inputName,
                        onValueChange = { inputName = it },
                        label = { Text("Nombre Completo") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("input_child_name"),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = inputAge,
                        onValueChange = { inputAge = it },
                        label = { Text("Edad o Grado Escolar") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("input_child_age"),
                        singleLine = true
                    )

                    Text(
                        "Estado Espiritual:",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Bold
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        statusOptions.forEach { option ->
                            val selected = inputStatus == option
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(
                                        if (selected) MaterialTheme.colorScheme.primary
                                        else MaterialTheme.colorScheme.surfaceVariant
                                    )
                                    .clickable { inputStatus = option }
                                    .padding(vertical = 8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = option,
                                    color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    OutlinedTextField(
                        value = inputNotes,
                        onValueChange = { inputNotes = it },
                        label = { Text("Notas iniciales (peticiones / avances)") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(80.dp)
                            .testTag("input_child_notes"),
                        maxLines = 3
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (inputName.isNotBlank()) {
                            viewModel.addChild(
                                name = inputName,
                                age = inputAge,
                                status = inputStatus,
                                notes = inputNotes
                            )
                            showAddDialog = false
                        }
                    },
                    modifier = Modifier.testTag("save_child_btn")
                ) {
                    Text("Guardar")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) {
                    Text("Cancelar")
                }
            }
        )
    }
}

// ---------------- CHEAT SHEET (TABLA DEL LIBRO SIN PALABRAS) ----------------
@Composable
fun CheatSheetScreen() {
    val summaryRows = listOf(
        SummaryRow("DORADA", "#FFD700", "#3E2723", "DIOS ES EL CREADOR", "Juan 3:16a", "Él te ama, Él es Santo", "Por eso hay algo que te mantiene separado de Dios. Es el pecado."),
        SummaryRow("OSCURA", "#1D1D1D", "#FFFFFF", "EL PROBLEMA", "Romanos 3:23", "Definición pecado, castigo", "Dios tiene un plan maravilloso para que tú y yo no tengamos que ser castigados."),
        SummaryRow("ROJA", "#DC143C", "#FFFFFF", "SOLUCIÓN/CAMINO", "1 Co. 15:3b-4", "Hijo Dios perfecto, cruz, resucitó", "Y ahora por lo que Jesús hizo por ti, puedes tener pecados perdonados."),
        SummaryRow("LIMPIA", "#F5F5F5", "#212121", "APROPIACIÓN", "Juan 1:12", "Invitación, Seguridad (dedos)", "Ya que eres hijo de Dios, Él quiere que le conozcas mejor."),
        SummaryRow("VERDE", "#2E7D32", "#FFFFFF", "CRECIMIENTO ESPIRITUAL", "2 Pedro 3:18", "Crecimiento ALTO, 1 Juan 1:9", "Felicidades, ¡Has completado el Libro de Maestrías!")
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        contentPadding = PaddingValues(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "Resumen Rápido de Emergencia",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        "Usa esta tabla como un 'acordeón' o guía rápida en directo para recordar los versículos clave y las frases de unión durante tu clase evangelística.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.8f)
                    )
                }
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                "La Tabla del Libro Sin Palabras",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        items(summaryRows) { row ->
            val colorBg = getComposeColor(row.hexColor)
            val colorText = getComposeColor(row.hexTextColor)

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    // Title section
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(colorBg)
                            .padding(horizontal = 16.dp, vertical = 10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                "PÁGINA ${row.name}",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Black,
                                color = colorText
                            )
                            Text(
                                row.verse,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = colorText
                            )
                        }
                    }

                    // Bottom info block
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Column {
                            Text("TEMA CENTRAL:", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                            Text(row.topic, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                        }

                        Column {
                            Text("PUNTOS CLAVE PARA EXPLICAR:", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                            Text(row.points, style = MaterialTheme.typography.bodyMedium)
                        }

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
                                .padding(10.dp)
                                .clip(RoundedCornerShape(4.dp))
                        ) {
                            Text("FRASE DE TRANSICIÓN:", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                            Text(row.transition, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

data class SummaryRow(
    val name: String,
    val hexColor: String,
    val hexTextColor: String,
    val topic: String,
    val verse: String,
    val points: String,
    val transition: String
)
