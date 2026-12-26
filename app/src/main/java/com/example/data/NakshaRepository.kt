package com.example.data

import com.example.core.OperationType
import com.example.core.handleFirestoreError
import com.google.firebase.Firebase
import com.google.firebase.Timestamp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class NakshaRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth,
) {
    private fun requireUserId(): String =
        auth.currentUser?.uid
            ?: throw IllegalStateException("User must be signed in with Google before accessing Firestore.")

    private fun userDoc(uid: String) = db.collection("users").document(uid)

    private fun <T> Flow<T>.guardStream(uid: String, op: OperationType, path: String): Flow<T> =
        this.catch { error ->
            val fsError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (fsError == null && error is CancellationException) throw error
            val toLog = fsError ?: (error as? Exception)
            if (toLog != null && auth.currentUser?.uid == uid) {
                handleFirestoreError(toLog, op, path)
            }
            throw error
        }

    fun observeProfile(uid: String): Flow<UserProfile?> = flow {
        val path = "users/$uid"
        emitAll(
            userDoc(uid).snapshots()
                .map { snap ->
                    snap.toObject(UserProfile::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                }
                .guardStream(uid, OperationType.GET, path)
        )
    }

    fun observeTasks(uid: String): Flow<List<StudyTask>> = flow {
        val path = "users/$uid/study_tasks"
        emitAll(
            userDoc(uid).collection("study_tasks")
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .snapshots()
                .map { snap ->
                    snap.toObjects(StudyTask::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                }
                .guardStream(uid, OperationType.LIST, path)
        )
    }

    fun observeDesigns(uid: String): Flow<List<CanvasDesign>> = flow {
        val path = "users/$uid/canvas_designs"
        emitAll(
            userDoc(uid).collection("canvas_designs")
                .orderBy("updatedAt", Query.Direction.DESCENDING)
                .snapshots()
                .map { snap ->
                    snap.toObjects(CanvasDesign::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                }
                .guardStream(uid, OperationType.LIST, path)
        )
    }

    fun observeCopilotMessages(uid: String): Flow<List<CopilotMessage>> = flow {
        val path = "users/$uid/copilot_messages"
        emitAll(
            userDoc(uid).collection("copilot_messages")
                .orderBy("createdAt", Query.Direction.ASCENDING)
                .snapshots()
                .map { snap ->
                    snap.toObjects(CopilotMessage::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                }
                .guardStream(uid, OperationType.LIST, path)
        )
    }

    fun observeQuizAttempts(uid: String): Flow<List<QuizAttempt>> = flow {
        val path = "users/$uid/quiz_attempts"
        emitAll(
            userDoc(uid).collection("quiz_attempts")
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .snapshots()
                .map { snap ->
                    snap.toObjects(QuizAttempt::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                }
                .guardStream(uid, OperationType.LIST, path)
        )
    }

    fun observeInterviewLogs(uid: String): Flow<List<InterviewLog>> = flow {
        val path = "users/$uid/interview_logs"
        emitAll(
            userDoc(uid).collection("interview_logs")
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .snapshots()
                .map { snap ->
                    snap.toObjects(InterviewLog::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                }
                .guardStream(uid, OperationType.LIST, path)
        )
    }

    fun observeProjects(uid: String): Flow<List<PassportProject>> = flow {
        val path = "users/$uid/projects"
        emitAll(
            userDoc(uid).collection("projects")
                .orderBy("updatedAt", Query.Direction.DESCENDING)
                .snapshots()
                .map { snap ->
                    snap.toObjects(PassportProject::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                }
                .guardStream(uid, OperationType.LIST, path)
        )
    }

    fun observeChallenges(uid: String): Flow<List<ChallengeSubmission>> = flow {
        val path = "users/$uid/coding_challenges"
        emitAll(
            userDoc(uid).collection("coding_challenges")
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .snapshots()
                .map { snap ->
                    snap.toObjects(ChallengeSubmission::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                }
                .guardStream(uid, OperationType.LIST, path)
        )
    }

    suspend fun ensureInitialized(displayName: String): Result<Unit> = runMutation(OperationType.WRITE, "users") {
        val uid = requireUserId()
        val ref = userDoc(uid)
        val snap = ref.get().await()
        if (!snap.exists()) {
            val safeName = displayName.trim().ifBlank { "Student" }.take(80)
            val initial = UserProfile(
                userId = uid,
                displayName = safeName,
            )
            ref.set(profileToCreateMap(uid, initial)).await()

            // Seed starter study plan & starter Canvas AI blueprint design
            val batch = db.batch()
            CareerEngine.starterTasks(initial).forEach { task ->
                val taskRef = ref.collection("study_tasks").document()
                batch.set(taskRef, taskToCreateMap(uid, task))
            }
            val designRef = ref.collection("canvas_designs").document()
            batch.set(
                designRef,
                designToCreateMap(
                    uid = uid,
                    design = CanvasDesign(
                        title = "My AI Naksha Blueprint",
                        templateType = "ROADMAP",
                        paletteKey = "COBALT_BLUEPRINT",
                        tagline = "Tap AI Generate to remix your roadmap",
                        nodes = CareerEngine.starterCanvasNodes("ROADMAP").map { it.toMap() },
                        aiGenerated = false,
                    ),
                ),
            )
            batch.commit().await()
        }
    }

    suspend fun updateProfileFields(fields: Map<String, Any>): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        return runMutation(OperationType.UPDATE, "users/$uid") {
            require(requireUserId() == uid) { "Account changed" }
            val payload = fields.toMutableMap()
            payload["updatedAt"] = FieldValue.serverTimestamp()
            userDoc(uid).update(payload).await()
        }
    }

    suspend fun applyPreset(profile: UserProfile): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        return updateProfileFields(
            mapOf(
                "displayName" to profile.displayName.take(80).ifBlank { "Student" },
                "educationLevel" to profile.educationLevel,
                "marksPercent" to profile.marksPercent.coerceIn(0, 100),
                "skillJava" to profile.skillJava.coerceIn(0, 100),
                "skillCpp" to profile.skillCpp.coerceIn(0, 100),
                "skillPython" to profile.skillPython.coerceIn(0, 100),
                "skillMl" to profile.skillMl.coerceIn(0, 100),
                "skillMath" to profile.skillMath.coerceIn(0, 100),
                "skillDsa" to profile.skillDsa.coerceIn(0, 100),
                "skillWeb" to profile.skillWeb.coerceIn(0, 100),
                "skillGameDev" to profile.skillGameDev.coerceIn(0, 100),
                "interestCoding" to profile.interestCoding.coerceIn(0, 100),
                "interestAi" to profile.interestAi.coerceIn(0, 100),
                "interestMath" to profile.interestMath.coerceIn(0, 100),
                "interestDesign" to profile.interestDesign.coerceIn(0, 100),
                "targetCareerId" to profile.targetCareerId.take(64),
            )
        )
    }

    suspend fun addTask(task: StudyTask): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        return runMutation(OperationType.CREATE, "users/$uid/study_tasks") {
            require(requireUserId() == uid) { "Account changed" }
            val clean = task.copy(
                title = task.title.trim().take(120).ifBlank { "Study Session" },
                subject = task.subject.trim().take(40).ifBlank { "General" },
                durationMinutes = task.durationMinutes.coerceIn(5, 360),
                xpReward = task.xpReward.coerceIn(5, 500),
                dayLabel = task.dayLabel.trim().take(24).ifBlank { "Today" },
            )
            userDoc(uid).collection("study_tasks").document()
                .set(taskToCreateMap(uid, clean))
                .await()
        }
    }

    suspend fun toggleTaskCompleted(task: StudyTask, currentXp: Long): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        return runMutation(OperationType.UPDATE, "users/$uid/study_tasks/${task.id}") {
            require(requireUserId() == uid) { "Account changed" }
            require(task.id.isNotBlank()) { "Task id missing" }
            val nextDone = !task.completed
            val nextXp = if (nextDone) (currentXp + task.xpReward).coerceAtMost(1_000_000L)
            else (currentXp - task.xpReward).coerceAtLeast(0L)
            val batch = db.batch()
            batch.update(
                userDoc(uid).collection("study_tasks").document(task.id),
                mapOf(
                    "completed" to nextDone,
                    "updatedAt" to FieldValue.serverTimestamp(),
                ),
            )
            batch.update(
                userDoc(uid),
                mapOf(
                    "xp" to nextXp,
                    "updatedAt" to FieldValue.serverTimestamp(),
                ),
            )
            batch.commit().await()
        }
    }

    suspend fun deleteTask(taskId: String): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        return runMutation(OperationType.DELETE, "users/$uid/study_tasks/$taskId") {
            require(requireUserId() == uid) { "Account changed" }
            userDoc(uid).collection("study_tasks").document(taskId).delete().await()
        }
    }

    suspend fun addRecoverySprint(profile: UserProfile): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        return runMutation(OperationType.CREATE, "users/$uid/study_tasks") {
            require(requireUserId() == uid) { "Account changed" }
            val batch = db.batch()
            CareerEngine.buildRecoveryTasks(profile).forEach { task ->
                val ref = userDoc(uid).collection("study_tasks").document()
                batch.set(ref, taskToCreateMap(uid, task))
            }
            batch.commit().await()
        }
    }

    suspend fun saveCanvasDesign(design: CanvasDesign): Result<String> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        return try {
            require(requireUserId() == uid) { "Account changed" }
            val col = userDoc(uid).collection("canvas_designs")
            val docRef = if (design.id.isNotBlank()) col.document(design.id) else col.document()
            val boundedNodes = design.nodes.take(24)
            val cleanTitle = design.title.trim().take(100).ifBlank { "Untitled Naksha" }
            val cleanTagline = design.tagline.trim().take(160)
            if (design.id.isNotBlank()) {
                docRef.update(
                    mapOf(
                        "title" to cleanTitle,
                        "templateType" to design.templateType,
                        "paletteKey" to design.paletteKey.take(32),
                        "tagline" to cleanTagline,
                        "nodes" to boundedNodes,
                        "aiGenerated" to design.aiGenerated,
                        "updatedAt" to FieldValue.serverTimestamp(),
                    )
                ).await()
            } else {
                docRef.set(
                    designToCreateMap(
                        uid = uid,
                        design = design.copy(
                            title = cleanTitle,
                            tagline = cleanTagline,
                            nodes = boundedNodes,
                        ),
                    )
                ).await()
            }
            Result.success(docRef.id)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, "users/$uid/canvas_designs")
            Result.failure(e)
        }
    }

    suspend fun deleteCanvasDesign(designId: String): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        return runMutation(OperationType.DELETE, "users/$uid/canvas_designs/$designId") {
            require(requireUserId() == uid) { "Account changed" }
            userDoc(uid).collection("canvas_designs").document(designId).delete().await()
        }
    }

    suspend fun addCopilotMessage(sender: String, mode: String, content: String): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        return runMutation(OperationType.CREATE, "users/$uid/copilot_messages") {
            require(requireUserId() == uid) { "Account changed" }
            val payload = mapOf(
                "userId" to uid,
                "sender" to sender,
                "mode" to mode,
                "content" to content.trim().take(12000).ifBlank { "..." },
                "createdAt" to FieldValue.serverTimestamp(),
            )
            userDoc(uid).collection("copilot_messages").document().set(payload).await()
        }
    }

    suspend fun clearCopilotHistory(messageIds: List<String>): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        return runMutation(OperationType.DELETE, "users/$uid/copilot_messages") {
            require(requireUserId() == uid) { "Account changed" }
            val batch = db.batch()
            messageIds.forEach { id ->
                batch.delete(userDoc(uid).collection("copilot_messages").document(id))
            }
            batch.commit().await()
        }
    }

    suspend fun recordQuizAttempt(
        subject: String,
        correctCount: Int,
        totalQuestions: Int,
        currentXp: Long,
    ): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        return runMutation(OperationType.CREATE, "users/$uid/quiz_attempts") {
            require(requireUserId() == uid) { "Account changed" }
            val safeTotal = totalQuestions.coerceIn(1, 50)
            val safeCorrect = correctCount.coerceIn(0, safeTotal)
            val score = ((safeCorrect.toFloat() / safeTotal) * 100).toLong().coerceIn(0L, 100L)
            val xpEarned = (safeCorrect * 25L + 10L).coerceIn(0L, 1000L)
            val batch = db.batch()
            batch.set(
                userDoc(uid).collection("quiz_attempts").document(),
                mapOf(
                    "userId" to uid,
                    "subject" to subject.take(40),
                    "score" to score,
                    "totalQuestions" to safeTotal.toLong(),
                    "correctCount" to safeCorrect.toLong(),
                    "xpEarned" to xpEarned,
                    "createdAt" to FieldValue.serverTimestamp(),
                ),
            )
            batch.update(
                userDoc(uid),
                mapOf(
                    "xp" to (currentXp + xpEarned).coerceAtMost(1_000_000L),
                    "updatedAt" to FieldValue.serverTimestamp(),
                ),
            )
            batch.commit().await()
        }
    }

    suspend fun recordInterviewLog(
        careerId: String,
        question: String,
        answer: String,
        rubricScore: Int,
        aiFeedback: String,
        currentXp: Long,
    ): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        return runMutation(OperationType.CREATE, "users/$uid/interview_logs") {
            require(requireUserId() == uid) { "Account changed" }
            val batch = db.batch()
            batch.set(
                userDoc(uid).collection("interview_logs").document(),
                mapOf(
                    "userId" to uid,
                    "careerId" to careerId.take(64),
                    "question" to question.take(500),
                    "answer" to answer.take(4000).ifBlank { "No answer" },
                    "rubricScore" to rubricScore.toLong().coerceIn(0L, 100L),
                    "aiFeedback" to aiFeedback.take(6000),
                    "createdAt" to FieldValue.serverTimestamp(),
                ),
            )
            batch.update(
                userDoc(uid),
                mapOf(
                    "xp" to (currentXp + 40L).coerceAtMost(1_000_000L),
                    "updatedAt" to FieldValue.serverTimestamp(),
                ),
            )
            batch.commit().await()
        }
    }

    suspend fun addProject(
        title: String,
        description: String,
        skills: List<String>,
        repoUrl: String,
        currentXp: Long,
    ): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        return runMutation(OperationType.CREATE, "users/$uid/projects") {
            require(requireUserId() == uid) { "Account changed" }
            val batch = db.batch()
            batch.set(
                userDoc(uid).collection("projects").document(),
                mapOf(
                    "userId" to uid,
                    "title" to title.trim().take(100).ifBlank { "Student Project" },
                    "description" to description.trim().take(400),
                    "skills" to skills.take(8),
                    "repoUrl" to repoUrl.trim().take(300),
                    "completed" to true,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp(),
                ),
            )
            batch.update(
                userDoc(uid),
                mapOf(
                    "xp" to (currentXp + 75L).coerceAtMost(1_000_000L),
                    "updatedAt" to FieldValue.serverTimestamp(),
                ),
            )
            batch.commit().await()
        }
    }

    suspend fun deleteProject(projectId: String): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        return runMutation(OperationType.DELETE, "users/$uid/projects/$projectId") {
            require(requireUserId() == uid) { "Account changed" }
            userDoc(uid).collection("projects").document(projectId).delete().await()
        }
    }

    suspend fun recordChallengeSubmission(
        challengeId: String,
        skill: String,
        language: String,
        solutionText: String,
        score: Int,
        passed: Boolean,
        xpEarned: Int,
        currentXp: Long,
    ): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        return runMutation(OperationType.CREATE, "users/$uid/coding_challenges") {
            require(requireUserId() == uid) { "Account changed" }
            val safeXp = xpEarned.toLong().coerceIn(0L, 500L)
            val batch = db.batch()
            batch.set(
                userDoc(uid).collection("coding_challenges").document(),
                mapOf(
                    "userId" to uid,
                    "challengeId" to challengeId.take(64),
                    "skill" to skill.take(40),
                    "language" to language.take(32),
                    "solutionText" to solutionText.trim().take(4000).ifBlank { "No answer" },
                    "score" to score.toLong().coerceIn(0L, 100L),
                    "passed" to passed,
                    "xpEarned" to safeXp,
                    "createdAt" to FieldValue.serverTimestamp(),
                ),
            )
            batch.update(
                userDoc(uid),
                mapOf(
                    "xp" to (currentXp + safeXp).coerceAtMost(1_000_000L),
                    "updatedAt" to FieldValue.serverTimestamp(),
                ),
            )
            batch.commit().await()
        }
    }

    private suspend fun runMutation(
        op: OperationType,
        path: String,
        block: suspend () -> Unit,
    ): Result<Unit> = try {
        block()
        Result.success(Unit)
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        handleFirestoreError(e, op, path)
        Result.failure(e)
    }

    private fun profileToCreateMap(uid: String, p: UserProfile): Map<String, Any> = mapOf(
        "userId" to uid,
        "displayName" to p.displayName.take(80).ifBlank { "Student" },
        "educationLevel" to p.educationLevel,
        "stageDetail" to p.stageDetail.take(40),
        "learningPreference" to p.learningPreference,
        "language" to p.language,
        "roleView" to p.roleView,
        "xp" to p.xp,
        "streakDays" to p.streakDays,
        "marksPercent" to p.marksPercent,
        "dailyMinutesGoal" to p.dailyMinutesGoal,
        "skillJava" to p.skillJava,
        "skillCpp" to p.skillCpp,
        "skillPython" to p.skillPython,
        "skillMl" to p.skillMl,
        "skillMath" to p.skillMath,
        "skillDsa" to p.skillDsa,
        "skillWeb" to p.skillWeb,
        "skillGameDev" to p.skillGameDev,
        "interestCoding" to p.interestCoding,
        "interestAi" to p.interestAi,
        "interestMath" to p.interestMath,
        "interestDesign" to p.interestDesign,
        "targetCareerId" to p.targetCareerId,
        "leaderboardOptIn" to p.leaderboardOptIn,
        "createdAt" to FieldValue.serverTimestamp(),
        "updatedAt" to FieldValue.serverTimestamp(),
    )

    private fun taskToCreateMap(uid: String, t: StudyTask): Map<String, Any> = mapOf(
        "userId" to uid,
        "title" to t.title,
        "subject" to t.subject,
        "durationMinutes" to t.durationMinutes,
        "xpReward" to t.xpReward,
        "priority" to t.priority,
        "completed" to t.completed,
        "recovery" to t.recovery,
        "dayLabel" to t.dayLabel,
        "createdAt" to FieldValue.serverTimestamp(),
        "updatedAt" to FieldValue.serverTimestamp(),
    )

    private fun designToCreateMap(uid: String, design: CanvasDesign): Map<String, Any> = mapOf(
        "userId" to uid,
        "title" to design.title,
        "templateType" to design.templateType,
        "paletteKey" to design.paletteKey,
        "tagline" to design.tagline,
        "nodes" to design.nodes,
        "aiGenerated" to design.aiGenerated,
        "createdAt" to FieldValue.serverTimestamp(),
        "updatedAt" to FieldValue.serverTimestamp(),
    )
}

fun Timestamp?.safeEpochSeconds(): Long = this?.seconds ?: 0L
