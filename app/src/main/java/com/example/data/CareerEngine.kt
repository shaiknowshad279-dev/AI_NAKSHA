package com.example.data

import kotlin.math.roundToInt

/**
 * Deterministic career matching, skill gap, study recovery, rubric scoring,
 * and curated educational resources adapted from AI NAKSHA 2.1.
 */
object CareerEngine {

    val careers: List<CareerPath> = listOf(
        CareerPath(
            id = "ai_ml_engineer",
            title = "AI & ML Engineer",
            trackTag = "AI / DATA",
            salaryRangeInr = "₹8–24 LPA",
            summary = "Build intelligent models, recommendation engines, and real-world LLM products.",
            demandSeries = listOf(58, 68, 79, 89, 96),
            requiredSkills = mapOf("Python" to 85, "ML" to 82, "Math" to 80, "DSA" to 72),
            interestWeights = mapOf("AI" to 0.50f, "Coding" to 0.25f, "Math" to 0.25f),
            learningSites = listOf(
                "PyTorch Tutorials" to "https://pytorch.org",
                "scikit-learn Docs" to "https://scikit-learn.org",
                "Kaggle Learn" to "https://www.kaggle.com",
            ),
            projectIdeas = listOf(
                "Student Risk Alert Predictor",
                "Multilingual FAQ Chatbot",
                "Resume-to-Role Matcher",
            ),
        ),
        CareerPath(
            id = "java_developer",
            title = "Java Developer",
            trackTag = "BACKEND",
            salaryRangeInr = "₹6–18 LPA",
            summary = "Architect scalable enterprise services, Android backends, and robust JVM platforms.",
            demandSeries = listOf(72, 74, 78, 81, 84),
            requiredSkills = mapOf("Java" to 85, "DSA" to 78, "Web" to 68, "Math" to 60),
            interestWeights = mapOf("Coding" to 0.55f, "Math" to 0.25f, "Design" to 0.20f),
            learningSites = listOf(
                "Dev.java Official" to "https://dev.java",
                "Spring Guides" to "https://spring.io",
                "Oracle Java Docs" to "https://docs.oracle.com",
            ),
            projectIdeas = listOf(
                "Campus Library REST Service",
                "Expense Splitter with Streams API",
                "Study Streak Leaderboard API",
            ),
        ),
        CareerPath(
            id = "cpp_developer",
            title = "C++ Systems Developer",
            trackTag = "SYSTEMS",
            salaryRangeInr = "₹7–22 LPA",
            summary = "Write ultra-fast compilers, robotics firmware, trading engines, and core OS libraries.",
            demandSeries = listOf(64, 67, 71, 75, 80),
            requiredSkills = mapOf("C++" to 86, "DSA" to 84, "Math" to 76, "Java" to 45),
            interestWeights = mapOf("Coding" to 0.50f, "Math" to 0.35f, "AI" to 0.15f),
            learningSites = listOf(
                "cppreference" to "https://en.cppreference.com",
                "LearnCpp" to "https://www.learncpp.com",
                "ISO C++" to "https://isocpp.org",
            ),
            projectIdeas = listOf(
                "Custom Key-Value Cache Engine",
                "Pathfinding Visualizer in C++",
                "Multithreaded File Searcher",
            ),
        ),
        CareerPath(
            id = "game_developer",
            title = "Game Developer",
            trackTag = "INTERACTIVE",
            salaryRangeInr = "₹5–18 LPA",
            summary = "Craft engaging 2D/3D worlds, physics systems, gameplay mechanics, and shaders.",
            demandSeries = listOf(55, 62, 68, 74, 83),
            requiredSkills = mapOf("C++" to 80, "GameDev" to 85, "Math" to 75, "DSA" to 65),
            interestWeights = mapOf("Design" to 0.45f, "Coding" to 0.35f, "Math" to 0.20f),
            learningSites = listOf(
                "Godot Engine" to "https://godotengine.org",
                "Unity Learn" to "https://learn.unity.com",
                "Unreal Docs" to "https://dev.epicgames.com",
            ),
            projectIdeas = listOf(
                "2D Physics Puzzle Platformer",
                "Procedural Maze Escape",
                "Turn-Based Strategy Prototype",
            ),
        ),
        CareerPath(
            id = "fullstack_developer",
            title = "Full-Stack Developer",
            trackTag = "PRODUCT",
            salaryRangeInr = "₹6–20 LPA",
            summary = "Ship end-to-end web and mobile products from sleek UI layouts to cloud APIs.",
            demandSeries = listOf(76, 80, 82, 85, 89),
            requiredSkills = mapOf("Web" to 85, "Java" to 65, "Python" to 65, "DSA" to 70),
            interestWeights = mapOf("Design" to 0.35f, "Coding" to 0.45f, "AI" to 0.20f),
            learningSites = listOf(
                "MDN Web Docs" to "https://developer.mozilla.org",
                "Android Developers" to "https://developer.android.com",
                "roadmap.sh" to "https://roadmap.sh",
            ),
            projectIdeas = listOf(
                "Personal Career Portfolio Studio",
                "Real-Time Study Planner Board",
                "College Event Ticketing App",
            ),
        ),
        CareerPath(
            id = "data_scientist",
            title = "Data Scientist",
            trackTag = "ANALYTICS",
            salaryRangeInr = "₹7–21 LPA",
            summary = "Turn noisy real-world datasets into clear forecasts, dashboards, and decisions.",
            demandSeries = listOf(66, 72, 77, 83, 88),
            requiredSkills = mapOf("Python" to 82, "Math" to 84, "ML" to 76, "Web" to 45),
            interestWeights = mapOf("Math" to 0.45f, "AI" to 0.35f, "Design" to 0.20f),
            learningSites = listOf(
                "Pandas Docs" to "https://pandas.pydata.org",
                "Khan Academy Stats" to "https://www.khanacademy.org",
                "Kaggle" to "https://www.kaggle.com",
            ),
            projectIdeas = listOf(
                "Exam Score Trend Explorer",
                "Campus Placement Analytics",
                "Weather Delay Forecast Model",
            ),
        ),
    )

    val canvasPalettes: List<CanvasPalette> = listOf(
        CanvasPalette(
            key = "COBALT_BLUEPRINT",
            label = "Blueprint",
            backgroundHex = "#141A2E",
            gridHex = "#243054",
            inkHex = "#FFFFFF",
            swatches = listOf("#2347E8", "#0F8A6D", "#E89B1E", "#D14F3A"),
        ),
        CanvasPalette(
            key = "WARM_ATELIER",
            label = "Atelier",
            backgroundHex = "#F7F4EC",
            gridHex = "#E2DDD0",
            inkHex = "#141A2E",
            swatches = listOf("#2347E8", "#E09114", "#0F8A6D", "#3B4258"),
        ),
        CanvasPalette(
            key = "EMERALD_LAB",
            label = "Emerald",
            backgroundHex = "#0B2922",
            gridHex = "#18473C",
            inkHex = "#FFFFFF",
            swatches = listOf("#0F8A6D", "#39CFA5", "#F6B73C", "#2563EB"),
        ),
        CanvasPalette(
            key = "TERRACOTTA_ZINE",
            label = "Zine",
            backgroundHex = "#FFF3E8",
            gridHex = "#F0DAC7",
            inkHex = "#231914",
            swatches = listOf("#D14F3A", "#E09114", "#172554", "#0F8A6D"),
        ),
    )

    /**
     * Explainable matching formula from AI NAKSHA 2.1:
     * 40% Interest + 35% Skills + 25% Academic Marks.
     */
    fun matchAll(profile: UserProfile): List<CareerMatchResult> {
        val skills = profile.skillsMap()
        val interests = mapOf(
            "Coding" to profile.interestCoding.toInt(),
            "AI" to profile.interestAi.toInt(),
            "Math" to profile.interestMath.toInt(),
            "Design" to profile.interestDesign.toInt(),
        )
        return careers.map { career ->
            val interestRaw = career.interestWeights.entries.sumOf { (k, w) ->
                ((interests[k] ?: 50) * w).toDouble()
            }.roundToInt().coerceIn(0, 100)

            val skillRatios = career.requiredSkills.map { (skill, target) ->
                val cur = skills[skill] ?: 0
                (cur.toFloat() / target.coerceAtLeast(1).toFloat()).coerceIn(0f, 1.15f)
            }
            val skillRaw = (skillRatios.average() * 100.0).roundToInt().coerceIn(0, 100)
            val marksRaw = profile.marksPercent.toInt().coerceIn(0, 100)

            val total = (interestRaw * 0.40 + skillRaw * 0.35 + marksRaw * 0.25)
                .roundToInt()
                .coerceIn(0, 99)

            val gaps = career.requiredSkills.map { (skill, target) ->
                Triple(skill, skills[skill] ?: 0, target)
            }.sortedByDescending { (_, cur, target) -> target - cur }

            val strongestSkill = career.requiredSkills.keys.maxByOrNull { skills[it] ?: 0 } ?: "Coding"
            val topInterest = career.interestWeights.maxByOrNull { it.value }?.key ?: "AI"
            val biggestGap = gaps.firstOrNull { it.third - it.second > 0 }

            val reasons = buildList {
                add("Strong ${topInterest} affinity boosts interest fit (${interestRaw}%).")
                add("$strongestSkill (${skills[strongestSkill] ?: 0}%) aligns well with core track needs.")
                if (biggestGap != null) {
                    add("Lift ${biggestGap.first} by +${biggestGap.third - biggestGap.second} pts to close top gap.")
                } else {
                    add("All required skill targets are met — focus on portfolio projects!")
                }
            }

            CareerMatchResult(
                career = career,
                matchPercent = total,
                interestScore = interestRaw,
                skillScore = skillRaw,
                marksScore = marksRaw,
                topReasons = reasons,
                skillGaps = gaps,
            )
        }.sortedByDescending { it.matchPercent }
    }

    fun futureReadyScore(profile: UserProfile, tasks: List<StudyTask>, attempts: List<QuizAttempt>): Int {
        val skillAvg = profile.skillsMap().values.average().roundToInt()
        val taskBonus = if (tasks.isEmpty()) 50 else ((tasks.count { it.completed }.toFloat() / tasks.size) * 100).roundToInt()
        val quizAvg = if (attempts.isEmpty()) profile.marksPercent.toInt() else attempts.map { it.score.toInt() }.average().roundToInt()
        val streakBonus = (profile.streakDays.toInt() * 4).coerceAtMost(20)
        return (skillAvg * 0.45 + taskBonus * 0.25 + quizAvg * 0.20 + streakBonus * 0.5).roundToInt().coerceIn(0, 100)
    }

    fun gentleRiskAlert(tasks: List<StudyTask>, profile: UserProfile): String? {
        val pendingHigh = tasks.count { !it.completed && it.priority == "HIGH" }
        val completedCount = tasks.count { it.completed }
        return when {
            tasks.size >= 3 && completedCount == 0 ->
                "Start small! Try one 15-min Study Recovery sprint to rebuild momentum."
            pendingHigh >= 3 ->
                "$pendingHigh high-priority tasks pending. Tap Study Recovery to lighten today's load."
            profile.streakDays == 0L ->
                "No pressure — complete any quick task or quiz to start a fresh streak."
            else -> null
        }
    }

    fun buildRecoveryTasks(profile: UserProfile): List<StudyTask> {
        val topMatch = matchAll(profile).firstOrNull()
        val gapSkill = topMatch?.skillGaps?.firstOrNull()?.first ?: "Java"
        val secondarySkill = topMatch?.skillGaps?.getOrNull(1)?.first ?: "DSA"
        return listOf(
            StudyTask(
                title = "15-min $gapSkill Quick Win Recap",
                subject = gapSkill,
                durationMinutes = 15L,
                xpReward = 25L,
                priority = "HIGH",
                completed = false,
                recovery = true,
                dayLabel = "Recovery",
            ),
            StudyTask(
                title = "Solve 1 Easy $secondarySkill Warm-Up",
                subject = secondarySkill,
                durationMinutes = 20L,
                xpReward = 35L,
                priority = "MEDIUM",
                completed = false,
                recovery = true,
                dayLabel = "Recovery",
            ),
            StudyTask(
                title = "Take 5-Question Concept Check Quiz",
                subject = gapSkill,
                durationMinutes = 10L,
                xpReward = 30L,
                priority = "LOW",
                completed = false,
                recovery = true,
                dayLabel = "Recovery",
            ),
        )
    }

    fun starterTasks(profile: UserProfile): List<StudyTask> = listOf(
        StudyTask(
            title = "Practice Java Streams & Collections",
            subject = "Java",
            durationMinutes = 35L,
            xpReward = 50L,
            priority = "HIGH",
            dayLabel = "Today",
        ),
        StudyTask(
            title = "Trace Recursion Stack in C++",
            subject = "C++",
            durationMinutes = 30L,
            xpReward = 45L,
            priority = "MEDIUM",
            dayLabel = "Today",
        ),
        StudyTask(
            title = "Build Feature Pipeline in Python",
            subject = "Python",
            durationMinutes = 40L,
            xpReward = 60L,
            priority = "HIGH",
            dayLabel = "Tomorrow",
        ),
        StudyTask(
            title = "Linear Algebra Dot-Product Review",
            subject = "Math",
            durationMinutes = 25L,
            xpReward = 35L,
            priority = "LOW",
            dayLabel = "Tomorrow",
        ),
    )

    fun presetProfile(presetKey: String, base: UserProfile): UserProfile = when (presetKey) {
        "CLASS_10" -> base.copy(
            displayName = "Aarav (Class 10)",
            educationLevel = "CLASS_10",
            marksPercent = 84L,
            skillJava = 35L,
            skillCpp = 28L,
            skillPython = 42L,
            skillMl = 20L,
            skillMath = 78L,
            skillDsa = 30L,
            skillWeb = 45L,
            skillGameDev = 50L,
            interestCoding = 76L,
            interestAi = 68L,
            interestMath = 74L,
            interestDesign = 82L,
            targetCareerId = "game_developer",
        )
        "INTER_MPC" -> base.copy(
            displayName = "Diya (Inter MPC)",
            educationLevel = "INTER_MPC",
            marksPercent = 91L,
            skillJava = 55L,
            skillCpp = 64L,
            skillPython = 58L,
            skillMl = 40L,
            skillMath = 90L,
            skillDsa = 60L,
            skillWeb = 48L,
            skillGameDev = 38L,
            interestCoding = 84L,
            interestAi = 76L,
            interestMath = 92L,
            interestDesign = 55L,
            targetCareerId = "cpp_developer",
        )
        else -> base.copy(
            displayName = "Karthik (B.Tech AI&ML)",
            educationLevel = "BTECH_AIML",
            marksPercent = 86L,
            skillJava = 72L,
            skillCpp = 62L,
            skillPython = 88L,
            skillMl = 78L,
            skillMath = 80L,
            skillDsa = 74L,
            skillWeb = 68L,
            skillGameDev = 40L,
            interestCoding = 90L,
            interestAi = 95L,
            interestMath = 80L,
            interestDesign = 66L,
            targetCareerId = "ai_ml_engineer",
        )
    }

    fun starterCanvasNodes(templateType: String): List<CanvasNode> = when (templateType) {
        "MINDMAP" -> listOf(
            CanvasNode("n1", "Core Goal", "Master Programming & AI", 0.30f, 0.34f, "#2347E8", "CARD"),
            CanvasNode("n2", "Java", "OOP, Streams, JVM", 0.06f, 0.08f, "#0F8A6D", "PILL"),
            CanvasNode("n3", "C++", "STL, Pointers, Speed", 0.56f, 0.08f, "#D14F3A", "PILL"),
            CanvasNode("n4", "Python & ML", "NumPy, Models, Ethics", 0.06f, 0.64f, "#E09114", "ROUNDED"),
            CanvasNode("n5", "Ship Projects", "GitHub + Demo Pitch", 0.56f, 0.64f, "#2347E8", "ROUNDED"),
        )
        "PITCH" -> listOf(
            CanvasNode("n1", "Problem", "Students lack clear career maps", 0.08f, 0.08f, "#D14F3A", "CARD"),
            CanvasNode("n2", "Solution", "AI Naksha + Canvas Studio", 0.50f, 0.22f, "#2347E8", "CARD"),
            CanvasNode("n3", "Impact", "Explainable 40/35/25 match", 0.08f, 0.52f, "#0F8A6D", "ROUNDED"),
            CanvasNode("n4", "Next Milestone", "Launch Campus Pilot", 0.50f, 0.66f, "#E09114", "PILL"),
        )
        "BADGE" -> listOf(
            CanvasNode("n1", "Future-Ready", "Class of 2026 Builder", 0.24f, 0.22f, "#E09114", "CARD"),
            CanvasNode("n2", "7-Day Streak", "Consistent Learner", 0.08f, 0.58f, "#0F8A6D", "PILL"),
            CanvasNode("n3", "AI Explorer", "Prompt + Code Mastery", 0.52f, 0.58f, "#2347E8", "PILL"),
        )
        else -> listOf(
            CanvasNode("n1", "01 Foundation", "Java, C++ & Math Basics", 0.08f, 0.08f, "#2347E8", "CARD"),
            CanvasNode("n2", "02 Core DSA", "Arrays, Trees, Graphs", 0.48f, 0.28f, "#0F8A6D", "ROUNDED"),
            CanvasNode("n3", "03 Build AI", "Python, ML & APIs", 0.08f, 0.50f, "#E09114", "ROUNDED"),
            CanvasNode("n4", "04 Dream Role", "Projects + Mock Interviews", 0.48f, 0.70f, "#D14F3A", "PILL"),
        )
    }

    val quizBank: List<QuizQuestion> = listOf(
        // Java
        QuizQuestion("j1", "Java", "Which JVM component converts hot bytecode into native machine code at runtime?", listOf("JIT Compiler", "Javadoc", "Maven", "ClassLoader"), 0, "The Just-In-Time (JIT) compiler optimizes frequently executed bytecode into native instructions."),
        QuizQuestion("j2", "Java", "Which collection guarantees unique elements in insertion order?", listOf("ArrayList", "LinkedHashSet", "HashMap", "PriorityQueue"), 1, "LinkedHashSet prevents duplicates and preserves insertion order."),
        QuizQuestion("j3", "Java", "What does the `final` keyword prevent when applied to a method?", listOf("Calling it twice", "Overriding in subclasses", "Using generics", "Returning null"), 1, "A final method cannot be overridden by subclasses."),
        // C++
        QuizQuestion("c1", "C++", "Which C++ smart pointer provides exclusive ownership of a heap object?", listOf("std::shared_ptr", "std::weak_ptr", "std::unique_ptr", "raw pointer"), 2, "std::unique_ptr enforces sole ownership and frees memory automatically via RAII."),
        QuizQuestion("c2", "C++", "What is the average lookup complexity of `std::unordered_map`?", listOf("O(n)", "O(log n)", "O(1)", "O(n log n)"), 2, "unordered_map is hash-table backed, giving O(1) average lookup."),
        QuizQuestion("c3", "C++", "Why do base classes with virtual methods need a virtual destructor?", listOf("Faster loops", "Prevent memory leaks on polymorphic delete", "Allow operator overloading", "Disable inheritance"), 1, "Deleting a derived object through a base pointer invokes the derived destructor only if it is virtual."),
        // Python
        QuizQuestion("p1", "Python", "Which Python data structure is immutable and hashable (if elements are)?", listOf("list", "dict", "set", "tuple"), 3, "Tuples are immutable sequences and can be used as dict keys when their items are hashable."),
        QuizQuestion("p2", "Python", "What does `enumerate(items)` yield?", listOf("Only lengths", "(index, value) pairs", "Sorted values", "Unique keys"), 1, "enumerate returns index-value pairs cleanly during iteration."),
        QuizQuestion("p3", "Python", "In list comprehension `[x*2 for x in range(3)]`, what is produced?", listOf("[2, 4, 6]", "[0, 2, 4]", "[0, 1, 2]", "(0, 2, 4)"), 1, "range(3) yields 0, 1, 2 so doubling produces [0, 2, 4]."),
        // ML
        QuizQuestion("m1", "ML", "Which metric is best when positive cases are rare in a classification dataset?", listOf("Raw Accuracy", "F1-Score / PR-AUC", "Total Row Count", "Epoch Loss"), 1, "F1 and Precision-Recall AUC capture minority-class performance much better than raw accuracy."),
        QuizQuestion("m2", "ML", "What usually happens when a model overfits training data?", listOf("Low train & low test accuracy", "High train accuracy, poor test accuracy", "Zero parameters", "Faster inference always"), 1, "Overfitting memorizes noise in training data and fails to generalize."),
        QuizQuestion("m3", "ML", "Why do we split data into train, validation, and test sets?", listOf("To double dataset size", "To tune fairly and measure unseen performance", "To delete missing values", "To skip feature scaling"), 1, "Validation tunes hyperparameters while test evaluates true generalization."),
        // Math
        QuizQuestion("ma1", "Math", "What is the dot product of vectors (2, 3) and (4, -1)?", listOf("5", "11", "8", "-3"), 0, "2*4 + 3*(-1) = 8 - 3 = 5."),
        QuizQuestion("ma2", "Math", "The derivative of x³ is:", listOf("3x", "x²", "3x²", "6x"), 2, "By the power rule, d/dx(x^n) = n*x^(n-1)."),
        QuizQuestion("ma3", "Math", "If P(A) = 0.4 and P(B) = 0.5 independently, what is P(A and B)?", listOf("0.9", "0.2", "0.1", "0.45"), 1, "For independent events, P(A ∩ B) = P(A) * P(B) = 0.2."),
    )

    val interviewPrompts: List<InterviewPrompt> = listOf(
        InterviewPrompt(
            careerId = "ai_ml_engineer",
            question = "How would you explain overfitting to a Class 10 student, and name two ways to fix it?",
            keywords = listOf("memorize", "generalize", "regularization", "dropout", "data", "validation", "simple"),
        ),
        InterviewPrompt(
            careerId = "java_developer",
            question = "How do Java interfaces differ from abstract classes, and when would you pick each?",
            keywords = listOf("contract", "multiple", "state", "constructor", "inherit", "implement", "behavior"),
        ),
        InterviewPrompt(
            careerId = "cpp_developer",
            question = "Explain RAII in C++ and why smart pointers are safer than manual new/delete.",
            keywords = listOf("resource", "scope", "destructor", "leak", "unique_ptr", "shared_ptr", "automatic"),
        ),
        InterviewPrompt(
            careerId = "game_developer",
            question = "Why should game movement physics multiply velocity by deltaTime each frame?",
            keywords = listOf("frame", "rate", "fps", "consistent", "speed", "smooth", "seconds"),
        ),
    )

    fun scoreInterviewRubric(answer: String, keywords: List<String>): Int {
        val clean = answer.trim().lowercase()
        if (clean.isEmpty()) return 0
        val words = clean.split(Regex("\\s+")).size
        val lengthScore = (words.coerceAtMost(60) / 60f * 45f)
        val matched = keywords.count { clean.contains(it) }
        val keywordScore = (matched.toFloat() / keywords.size.coerceAtLeast(1) * 45f)
        val clarityBonus = if (clean.contains(".") || clean.contains(",")) 10f else 4f
        return (lengthScore + keywordScore + clarityBonus).roundToInt().coerceIn(10, 96)
    }

    // Opted-in illustrative leaderboard entries (first names only, labeled in UI)
    val sampleLeaderboard: List<LeaderboardEntry> = listOf(
        LeaderboardEntry("Ananya", "AI & ML", 1420, 12),
        LeaderboardEntry("Rohan", "Java Dev", 1285, 9),
        LeaderboardEntry("Meera", "C++ Systems", 1190, 8),
        LeaderboardEntry("Vikram", "Game Dev", 980, 6),
        LeaderboardEntry("Sanya", "Data Science", 895, 5),
    )
}
