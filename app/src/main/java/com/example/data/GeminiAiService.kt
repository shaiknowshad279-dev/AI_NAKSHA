package com.example.data

import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

private const val TAG = "GeminiAiService"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_PHRASES = listOf(
    "unavailable", "overloaded", "high demand", "resource exhausted",
    "resource_exhausted", "quota", "rate limit", "too many requests", "deadline exceeded",
)

data class GeneratedCanvasBlueprint(
    val title: String,
    val tagline: String,
    val paletteKey: String,
    val nodes: List<CanvasNode>,
)

/**
 * Gemini AI service powered by Firebase AI Logic with explicit ThinkingLevel configuration
 * and split-timeout failover from gemini-4-hydrogen (LOW) to gemini-3.5-flash-lite (MINIMAL).
 */
class GeminiAiService {

    private fun createTextModel(modelName: String, level: ThinkingLevel, systemPrompt: String): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig { thinkingLevel = level }
            },
            systemInstruction = content { text(systemPrompt) },
        )

    private val copilotSystemPrompt = """
        You are AI Naksha Learning Copilot, a supportive, concise, practical mentor for students learning Java, C++, Python, Machine Learning, Math, DSA, and career planning.
        Keep answers structured with short headings or bullets so they read cleanly on a mobile screen.
        When asked to explain code, walk through it step-by-step. When asked to find bugs, point out the exact bug, why it happens, and show the fixed snippet.
    """.trimIndent()

    private val primaryCopilot by lazy {
        createTextModel("gemini-4-hydrogen", ThinkingLevel.LOW, copilotSystemPrompt)
    }

    private val fallbackCopilot by lazy {
        createTextModel("gemini-3.5-flash-lite", ThinkingLevel.MINIMAL, copilotSystemPrompt)
    }

    private val canvasSchema = Schema.obj(
        properties = mapOf(
            "title" to Schema.string(description = "Short punchy poster/blueprint title (<= 40 chars)"),
            "tagline" to Schema.string(description = "Inspiring 1-line subtitle (<= 90 chars)"),
            "paletteKey" to Schema.enumeration(
                values = listOf("COBALT_BLUEPRINT", "WARM_ATELIER", "EMERALD_LAB", "TERRACOTTA_ZINE"),
                description = "Visual color palette matching the design mood",
            ),
            "nodes" to Schema.array(
                description = "4 to 6 visual cards/nodes positioned nicely across a portrait canvas (xRatio 0.05..0.52, yRatio 0.06..0.76 without overlapping)",
                items = Schema.obj(
                    properties = mapOf(
                        "title" to Schema.string(description = "Node heading (<= 22 chars)"),
                        "body" to Schema.string(description = "Concise action or fact (<= 48 chars)"),
                        "xRatio" to Schema.double(description = "Horizontal ratio between 0.05 and 0.52"),
                        "yRatio" to Schema.double(description = "Vertical ratio between 0.06 and 0.76"),
                        "colorHex" to Schema.enumeration(
                            values = listOf("#2347E8", "#0F8A6D", "#E09114", "#D14F3A", "#172554"),
                            description = "Accent hex for the card",
                        ),
                        "shape" to Schema.enumeration(
                            values = listOf("CARD", "ROUNDED", "PILL"),
                            description = "Card silhouette style",
                        ),
                    ),
                ),
            ),
        ),
    )

    private fun canvasConfig(level: ThinkingLevel) = generationConfig {
        responseMimeType = "application/json"
        responseSchema = canvasSchema
        maxOutputTokens = 4096
        thinkingConfig = thinkingConfig { thinkingLevel = level }
    }

    private val primaryCanvas by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-4-hydrogen",
            generationConfig = canvasConfig(ThinkingLevel.LOW),
        )
    }

    private val fallbackCanvas by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.5-flash-lite",
            generationConfig = canvasConfig(ThinkingLevel.MINIMAL),
        )
    }

    private fun isTransientFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) return true
        if (e is ServerException) {
            val msg = e.message.orEmpty().lowercase()
            if ("app check" in msg || NON_TRANSIENT_HTTP_REGEX.containsMatchIn(msg)) return false
            return TRANSIENT_HTTP_REGEX.containsMatchIn(msg) ||
                TRANSIENT_PHRASES.any { it in msg }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        block: suspend (GenerativeModel) -> T,
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out; failing over to flash-lite", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientFailure(e)) throw e
            Log.w(TAG, "Primary model transient failure; failing over", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallback) }
    }

    suspend fun streamCopilotReply(
        mode: String,
        userPrompt: String,
        recentHistory: List<CopilotMessage>,
        language: String,
        onPartial: (String) -> Unit,
    ): String {
        val langNote = when (language) {
            "HI" -> "Reply in simple Hindi (keeping code and technical keywords in English)."
            "TE" -> "Reply in simple Telugu (keeping code and technical keywords in English)."
            else -> "Reply in clear, encouraging English."
        }
        val modePrefix = when (mode) {
            "EXPLAIN_CODE" -> "Mode: EXPLAIN CODE line by line. $langNote\n\n"
            "FIND_BUGS" -> "Mode: FIND BUGS, explain the root cause, and provide fixed code. $langNote\n\n"
            "QUIZ_ME" -> "Mode: QUIZ ME with 2 quick multiple-choice questions and reveal the answers at the end. $langNote\n\n"
            else -> "Mode: LEARNING TUTOR. $langNote\n\n"
        }

        val chatHistory = recentHistory.takeLast(8).map { msg ->
            content(if (msg.sender == "USER") "user" else "model") {
                text(msg.content)
            }
        }

        return runWithFallback(primaryCopilot, fallbackCopilot) { model ->
            val chat = model.startChat(history = chatHistory)
            val buffer = StringBuilder()
            chat.sendMessageStream(modePrefix + userPrompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    buffer.append(delta)
                    onPartial(buffer.toString())
                }
            }
            buffer.toString()
        }
    }

    suspend fun streamInterviewFeedback(
        careerTitle: String,
        question: String,
        answer: String,
        rubricScore: Int,
        onPartial: (String) -> Unit,
    ): String {
        val prompt = """
            You are evaluating a student's mock interview answer for a $careerTitle role.
            Question: $question
            Student Answer: $answer
            Baseline Rubric Score: $rubricScore / 100

            Provide concise, motivating feedback with:
            1) What they did well (1-2 bullets)
            2) What to sharpen (1-2 bullets)
            3) One stronger sample sentence they can use in a real interview.
        """.trimIndent()

        return runWithFallback(primaryCopilot, fallbackCopilot) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    buffer.append(delta)
                    onPartial(buffer.toString())
                }
            }
            buffer.toString()
        }
    }

    suspend fun generateCanvasBlueprint(
        userPrompt: String,
        templateType: String,
        targetCareerTitle: String,
    ): GeneratedCanvasBlueprint {
        val fullPrompt = """
            Create a visually balanced Canva-style interactive poster layout for a student.
            Template type: $templateType
            Target career context: $targetCareerTitle
            User request: $userPrompt

            Generate 4 to 6 distinct cards arranged cleanly in a staggered 2-column vertical flow so they do NOT overlap on a phone canvas.
            Keep xRatio between 0.05 and 0.50, and yRatio spread between 0.06 and 0.74.
        """.trimIndent()

        val rawJson = runWithFallback(primaryCanvas, fallbackCanvas) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(fullPrompt).collect { chunk ->
                buffer.append(chunk.text.orEmpty())
            }
            buffer.toString()
        }
        check(rawJson.isNotBlank()) { "Gemini returned an empty canvas layout." }

        val obj = JSONObject(rawJson)
        val title = obj.optString("title", "AI Career Naksha").take(100)
        val tagline = obj.optString("tagline", "Generated with AI Naksha Canvas").take(160)
        val paletteKey = obj.optString("paletteKey", "COBALT_BLUEPRINT")
        val arr = obj.getJSONArray("nodes")
        val parsed = (0 until arr.length()).map { i ->
            val n = arr.getJSONObject(i)
            CanvasNode(
                nodeId = "ai_${i + 1}",
                title = n.optString("title", "Step ${i + 1}").take(32),
                body = n.optString("body", "Build momentum").take(72),
                xRatio = n.optDouble("xRatio", if (i % 2 == 0) 0.06 else 0.48).toFloat().coerceIn(0.04f, 0.54f),
                yRatio = n.optDouble("yRatio", (0.06 + i * 0.14)).toFloat().coerceIn(0.05f, 0.76f),
                colorHex = n.optString("colorHex", "#2347E8"),
                shape = n.optString("shape", "ROUNDED"),
            )
        }
        return GeneratedCanvasBlueprint(
            title = title,
            tagline = tagline,
            paletteKey = paletteKey,
            nodes = parsed,
        )
    }
}
