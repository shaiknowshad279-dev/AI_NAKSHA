package com.example.data

import kotlin.math.roundToInt

/**
 * Additional evidence-based modules from the AI-Naksha PDF:
 * - Naksha Company + Role Eligibility + Internships + Source/Last-Updated Salary Benchmarks
 * - Naksha Assess + Daily (Aptitude, Communication, adaptive 5/10/15 questions)
 * - Coding Challenges & objective keyword scoring
 * - Naksha Passport (Demonstrated vs. Self-Reported skill evidence + Badges)
 * - Weekly Review Analytics
 */
object NakshaEvidenceEngine {

    const val SALARY_DATA_NOTE = "Illustrative benchmark · Last updated Dec 2026"
    const val RESPONSIBLE_USE_NOTE =
        "Responsible use: AI-Naksha recommendations guide learning and planning; they do not guarantee jobs, internships, or admissions."

    val companies: List<CompanyProfile> = listOf(
        CompanyProfile(
            id = "google_swe",
            name = "Google",
            sector = "Cloud & AI",
            roleTitle = "Software Engineer (L3 / Intern)",
            eligibility = "B.Tech/CS/Allied · Strong DSA, OS & coding fundamentals",
            internshipTrack = "STEP / Summer SWE Internship (12 wks)",
            salaryRangeInr = "₹18–38 LPA (total comp estimate)",
            salarySource = "Illustrative industry benchmark (Levels/public ranges)",
            lastUpdated = "Dec 2026",
            requiredSkills = mapOf("DSA" to 90, "Python" to 80, "Java" to 78, "C++" to 78, "Math" to 75),
            milestones = listOf(
                "Solve 50 timed Array/Graph/DP problems",
                "Build 1 deployed full-stack or AI project with tests",
                "Complete 3 mock coding + behavioral interviews",
            ),
            recommendedProject = "Distributed Task Scheduler with REST & Metrics",
        ),
        CompanyProfile(
            id = "microsoft_ai",
            name = "Microsoft",
            sector = "Platform & AI",
            roleTitle = "Applied AI / SWE Engineer",
            eligibility = "B.Tech/MCA · 7.0+ CGPA typical · Strong OOP & ML basics",
            internshipTrack = "Explore / SWE Summer Internship",
            salaryRangeInr = "₹16–32 LPA (indicative range)",
            salarySource = "Illustrative industry benchmark",
            lastUpdated = "Dec 2026",
            requiredSkills = mapOf("Python" to 84, "ML" to 80, "DSA" to 82, "Java" to 72),
            milestones = listOf(
                "Train and evaluate a classification + RAG prototype",
                "Master OOP design patterns in Java or C++",
                "Document architecture & trade-offs on GitHub",
            ),
            recommendedProject = "Accessible Study Copilot with Evaluation Suite",
        ),
        CompanyProfile(
            id = "nvidia_cpp",
            name = "NVIDIA",
            sector = "GPUs & Robotics",
            roleTitle = "Systems / C++ Software Engineer",
            eligibility = "B.Tech CS/ECE/EE · Strong C++, memory & linear algebra",
            internshipTrack = "Deep Learning / Systems Intern (6 mos)",
            salaryRangeInr = "₹18–35 LPA (indicative range)",
            salarySource = "Illustrative industry benchmark",
            lastUpdated = "Dec 2026",
            requiredSkills = mapOf("C++" to 90, "Math" to 84, "DSA" to 82, "ML" to 70),
            milestones = listOf(
                "Implement RAII containers & multithreaded workers in C++",
                "Benchmark vector/matrix math optimizations",
                "Write unit tests with memory-leak checks",
            ),
            recommendedProject = "Parallel Image Filter Engine in Modern C++",
        ),
        CompanyProfile(
            id = "zoho_dev",
            name = "Zoho",
            sector = "SaaS Products",
            roleTitle = "Software Developer",
            eligibility = "Any degree · Strong problem-solving & core Java/C/C++",
            internshipTrack = "Zoho Incubation / Product Intern",
            salaryRangeInr = "₹6–12 LPA (indicative range)",
            salarySource = "Illustrative campus benchmark",
            lastUpdated = "Dec 2026",
            requiredSkills = mapOf("Java" to 80, "C++" to 75, "DSA" to 76, "Web" to 68),
            milestones = listOf(
                "Practice machine-coding rounds (CLI & mini-apps)",
                "Build CRUD web app with clean database schema",
                "Sharpen aptitude & logical reasoning speed",
            ),
            recommendedProject = "Multi-Role Campus Attendance & Quiz System",
        ),
        CompanyProfile(
            id = "tcs_digital",
            name = "TCS",
            sector = "IT Services",
            roleTitle = "TCS Digital / Prime Developer",
            eligibility = "B.Tech/B.E/MCA · 60%+ academics · Aptitude + Coding test",
            internshipTrack = "TCS iON / Research Internship",
            salaryRangeInr = "₹7–11.5 LPA (Digital/Prime indicative)",
            salarySource = "Illustrative campus benchmark",
            lastUpdated = "Dec 2026",
            requiredSkills = mapOf("Java" to 72, "Python" to 68, "DSA" to 68, "Math" to 70),
            milestones = listOf(
                "Clear quantitative aptitude & verbal mock sets",
                "Master SQL joins, OOP & exception handling",
                "Prepare clear STAR stories for HR interview",
            ),
            recommendedProject = "Smart Expense & Budget Tracker Dashboard",
        ),
        CompanyProfile(
            id = "swiggy_fullstack",
            name = "Swiggy",
            sector = "Consumer Tech",
            roleTitle = "Backend / Full-Stack Engineer",
            eligibility = "B.Tech/CS · Practical REST API & database projects",
            internshipTrack = "Product Engineering Internship (6 mos)",
            salaryRangeInr = "₹14–26 LPA (indicative range)",
            salarySource = "Illustrative industry benchmark",
            lastUpdated = "Dec 2026",
            requiredSkills = mapOf("Web" to 84, "Java" to 74, "DSA" to 78, "Python" to 65),
            milestones = listOf(
                "Design pagination, caching & rate-limiting APIs",
                "Build responsive UI with clean state management",
                "Practice system design basics (queues & DB indexes)",
            ),
            recommendedProject = "Live Canteen Order Queue & ETA Tracker",
        ),
    )

    val extraQuizBank: List<QuizQuestion> = listOf(
        // Aptitude
        QuizQuestion("a1", "Aptitude", "A train 120m long passes a pole in 6 seconds. What is its speed?", listOf("20 m/s", "15 m/s", "24 m/s", "12 m/s"), 0, "Speed = Distance / Time = 120 / 6 = 20 m/s."),
        QuizQuestion("a2", "Aptitude", "If a laptop is discounted by 20% from ₹50,000, what is the sale price?", listOf("₹42,000", "₹40,000", "₹45,000", "₹38,000"), 1, "20% of ₹50,000 is ₹10,000, so ₹50,000 - ₹10,000 = ₹40,000."),
        QuizQuestion("a3", "Aptitude", "Find the next number: 2, 6, 12, 20, 30, ?", listOf("40", "42", "44", "36"), 1, "Differences increase by 2 (+4, +6, +8, +10, +12 → 42)."),
        QuizQuestion("a4", "Aptitude", "A finishes a task in 10 days, B in 15 days. Together they finish in:", listOf("5 days", "6 days", "7.5 days", "8 days"), 1, "Combined rate = 1/10 + 1/15 = 5/30 = 1/6, so 6 days."),
        // Communication
        QuizQuestion("co1", "Communication", "Which structure works best when answering behavioral interview questions?", listOf("STAR (Situation, Task, Action, Result)", "Random storytelling", "One-word replies", "Reading slides verbatim"), 0, "STAR keeps answers concise, structured, and outcome-focused."),
        QuizQuestion("co2", "Communication", "When you don't know a technical interview question, the best response is to:", listOf("Stay silent", "State what you know and reason aloud transparently", "Guess blindly as fact", "Change the topic"), 1, "Interviewers value honest communication and structured thinking."),
        QuizQuestion("co3", "Communication", "What makes a project pitch slide effective?", listOf("Dense paragraphs", "Clear problem, solution, evidence & impact", "Tiny font everywhere", "No metrics or demo"), 1, "Judges and recruiters scan quickly for problem, execution, and measurable results."),
    )

    val allQuestions: List<QuizQuestion> = CareerEngine.quizBank + extraQuizBank

    val allSubjects: List<String> = listOf("Java", "C++", "Python", "ML", "Math", "Aptitude", "Communication")

    val codingChallenges: List<CodingChallenge> = listOf(
        CodingChallenge(
            id = "two_sum",
            title = "Two Sum Pair Lookup",
            skill = "DSA",
            difficulty = "Easy",
            prompt = "Given an integer array and a target, explain or code how to return indices of two numbers that add up to target in O(n) time.",
            starterHint = "Use a HashMap / unordered_map / dict to store seen numbers and check (target - num).",
            expectedKeywords = listOf("map", "hash", "dict", "target", "complement", "o(n)", "index", "loop"),
            xpReward = 60,
        ),
        CodingChallenge(
            id = "valid_palindrome",
            title = "Palindrome Checker",
            skill = "Java",
            difficulty = "Easy",
            prompt = "Write or outline a function that checks if a string reads the same forward and backward using O(1) extra space.",
            starterHint = "Use two pointers (left = 0, right = n - 1) moving inward while comparing characters.",
            expectedKeywords = listOf("left", "right", "pointer", "while", "tolower", "equal", "false", "true"),
            xpReward = 50,
        ),
        CodingChallenge(
            id = "binary_search",
            title = "Iterative Binary Search",
            skill = "C++",
            difficulty = "Medium",
            prompt = "Describe or implement binary search on a sorted array to find target in O(log n) time without integer overflow.",
            starterHint = "Compute mid = low + (high - low) / 2 and halve the search interval each iteration.",
            expectedKeywords = listOf("low", "high", "mid", "sorted", "log", "while", "return", "overflow"),
            xpReward = 70,
        ),
        CodingChallenge(
            id = "clean_dataset",
            title = "Train/Test Split Safety",
            skill = "ML",
            difficulty = "Medium",
            prompt = "Explain why you must fit a StandardScaler ONLY on the training set before transforming validation/test data in Python.",
            starterHint = "Avoid data leakage by calling fit_transform on X_train and transform on X_test.",
            expectedKeywords = listOf("leak", "fit", "transform", "train", "test", "mean", "std", "generalize"),
            xpReward = 65,
        ),
    )

    fun scoreChallenge(solution: String, keywords: List<String>): Pair<Int, Boolean> {
        val clean = solution.trim().lowercase()
        if (clean.isEmpty()) return 0 to false
        val matched = keywords.count { clean.contains(it) }
        val lengthBonus = (clean.length.coerceAtMost(140) / 140f * 25f)
        val kwScore = (matched.toFloat() / keywords.size.coerceAtLeast(1) * 75f)
        val total = (kwScore + lengthBonus).roundToInt().coerceIn(5, 100)
        return total to (total >= 55)
    }

    /**
     * Generates an adaptive Daily Test (5, 10, or 15 questions) prioritizing the student's
     * weakest subjects from both quiz history and self-reported skill sliders.
     */
    fun buildAdaptiveDailyQuiz(
        profile: UserProfile,
        attempts: List<QuizAttempt>,
        questionCount: Int,
    ): List<QuizQuestion> {
        val skills = profile.skillsMap()
        val avgBySubject = attempts.groupBy { it.subject }.mapValues { (_, list) ->
            list.map { it.score.toInt() }.average()
        }
        val subjectPriority = allSubjects.sortedBy { subj ->
            avgBySubject[subj] ?: (skills[subj]?.toDouble() ?: 50.0)
        }
        val ordered = subjectPriority.flatMap { subj ->
            allQuestions.filter { it.subject == subj }
        }
        val target = questionCount.coerceIn(5, 15)
        return buildList {
            var idx = 0
            while (size < target && ordered.isNotEmpty()) {
                add(ordered[idx % ordered.size])
                idx++
            }
        }
    }

    /**
     * Computes evidence-backed (demonstrated) skill scores strictly from objective records:
     * quiz attempts, passed coding challenges, project tags, and mock interview rubric logs.
     */
    fun computeDemonstratedSkills(
        attempts: List<QuizAttempt>,
        challenges: List<ChallengeSubmission>,
        projects: List<PassportProject>,
        interviews: List<InterviewLog>,
    ): Map<String, Int> {
        val tracked = listOf("Java", "C++", "Python", "ML", "Math", "DSA", "Aptitude", "Communication")
        return tracked.associateWith { skill ->
            val quizScores = attempts.filter { it.subject.equals(skill, ignoreCase = true) }
                .map { it.score.toInt() }
            val challengeScores = challenges.filter { it.skill.equals(skill, ignoreCase = true) }
                .map { it.score.toInt() }
            val projectBoost = projects.count { p ->
                p.skills.any { it.equals(skill, ignoreCase = true) }
            } * 18
            val interviewBoost = if (skill == "Communication" && interviews.isNotEmpty()) {
                interviews.map { it.rubricScore.toInt() }.average().roundToInt()
            } else 0

            val parts = buildList {
                if (quizScores.isNotEmpty()) add(quizScores.average().roundToInt())
                if (challengeScores.isNotEmpty()) add(challengeScores.average().roundToInt())
                if (interviewBoost > 0) add(interviewBoost)
            }
            val base = if (parts.isEmpty()) 0 else parts.average().roundToInt()
            (base + projectBoost).coerceIn(0, 100)
        }
    }

    fun computeBadges(
        profile: UserProfile,
        attempts: List<QuizAttempt>,
        challenges: List<ChallengeSubmission>,
        projects: List<PassportProject>,
        designs: List<CanvasDesign>,
        interviews: List<InterviewLog>,
    ): List<BadgeInfo> = listOf(
        BadgeInfo("streak_3", "Consistent Spark", "3+ day study streak", profile.streakDays >= 3),
        BadgeInfo("xp_250", "XP Climber", "Reach 250 total XP", profile.xp >= 250),
        BadgeInfo("quiz_first", "Assessed Builder", "Complete at least 1 skill quiz", attempts.isNotEmpty()),
        BadgeInfo("challenge_pass", "Code Solver", "Pass 1 coding challenge", challenges.any { it.passed }),
        BadgeInfo("project_proof", "Evidence Maker", "Add 1 project to Passport", projects.isNotEmpty()),
        BadgeInfo("canvas_creator", "Naksha Designer", "Create a Canvas AI roadmap", designs.isNotEmpty()),
        BadgeInfo("interview_ready", "Voice Ready", "Complete 1 Mock Interview", interviews.isNotEmpty()),
    )

    fun buildWeeklyReview(
        profile: UserProfile,
        tasks: List<StudyTask>,
        attempts: List<QuizAttempt>,
        challenges: List<ChallengeSubmission>,
    ): WeeklyReviewSummary {
        val avgQuiz = if (attempts.isEmpty()) 0 else attempts.map { it.score.toInt() }.average().roundToInt()
        val demo = computeDemonstratedSkills(attempts, challenges, emptyList(), emptyList())
        val strongest = demo.maxByOrNull { it.value }?.takeIf { it.value > 0 }?.key
            ?: profile.skillsMap().maxByOrNull { it.value }?.key ?: "Python"
        val weakest = profile.skillsMap().minByOrNull { it.value }?.key ?: "DSA"
        val focus = "Complete 2 quick $weakest drills and 1 Daily Adaptive Test this week."
        return WeeklyReviewSummary(
            tasksCompleted = tasks.count { it.completed },
            totalTasks = tasks.size,
            quizAttempts = attempts.size,
            avgQuizScore = avgQuiz,
            challengesPassed = challenges.count { it.passed },
            strongestSkill = strongest,
            weakestSkill = weakest,
            nextWeekFocus = focus,
        )
    }

    fun matchCompany(company: CompanyProfile, demonstrated: Map<String, Int>, profile: UserProfile): Int {
        val self = profile.skillsMap()
        val scores = company.requiredSkills.map { (skill, target) ->
            val ev = demonstrated[skill] ?: 0
            val sr = self[skill] ?: 0
            // Evidence-weighted formula: favors demonstrated skill evidence (60%) + self-reported (40%)
            val effective = if (ev > 0) (ev * 0.6 + sr * 0.4) else (sr * 0.65)
            (effective / target.coerceAtLeast(1)).coerceIn(0.0, 1.1)
        }
        return (scores.average() * 100.0).roundToInt().coerceIn(0, 99)
    }
}
