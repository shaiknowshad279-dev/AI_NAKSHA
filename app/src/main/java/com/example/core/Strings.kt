package com.example.core

/**
 * Lightweight trilingual UI copy helper supporting English (EN), Hindi (HI), and Telugu (TE),
 * fulfilling AI Naksha's trilingual student interface requirement.
 */
object NakshaCopy {
    fun label(lang: String, key: String): String {
        val table = when (lang) {
            "HI" -> hi
            "TE" -> te
            else -> en
        }
        return table[key] ?: en[key] ?: key
    }

    private val en = mapOf(
        "tab_home" to "Home",
        "tab_careers" to "Careers",
        "tab_canvas" to "Canvas AI",
        "tab_copilot" to "Copilot",
        "tab_hub" to "Hub",
        "future_ready" to "Future-Ready Score",
        "study_recovery" to "Study Recovery",
        "today_plan" to "Today's Study Plan",
        "career_matches" to "Top Career Matches",
        "what_if" to "What-If Simulator",
        "skill_gap" to "Skill Gap",
        "generate_design" to "AI Generate Design",
        "ask_copilot" to "Ask Learning Copilot",
        "mock_interview" to "Mock Interview",
        "practice_quiz" to "Practice Quiz",
        "greeting" to "Your Blueprint",
        "streak" to "Day Streak",
        "xp_points" to "Total XP",
        "risk_ok" to "On Track",
        "risk_gentle" to "Gentle Check-In",
    )

    private val hi = mapOf(
        "tab_home" to "होम",
        "tab_careers" to "करियर",
        "tab_canvas" to "कैनवास AI",
        "tab_copilot" to "कोपायलट",
        "tab_hub" to "हब",
        "future_ready" to "फ्यूचर-रेडी स्कोर",
        "study_recovery" to "स्टडी रिकवरी",
        "today_plan" to "आज का अध्ययन प्लान",
        "career_matches" to "शीर्ष करियर मैच",
        "what_if" to "व्हाट-इफ सिम्युलेटर",
        "skill_gap" to "स्किल गैप",
        "generate_design" to "AI डिज़ाइन बनाएं",
        "ask_copilot" to "लर्निंग कोपायलट से पूछें",
        "mock_interview" to "मॉक इंटरव्यू",
        "practice_quiz" to "अभ्यास क्विज़",
        "greeting" to "आपका नक्शा",
        "streak" to "दिन स्ट्रीक",
        "xp_points" to "कुल XP",
        "risk_ok" to "सही दिशा में",
        "risk_gentle" to "हल्का चेक-इन",
    )

    private val te = mapOf(
        "tab_home" to "హోమ్",
        "tab_careers" to "కెరీర్స్",
        "tab_canvas" to "కాన్వాస్ AI",
        "tab_copilot" to "కోపైలట్",
        "tab_hub" to "హబ్",
        "future_ready" to "ఫ్యూచర్-రెడీ స్కోర్",
        "study_recovery" to "స్టడీ రికవరీ",
        "today_plan" to "నేటి స్టడీ ప్లాన్",
        "career_matches" to "ఉత్తమ కెరీర్ మ్యాచ్‌లు",
        "what_if" to "వాట్-ఇఫ్ సిమ్యులేటర్",
        "skill_gap" to "స్కిల్ గ్యాప్",
        "generate_design" to "AI డిజైన్ రూపొందించు",
        "ask_copilot" to "లెర్నింగ్ కోపైలట్‌ను అడగండి",
        "mock_interview" to "మాక్ ఇంటర్వ్యూ",
        "practice_quiz" to "ప్రాక్టీస్ క్విజ్",
        "greeting" to "మీ నక్షా",
        "streak" to "రోజుల స్ట్రీక్",
        "xp_points" to "మొత్తం XP",
        "risk_ok" to "సరైన మార్గంలో",
        "risk_gentle" to "చిన్న రిమైండర్",
    )
}
