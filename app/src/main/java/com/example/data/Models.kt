package com.example.data

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}

sealed interface AiStreamState {
    data object Idle : AiStreamState
    data object Loading : AiStreamState
    data class Streaming(val text: String) : AiStreamState
    data class Success(val text: String) : AiStreamState
    data class Error(val message: String) : AiStreamState
}

@Keep
@IgnoreExtraProperties
data class UserProfile(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "Student",
    val educationLevel: String = "BTECH_AIML",
    val stageDetail: String = "College Year 2",
    val learningPreference: String = "HANDS_ON",
    val language: String = "EN",
    val roleView: String = "STUDENT",
    val xp: Long = 120L,
    val streakDays: Long = 3L,
    val marksPercent: Long = 82L,
    val dailyMinutesGoal: Long = 90L,
    val skillJava: Long = 62L,
    val skillCpp: Long = 54L,
    val skillPython: Long = 76L,
    val skillMl: Long = 60L,
    val skillMath: Long = 78L,
    val skillDsa: Long = 58L,
    val skillWeb: Long = 65L,
    val skillGameDev: Long = 35L,
    val interestCoding: Long = 85L,
    val interestAi: Long = 82L,
    val interestMath: Long = 74L,
    val interestDesign: Long = 68L,
    val targetCareerId: String = "ai_ml_engineer",
    val leaderboardOptIn: Boolean = true,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null,
) {
    fun skillsMap(): Map<String, Int> = mapOf(
        "Java" to skillJava.toInt(),
        "C++" to skillCpp.toInt(),
        "Python" to skillPython.toInt(),
        "ML" to skillMl.toInt(),
        "Math" to skillMath.toInt(),
        "DSA" to skillDsa.toInt(),
        "Web" to skillWeb.toInt(),
        "GameDev" to skillGameDev.toInt(),
    )
}

@Keep
@IgnoreExtraProperties
data class StudyTask(
    @DocumentId val id: String = "",
    val userId: String = "",
    val title: String = "",
    val subject: String = "General",
    val durationMinutes: Long = 30L,
    val xpReward: Long = 40L,
    val priority: String = "MEDIUM",
    val completed: Boolean = false,
    val recovery: Boolean = false,
    val dayLabel: String = "Today",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null,
)

data class CanvasNode(
    val nodeId: String = "",
    val title: String = "",
    val body: String = "",
    val xRatio: Float = 0.1f,
    val yRatio: Float = 0.2f,
    val colorHex: String = "#2347E8",
    val shape: String = "ROUNDED", // ROUNDED, PILL, CARD, STICKER
) {
    fun toMap(): Map<String, Any> = mapOf(
        "nodeId" to nodeId,
        "title" to title,
        "body" to body,
        "xRatio" to xRatio.toDouble(),
        "yRatio" to yRatio.toDouble(),
        "colorHex" to colorHex,
        "shape" to shape,
    )

    companion object {
        fun fromMap(map: Map<*, *>): CanvasNode = CanvasNode(
            nodeId = map["nodeId"] as? String ?: "",
            title = map["title"] as? String ?: "",
            body = map["body"] as? String ?: "",
            xRatio = ((map["xRatio"] as? Number)?.toFloat() ?: 0.1f).coerceIn(0f, 0.85f),
            yRatio = ((map["yRatio"] as? Number)?.toFloat() ?: 0.15f).coerceIn(0f, 0.85f),
            colorHex = map["colorHex"] as? String ?: "#2347E8",
            shape = map["shape"] as? String ?: "ROUNDED",
        )
    }
}

@Keep
@IgnoreExtraProperties
data class CanvasDesign(
    @DocumentId val id: String = "",
    val userId: String = "",
    val title: String = "Untitled Naksha",
    val templateType: String = "ROADMAP", // ROADMAP, MINDMAP, PITCH, BADGE
    val paletteKey: String = "COBALT_BLUEPRINT",
    val tagline: String = "",
    val nodes: List<Map<String, Any>> = emptyList(),
    val aiGenerated: Boolean = false,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null,
) {
    fun parsedNodes(): List<CanvasNode> = nodes.map { CanvasNode.fromMap(it) }
}

@Keep
@IgnoreExtraProperties
data class CopilotMessage(
    @DocumentId val id: String = "",
    val userId: String = "",
    val sender: String = "USER", // USER, AI
    val mode: String = "TUTOR", // TUTOR, EXPLAIN_CODE, FIND_BUGS, QUIZ_ME
    val content: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
)

@Keep
@IgnoreExtraProperties
data class QuizAttempt(
    @DocumentId val id: String = "",
    val userId: String = "",
    val subject: String = "Python",
    val score: Long = 0L,
    val totalQuestions: Long = 0L,
    val correctCount: Long = 0L,
    val xpEarned: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
)

@Keep
@IgnoreExtraProperties
data class InterviewLog(
    @DocumentId val id: String = "",
    val userId: String = "",
    val careerId: String = "ai_ml_engineer",
    val question: String = "",
    val answer: String = "",
    val rubricScore: Long = 0L,
    val aiFeedback: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
)

data class CareerPath(
    val id: String,
    val title: String,
    val trackTag: String,
    val salaryRangeInr: String,
    val summary: String,
    val demandSeries: List<Int>, // 5-year illustrative demand index (0..100)
    val requiredSkills: Map<String, Int>,
    val interestWeights: Map<String, Float>,
    val learningSites: List<Pair<String, String>>,
    val projectIdeas: List<String>,
)

data class CareerMatchResult(
    val career: CareerPath,
    val matchPercent: Int,
    val interestScore: Int,
    val skillScore: Int,
    val marksScore: Int,
    val topReasons: List<String>,
    val skillGaps: List<Triple<String, Int, Int>>, // skill, current, target
)

data class QuizQuestion(
    val id: String,
    val subject: String,
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
)

data class InterviewPrompt(
    val careerId: String,
    val question: String,
    val keywords: List<String>,
)

data class LeaderboardEntry(
    val firstName: String,
    val track: String,
    val xp: Int,
    val streak: Int,
)

data class CanvasPalette(
    val key: String,
    val label: String,
    val backgroundHex: String,
    val gridHex: String,
    val inkHex: String,
    val swatches: List<String>,
)

@Keep
@IgnoreExtraProperties
data class PassportProject(
    @DocumentId val id: String = "",
    val userId: String = "",
    val title: String = "",
    val description: String = "",
    val skills: List<String> = emptyList(),
    val repoUrl: String = "",
    val completed: Boolean = true,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null,
)

@Keep
@IgnoreExtraProperties
data class ChallengeSubmission(
    @DocumentId val id: String = "",
    val userId: String = "",
    val challengeId: String = "",
    val skill: String = "DSA",
    val language: String = "Java",
    val solutionText: String = "",
    val score: Long = 0L,
    val passed: Boolean = false,
    val xpEarned: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
)

data class CompanyProfile(
    val id: String,
    val name: String,
    val sector: String,
    val roleTitle: String,
    val eligibility: String,
    val internshipTrack: String,
    val salaryRangeInr: String,
    val salarySource: String,
    val lastUpdated: String,
    val requiredSkills: Map<String, Int>,
    val milestones: List<String>,
    val recommendedProject: String,
)

data class CodingChallenge(
    val id: String,
    val title: String,
    val skill: String,
    val difficulty: String,
    val prompt: String,
    val starterHint: String,
    val expectedKeywords: List<String>,
    val xpReward: Int,
)

data class BadgeInfo(
    val id: String,
    val title: String,
    val subtitle: String,
    val earned: Boolean,
)

data class WeeklyReviewSummary(
    val tasksCompleted: Int,
    val totalTasks: Int,
    val quizAttempts: Int,
    val avgQuizScore: Int,
    val challengesPassed: Int,
    val strongestSkill: String,
    val weakestSkill: String,
    val nextWeekFocus: String,
)

