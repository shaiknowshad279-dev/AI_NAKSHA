package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Brush
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Brush
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.core.NakshaCopy
import com.example.core.configureAppCheck
import com.example.data.GeminiAiService
import com.example.data.NakshaEvidenceEngine
import com.example.data.NakshaRepository
import com.example.data.UiState
import com.example.data.UserProfile
import com.example.data.attemptAutoSignIn
import com.example.data.signOutUser
import com.example.ui.NakshaViewModel
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.CanvasStudioScreen
import com.example.ui.screens.CareersScreen
import com.example.ui.screens.CopilotScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.HubScreen
import com.example.ui.theme.AiNakshaTheme
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore

private enum class NakshaTab(
    val route: String,
    val labelKey: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
) {
    HOME("home", "tab_home", Icons.Rounded.Home, Icons.Outlined.Home),
    CAREERS("careers", "tab_careers", Icons.Rounded.Explore, Icons.Outlined.Explore),
    CANVAS("canvas", "tab_canvas", Icons.Rounded.Brush, Icons.Outlined.Brush),
    COPILOT("copilot", "tab_copilot", Icons.Rounded.AutoAwesome, Icons.Outlined.AutoAwesome),
    HUB("hub", "tab_hub", Icons.Rounded.GridView, Icons.Outlined.GridView),
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // STEP 1: Configure Firebase App Check with launch intent before UI or Firebase operations.
        configureAppCheck(this, intent)

        // STEP 2: Full edge-to-edge layout.
        enableEdgeToEdge()

        setContent {
            AiNakshaTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    AiNakshaRoot()
                }
            }
        }
    }
}

@Composable
private fun AiNakshaRoot() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }

    var currentUser by remember { mutableStateOf(Firebase.auth.currentUser) }
    var checkedAutoSignIn by remember { mutableStateOf(Firebase.auth.currentUser != null) }

    DisposableEffect(Unit) {
        val listener = FirebaseAuth.AuthStateListener { auth ->
            currentUser = auth.currentUser
        }
        Firebase.auth.addAuthStateListener(listener)
        onDispose { Firebase.auth.removeAuthStateListener(listener) }
    }

    LaunchedEffect(Unit) {
        if (!checkedAutoSignIn) {
            attemptAutoSignIn(
                context = context,
                credentialManager = credentialManager,
                scope = scope,
                onAuthSuccess = {
                    currentUser = Firebase.auth.currentUser
                    checkedAutoSignIn = true
                },
                onUnauthenticated = {
                    checkedAutoSignIn = true
                },
            )
        }
    }

    val user = currentUser
    if (user == null) {
        AuthScreen(onAuthSuccess = { currentUser = Firebase.auth.currentUser })
    } else {
        key(user.uid) {
            AuthenticatedWorkspace(
                currentUserId = user.uid,
                initialDisplayName = user.displayName ?: "Student",
                onSignOut = {
                    signOutUser(
                        credentialManager = credentialManager,
                        scope = scope,
                        onSignOutComplete = { currentUser = null },
                    )
                },
            )
        }
    }
}

@Composable
private fun AuthenticatedWorkspace(
    currentUserId: String,
    initialDisplayName: String,
    onSignOut: () -> Unit,
) {
    val vm: NakshaViewModel = viewModel(
        key = currentUserId,
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) { "APPLICATION_KEY missing" }
                val db = FirebaseFirestore.getInstance(app.getString(R.string.firestore_database_id))
                NakshaViewModel(
                    repository = NakshaRepository(db),
                    aiService = GeminiAiService(),
                    currentUserId = currentUserId,
                    initialDisplayName = initialDisplayName,
                )
            }
        },
    )

    val profileState by vm.profileState.collectAsStateWithLifecycle()
    val tasksState by vm.tasksState.collectAsStateWithLifecycle()
    val designsState by vm.designsState.collectAsStateWithLifecycle()
    val messagesState by vm.copilotMessagesState.collectAsStateWithLifecycle()
    val quizState by vm.quizAttemptsState.collectAsStateWithLifecycle()
    val interviewLogsState by vm.interviewLogsState.collectAsStateWithLifecycle()
    val projectsState by vm.projectsState.collectAsStateWithLifecycle()
    val challengesState by vm.challengesState.collectAsStateWithLifecycle()

    val copilotAiState by vm.copilotAiState.collectAsStateWithLifecycle()
    val interviewAiState by vm.interviewAiState.collectAsStateWithLifecycle()
    val canvasAiLoading by vm.canvasAiLoading.collectAsStateWithLifecycle()
    val canvasAiError by vm.canvasAiError.collectAsStateWithLifecycle()
    val lastGeneratedDesign by vm.lastGeneratedDesign.collectAsStateWithLifecycle()
    val toastMessage by vm.toastMessage.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(toastMessage) {
        val msg = toastMessage
        if (msg != null) {
            snackbarHostState.showSnackbar(msg)
            vm.clearToast()
        }
    }

    var currentTab by remember { mutableStateOf(NakshaTab.HOME) }
    if (currentTab != NakshaTab.HOME) {
        BackHandler { currentTab = NakshaTab.HOME }
    }

    val profile = (profileState as? UiState.Success)?.data ?: UserProfile(
        userId = currentUserId,
        displayName = initialDisplayName,
    )
    val tasks = (tasksState as? UiState.Success)?.data.orEmpty()
    val designs = (designsState as? UiState.Success)?.data.orEmpty()
    val messages = (messagesState as? UiState.Success)?.data.orEmpty()
    val attempts = (quizState as? UiState.Success)?.data.orEmpty()
    val interviewLogs = (interviewLogsState as? UiState.Success)?.data.orEmpty()
    val projects = (projectsState as? UiState.Success)?.data.orEmpty()
    val challenges = (challengesState as? UiState.Success)?.data.orEmpty()
    val demonstratedSkills = remember(attempts, challenges, projects, interviewLogs) {
        NakshaEvidenceEngine.computeDemonstratedSkills(attempts, challenges, projects, interviewLogs)
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 720.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(snackbarHostState) },
            bottomBar = {
                if (!useRail) {
                    NavigationBar(windowInsets = WindowInsets.navigationBars) {
                        NakshaTab.entries.forEach { tab ->
                            val selected = currentTab == tab
                            NavigationBarItem(
                                selected = selected,
                                onClick = { currentTab = tab },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = NakshaCopy.label(profile.language, tab.labelKey),
                                    )
                                },
                                label = {
                                    Text(
                                        text = NakshaCopy.label(profile.language, tab.labelKey),
                                        maxLines = 1,
                                    )
                                },
                                modifier = Modifier.testTag("nav_${tab.route}"),
                            )
                        }
                    }
                }
            },
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            ) {
                if (useRail) {
                    NavigationRail(
                        modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars),
                    ) {
                        NakshaTab.entries.forEach { tab ->
                            val selected = currentTab == tab
                            NavigationRailItem(
                                selected = selected,
                                onClick = { currentTab = tab },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = NakshaCopy.label(profile.language, tab.labelKey),
                                    )
                                },
                                label = {
                                    Text(NakshaCopy.label(profile.language, tab.labelKey))
                                },
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f)) {
                    when {
                        profileState is UiState.Loading -> {
                            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                CircularProgressIndicator()
                            }
                        }
                        profileState is UiState.Error -> {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(24.dp),
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(
                                    text = (profileState as UiState.Error).message,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.error,
                                )
                            }
                        }
                        else -> when (currentTab) {
                            NakshaTab.HOME -> HomeScreen(
                                profile = profile,
                                tasks = tasks,
                                attempts = attempts,
                                onToggleTask = { vm.toggleTask(it, profile.xp) },
                                onDeleteTask = { vm.deleteTask(it) },
                                onAddTask = { t, s, m, p, d -> vm.addTask(t, s, m, p, d) },
                                onTriggerRecovery = { vm.triggerStudyRecovery(profile) },
                                onLanguageChange = { vm.updateLanguage(it) },
                                onNavigateToCareers = { currentTab = NakshaTab.CAREERS },
                                onNavigateToCanvas = { currentTab = NakshaTab.CANVAS },
                                onNavigateToCopilot = { currentTab = NakshaTab.COPILOT },
                                onNavigateToHub = { currentTab = NakshaTab.HUB },
                            )
                            NakshaTab.CAREERS -> CareersScreen(
                                profile = profile,
                                demonstratedSkills = demonstratedSkills,
                                onSetTargetCareer = { vm.updateTargetCareer(it) },
                                onSaveSkills = { vm.updateSkillsAndInterests(it) },
                            )
                            NakshaTab.CANVAS -> CanvasStudioScreen(
                                profile = profile,
                                savedDesigns = designs,
                                aiLoading = canvasAiLoading,
                                aiError = canvasAiError,
                                lastGenerated = lastGeneratedDesign,
                                onConsumeGenerated = { vm.consumeGeneratedDesign() },
                                onClearAiError = { vm.clearCanvasAiError() },
                                onGenerateAi = { p, t, c -> vm.generateAiCanvasDesign(p, t, c) },
                                onSaveDesign = { vm.saveCanvasDesign(it) },
                                onDeleteDesign = { vm.deleteCanvasDesign(it) },
                            )
                            NakshaTab.COPILOT -> CopilotScreen(
                                profile = profile,
                                messages = messages,
                                streamState = copilotAiState,
                                onSendPrompt = { mode, prompt ->
                                    vm.askCopilot(mode, prompt, messages, profile.language)
                                },
                                onClearChat = { vm.clearCopilotChat(messages) },
                            )
                            NakshaTab.HUB -> HubScreen(
                                profile = profile,
                                tasks = tasks,
                                attempts = attempts,
                                interviewLogs = interviewLogs,
                                projects = projects,
                                challenges = challenges,
                                designs = designs,
                                interviewAiState = interviewAiState,
                                onQuizCompleted = { subj, correct, total ->
                                    vm.recordQuizAttempt(subj, correct, total, profile.xp)
                                },
                                onSubmitInterview = { careerId, title, q, kw, ans ->
                                    vm.submitMockInterview(careerId, title, q, kw, ans, profile.xp)
                                },
                                onAddProject = { title, desc, skills, repo ->
                                    vm.addPassportProject(title, desc, skills, repo, profile.xp)
                                },
                                onDeleteProject = { vm.deletePassportProject(it) },
                                onSubmitChallenge = { challenge, language, solutionText ->
                                    vm.submitCodingChallenge(
                                        challengeId = challenge.id,
                                        skill = challenge.skill,
                                        language = language,
                                        solutionText = solutionText,
                                        keywords = challenge.expectedKeywords,
                                        xpReward = challenge.xpReward,
                                        currentXp = profile.xp,
                                    )
                                },
                                onUpdateProfilePreferences = { name, stage, pref, mins ->
                                    vm.updateProfilePreferences(name, stage, pref, mins)
                                },
                                onRoleViewChange = { vm.updateRoleView(it) },
                                onApplyPreset = { vm.applyPreset(it, profile) },
                                onToggleLeaderboardOptIn = { vm.toggleLeaderboardOptIn(it) },
                                onSignOut = onSignOut,
                            )
                        }
                    }
                }
            }
        }
    }
}
