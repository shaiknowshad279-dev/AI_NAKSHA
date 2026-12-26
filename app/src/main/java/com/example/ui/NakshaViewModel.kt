package com.example.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AiStreamState
import com.example.data.CanvasDesign
import com.example.data.CareerEngine
import com.example.data.ChallengeSubmission
import com.example.data.CopilotMessage
import com.example.data.GeminiAiService
import com.example.data.InterviewLog
import com.example.data.NakshaRepository
import com.example.data.PassportProject
import com.example.data.QuizAttempt
import com.example.data.StudyTask
import com.example.data.UiState
import com.example.data.UserProfile
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

private const val TAG = "NakshaVM"
private const val STOP_TIMEOUT_MS = 5000L

class NakshaViewModel(
    private val repository: NakshaRepository,
    private val aiService: GeminiAiService,
    val currentUserId: String,
    initialDisplayName: String,
) : ViewModel() {

    private val _toastMessage = MutableStateFlow<String?>(null)
    val toastMessage: StateFlow<String?> = _toastMessage.asStateFlow()

    private val _copilotAiState = MutableStateFlow<AiStreamState>(AiStreamState.Idle)
    val copilotAiState: StateFlow<AiStreamState> = _copilotAiState.asStateFlow()

    private val _interviewAiState = MutableStateFlow<AiStreamState>(AiStreamState.Idle)
    val interviewAiState: StateFlow<AiStreamState> = _interviewAiState.asStateFlow()

    private val _canvasAiLoading = MutableStateFlow(false)
    val canvasAiLoading: StateFlow<Boolean> = _canvasAiLoading.asStateFlow()

    private val _canvasAiError = MutableStateFlow<String?>(null)
    val canvasAiError: StateFlow<String?> = _canvasAiError.asStateFlow()

    private val _lastGeneratedDesign = MutableStateFlow<CanvasDesign?>(null)
    val lastGeneratedDesign: StateFlow<CanvasDesign?> = _lastGeneratedDesign.asStateFlow()

    private fun <T> Flow<T>.toUiState(label: String): StateFlow<UiState<T>> =
        this.map<T, UiState<T>> { UiState.Success(it) }
            .catch { error ->
                val fsError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (fsError == null && error is CancellationException) throw error
                val root = fsError ?: error
                Log.w(TAG, "Error observing $label", root)
                emit(UiState.Error(root.message ?: "Failed to load $label"))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
                initialValue = UiState.Loading,
            )

    val profileState: StateFlow<UiState<UserProfile?>> =
        repository.observeProfile(currentUserId).toUiState("profile")

    val tasksState: StateFlow<UiState<List<StudyTask>>> =
        repository.observeTasks(currentUserId).toUiState("study tasks")

    val designsState: StateFlow<UiState<List<CanvasDesign>>> =
        repository.observeDesigns(currentUserId).toUiState("canvas designs")

    val copilotMessagesState: StateFlow<UiState<List<CopilotMessage>>> =
        repository.observeCopilotMessages(currentUserId).toUiState("copilot messages")

    val quizAttemptsState: StateFlow<UiState<List<QuizAttempt>>> =
        repository.observeQuizAttempts(currentUserId).toUiState("quiz attempts")

    val interviewLogsState: StateFlow<UiState<List<InterviewLog>>> =
        repository.observeInterviewLogs(currentUserId).toUiState("interview logs")

    val projectsState: StateFlow<UiState<List<PassportProject>>> =
        repository.observeProjects(currentUserId).toUiState("projects")

    val challengesState: StateFlow<UiState<List<ChallengeSubmission>>> =
        repository.observeChallenges(currentUserId).toUiState("coding challenges")

    init {
        viewModelScope.launch {
            repository.ensureInitialized(initialDisplayName).onFailure { e ->
                _toastMessage.value = e.localizedMessage ?: "Could not initialize profile."
            }
        }
    }

    fun clearToast() {
        _toastMessage.value = null
    }

    fun clearCanvasAiError() {
        _canvasAiError.value = null
    }

    fun consumeGeneratedDesign() {
        _lastGeneratedDesign.value = null
    }

    fun updateLanguage(lang: String) {
        viewModelScope.launch {
            repository.updateProfileFields(mapOf("language" to lang))
                .onFailure { _toastMessage.value = it.localizedMessage ?: "Failed to change language." }
        }
    }

    fun updateRoleView(role: String) {
        viewModelScope.launch {
            repository.updateProfileFields(mapOf("roleView" to role))
                .onFailure { _toastMessage.value = it.localizedMessage ?: "Failed to switch portal view." }
        }
    }

    fun updateTargetCareer(careerId: String) {
        viewModelScope.launch {
            repository.updateProfileFields(mapOf("targetCareerId" to careerId))
                .onSuccess { _toastMessage.value = "Target career updated." }
                .onFailure { _toastMessage.value = it.localizedMessage ?: "Failed to update career." }
        }
    }

    fun updateSkillsAndInterests(fields: Map<String, Any>) {
        viewModelScope.launch {
            repository.updateProfileFields(fields)
                .onSuccess { _toastMessage.value = "Skills saved to your blueprint." }
                .onFailure { _toastMessage.value = it.localizedMessage ?: "Failed to save skills." }
        }
    }

    fun applyPreset(presetKey: String, base: UserProfile) {
        viewModelScope.launch {
            val updated = CareerEngine.presetProfile(presetKey, base)
            repository.applyPreset(updated)
                .onSuccess { _toastMessage.value = "Loaded ${updated.displayName} preset." }
                .onFailure { _toastMessage.value = it.localizedMessage ?: "Failed to load preset." }
        }
    }

    fun toggleLeaderboardOptIn(enabled: Boolean) {
        viewModelScope.launch {
            repository.updateProfileFields(mapOf("leaderboardOptIn" to enabled))
                .onFailure { _toastMessage.value = it.localizedMessage ?: "Failed to update privacy setting." }
        }
    }

    fun addTask(title: String, subject: String, durationMinutes: Int, priority: String, dayLabel: String) {
        val cleanTitle = title.trim()
        if (cleanTitle.isEmpty()) {
            _toastMessage.value = "Please enter a task title."
            return
        }
        viewModelScope.launch {
            val xp = when (priority) {
                "HIGH" -> 60L
                "MEDIUM" -> 40L
                else -> 25L
            }
            repository.addTask(
                StudyTask(
                    title = cleanTitle,
                    subject = subject,
                    durationMinutes = durationMinutes.toLong(),
                    xpReward = xp,
                    priority = priority,
                    dayLabel = dayLabel,
                )
            ).onSuccess {
                _toastMessage.value = "Added to your study plan."
            }.onFailure {
                _toastMessage.value = it.localizedMessage ?: "Failed to add task."
            }
        }
    }

    fun toggleTask(task: StudyTask, currentXp: Long) {
        viewModelScope.launch {
            repository.toggleTaskCompleted(task, currentXp)
                .onFailure { _toastMessage.value = it.localizedMessage ?: "Failed to update task." }
        }
    }

    fun deleteTask(taskId: String) {
        viewModelScope.launch {
            repository.deleteTask(taskId)
                .onFailure { _toastMessage.value = it.localizedMessage ?: "Failed to delete task." }
        }
    }

    fun triggerStudyRecovery(profile: UserProfile) {
        viewModelScope.launch {
            repository.addRecoverySprint(profile)
                .onSuccess { _toastMessage.value = "3 bite-sized Study Recovery sprints added." }
                .onFailure { _toastMessage.value = it.localizedMessage ?: "Failed to create recovery sprint." }
        }
    }

    fun saveCanvasDesign(design: CanvasDesign) {
        viewModelScope.launch {
            repository.saveCanvasDesign(design)
                .onSuccess { _toastMessage.value = "Design saved to your studio." }
                .onFailure { _toastMessage.value = it.localizedMessage ?: "Failed to save design." }
        }
    }

    fun deleteCanvasDesign(designId: String) {
        if (designId.isBlank()) return
        viewModelScope.launch {
            repository.deleteCanvasDesign(designId)
                .onSuccess { _toastMessage.value = "Design deleted." }
                .onFailure { _toastMessage.value = it.localizedMessage ?: "Failed to delete design." }
        }
    }

    fun generateAiCanvasDesign(prompt: String, templateType: String, targetCareerTitle: String) {
        val clean = prompt.trim()
        if (clean.isEmpty()) {
            _canvasAiError.value = "Describe the poster or roadmap you want to create."
            return
        }
        viewModelScope.launch {
            _canvasAiLoading.value = true
            _canvasAiError.value = null
            try {
                val blueprint = aiService.generateCanvasBlueprint(clean, templateType, targetCareerTitle)
                val design = CanvasDesign(
                    userId = currentUserId,
                    title = blueprint.title,
                    templateType = templateType,
                    paletteKey = blueprint.paletteKey,
                    tagline = blueprint.tagline,
                    nodes = blueprint.nodes.map { it.toMap() },
                    aiGenerated = true,
                )
                val saveRes = repository.saveCanvasDesign(design)
                val savedId = saveRes.getOrNull().orEmpty()
                _lastGeneratedDesign.value = design.copy(id = savedId)
                _toastMessage.value = "Canvas AI design generated!"
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Canvas AI generation timed out", e)
                _canvasAiError.value = "AI design generation timed out. Please try again."
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Canvas AI generation failed", e)
                _canvasAiError.value = e.localizedMessage ?: "AI design generation failed."
            } finally {
                _canvasAiLoading.value = false
            }
        }
    }

    fun askCopilot(
        mode: String,
        prompt: String,
        history: List<CopilotMessage>,
        language: String,
    ) {
        val clean = prompt.trim()
        if (clean.isEmpty()) return
        viewModelScope.launch {
            _copilotAiState.value = AiStreamState.Loading
            repository.addCopilotMessage(sender = "USER", mode = mode, content = clean)
            try {
                val fullReply = aiService.streamCopilotReply(
                    mode = mode,
                    userPrompt = clean,
                    recentHistory = history,
                    language = language,
                    onPartial = { partial ->
                        _copilotAiState.value = AiStreamState.Streaming(partial)
                    },
                )
                if (fullReply.isNotBlank()) {
                    repository.addCopilotMessage(sender = "AI", mode = mode, content = fullReply)
                    _copilotAiState.value = AiStreamState.Success(fullReply)
                } else {
                    _copilotAiState.value = AiStreamState.Error("AI returned an empty reply.")
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Copilot timed out", e)
                _copilotAiState.value = AiStreamState.Error("Copilot timed out. Please retry.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Copilot failed", e)
                _copilotAiState.value = AiStreamState.Error(e.localizedMessage ?: "Copilot request failed.")
            }
        }
    }

    fun resetCopilotStreamState() {
        _copilotAiState.value = AiStreamState.Idle
    }

    fun clearCopilotChat(messages: List<CopilotMessage>) {
        if (messages.isEmpty()) return
        viewModelScope.launch {
            repository.clearCopilotHistory(messages.map { it.id }.filter { it.isNotBlank() })
                .onSuccess { _copilotAiState.value = AiStreamState.Idle }
                .onFailure { _toastMessage.value = it.localizedMessage ?: "Failed to clear chat." }
        }
    }

    fun recordQuizAttempt(subject: String, correctCount: Int, totalQuestions: Int, currentXp: Long) {
        viewModelScope.launch {
            repository.recordQuizAttempt(subject, correctCount, totalQuestions, currentXp)
                .onSuccess {
                    val xp = correctCount * 25 + 10
                    _toastMessage.value = "Quiz saved! +$xp XP earned."
                }
                .onFailure { _toastMessage.value = it.localizedMessage ?: "Failed to save quiz." }
        }
    }

    fun submitMockInterview(
        careerId: String,
        careerTitle: String,
        question: String,
        keywords: List<String>,
        answer: String,
        currentXp: Long,
    ) {
        val clean = answer.trim()
        if (clean.isEmpty()) {
            _interviewAiState.value = AiStreamState.Error("Write your answer before requesting feedback.")
            return
        }
        val rubricScore = CareerEngine.scoreInterviewRubric(clean, keywords)
        viewModelScope.launch {
            _interviewAiState.value = AiStreamState.Loading
            try {
                val feedback = aiService.streamInterviewFeedback(
                    careerTitle = careerTitle,
                    question = question,
                    answer = clean,
                    rubricScore = rubricScore,
                    onPartial = { partial ->
                        _interviewAiState.value = AiStreamState.Streaming(partial)
                    },
                )
                val finalFeedback = feedback.ifBlank { "Baseline rubric score: $rubricScore / 100." }
                _interviewAiState.value = AiStreamState.Success(finalFeedback)
                repository.recordInterviewLog(careerId, question, clean, rubricScore, finalFeedback, currentXp)
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Interview AI timed out", e)
                _interviewAiState.value = AiStreamState.Error("Feedback timed out. Please retry.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Interview AI failed", e)
                _interviewAiState.value = AiStreamState.Error(e.localizedMessage ?: "AI feedback failed.")
            }
        }
    }

    fun resetInterviewState() {
        _interviewAiState.value = AiStreamState.Idle
    }

    fun addPassportProject(
        title: String,
        description: String,
        skills: List<String>,
        repoUrl: String,
        currentXp: Long,
    ) {
        if (title.isBlank()) {
            _toastMessage.value = "Please enter a project title."
            return
        }
        viewModelScope.launch {
            repository.addProject(title, description, skills, repoUrl, currentXp)
                .onSuccess { _toastMessage.value = "Project added to Passport! +75 XP" }
                .onFailure { _toastMessage.value = it.localizedMessage ?: "Failed to save project." }
        }
    }

    fun deletePassportProject(projectId: String) {
        if (projectId.isBlank()) return
        viewModelScope.launch {
            repository.deleteProject(projectId)
                .onSuccess { _toastMessage.value = "Project removed." }
                .onFailure { _toastMessage.value = it.localizedMessage ?: "Failed to delete project." }
        }
    }

    fun submitCodingChallenge(
        challengeId: String,
        skill: String,
        language: String,
        solutionText: String,
        keywords: List<String>,
        xpReward: Int,
        currentXp: Long,
    ) {
        if (solutionText.trim().isEmpty()) {
            _toastMessage.value = "Write your solution or approach first."
            return
        }
        val (score, passed) = com.example.data.NakshaEvidenceEngine.scoreChallenge(solutionText, keywords)
        val xpEarned = if (passed) xpReward else 15
        viewModelScope.launch {
            repository.recordChallengeSubmission(
                challengeId = challengeId,
                skill = skill,
                language = language,
                solutionText = solutionText,
                score = score,
                passed = passed,
                xpEarned = xpEarned,
                currentXp = currentXp,
            ).onSuccess {
                _toastMessage.value = if (passed) {
                    "Challenge passed ($score/100)! +$xpEarned XP verified."
                } else {
                    "Attempt saved ($score/100). Add key concepts to pass! +$xpEarned XP"
                }
            }.onFailure {
                _toastMessage.value = it.localizedMessage ?: "Failed to save challenge."
            }
        }
    }

    fun updateProfilePreferences(
        displayName: String,
        stageDetail: String,
        learningPreference: String,
        dailyMinutesGoal: Int,
    ) {
        viewModelScope.launch {
            repository.updateProfileFields(
                mapOf(
                    "displayName" to displayName.trim().take(80).ifBlank { "Student" },
                    "stageDetail" to stageDetail.trim().take(40),
                    "learningPreference" to learningPreference,
                    "dailyMinutesGoal" to dailyMinutesGoal.coerceIn(10, 480).toLong(),
                )
            ).onSuccess {
                _toastMessage.value = "Profile preferences updated."
            }.onFailure {
                _toastMessage.value = it.localizedMessage ?: "Failed to update profile."
            }
        }
    }
}
