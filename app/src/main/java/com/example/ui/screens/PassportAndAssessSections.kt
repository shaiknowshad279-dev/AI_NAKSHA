package com.example.ui.screens

import android.content.Intent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoGraph
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.OpenInNew
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.CanvasDesign
import com.example.data.ChallengeSubmission
import com.example.data.CodingChallenge
import com.example.data.InterviewLog
import com.example.data.NakshaEvidenceEngine
import com.example.data.PassportProject
import com.example.data.QuizAttempt
import com.example.data.StudyTask
import com.example.data.UserProfile

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PassportSection(
    profile: UserProfile,
    attempts: List<QuizAttempt>,
    challenges: List<ChallengeSubmission>,
    projects: List<PassportProject>,
    designs: List<CanvasDesign>,
    interviews: List<InterviewLog>,
    onAddProject: (title: String, description: String, skills: List<String>, repoUrl: String) -> Unit,
    onDeleteProject: (String) -> Unit,
) {
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current
    var showAddProject by remember { mutableStateOf(false) }

    val demonstrated = remember(attempts, challenges, projects, interviews) {
        NakshaEvidenceEngine.computeDemonstratedSkills(attempts, challenges, projects, interviews)
    }
    val selfReported = remember(profile) { profile.skillsMap() }
    val badges = remember(profile, attempts, challenges, projects, designs, interviews) {
        NakshaEvidenceEngine.computeBadges(profile, attempts, challenges, projects, designs, interviews)
    }
    val earnedCount = badges.count { it.earned }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Passport Hero Summary & Share
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Verified,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(22.dp),
                        )
                        Column {
                            Text(
                                text = "NAKSHA SKILL PASSPORT",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                            )
                            Text(
                                text = profile.displayName,
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                            )
                        }
                    }
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.surface,
                    ) {
                        Text(
                            text = "${profile.xp} XP",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        )
                    }
                }
                Text(
                    text = "${profile.stageDetail.ifBlank { profile.educationLevel }} · ${projects.size} projects · ${challenges.count { it.passed }} challenges passed · $earnedCount/${badges.size} badges",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
                Button(
                    onClick = {
                        val summary = buildString {
                            appendLine("AI Naksha Skill Passport — ${profile.displayName}")
                            appendLine("Stage: ${profile.stageDetail} | Learning: ${profile.learningPreference}")
                            appendLine("XP: ${profile.xp} | Streak: ${profile.streakDays} days | Badges: $earnedCount/${badges.size}")
                            appendLine()
                            appendLine("Demonstrated (Evidence-Backed) Skills:")
                            demonstrated.forEach { (k, v) ->
                                val sr = selfReported[k] ?: 0
                                appendLine("• $k: $v% verified (self-reported: $sr%)")
                            }
                            if (projects.isNotEmpty()) {
                                appendLine()
                                appendLine("Projects (${projects.size}):")
                                projects.forEach { p ->
                                    appendLine("• ${p.title} [${p.skills.joinToString(", ")}]")
                                }
                            }
                            appendLine()
                            appendLine(NakshaEvidenceEngine.RESPONSIBLE_USE_NOTE)
                        }
                        val sendIntent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_SUBJECT, "AI Naksha Skill Passport — ${profile.displayName}")
                            putExtra(Intent.EXTRA_TEXT, summary)
                        }
                        context.startActivity(Intent.createChooser(sendIntent, "Share Skill Passport"))
                    },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("share_passport_button"),
                ) {
                    Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Share Skill Passport")
                }
            }
        }

        // Evidence-Backed vs Self-Reported Comparison
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Icon(
                        Icons.Rounded.AutoGraph,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(18.dp),
                    )
                    Text("Demonstrated vs Self-Reported", style = MaterialTheme.typography.titleMedium)
                }
                Text(
                    text = "Verified scores come strictly from quizzes, coding challenges, projects, and mock interviews.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    Text("■ Verified Evidence", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                    Text("■ Self-Reported", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                }
                demonstrated.forEach { (skill, evScore) ->
                    val selfScore = selfReported[skill] ?: 0
                    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Text(skill, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium)
                            Text(
                                text = "Evidence $evScore% · Self $selfScore%",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        LinearProgressIndicator(
                            progress = { (evScore / 100f).coerceIn(0f, 1f) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp),
                            color = MaterialTheme.colorScheme.secondary,
                            trackColor = MaterialTheme.colorScheme.surfaceVariant,
                        )
                        LinearProgressIndicator(
                            progress = { (selfScore / 100f).coerceIn(0f, 1f) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(4.dp),
                            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.7f),
                            trackColor = MaterialTheme.colorScheme.surfaceVariant,
                        )
                    }
                }
            }
        }

        // Projects Portfolio CRUD
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Portfolio Projects", style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = "Each project adds +18% evidence boost to its tagged skills",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    OutlinedButton(
                        onClick = { showAddProject = true },
                        shape = RoundedCornerShape(10.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("add_passport_project_button"),
                    ) {
                        Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Add")
                    }
                }

                if (projects.isEmpty()) {
                    Text(
                        text = "No projects added yet. Add a school, hackathon, or GitHub project to strengthen your Skill Passport.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                } else {
                    projects.forEach { proj ->
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Text(
                                        text = proj.title,
                                        style = MaterialTheme.typography.titleSmall,
                                        modifier = Modifier.weight(1f),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                    IconButton(
                                        onClick = { if (proj.id.isNotBlank()) onDeleteProject(proj.id) },
                                        modifier = Modifier.testTag("delete_project_${proj.id}"),
                                    ) {
                                        Icon(
                                            Icons.Rounded.DeleteOutline,
                                            contentDescription = "Delete project",
                                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.size(18.dp),
                                        )
                                    }
                                }
                                if (proj.description.isNotBlank()) {
                                    Text(
                                        text = proj.description,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                                if (proj.skills.isNotEmpty()) {
                                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        proj.skills.forEach { skill ->
                                            Surface(
                                                shape = RoundedCornerShape(6.dp),
                                                color = MaterialTheme.colorScheme.secondaryContainer,
                                            ) {
                                                Text(
                                                    text = skill,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                                )
                                            }
                                        }
                                    }
                                }
                                if (proj.repoUrl.startsWith("https://")) {
                                    TextButton(
                                        onClick = { runCatching { uriHandler.openUri(proj.repoUrl) } },
                                        contentPadding = PaddingValues(0.dp),
                                    ) {
                                        Icon(Icons.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(14.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Open Project Link", style = MaterialTheme.typography.labelSmall)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Earned Badges Grid
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text("Achievements & Badges ($earnedCount/${badges.size})", style = MaterialTheme.typography.titleMedium)
                badges.chunked(2).forEach { rowBadges ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        rowBadges.forEach { badge ->
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = if (badge.earned) MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.7f)
                                else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                                modifier = Modifier.weight(1f),
                            ) {
                                Row(
                                    modifier = Modifier.padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    Icon(
                                        imageVector = if (badge.earned) Icons.Rounded.EmojiEvents else Icons.Rounded.Lock,
                                        contentDescription = null,
                                        tint = if (badge.earned) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.outline,
                                        modifier = Modifier.size(20.dp),
                                    )
                                    Column {
                                        Text(
                                            text = badge.title,
                                            style = MaterialTheme.typography.labelMedium,
                                            color = if (badge.earned) MaterialTheme.colorScheme.onTertiaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                        )
                                        Text(
                                            text = badge.subtitle,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 2,
                                        )
                                    }
                                }
                            }
                        }
                        if (rowBadges.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }

    if (showAddProject) {
        AddPassportProjectDialog(
            onDismiss = { showAddProject = false },
            onSave = { title, desc, skills, repo ->
                onAddProject(title, desc, skills, repo)
                showAddProject = false
            },
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AddPassportProjectDialog(
    onDismiss: () -> Unit,
    onSave: (String, String, List<String>, String) -> Unit,
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var repoUrl by remember { mutableStateOf("") }
    val selectedSkills = remember { mutableStateListOf("Python") }
    val skillOptions = listOf("Java", "C++", "Python", "ML", "DSA", "Math", "Web", "Communication")

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Project Evidence") },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Project title") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("project_title_input"),
                )
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("What did you build & measure?") },
                    minLines = 2,
                    maxLines = 3,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    value = repoUrl,
                    onValueChange = { repoUrl = it },
                    label = { Text("GitHub / Demo URL (optional)") },
                    placeholder = { Text("https://github.com/...") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                Text("Tag Demonstrated Skills (up to 4)", style = MaterialTheme.typography.labelSmall)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    skillOptions.forEach { sk ->
                        val active = sk in selectedSkills
                        FilterChip(
                            selected = active,
                            onClick = {
                                if (active) selectedSkills.remove(sk)
                                else if (selectedSkills.size < 4) selectedSkills.add(sk)
                            },
                            label = { Text(sk, style = MaterialTheme.typography.labelSmall) },
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onSave(title, description, selectedSkills.toList(), repoUrl) },
                modifier = Modifier.testTag("save_project_button"),
            ) { Text("Save (+75 XP)") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        },
    )
}

@Composable
fun WeeklyReviewCard(
    profile: UserProfile,
    tasks: List<StudyTask>,
    attempts: List<QuizAttempt>,
    challenges: List<ChallengeSubmission>,
) {
    val review = remember(profile, tasks, attempts, challenges) {
        NakshaEvidenceEngine.buildWeeklyReview(profile, tasks, attempts, challenges)
    }

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f)),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = "WEEKLY REVIEW SUMMARY",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.secondary,
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                ReviewMetric("Tasks", "${review.tasksCompleted}/${review.totalTasks}")
                ReviewMetric("Avg Quiz", if (review.quizAttempts == 0) "—" else "${review.avgQuizScore}%")
                ReviewMetric("Code Passed", "${review.challengesPassed}")
            }
            Text(
                text = "Strongest: ${review.strongestSkill} · Focus Gap: ${review.weakestSkill}",
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSecondaryContainer,
            )
            Text(
                text = review.nextWeekFocus,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.85f),
            )
        }
    }
}

@Composable
private fun ReviewMetric(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSecondaryContainer)
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.78f))
    }
}

@Composable
fun DailyAdaptiveQuizCard(
    profile: UserProfile,
    attempts: List<QuizAttempt>,
    onQuizCompleted: (subject: String, correct: Int, total: Int) -> Unit,
) {
    var questionCount by remember { mutableIntStateOf(5) }
    var activeRun by remember { mutableStateOf(false) }
    val questions = remember(activeRun, questionCount, profile.targetCareerId, attempts.size) {
        NakshaEvidenceEngine.buildAdaptiveDailyQuiz(profile, attempts, questionCount)
    }
    var qIndex by remember(activeRun, questionCount) { mutableIntStateOf(0) }
    var selectedOption by remember(activeRun, qIndex) { mutableIntStateOf(-1) }
    var correctCount by remember(activeRun, questionCount) { mutableIntStateOf(0) }
    var finished by remember(activeRun, questionCount) { mutableStateOf(false) }

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Icon(Icons.Rounded.Quiz, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                Text("NAKSHA DAILY · ADAPTIVE TEST", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
            }

            if (!activeRun) {
                Text(
                    text = "Targets your weakest subjects across Aptitude, Math, Coding & Communication.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(5, 10, 15).forEach { count ->
                        FilterChip(
                            selected = questionCount == count,
                            onClick = { questionCount = count },
                            label = { Text("$count Qs") },
                            modifier = Modifier.testTag("daily_count_$count"),
                        )
                    }
                }
                Button(
                    onClick = {
                        activeRun = true
                        finished = false
                        qIndex = 0
                        correctCount = 0
                        selectedOption = -1
                    },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("start_daily_test_button"),
                ) {
                    Text("Start $questionCount-Question Daily Test")
                }
            } else if (finished || questions.isEmpty()) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Icon(Icons.Rounded.EmojiEvents, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary, modifier = Modifier.size(36.dp))
                    Text("Daily Adaptive Test Complete!", style = MaterialTheme.typography.titleLarge)
                    Text(
                        text = "Score: $correctCount / ${questions.size} (+${correctCount * 25 + 10} XP)",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.secondary,
                    )
                    OutlinedButton(onClick = { activeRun = false }) { Text("Done") }
                }
            } else {
                val q = questions[qIndex]
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text("Q ${qIndex + 1} / ${questions.size}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                    Text(q.subject, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                LinearProgressIndicator(
                    progress = { (qIndex + 1f) / questions.size.coerceAtLeast(1) },
                    modifier = Modifier.fillMaxWidth().height(5.dp),
                )
                Text(q.prompt, style = MaterialTheme.typography.titleMedium)
                q.options.forEachIndexed { idx, opt ->
                    val answered = selectedOption != -1
                    val isCorrect = idx == q.correctIndex
                    val isChosen = idx == selectedOption
                    val bg = when {
                        answered && isCorrect -> MaterialTheme.colorScheme.secondaryContainer
                        answered && isChosen && !isCorrect -> MaterialTheme.colorScheme.errorContainer
                        else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                    }
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = bg,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(enabled = !answered) {
                                selectedOption = idx
                                if (idx == q.correctIndex) correctCount++
                            },
                    ) {
                        Text(opt, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(12.dp))
                    }
                }
                if (selectedOption != -1) {
                    Text(q.explanation, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Button(
                        onClick = {
                            if (qIndex + 1 < questions.size) {
                                qIndex++
                                selectedOption = -1
                            } else {
                                finished = true
                                onQuizCompleted("Daily Adaptive", correctCount, questions.size)
                            }
                        },
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                    ) {
                        Text(if (qIndex + 1 < questions.size) "Next Question" else "Finish & Save XP")
                    }
                }
            }
        }
    }
}

@Composable
fun CodingChallengesSection(
    submissions: List<ChallengeSubmission>,
    onSubmitChallenge: (challenge: CodingChallenge, language: String, solutionText: String) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        NakshaEvidenceEngine.codingChallenges.forEach { challenge ->
            var showHint by remember(challenge.id) { mutableStateOf(false) }
            var language by remember(challenge.id) { mutableStateOf(challenge.skill.takeIf { it in listOf("Java", "C++", "Python", "ML") } ?: "Java") }
            var solution by remember(challenge.id) { mutableStateOf("") }
            val (previewScore, previewPass) = remember(solution, challenge) {
                NakshaEvidenceEngine.scoreChallenge(solution, challenge.expectedKeywords)
            }
            val alreadyPassed = submissions.any { it.challengeId == challenge.id && it.passed }

            Surface(
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(
                    width = if (alreadyPassed) 1.5.dp else 1.dp,
                    color = if (alreadyPassed) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outlineVariant,
                ),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.weight(1f),
                        ) {
                            Icon(
                                imageVector = if (alreadyPassed) Icons.Rounded.CheckCircle else Icons.Rounded.Code,
                                contentDescription = null,
                                tint = if (alreadyPassed) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp),
                            )
                            Text(challenge.title, style = MaterialTheme.typography.titleMedium)
                        }
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.primaryContainer,
                        ) {
                            Text(
                                text = "${challenge.skill} · ${challenge.difficulty}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                            )
                        }
                    }

                    Text(challenge.prompt, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(listOf("Java", "C++", "Python", "ML")) { langOpt ->
                            FilterChip(
                                selected = language == langOpt,
                                onClick = { language = langOpt },
                                label = { Text(langOpt, style = MaterialTheme.typography.labelSmall) },
                            )
                        }
                    }

                    OutlinedTextField(
                        value = solution,
                        onValueChange = { solution = it },
                        label = { Text("Your approach or pseudocode") },
                        placeholder = { Text("Describe steps, data structures & complexity...") },
                        minLines = 3,
                        maxLines = 5,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("challenge_input_${challenge.id}"),
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "Objective preview: $previewScore/100 ${if (previewPass) "✓ Pass" else ""}",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (previewPass) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        TextButton(onClick = { showHint = !showHint }) {
                            Icon(Icons.Rounded.Lightbulb, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(if (showHint) "Hide Hint" else "Hint", style = MaterialTheme.typography.labelSmall)
                        }
                    }

                    if (showHint) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.6f),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text(
                                text = challenge.starterHint,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.padding(10.dp),
                            )
                        }
                    }

                    Button(
                        onClick = { onSubmitChallenge(challenge, language, solution) },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("submit_challenge_${challenge.id}"),
                    ) {
                        Text("Submit Solution (+${challenge.xpReward} XP)")
                    }
                }
            }
        }

        if (submissions.isNotEmpty()) {
            Text("Recent Submissions", style = MaterialTheme.typography.titleMedium)
            submissions.take(5).forEach { sub ->
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column {
                            Text(
                                text = "${sub.challengeId.replace("_", " ").uppercase()} · ${sub.language}",
                                style = MaterialTheme.typography.labelMedium,
                            )
                            Text(
                                text = if (sub.passed) "Passed · Verified evidence" else "Attempt saved",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (sub.passed) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        Text(
                            text = "${sub.score}/100 (+${sub.xpEarned} XP)",
                            style = MaterialTheme.typography.labelMedium,
                            color = if (sub.passed) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary,
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProfilePreferencesDialog(
    profile: UserProfile,
    onDismiss: () -> Unit,
    onSave: (displayName: String, stageDetail: String, learningPreference: String, dailyMinutesGoal: Int) -> Unit,
) {
    var displayName by remember { mutableStateOf(profile.displayName) }
    var stageDetail by remember { mutableStateOf(profile.stageDetail) }
    var learningPref by remember { mutableStateOf(profile.learningPreference) }
    var dailyMins by remember { mutableStateOf(profile.dailyMinutesGoal.toString()) }

    val stagePresets = listOf("Class 8", "Class 9", "Class 10", "Inter 11–12", "College Yr 1–2", "College Yr 3–4")
    val prefOptions = listOf("VISUAL" to "Visual", "HANDS_ON" to "Hands-On", "READING" to "Reading", "PRACTICE" to "Practice")

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Profile & Learning Preferences") },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                OutlinedTextField(
                    value = displayName,
                    onValueChange = { displayName = it },
                    label = { Text("Display Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("pref_display_name_input"),
                )
                OutlinedTextField(
                    value = stageDetail,
                    onValueChange = { stageDetail = it },
                    label = { Text("Education Stage") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    stagePresets.forEach { preset ->
                        FilterChip(
                            selected = stageDetail == preset,
                            onClick = { stageDetail = preset },
                            label = { Text(preset, style = MaterialTheme.typography.labelSmall) },
                        )
                    }
                }
                Text("Learning Preference", style = MaterialTheme.typography.labelSmall)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    prefOptions.forEach { (code, label) ->
                        FilterChip(
                            selected = learningPref == code,
                            onClick = { learningPref = code },
                            label = { Text(label, style = MaterialTheme.typography.labelSmall) },
                        )
                    }
                }
                OutlinedTextField(
                    value = dailyMins,
                    onValueChange = { dailyMins = it.filter(Char::isDigit).take(3) },
                    label = { Text("Daily Study Goal (10–480 min)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val mins = (dailyMins.toIntOrNull() ?: 90).coerceIn(10, 480)
                    onSave(displayName, stageDetail, learningPref, mins)
                    onDismiss()
                },
                modifier = Modifier.testTag("save_profile_prefs_button"),
            ) { Text("Save") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        },
    )
}
