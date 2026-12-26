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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Business
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.OpenInNew
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.NakshaCopy
import com.example.data.CareerEngine
import com.example.data.CareerMatchResult
import com.example.data.CompanyProfile
import com.example.data.NakshaEvidenceEngine
import com.example.data.UserProfile

@Composable
fun CareersScreen(
    profile: UserProfile,
    demonstratedSkills: Map<String, Int> = emptyMap(),
    onSetTargetCareer: (String) -> Unit,
    onSaveSkills: (Map<String, Any>) -> Unit,
) {
    val lang = profile.language
    var showSimulator by remember { mutableStateOf(false) }
    var activeTab by remember { mutableStateOf("CAREERS") }

    var javaVal by remember(profile.skillJava) { mutableFloatStateOf(profile.skillJava.toFloat()) }
    var cppVal by remember(profile.skillCpp) { mutableFloatStateOf(profile.skillCpp.toFloat()) }
    var pyVal by remember(profile.skillPython) { mutableFloatStateOf(profile.skillPython.toFloat()) }
    var mlVal by remember(profile.skillMl) { mutableFloatStateOf(profile.skillMl.toFloat()) }
    var mathVal by remember(profile.skillMath) { mutableFloatStateOf(profile.skillMath.toFloat()) }
    var dsaVal by remember(profile.skillDsa) { mutableFloatStateOf(profile.skillDsa.toFloat()) }
    var webVal by remember(profile.skillWeb) { mutableFloatStateOf(profile.skillWeb.toFloat()) }
    var gameVal by remember(profile.skillGameDev) { mutableFloatStateOf(profile.skillGameDev.toFloat()) }
    var marksVal by remember(profile.marksPercent) { mutableFloatStateOf(profile.marksPercent.toFloat()) }

    val simulatedProfile = remember(
        profile, javaVal, cppVal, pyVal, mlVal, mathVal, dsaVal, webVal, gameVal, marksVal
    ) {
        profile.copy(
            skillJava = javaVal.toLong(),
            skillCpp = cppVal.toLong(),
            skillPython = pyVal.toLong(),
            skillMl = mlVal.toLong(),
            skillMath = mathVal.toLong(),
            skillDsa = dsaVal.toLong(),
            skillWeb = webVal.toLong(),
            skillGameDev = gameVal.toLong(),
            marksPercent = marksVal.toLong(),
        )
    }

    val matches = remember(simulatedProfile) { CareerEngine.matchAll(simulatedProfile) }
    var expandedCareerId by remember { mutableStateOf(matches.firstOrNull()?.career?.id) }
    var expandedCompanyId by remember { mutableStateOf(NakshaEvidenceEngine.companies.firstOrNull()?.id) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "40% INTEREST · 35% SKILLS · 25% MARKS",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                )
                Text(
                    text = NakshaCopy.label(lang, "career_matches"),
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Text(
                    text = NakshaEvidenceEngine.SALARY_DATA_NOTE,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        // Careers vs Companies & Future Simulator toggle
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = activeTab == "CAREERS",
                    onClick = { activeTab = "CAREERS" },
                    label = { Text("Careers") },
                    modifier = Modifier.testTag("careers_tab_paths"),
                )
                FilterChip(
                    selected = activeTab == "COMPANIES",
                    onClick = { activeTab = "COMPANIES" },
                    label = { Text("Companies & Simulator") },
                    modifier = Modifier.testTag("careers_tab_companies"),
                )
            }
        }

        if (activeTab == "CAREERS") {
            // Collapsible What-If Simulator
            item {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { showSimulator = !showSimulator }
                                .padding(vertical = 4.dp)
                                .testTag("what_if_toggle"),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Tune,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                )
                                Column {
                                    Text(
                                        text = NakshaCopy.label(lang, "what_if"),
                                        style = MaterialTheme.typography.titleMedium,
                                    )
                                    Text(
                                        text = "Drag Java, C++, Python, ML & marks to preview live match shifts",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                            }
                            Icon(
                                imageVector = if (showSimulator) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                                contentDescription = "Toggle simulator",
                            )
                        }

                        if (showSimulator) {
                            Spacer(modifier = Modifier.height(10.dp))
                            SkillSliderRow("Java", javaVal) { javaVal = it }
                            SkillSliderRow("C++", cppVal) { cppVal = it }
                            SkillSliderRow("Python", pyVal) { pyVal = it }
                            SkillSliderRow("ML", mlVal) { mlVal = it }
                            SkillSliderRow("DSA", dsaVal) { dsaVal = it }
                            SkillSliderRow("Math", mathVal) { mathVal = it }
                            SkillSliderRow("Web", webVal) { webVal = it }
                            SkillSliderRow("GameDev", gameVal) { gameVal = it }
                            SkillSliderRow("Marks %", marksVal) { marksVal = it }
                            Spacer(modifier = Modifier.height(8.dp))
                            Button(
                                onClick = {
                                    onSaveSkills(
                                        mapOf(
                                            "skillJava" to javaVal.toLong(),
                                            "skillCpp" to cppVal.toLong(),
                                            "skillPython" to pyVal.toLong(),
                                            "skillMl" to mlVal.toLong(),
                                            "skillMath" to mathVal.toLong(),
                                            "skillDsa" to dsaVal.toLong(),
                                            "skillWeb" to webVal.toLong(),
                                            "skillGameDev" to gameVal.toLong(),
                                            "marksPercent" to marksVal.toLong(),
                                        )
                                    )
                                    showSimulator = false
                                },
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("save_skills_button"),
                            ) {
                                Icon(Icons.Rounded.Save, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Save Updated Skills")
                            }
                        }
                    }
                }
            }

            items(matches, key = { it.career.id }) { match ->
                CareerCard(
                    match = match,
                    isTarget = match.career.id == profile.targetCareerId,
                    expanded = expandedCareerId == match.career.id,
                    onToggleExpand = {
                        expandedCareerId = if (expandedCareerId == match.career.id) null else match.career.id
                    },
                    onSetTarget = { onSetTargetCareer(match.career.id) },
                )
            }
        } else {
            item {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = "Naksha Company + Future Simulator blends your verified Skill Passport evidence (60%) with self-reported sliders (40%).",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(12.dp),
                    )
                }
            }
            items(NakshaEvidenceEngine.companies, key = { it.id }) { company ->
                val matchPct = remember(company, demonstratedSkills, simulatedProfile) {
                    NakshaEvidenceEngine.matchCompany(company, demonstratedSkills, simulatedProfile)
                }
                CompanySimulatorCard(
                    company = company,
                    matchPercent = matchPct,
                    demonstratedSkills = demonstratedSkills,
                    selfReportedSkills = simulatedProfile.skillsMap(),
                    expanded = expandedCompanyId == company.id,
                    onToggleExpand = {
                        expandedCompanyId = if (expandedCompanyId == company.id) null else company.id
                    },
                )
            }
        }

        item {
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
        }
    }
}

@Composable
private fun CompanySimulatorCard(
    company: CompanyProfile,
    matchPercent: Int,
    demonstratedSkills: Map<String, Int>,
    selfReportedSkills: Map<String, Int>,
    expanded: Boolean,
    onToggleExpand: () -> Unit,
) {
    val completedMilestones = remember(company.id) { mutableStateListOf<Int>() }

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onToggleExpand)
            .testTag("company_card_${company.id}"),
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
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Icon(
                            Icons.Rounded.Business,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp),
                        )
                        Text(
                            text = "${company.name.uppercase()} · ${company.sector}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                        )
                    }
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(company.roleTitle, style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = company.salaryRangeInr,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.secondary,
                        fontWeight = FontWeight.Medium,
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "$matchPercent%",
                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                        color = if (matchPercent >= 75) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary,
                    )
                    Text("FIT", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }

            LinearProgressIndicator(
                progress = { (matchPercent / 100f).coerceIn(0f, 1f) },
                modifier = Modifier.fillMaxWidth().height(6.dp),
                color = if (matchPercent >= 75) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant,
            )

            Text(
                text = "Eligibility: ${company.eligibility}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
                text = "Internship: ${company.internshipTrack}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = "Source: ${company.salarySource} · Updated ${company.lastUpdated}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            if (expanded) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text(
                            text = "FUTURE SIMULATOR · EXISTING VS MISSING SKILLS",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                        )
                        company.requiredSkills.forEach { (skill, target) ->
                            val ev = demonstratedSkills[skill] ?: 0
                            val sr = selfReportedSkills[skill] ?: 0
                            val current = if (ev > 0) ev else sr
                            val missing = (target - current).coerceAtLeast(0)
                            val labelSuffix = if (ev > 0) "(verified)" else "(self)"
                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                ) {
                                    Text("$skill $labelSuffix", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium)
                                    Text(
                                        text = if (missing > 0) "$current / $target (need +$missing)" else "$current / $target ✓",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (missing > 0) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.secondary,
                                    )
                                }
                                LinearProgressIndicator(
                                    progress = { (current.toFloat() / target.coerceAtLeast(1)).coerceIn(0f, 1f) },
                                    modifier = Modifier.fillMaxWidth().height(5.dp),
                                    color = if (missing > 0) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.secondary,
                                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                                )
                            }
                        }
                    }
                }

                Text("PREPARATION MILESTONES (Preview Checklist)", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                company.milestones.forEachIndexed { idx, milestone ->
                    val checked = idx in completedMilestones
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                if (checked) completedMilestones.remove(idx) else completedMilestones.add(idx)
                            }
                            .padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Icon(
                            imageVector = if (checked) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                            contentDescription = if (checked) "Milestone checked" else "Milestone unchecked",
                            tint = if (checked) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outline,
                            modifier = Modifier.size(18.dp),
                        )
                        Text(
                            text = milestone,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text("RECOMMENDED PROJECT", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                        Text(company.recommendedProject, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium)
                    }
                }
            }
        }
    }
}

@Composable
private fun SkillSliderRow(label: String, value: Float, onChange: (Float) -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
            Text(
                "${value.toInt()}%",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
            )
        }
        Slider(
            value = value,
            onValueChange = onChange,
            valueRange = 0f..100f,
            modifier = Modifier.height(32.dp),
        )
    }
}

@Composable
private fun CareerCard(
    match: CareerMatchResult,
    isTarget: Boolean,
    expanded: Boolean,
    onToggleExpand: () -> Unit,
    onSetTarget: () -> Unit,
) {
    val uriHandler = LocalUriHandler.current
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            width = if (isTarget) 1.5.dp else 1.dp,
            color = if (isTarget) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant,
        ),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onToggleExpand)
            .testTag("career_card_${match.career.id}"),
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
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = MaterialTheme.colorScheme.primaryContainer,
                        ) {
                            Text(
                                text = match.career.trackTag,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                            )
                        }
                        if (isTarget) {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = MaterialTheme.colorScheme.secondaryContainer,
                            ) {
                                Text(
                                    text = "TARGET",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = match.career.title,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                        text = "${match.career.salaryRangeInr} (illustrative)",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }

                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "${match.matchPercent}%",
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                        color = if (match.matchPercent >= 75) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary,
                    )
                    Text(
                        text = "MATCH",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            LinearProgressIndicator(
                progress = { match.matchPercent / 100f },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp),
                color = if (match.matchPercent >= 75) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant,
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text("Interest ${match.interestScore}%", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("Skills ${match.skillScore}%", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("Marks ${match.marksScore}%", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }

            if (expanded) {
                Text(
                    text = match.career.summary,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )

                // Why it matches
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Text("WHY THIS MATCHES", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                        match.topReasons.forEach { reason ->
                            Text("• $reason", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
                        }
                    }
                }

                // Skill Gaps
                Text("SKILL GAP ANALYSIS", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                match.skillGaps.forEach { (skill, current, target) ->
                    val gap = (target - current).coerceAtLeast(0)
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Text(skill, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium)
                            Text(
                                text = if (gap > 0) "$current / $target (-$gap)" else "$current / $target ✓",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (gap > 0) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.secondary,
                            )
                        }
                        LinearProgressIndicator(
                            progress = { (current.toFloat() / target.coerceAtLeast(1)).coerceIn(0f, 1f) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(5.dp),
                            color = if (gap > 0) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.secondary,
                            trackColor = MaterialTheme.colorScheme.surfaceVariant,
                        )
                    }
                }

                // Future Radar demand sparkline
                Text(
                    "FUTURE RADAR DEMAND (Illustrative sample data)",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                DemandSparkline(series = match.career.demandSeries)

                // Project ideas
                Text("PORTFOLIO IDEAS", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                match.career.projectIdeas.forEach { idea ->
                    Text("→ $idea", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
                }

                // Official root learning links
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    match.career.learningSites.take(2).forEach { (name, url) ->
                        OutlinedButton(
                            onClick = { uriHandler.openUri(url) },
                            shape = RoundedCornerShape(10.dp),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                            modifier = Modifier.weight(1f),
                        ) {
                            Text(name, style = MaterialTheme.typography.labelSmall, maxLines = 1)
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(Icons.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(14.dp))
                        }
                    }
                }

                Button(
                    onClick = onSetTarget,
                    enabled = !isTarget,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("set_target_${match.career.id}"),
                ) {
                    Icon(
                        imageVector = if (isTarget) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(if (isTarget) "Active Target Career" else "Set as Target Career")
                }
            }
        }
    }
}

@Composable
private fun DemandSparkline(series: List<Int>) {
    val lineColor = MaterialTheme.colorScheme.primary
    val dotColor = MaterialTheme.colorScheme.secondary
    val gridColor = MaterialTheme.colorScheme.outlineVariant
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
        modifier = Modifier
            .fillMaxWidth()
            .height(68.dp),
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 14.dp, vertical = 12.dp)
        ) {
            if (series.size < 2) return@Canvas
            val minV = 40f
            val maxV = 100f
            val stepX = size.width / (series.size - 1)
            drawLine(gridColor, Offset(0f, size.height), Offset(size.width, size.height), strokeWidth = 1.dp.toPx())
            drawLine(gridColor, Offset(0f, size.height / 2f), Offset(size.width, size.height / 2f), strokeWidth = 1.dp.toPx())
            val path = Path()
            series.forEachIndexed { idx, v ->
                val x = idx * stepX
                val y = size.height * (1f - ((v - minV) / (maxV - minV)).coerceIn(0f, 1f))
                if (idx == 0) path.moveTo(x, y) else path.lineTo(x, y)
            }
            drawPath(path, color = lineColor, style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round))
            series.forEachIndexed { idx, v ->
                val x = idx * stepX
                val y = size.height * (1f - ((v - minV) / (maxV - minV)).coerceIn(0f, 1f))
                drawCircle(color = dotColor, radius = 4.dp.toPx(), center = Offset(x, y))
            }
        }
    }
}
