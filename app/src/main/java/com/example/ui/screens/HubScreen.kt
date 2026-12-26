package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Logout
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AiStreamState
import com.example.data.CanvasDesign
import com.example.data.CareerEngine
import com.example.data.ChallengeSubmission
import com.example.data.CodingChallenge
import com.example.data.InterviewLog
import com.example.data.NakshaEvidenceEngine
import com.example.data.PassportProject
import com.example.data.QuizAttempt
import com.example.data.StudyTask
import com.example.data.UserProfile

@Composable
fun HubScreen(
    profile: UserProfile,
    tasks: List<StudyTask>,
    attempts: List<QuizAttempt>,
    interviewLogs: List<InterviewLog>,
    projects: List<PassportProject> = emptyList(),
    challenges: List<ChallengeSubmission> = emptyList(),
    designs: List<CanvasDesign> = emptyList(),
    interviewAiState: AiStreamState,
    onQuizCompleted: (subject: String, correct: Int, total: Int) -> Unit,
    onSubmitInterview: (careerId: String, careerTitle: String, question: String, keywords: List<String>, answer: String) -> Unit,
    onAddProject: (title: String, description: String, skills: List<String>, repoUrl: String) -> Unit = { _, _, _, _ -> },
    onDeleteProject: (String) -> Unit = {},
    onSubmitChallenge: (challenge: CodingChallenge, language: String, solutionText: String) -> Unit = { _, _, _ -> },
    onUpdateProfilePreferences: (displayName: String, stageDetail: String, learningPreference: String, dailyMinutesGoal: Int) -> Unit = { _, _, _, _ -> },
    onRoleViewChange: (String) -> Unit,
    onApplyPreset: (String) -> Unit,
    onToggleLeaderboardOptIn: (Boolean) -> Unit,
    onSignOut: () -> Unit,
) {
    var activeSection by remember { mutableStateOf("PASSPORT") }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "PASSPORT · DAILY · CHALLENGES · PORTALS",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                )
                Text(
                    text = "AI Naksha Hub",
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                )
            }
        }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                val tabs = listOf(
                    "PASSPORT" to "Passport",
                    "DAILY" to "Daily & Quiz",
                    "CHALLENGES" to "Challenges",
                    "INTERVIEW" to "Interview",
                    "PORTALS" to "Portals",
                )
                items(tabs) { (code, label) ->
                    FilterChip(
                        selected = activeSection == code,
                        onClick = { activeSection = code },
                        label = { Text(label) },
                        modifier = Modifier.testTag("hub_tab_$code"),
                    )
                }
            }
        }

        when (activeSection) {
            "PASSPORT" -> item {
                PassportSection(
                    profile = profile,
                    attempts = attempts,
                    challenges = challenges,
                    projects = projects,
                    designs = designs,
                    interviews = interviewLogs,
                    onAddProject = onAddProject,
                    onDeleteProject = onDeleteProject,
                )
            }
            "DAILY" -> {
                item {
                    WeeklyReviewCard(
                        profile = profile,
                        tasks = tasks,
                        attempts = attempts,
                        challenges = challenges,
                    )
                }
                item {
                    DailyAdaptiveQuizCard(
                        profile = profile,
                        attempts = attempts,
                        onQuizCompleted = onQuizCompleted,
                    )
                }
                item {
                    QuizBankSection(
                        attempts = attempts,
                        onQuizCompleted = onQuizCompleted,
                    )
                }
            }
            "CHALLENGES" -> item {
                CodingChallengesSection(
                    submissions = challenges,
                    onSubmitChallenge = onSubmitChallenge,
                )
            }
            "INTERVIEW" -> item {
                MockInterviewSection(
                    profile = profile,
                    logs = interviewLogs,
                    aiState = interviewAiState,
                    onSubmitInterview = onSubmitInterview,
                )
            }
            else -> item {
                PortalsAndProfileSection(
                    profile = profile,
                    tasks = tasks,
                    attempts = attempts,
                    onUpdateProfilePreferences = onUpdateProfilePreferences,
                    onRoleViewChange = onRoleViewChange,
                    onApplyPreset = onApplyPreset,
                    onToggleLeaderboardOptIn = onToggleLeaderboardOptIn,
                    onSignOut = onSignOut,
                )
            }
        }
    }
}

@Composable
private fun QuizBankSection(
    attempts: List<QuizAttempt>,
    onQuizCompleted: (String, Int, Int) -> Unit,
) {
    val subjects = NakshaEvidenceEngine.allSubjects
    var selectedSubject by remember { mutableStateOf("Java") }
    val questions = remember(selectedSubject) {
        NakshaEvidenceEngine.allQuestions.filter { it.subject == selectedSubject }
    }
    var qIndex by remember(selectedSubject) { mutableIntStateOf(0) }
    var selectedOption by remember(selectedSubject, qIndex) { mutableIntStateOf(-1) }
    var correctCount by remember(selectedSubject) { mutableIntStateOf(0) }
    var finished by remember(selectedSubject) { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Subject Quiz Bank", style = MaterialTheme.typography.titleMedium)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            items(subjects) { s ->
                FilterChip(
                    selected = selectedSubject == s,
                    onClick = { selectedSubject = s },
                    label = { Text(s) },
                    modifier = Modifier.testTag("quiz_subject_$s"),
                )
            }
        }

        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth(),
        ) {
            if (finished || questions.isEmpty()) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Icon(
                        Icons.Rounded.EmojiEvents,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.size(40.dp),
                    )
                    Text(
                        text = "$selectedSubject Quiz Complete!",
                        style = MaterialTheme.typography.headlineSmall,
                    )
                    Text(
                        text = "Score: $correctCount / ${questions.size} (+${correctCount * 25 + 10} XP)",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.secondary,
                    )
                    Button(
                        onClick = {
                            qIndex = 0
                            correctCount = 0
                            selectedOption = -1
                            finished = false
                        },
                    ) { Text("Retake Quiz") }
                }
            } else {
                val q = questions[qIndex]
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Icon(Icons.Rounded.Quiz, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(16.dp))
                            Text("QUESTION ${qIndex + 1}/${questions.size}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                        }
                        Text(selectedSubject, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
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
                        Text(
                            text = q.explanation,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Button(
                            onClick = {
                                if (qIndex + 1 < questions.size) {
                                    qIndex++
                                    selectedOption = -1
                                } else {
                                    finished = true
                                    onQuizCompleted(selectedSubject, correctCount, questions.size)
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text(if (qIndex + 1 < questions.size) "Next Question" else "Finish & Save XP")
                        }
                    }
                }
            }
        }

        if (attempts.isNotEmpty()) {
            Text("Recent Quiz Scores", style = MaterialTheme.typography.titleMedium)
            attempts.take(4).forEach { a ->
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
                        Text("${a.subject} · ${a.correctCount}/${a.totalQuestions}", style = MaterialTheme.typography.titleSmall)
                        Text("${a.score}% (+${a.xpEarned} XP)", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.secondary)
                    }
                }
            }
        }
    }
}

@Composable
private fun MockInterviewSection(
    profile: UserProfile,
    logs: List<InterviewLog>,
    aiState: AiStreamState,
    onSubmitInterview: (String, String, String, List<String>, String) -> Unit,
) {
    val promptObj = remember(profile.targetCareerId) {
        CareerEngine.interviewPrompts.firstOrNull { it.careerId == profile.targetCareerId }
            ?: CareerEngine.interviewPrompts.first()
    }
    val careerTitle = remember(promptObj.careerId) {
        CareerEngine.careers.firstOrNull { it.id == promptObj.careerId }?.title ?: "AI & ML Engineer"
    }
    var answer by remember { mutableStateOf("") }
    val previewRubric = remember(answer, promptObj) {
        CareerEngine.scoreInterviewRubric(answer, promptObj.keywords)
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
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
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Icon(Icons.Rounded.Mic, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                    Text("MOCK INTERVIEW · $careerTitle", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                }
                Text(promptObj.question, style = MaterialTheme.typography.titleMedium)

                OutlinedTextField(
                    value = answer,
                    onValueChange = { answer = it },
                    label = { Text("Your answer") },
                    placeholder = { Text("Explain clearly in 2–4 sentences...") },
                    minLines = 3,
                    maxLines = 5,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("interview_answer_input"),
                )

                Text(
                    text = "Live rubric estimate: $previewRubric / 100",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )

                Button(
                    onClick = {
                        onSubmitInterview(
                            promptObj.careerId,
                            careerTitle,
                            promptObj.question,
                            promptObj.keywords,
                            answer,
                        )
                    },
                    enabled = aiState !is AiStreamState.Loading && aiState !is AiStreamState.Streaming,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("interview_submit_button"),
                ) {
                    if (aiState is AiStreamState.Loading) {
                        CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp, color = MaterialTheme.colorScheme.onPrimary)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Scoring with Gemini AI...")
                    } else {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Get AI Feedback (+40 XP)")
                    }
                }

                when (aiState) {
                    is AiStreamState.Streaming -> FeedbackCard(aiState.text)
                    is AiStreamState.Success -> FeedbackCard(aiState.text)
                    is AiStreamState.Error -> Text(
                        text = aiState.message,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error,
                    )
                    else -> {}
                }
            }
        }

        if (logs.isNotEmpty()) {
            Text("Past Interview Logs", style = MaterialTheme.typography.titleMedium)
            logs.take(3).forEach { log ->
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(log.careerId.replace("_", " ").uppercase(), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                            Text("Rubric ${log.rubricScore}/100", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.secondary)
                        }
                        Text(log.question, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium)
                    }
                }
            }
        }
    }
}

@Composable
private fun FeedbackCard(text: String) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(16.dp))
                Text("AI COACH FEEDBACK", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
            }
            Text(text, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSecondaryContainer)
        }
    }
}

@Composable
private fun PortalsAndProfileSection(
    profile: UserProfile,
    tasks: List<StudyTask>,
    attempts: List<QuizAttempt>,
    onUpdateProfilePreferences: (String, String, String, Int) -> Unit,
    onRoleViewChange: (String) -> Unit,
    onApplyPreset: (String) -> Unit,
    onToggleLeaderboardOptIn: (Boolean) -> Unit,
    onSignOut: () -> Unit,
) {
    var showPrefsDialog by remember { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Profile & Preferences Summary Card
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(profile.displayName, style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = "${profile.stageDetail.ifBlank { profile.educationLevel }} · ${profile.learningPreference.replace("_", " ")} · ${profile.dailyMinutesGoal} min/day",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    OutlinedButton(
                        onClick = { showPrefsDialog = true },
                        shape = RoundedCornerShape(10.dp),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("edit_profile_prefs_button"),
                    ) {
                        Icon(Icons.Rounded.Edit, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Edit", style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }

        // Role View Switcher
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Role Portal Preview", style = MaterialTheme.typography.titleMedium)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(listOf("STUDENT", "TEACHER", "PARENT", "ADMIN")) { role ->
                        FilterChip(
                            selected = profile.roleView == role,
                            onClick = { onRoleViewChange(role) },
                            label = { Text(role, style = MaterialTheme.typography.labelSmall) },
                            modifier = Modifier.testTag("role_$role"),
                        )
                    }
                }
                when (profile.roleView) {
                    "TEACHER" -> Text(
                        "Teacher View: ${tasks.count { it.completed }}/${tasks.size} tasks completed · Average quiz score ${if (attempts.isEmpty()) "—" else "${attempts.map { it.score }.average().toInt()}%"}.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    "PARENT" -> Text(
                        "Parent View (linked to ${profile.displayName.substringBefore(" ")}): ${profile.streakDays}-day streak active, ${profile.xp} XP earned. Gentle alerts are shown only when tasks pile up.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    "ADMIN" -> {
                        Text(
                            "Admin Growth Snapshot (Illustrative sample data)",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        IllustrativeBarChart(values = listOf(120, 210, 340, 480, 620, 790))
                    }
                    else -> Text(
                        "Student View: Focus on ${CareerEngine.careers.firstOrNull { it.id == profile.targetCareerId }?.title ?: "your track"} with daily XP momentum.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }

        // Demo Profile Presets
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Load Student Preset into My Workspace", style = MaterialTheme.typography.titleMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("CLASS_10" to "Class 10", "INTER_MPC" to "Inter MPC", "BTECH_AIML" to "B.Tech AI").forEach { (key, label) ->
                        OutlinedButton(
                            onClick = { onApplyPreset(key) },
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                            modifier = Modifier.weight(1f),
                        ) {
                            Text(label, style = MaterialTheme.typography.labelSmall, maxLines = 1)
                        }
                    }
                }
            }
        }

        // Opt-In First-Name Leaderboard
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Opt-In Leaderboard", style = MaterialTheme.typography.titleMedium)
                        Text(
                            "First names only · illustrative peers",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    Switch(
                        checked = profile.leaderboardOptIn,
                        onCheckedChange = onToggleLeaderboardOptIn,
                    )
                }
                CareerEngine.sampleLeaderboard.forEachIndexed { idx, entry ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text("#${idx + 1} ${entry.firstName} · ${entry.track}", style = MaterialTheme.typography.bodySmall)
                        Text("${entry.xp} XP", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
        }

        Surface(
            shape = RoundedCornerShape(14.dp),
            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(
                text = NakshaEvidenceEngine.RESPONSIBLE_USE_NOTE,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(12.dp),
            )
        }

        OutlinedButton(
            onClick = onSignOut,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("sign_out_button"),
        ) {
            Icon(Icons.Rounded.Logout, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text("Sign Out")
        }
    }

    if (showPrefsDialog) {
        ProfilePreferencesDialog(
            profile = profile,
            onDismiss = { showPrefsDialog = false },
            onSave = onUpdateProfilePreferences,
        )
    }
}

@Composable
private fun IllustrativeBarChart(values: List<Int>) {
    val barColor = MaterialTheme.colorScheme.primary
    val maxV = (values.maxOrNull() ?: 1).toFloat()
    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(74.dp)
            .padding(vertical = 4.dp)
    ) {
        val count = values.size
        val gap = 10.dp.toPx()
        val barWidth = (size.width - gap * (count - 1)) / count
        values.forEachIndexed { idx, v ->
            val h = size.height * (v / maxV)
            drawRoundRect(
                color = barColor,
                topLeft = Offset(idx * (barWidth + gap), size.height - h),
                size = Size(barWidth, h),
                cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx()),
            )
        }
    }
}
