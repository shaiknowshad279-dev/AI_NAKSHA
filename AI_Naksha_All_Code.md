# AI Naksha — Complete Source Code

Combined bundle of all **46** source, configuration, Firestore rules, and test files.

> **Note:** Firebase project config files (`app/google-services.json` and `app/src/main/res/values/firebase_applet_config.xml`) and binary assets (icons, images, fonts) are intentionally excluded. Use the project ZIP export for the full runnable Android project.

## Table of Contents

- [app/build.gradle.kts](#appbuildgradlekts)
- [app/src/androidTest/java/com/example/ExampleInstrumentedTest.kt](#appsrcandroidtestjavacomexampleexampleinstrumentedtestkt)
- [app/src/main/AndroidManifest.xml](#appsrcmainandroidmanifestxml)
- [app/src/main/java/com/example/MainActivity.kt](#appsrcmainjavacomexamplemainactivitykt)
- [app/src/main/java/com/example/core/AppCheckHelper.kt](#appsrcmainjavacomexamplecoreappcheckhelperkt)
- [app/src/main/java/com/example/core/FirestoreErrorHandler.kt](#appsrcmainjavacomexamplecorefirestoreerrorhandlerkt)
- [app/src/main/java/com/example/core/Strings.kt](#appsrcmainjavacomexamplecorestringskt)
- [app/src/main/java/com/example/data/CareerEngine.kt](#appsrcmainjavacomexampledatacareerenginekt)
- [app/src/main/java/com/example/data/GeminiAiService.kt](#appsrcmainjavacomexampledatageminiaiservicekt)
- [app/src/main/java/com/example/data/GoogleAuthHelper.kt](#appsrcmainjavacomexampledatagoogleauthhelperkt)
- [app/src/main/java/com/example/data/Models.kt](#appsrcmainjavacomexampledatamodelskt)
- [app/src/main/java/com/example/data/NakshaRepository.kt](#appsrcmainjavacomexampledatanaksharepositorykt)
- [app/src/main/java/com/example/data/PdfFeaturesData.kt](#appsrcmainjavacomexampledatapdffeaturesdatakt)
- [app/src/main/java/com/example/ui/NakshaViewModel.kt](#appsrcmainjavacomexampleuinakshaviewmodelkt)
- [app/src/main/java/com/example/ui/screens/AuthScreen.kt](#appsrcmainjavacomexampleuiscreensauthscreenkt)
- [app/src/main/java/com/example/ui/screens/CanvasStudioScreen.kt](#appsrcmainjavacomexampleuiscreenscanvasstudioscreenkt)
- [app/src/main/java/com/example/ui/screens/CareersScreen.kt](#appsrcmainjavacomexampleuiscreenscareersscreenkt)
- [app/src/main/java/com/example/ui/screens/CopilotScreen.kt](#appsrcmainjavacomexampleuiscreenscopilotscreenkt)
- [app/src/main/java/com/example/ui/screens/HomeScreen.kt](#appsrcmainjavacomexampleuiscreenshomescreenkt)
- [app/src/main/java/com/example/ui/screens/HubScreen.kt](#appsrcmainjavacomexampleuiscreenshubscreenkt)
- [app/src/main/java/com/example/ui/screens/PassportAndAssessSections.kt](#appsrcmainjavacomexampleuiscreenspassportandassesssectionskt)
- [app/src/main/java/com/example/ui/theme/Color.kt](#appsrcmainjavacomexampleuithemecolorkt)
- [app/src/main/java/com/example/ui/theme/Theme.kt](#appsrcmainjavacomexampleuithemethemekt)
- [app/src/main/java/com/example/ui/theme/Type.kt](#appsrcmainjavacomexampleuithemetypekt)
- [app/src/main/res/drawable/ic_launcher_background.xml](#appsrcmainresdrawableic-launcher-backgroundxml)
- [app/src/main/res/drawable/ic_launcher_foreground.xml](#appsrcmainresdrawableic-launcher-foregroundxml)
- [app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml](#appsrcmainresmipmap-anydpi-v26ic-launcherxml)
- [app/src/main/res/mipmap-anydpi-v26/ic_launcher_round.xml](#appsrcmainresmipmap-anydpi-v26ic-launcher-roundxml)
- [app/src/main/res/values/colors.xml](#appsrcmainresvaluescolorsxml)
- [app/src/main/res/values/strings.xml](#appsrcmainresvaluesstringsxml)
- [app/src/main/res/values/themes.xml](#appsrcmainresvaluesthemesxml)
- [app/src/main/res/xml/backup_rules.xml](#appsrcmainresxmlbackup-rulesxml)
- [app/src/main/res/xml/data_extraction_rules.xml](#appsrcmainresxmldata-extraction-rulesxml)
- [app/src/test/java/com/example/ExampleRobolectricTest.kt](#appsrctestjavacomexampleexamplerobolectrictestkt)
- [app/src/test/java/com/example/ExampleUnitTest.kt](#appsrctestjavacomexampleexampleunittestkt)
- [app/src/test/resources/robolectric.properties](#appsrctestresourcesrobolectricproperties)
- [build.gradle.kts](#buildgradlekts)
- [firebase-blueprint.json](#firebase-blueprintjson)
- [firebase.json](#firebasejson)
- [firestore.rules](#firestorerules)
- [firestore.test.js](#firestoretestjs)
- [gradle/libs.versions.toml](#gradlelibsversionstoml)
- [gradle/wrapper/gradle-wrapper.properties](#gradlewrappergradle-wrapperproperties)
- [gradle.properties](#gradleproperties)
- [metadata.json](#metadatajson)
- [settings.gradle.kts](#settingsgradlekts)

---

## app/build.gradle.kts

```kotlin
import com.google.gms.googleservices.GoogleServicesPlugin.MissingGoogleServicesStrategy

plugins {
  alias(libs.plugins.android.application)
  alias(libs.plugins.kotlin.compose)
  alias(libs.plugins.google.devtools.ksp)
  alias(libs.plugins.secrets)
  alias(libs.plugins.google.services)
}

android {
  namespace = "com.example"
  compileSdk { version = release(37) { minorApiLevel = 0 } }

  defaultConfig {
    applicationId = "com.aistudio.ainaksha.k7m4px"
    minSdk = 24
    targetSdk = 37
    versionCode = 1
    versionName = "1.0"

    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
  }

  // Do not remove or modify these signingConfigs. They are necessary for building, installing,
  // and updating Android apps in AI Studio.
  signingConfigs {
    create("release") {
      val keystorePath = System.getenv("KEYSTORE_PATH") ?: "${rootDir}/my-upload-key.jks"
      storeFile = file(keystorePath)
      storePassword = System.getenv("STORE_PASSWORD")
      keyAlias = "upload"
      keyPassword = System.getenv("KEY_PASSWORD")
    }
    create("debugConfig") {
      storeFile = file("${rootDir}/debug.keystore")
      storePassword = "android"
      keyAlias = "androiddebugkey"
      keyPassword = "android"
    }
  }

  buildTypes {
    release {
      isCrunchPngs = false
      isMinifyEnabled = false
      proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
      // Do not remove or modify this signingConfig assignment. It is necessary for Android apps in
      // AI Studio.
      signingConfig = signingConfigs.getByName("release")
    }
    debug {
      // Do not remove or modify this signingConfig assignment. It is necessary for Android apps in
      // AI Studio.
      signingConfig = signingConfigs.getByName("debugConfig")
    }
  }
  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
  }
  buildFeatures {
    compose = true
    buildConfig = true
  }
  testOptions { unitTests { isIncludeAndroidResources = true } }
  dependenciesInfo {
    includeInApk = false
    includeInBundle = true
  }
}

// Configure the Secrets Gradle Plugin to use .env and .env.example files
// to match the convention used in Web projects.
secrets {
  propertiesFileName = ".env"
  defaultPropertiesFileName = ".env.example"
  ignoreList.add("FIREBASE_APPCHECK_DEBUG_TOKEN")
}

googleServices { missingGoogleServicesStrategy = MissingGoogleServicesStrategy.WARN }

// Some unused dependencies are commented out below instead of being removed.
// This makes it easy to add them back in the future if needed.
dependencies {
  implementation(platform(libs.androidx.compose.bom))
  implementation(platform(libs.firebase.bom))
  // implementation(libs.accompanist.permissions)
  implementation(libs.androidx.activity.compose)
  // implementation(libs.androidx.camera.camera2)
  // implementation(libs.androidx.camera.core)
  // implementation(libs.androidx.camera.lifecycle)
  // implementation(libs.androidx.camera.view)
  implementation(libs.androidx.compose.material.icons.core)
  implementation(libs.androidx.compose.material.icons.extended)
  implementation(libs.androidx.compose.material3)
  implementation(libs.androidx.compose.ui)
  implementation(libs.androidx.compose.ui.graphics)
  implementation(libs.androidx.compose.ui.tooling.preview)
  implementation(libs.androidx.core.ktx)
  // implementation(libs.androidx.datastore.preferences)
  implementation(libs.androidx.lifecycle.runtime.compose)
  implementation(libs.androidx.lifecycle.runtime.ktx)
  implementation(libs.androidx.lifecycle.viewmodel.compose)
  implementation(libs.androidx.navigation.compose)
  // implementation(libs.androidx.room.ktx)
  // implementation(libs.androidx.room.runtime)
  implementation(libs.coil.compose)
  // implementation(libs.converter.moshi)
  implementation(libs.firebase.ai)
  implementation(libs.firebase.firestore)
  implementation(libs.firebase.auth)
  implementation(libs.androidx.credentials)
  implementation(libs.androidx.credentials.play.services)
  implementation(libs.googleid)
  implementation(libs.firebase.appcheck.recaptcha)
  implementation(libs.firebase.appcheck.debug)
  implementation(libs.kotlinx.coroutines.android)
  implementation(libs.kotlinx.coroutines.core)
  // implementation(libs.logging.interceptor)
  // implementation(libs.moshi.kotlin)
  // implementation(libs.okhttp)
  // implementation(libs.play.services.location)
  // implementation(libs.retrofit)
  testImplementation(libs.androidx.compose.ui.test.junit4)
  testImplementation(libs.androidx.core)
  testImplementation(libs.androidx.junit)
  testImplementation(libs.junit)
  testImplementation(libs.kotlinx.coroutines.test)
  testImplementation(libs.robolectric)
  androidTestImplementation(platform(libs.androidx.compose.bom))
  androidTestImplementation(libs.androidx.compose.ui.test.junit4)
  androidTestImplementation(libs.androidx.espresso.core)
  androidTestImplementation(libs.androidx.junit)
  androidTestImplementation(libs.androidx.runner)
  debugImplementation(libs.androidx.compose.ui.test.manifest)
  debugImplementation(libs.androidx.compose.ui.tooling)
  // "ksp"(libs.androidx.room.compiler)
  // "ksp"(libs.moshi.kotlin.codegen)
}
```

## app/src/androidTest/java/com/example/ExampleInstrumentedTest.kt

```kotlin
package com.example

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Instrumented test, which will execute on an Android device.
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
@RunWith(AndroidJUnit4::class)
class ExampleInstrumentedTest {
  @Test
  fun useAppContext() {
    // Context of the app under test.
    val appContext = InstrumentationRegistry.getInstrumentation().targetContext
    assertEquals(BuildConfig.APPLICATION_ID, appContext.packageName)
  }
}
```

## app/src/main/AndroidManifest.xml

```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools">

    <uses-permission android:name="android.permission.INTERNET" />

    <application
        android:allowBackup="true"
        android:dataExtractionRules="@xml/data_extraction_rules"
        android:fullBackupContent="@xml/backup_rules"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:roundIcon="@mipmap/ic_launcher_round"
        android:supportsRtl="true"
        android:theme="@style/Theme.MyApplication">
        <activity
            android:name=".MainActivity"
            android:exported="true"
            android:label="@string/app_name"
            android:theme="@style/Theme.MyApplication">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />

                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>
    </application>

</manifest>
```

## app/src/main/java/com/example/MainActivity.kt

```kotlin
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
```

## app/src/main/java/com/example/core/AppCheckHelper.kt

```kotlin
package com.example.core

import android.content.Context
import android.content.Intent
import android.util.Log
import com.example.BuildConfig
import com.google.firebase.FirebaseApp
import com.google.firebase.appcheck.FirebaseAppCheck
import com.google.firebase.appcheck.debug.DebugAppCheckProviderFactory
import com.google.firebase.appcheck.recaptcha.RecaptchaAppCheckProviderFactory

private const val TAG = "AppCheckInit"
private const val DEBUG_TOKEN_EXTRA = "FIREBASE_APPCHECK_DEBUG_TOKEN"
private const val DEBUG_STORE_PREFIX = "com.google.firebase.appcheck.debug.store."
private const val DEBUG_SECRET_KEY = "com.google.firebase.appcheck.debug.DEBUG_SECRET"
private const val RECAPTCHA_SITE_KEY_RES = "recaptcha_site_key"

fun configureAppCheck(context: Context, intent: Intent?) {
    try {
        if (FirebaseApp.getApps(context).isEmpty()) {
            FirebaseApp.initializeApp(context)
        }

        if (BuildConfig.DEBUG) {
            val debugToken = intent?.getStringExtra(DEBUG_TOKEN_EXTRA)
            if (!debugToken.isNullOrEmpty()) {
                val persistenceKey = FirebaseApp.getInstance().persistenceKey
                val prefs = context.getSharedPreferences(
                    "$DEBUG_STORE_PREFIX$persistenceKey",
                    Context.MODE_PRIVATE
                )
                // Synchronous commit() is required before DebugAppCheckProviderFactory initializes.
                prefs.edit()
                    .putString(DEBUG_SECRET_KEY, debugToken)
                    .commit()
                Log.d(TAG, "App Check debug secret configured successfully.")
            } else {
                Log.w(TAG, "No debug token found in Intent extra.")
            }

            FirebaseAppCheck.getInstance().installAppCheckProviderFactory(
                DebugAppCheckProviderFactory.getInstance()
            )
            Log.d(TAG, "DebugAppCheckProviderFactory installed.")
        } else {
            val resId = context.resources.getIdentifier(RECAPTCHA_SITE_KEY_RES, "string", context.packageName)
            if (resId != 0) {
                val siteKey = context.getString(resId)
                if (siteKey.isNotBlank()) {
                    FirebaseAppCheck.getInstance().installAppCheckProviderFactory(
                        RecaptchaAppCheckProviderFactory.getInstance(siteKey)
                    )
                    Log.d(TAG, "RecaptchaAppCheckProviderFactory installed.")
                } else {
                    Log.e(TAG, "recaptcha_site_key resource string is blank.")
                }
            } else {
                Log.e(TAG, "recaptcha_site_key string resource not found in package.")
            }
        }
    } catch (e: Exception) {
        Log.e(TAG, "Failed to initialize Firebase App Check", e)
    }
}
```

## app/src/main/java/com/example/core/FirestoreErrorHandler.kt

```kotlin
package com.example.core

import android.util.Log
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import org.json.JSONArray
import org.json.JSONObject

enum class OperationType(val value: String) {
    CREATE("create"),
    UPDATE("update"),
    DELETE("delete"),
    LIST("list"),
    GET("get"),
    WRITE("write"),
}

fun handleFirestoreError(exception: Throwable, operationType: OperationType, path: String?): String {
    val causes = generateSequence(exception) { it.cause }
    val rootError = causes.firstOrNull { it is FirebaseFirestoreException }
        ?: causes.firstOrNull { it !is CancellationException }
        ?: exception

    val currentUser = try {
        FirebaseAuth.getInstance().currentUser
    } catch (_: Exception) {
        null
    }

    val providerInfoList = currentUser?.providerData?.map { provider ->
        JSONObject().apply {
            put("providerId", provider.providerId)
            put("email", provider.email)
        }
    } ?: emptyList()

    val authInfoJson = JSONObject().apply {
        put("userId", currentUser?.uid)
        put("email", currentUser?.email)
        put("emailVerified", currentUser?.isEmailVerified)
        put("tenantId", currentUser?.tenantId)
        put("providerInfo", JSONArray(providerInfoList))
    }

    val errorInfoJson = JSONObject().apply {
        put("error", rootError.message ?: rootError.toString())
        put("operationType", operationType.value)
        put("path", path)
        put("authInfo", authInfoJson)
    }

    val jsonString = errorInfoJson.toString()
    Log.e("FirestoreError", "Firestore Error: $jsonString")
    return jsonString
}
```

## app/src/main/java/com/example/core/Strings.kt

```kotlin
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
```

## app/src/main/java/com/example/data/CareerEngine.kt

```kotlin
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
```

## app/src/main/java/com/example/data/GeminiAiService.kt

```kotlin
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
```

## app/src/main/java/com/example/data/GoogleAuthHelper.kt

```kotlin
package com.example.data

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.util.Log
import androidx.credentials.ClearCredentialStateRequest
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.GetCredentialCancellationException
import com.example.R
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GetSignInWithGoogleOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential.Companion.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
import com.google.firebase.Firebase
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.auth
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext

tailrec fun Context?.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}

fun attemptAutoSignIn(
    context: Context,
    credentialManager: CredentialManager,
    onAuthSuccess: () -> Unit,
    onUnauthenticated: () -> Unit,
    scope: CoroutineScope,
) {
    if (Firebase.auth.currentUser != null) {
        onAuthSuccess()
        return
    }
    val activity = context.findActivity() ?: run {
        onUnauthenticated()
        return
    }
    val clientId = try {
        context.getString(R.string.default_web_client_id)
    } catch (_: Exception) {
        onUnauthenticated()
        return
    }
    val googleIdOption = GetGoogleIdOption.Builder()
        .setFilterByAuthorizedAccounts(true)
        .setServerClientId(clientId)
        .setAutoSelectEnabled(true)
        .build()
    val request = GetCredentialRequest.Builder()
        .addCredentialOption(googleIdOption)
        .build()

    scope.launch {
        try {
            val credential = credentialManager.getCredential(activity, request).credential
            if (credential is CustomCredential && credential.type == TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
                val idToken = GoogleIdTokenCredential.createFrom(credential.data).idToken
                Firebase.auth.signInWithCredential(GoogleAuthProvider.getCredential(idToken, null)).await()
                onAuthSuccess()
            } else {
                onUnauthenticated()
            }
        } catch (e: CancellationException) {
            throw e
        } catch (_: Exception) {
            onUnauthenticated()
        }
    }
}

fun onGoogleSignInClicked(
    context: Context,
    credentialManager: CredentialManager,
    scope: CoroutineScope,
    onAuthSuccess: () -> Unit,
    onAuthError: (String) -> Unit,
    onAuthCancelled: () -> Unit = {},
) {
    val activity = context.findActivity() ?: run {
        onAuthError("Unable to launch Google Sign-In without an Activity context.")
        return
    }
    val clientId = try {
        context.getString(R.string.default_web_client_id)
    } catch (_: Exception) {
        onAuthError("Google Sign-In configuration missing.")
        return
    }
    val signInOption = GetSignInWithGoogleOption.Builder(serverClientId = clientId).build()
    val request = GetCredentialRequest.Builder()
        .addCredentialOption(signInOption)
        .build()

    scope.launch {
        try {
            val credential = credentialManager.getCredential(activity, request).credential
            if (credential is CustomCredential && credential.type == TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
                val idToken = GoogleIdTokenCredential.createFrom(credential.data).idToken
                Firebase.auth.signInWithCredential(GoogleAuthProvider.getCredential(idToken, null)).await()
                onAuthSuccess()
            } else {
                onAuthError("Unexpected credential type received.")
            }
        } catch (e: GetCredentialCancellationException) {
            Log.w("Auth", "Google Sign-In cancelled or dismissed: ${e.message}", e)
            onAuthCancelled()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e("Auth", "Google Sign-In failed", e)
            onAuthError(e.localizedMessage ?: "Google Sign-In failed. Please try again.")
        }
    }
}

fun signOutUser(
    credentialManager: CredentialManager,
    scope: CoroutineScope,
    onSignOutComplete: () -> Unit = {},
) {
    scope.launch {
        withContext(NonCancellable) {
            try {
                credentialManager.clearCredentialState(ClearCredentialStateRequest())
            } catch (e: Exception) {
                Log.w("Auth", "Failed to clear credential state: ${e.message}")
            } finally {
                Firebase.auth.signOut()
                onSignOutComplete()
            }
        }
    }
}
```

## app/src/main/java/com/example/data/Models.kt

```kotlin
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

```

## app/src/main/java/com/example/data/NakshaRepository.kt

```kotlin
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
```

## app/src/main/java/com/example/data/PdfFeaturesData.kt

```kotlin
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
```

## app/src/main/java/com/example/ui/NakshaViewModel.kt

```kotlin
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
```

## app/src/main/java/com/example/ui/screens/AuthScreen.kt

```kotlin
package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Brush
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Login
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import coil.compose.AsyncImage
import com.example.R
import com.example.data.onGoogleSignInClicked

@Composable
fun AuthScreen(onAuthSuccess: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_auth_hero_1798303649794)
    } else {
        null
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.background,
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.25f),
                        MaterialTheme.colorScheme.background,
                    )
                )
            )
            .windowInsetsPadding(WindowInsets.safeDrawing),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 560.dp)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            val logoPreviewPainter = if (LocalInspectionMode.current) {
                painterResource(R.drawable.img_naksha_logo)
            } else {
                null
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = androidx.compose.ui.graphics.Color(0xFFFDFFFC),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                ) {
                    AsyncImage(
                        model = R.drawable.img_naksha_logo,
                        contentDescription = "AI Naksha Learning Platform logo",
                        placeholder = logoPreviewPainter,
                        error = logoPreviewPainter,
                        modifier = Modifier
                            .size(56.dp)
                            .padding(4.dp)
                            .clip(RoundedCornerShape(10.dp)),
                        contentScale = ContentScale.Fit,
                    )
                }
                Text(
                    text = "EN · हिं · తె",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            Surface(
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                tonalElevation = 2.dp,
                modifier = Modifier.fillMaxWidth(),
            ) {
                AsyncImage(
                    model = R.drawable.img_auth_hero_1798303649794,
                    contentDescription = "AI Naksha career roadmap illustration",
                    placeholder = previewPainter,
                    error = previewPainter,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 9f)
                        .clip(RoundedCornerShape(24.dp)),
                    contentScale = ContentScale.Crop,
                )
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(
                    text = "Map Every Skill.\nDesign Your Future.",
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.onBackground,
                    textAlign = TextAlign.Center,
                )
                Text(
                    text = "Explainable career matching, adaptive study plans, Gemini AI Copilot, and a Canva-style visual roadmap studio.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )
            }

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                FeatureRow(
                    icon = Icons.Rounded.Explore,
                    title = "40 / 35 / 25 Career Engine",
                    subtitle = "Transparent Java, C++, Python, AI & Game Dev matching",
                )
                FeatureRow(
                    icon = Icons.Rounded.Brush,
                    title = "Canvas AI Visual Studio",
                    subtitle = "Generate & drag-edit roadmaps, mind maps, and posters",
                )
                FeatureRow(
                    icon = Icons.Rounded.AutoAwesome,
                    title = "Gemini Copilot & Interviews",
                    subtitle = "Explain code, find bugs, and get live answer feedback",
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            if (errorMessage != null) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.errorContainer,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = errorMessage ?: "",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.padding(12.dp),
                    )
                }
            }

            Button(
                onClick = {
                    errorMessage = null
                    isLoading = true
                    onGoogleSignInClicked(
                        context = context,
                        credentialManager = credentialManager,
                        scope = scope,
                        onAuthSuccess = {
                            isLoading = false
                            onAuthSuccess()
                        },
                        onAuthError = { msg ->
                            isLoading = false
                            errorMessage = msg
                        },
                        onAuthCancelled = {
                            isLoading = false
                        },
                    )
                },
                enabled = !isLoading,
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("google_sign_in_button"),
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(22.dp),
                        color = MaterialTheme.colorScheme.onPrimary,
                        strokeWidth = 2.dp,
                    )
                } else {
                    Icon(
                        imageVector = Icons.Rounded.Login,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp),
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "Sign in with Google",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold),
                    )
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.School,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(16.dp),
                )
                Text(
                    text = "Synced privately to your Google account via Firestore",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Text(
                text = com.example.data.NakshaEvidenceEngine.RESPONSIBLE_USE_NOTE,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Composable
private fun FeatureRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp),
                )
            }
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}
```

## app/src/main/java/com/example/ui/screens/CanvasStudioScreen.kt

```kotlin
package com.example.ui.screens

import android.content.Intent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.CanvasDesign
import com.example.data.CanvasNode
import com.example.data.CareerEngine
import com.example.data.UserProfile
import kotlin.math.roundToInt

/**
 * Interactive Canva-style AI Visual Studio ("Canvas AI").
 * Combines a drag-and-edit blueprint canvas with Gemini AI structured layout generation
 * and Firestore cloud design persistence.
 */
@Composable
fun CanvasStudioScreen(
    profile: UserProfile,
    savedDesigns: List<CanvasDesign>,
    aiLoading: Boolean,
    aiError: String?,
    lastGenerated: CanvasDesign?,
    onConsumeGenerated: () -> Unit,
    onClearAiError: () -> Unit,
    onGenerateAi: (prompt: String, templateType: String, targetCareerTitle: String) -> Unit,
    onSaveDesign: (CanvasDesign) -> Unit,
    onDeleteDesign: (String) -> Unit,
) {
    val context = LocalContext.current
    val targetCareerTitle = remember(profile.targetCareerId) {
        CareerEngine.careers.firstOrNull { it.id == profile.targetCareerId }?.title ?: "AI & ML Engineer"
    }

    var activeDesignId by remember { mutableStateOf("") }
    var designTitle by remember { mutableStateOf("My $targetCareerTitle Roadmap") }
    var tagline by remember { mutableStateOf("Drag cards to arrange · AI Generate to remix") }
    var templateType by remember { mutableStateOf("ROADMAP") }
    var paletteKey by remember { mutableStateOf("COBALT_BLUEPRINT") }
    var aiPrompt by remember { mutableStateOf("6-month $targetCareerTitle roadmap with projects") }
    var aiGenerated by remember { mutableStateOf(false) }

    val nodes = remember {
        mutableStateListOf<CanvasNode>().apply {
            addAll(CareerEngine.starterCanvasNodes("ROADMAP"))
        }
    }
    var selectedNodeId by remember { mutableStateOf<String?>(null) }
    var editingNode by remember { mutableStateOf<CanvasNode?>(null) }

    // Load newly generated Gemini AI layout immediately onto the interactive canvas
    LaunchedEffect(lastGenerated) {
        if (lastGenerated != null) {
            activeDesignId = lastGenerated.id
            designTitle = lastGenerated.title
            tagline = lastGenerated.tagline
            templateType = lastGenerated.templateType
            paletteKey = lastGenerated.paletteKey
            aiGenerated = true
            nodes.clear()
            nodes.addAll(lastGenerated.parsedNodes())
            selectedNodeId = nodes.firstOrNull()?.nodeId
            onConsumeGenerated()
        }
    }

    val palette = remember(paletteKey) {
        CareerEngine.canvasPalettes.firstOrNull { it.key == paletteKey }
            ?: CareerEngine.canvasPalettes.first()
    }
    val canvasBg = parseHexColor(palette.backgroundHex, Color(0xFF141A2E))
    val gridLine = parseHexColor(palette.gridHex, Color(0xFF243054))
    val canvasInk = parseHexColor(palette.inkHex, Color.White)

    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_canvas_studio_1798303652834)
    } else {
        null
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(108.dp)
                    .clip(RoundedCornerShape(20.dp)),
            ) {
                AsyncImage(
                    model = R.drawable.img_canvas_studio_1798303652834,
                    contentDescription = "Canvas AI design studio header",
                    placeholder = previewPainter,
                    error = previewPainter,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xB3141A2E))
                        .padding(16.dp),
                    contentAlignment = Alignment.BottomStart,
                ) {
                    Column {
                        Text(
                            text = "CANVAS AI STUDIO",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color(0xFFF6B73C),
                        )
                        Text(
                            text = "Design Roadmaps, Mind Maps & Posters",
                            style = MaterialTheme.typography.titleLarge,
                            color = Color.White,
                        )
                    }
                }
            }
        }

        // AI prompt bar
        item {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(listOf("ROADMAP", "MINDMAP", "PITCH", "BADGE")) { t ->
                            FilterChip(
                                selected = templateType == t,
                                onClick = {
                                    templateType = t
                                    nodes.clear()
                                    nodes.addAll(CareerEngine.starterCanvasNodes(t))
                                    activeDesignId = ""
                                    aiGenerated = false
                                    selectedNodeId = null
                                },
                                label = { Text(t, style = MaterialTheme.typography.labelSmall) },
                                modifier = Modifier.testTag("canvas_template_$t"),
                            )
                        }
                    }

                    OutlinedTextField(
                        value = aiPrompt,
                        onValueChange = {
                            aiPrompt = it
                            if (aiError != null) onClearAiError()
                        },
                        label = { Text("Describe your poster or roadmap") },
                        placeholder = { Text("e.g. Java Developer 90-day sprint poster") },
                        maxLines = 2,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("canvas_ai_prompt_input"),
                    )

                    if (aiError != null) {
                        Text(
                            text = aiError,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error,
                        )
                    }

                    Button(
                        onClick = { onGenerateAi(aiPrompt, templateType, targetCareerTitle) },
                        enabled = !aiLoading,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("canvas_ai_generate_button"),
                    ) {
                        if (aiLoading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                strokeWidth = 2.dp,
                                color = MaterialTheme.colorScheme.onPrimary,
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Generating layout with Gemini AI...")
                        } else {
                            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("AI Generate Design")
                        }
                    }
                }
            }
        }

        // Palette swatches + edit title toolbar
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    CareerEngine.canvasPalettes.forEach { pal ->
                        val bg = parseHexColor(pal.backgroundHex, Color(0xFF141A2E))
                        val isSelected = paletteKey == pal.key
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(bg)
                                .border(
                                    width = if (isSelected) 3.dp else 1.dp,
                                    color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline,
                                    shape = CircleShape,
                                )
                                .clickable { paletteKey = pal.key }
                                .testTag("palette_${pal.key}"),
                        )
                    }
                }

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    OutlinedButton(
                        onClick = {
                            val idx = nodes.size + 1
                            val newNode = CanvasNode(
                                nodeId = "custom_${System.currentTimeMillis()}",
                                title = "Step $idx",
                                body = "Tap edit to customize",
                                xRatio = 0.22f,
                                yRatio = ((idx * 0.12f) % 0.65f) + 0.08f,
                                colorHex = palette.swatches[idx % palette.swatches.size],
                                shape = "ROUNDED",
                            )
                            if (nodes.size < 20) {
                                nodes.add(newNode)
                                selectedNodeId = newNode.nodeId
                            }
                        },
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                        modifier = Modifier.testTag("canvas_add_node_button"),
                    ) {
                        Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Card", style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }

        // Interactive draggable Canva-style Blueprint Board
        item {
            Surface(
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outlineVariant),
                tonalElevation = 2.dp,
                modifier = Modifier.fillMaxWidth(),
            ) {
                BoxWithConstraints(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(3f / 4f)
                        .background(canvasBg),
                ) {
                    val density = LocalDensity.current
                    val boardWidthPx = with(density) { maxWidth.toPx() }
                    val boardHeightPx = with(density) { maxHeight.toPx() }
                    val headerOffsetPx = with(density) { 68.dp.toPx() }
                    val playableHeightPx = (boardHeightPx - headerOffsetPx).coerceAtLeast(100f)

                    // Blueprint grid & curved connector lines between sequential cards
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val step = 28.dp.toPx()
                        var gx = 0f
                        while (gx < size.width) {
                            drawLine(gridLine.copy(alpha = 0.55f), Offset(gx, 0f), Offset(gx, size.height), strokeWidth = 1f)
                            gx += step
                        }
                        var gy = 0f
                        while (gy < size.height) {
                            drawLine(gridLine.copy(alpha = 0.55f), Offset(0f, gy), Offset(size.width, gy), strokeWidth = 1f)
                            gy += step
                        }

                        // Curved connector paths between consecutive nodes
                        val nodeList = nodes.toList()
                        for (i in 0 until nodeList.size - 1) {
                            val a = nodeList[i]
                            val b = nodeList[i + 1]
                            val startX = a.xRatio * boardWidthPx + 66.dp.toPx()
                            val startY = headerOffsetPx + a.yRatio * playableHeightPx + 34.dp.toPx()
                            val endX = b.xRatio * boardWidthPx + 66.dp.toPx()
                            val endY = headerOffsetPx + b.yRatio * playableHeightPx + 34.dp.toPx()
                            val midY = (startY + endY) / 2f
                            val path = Path().apply {
                                moveTo(startX, startY)
                                cubicTo(startX, midY, endX, midY, endX, endY)
                            }
                            drawPath(
                                path = path,
                                color = canvasInk.copy(alpha = 0.42f),
                                style = Stroke(width = 2.5.dp.toPx()),
                            )
                        }
                    }

                    // Poster header overlay
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = designTitle,
                                style = MaterialTheme.typography.titleLarge,
                                color = canvasInk,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f),
                            )
                            Text(
                                text = if (aiGenerated) "AI · $templateType" else templateType,
                                style = MaterialTheme.typography.labelSmall,
                                color = parseHexColor(palette.swatches.getOrElse(2) { "#F6B73C" }, Color(0xFFF6B73C)),
                            )
                        }
                        Text(
                            text = tagline,
                            style = MaterialTheme.typography.bodySmall,
                            color = canvasInk.copy(alpha = 0.78f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }

                    // Draggable interactive node cards
                    nodes.forEachIndexed { idx, node ->
                        val cardColor = parseHexColor(node.colorHex, Color(0xFF2347E8))
                        val isSelected = selectedNodeId == node.nodeId
                        val cardShape = when (node.shape) {
                            "PILL" -> RoundedCornerShape(28.dp)
                            "CARD" -> RoundedCornerShape(14.dp)
                            else -> RoundedCornerShape(20.dp)
                        }
                        val posX = (node.xRatio * boardWidthPx).roundToInt()
                        val posY = (headerOffsetPx + node.yRatio * playableHeightPx).roundToInt()

                        Surface(
                            shape = cardShape,
                            color = cardColor,
                            shadowElevation = if (isSelected) 10.dp else 4.dp,
                            border = BorderStroke(
                                width = if (isSelected) 2.5.dp else 1.dp,
                                color = if (isSelected) Color.White else Color.White.copy(alpha = 0.25f),
                            ),
                            modifier = Modifier
                                .offset { IntOffset(posX, posY) }
                                .width(152.dp)
                                .pointerInput(node.nodeId, boardWidthPx, playableHeightPx) {
                                    detectDragGestures(
                                        onDragStart = { selectedNodeId = node.nodeId },
                                    ) { change, dragAmount ->
                                        change.consume()
                                        val current = nodes.getOrNull(idx) ?: return@detectDragGestures
                                        val nextX = (current.xRatio + dragAmount.x / boardWidthPx).coerceIn(0.02f, 0.56f)
                                        val nextY = (current.yRatio + dragAmount.y / playableHeightPx).coerceIn(0.02f, 0.80f)
                                        nodes[idx] = current.copy(xRatio = nextX, yRatio = nextY)
                                    }
                                }
                                .clickable {
                                    selectedNodeId = node.nodeId
                                    editingNode = node
                                },
                        ) {
                            Column(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalArrangement = Arrangement.spacedBy(2.dp),
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Text(
                                        text = node.title,
                                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                        color = Color.White,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.weight(1f),
                                    )
                                    Icon(
                                        imageVector = Icons.Rounded.Edit,
                                        contentDescription = "Edit card",
                                        tint = Color.White.copy(alpha = 0.78f),
                                        modifier = Modifier.size(13.dp),
                                    )
                                }
                                Text(
                                    text = node.body,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White.copy(alpha = 0.92f),
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                        }
                    }
                }
            }
        }

        // Save & Share row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Button(
                    onClick = {
                        onSaveDesign(
                            CanvasDesign(
                                id = activeDesignId,
                                userId = profile.userId,
                                title = designTitle,
                                templateType = templateType,
                                paletteKey = paletteKey,
                                tagline = tagline,
                                nodes = nodes.map { it.toMap() },
                                aiGenerated = aiGenerated,
                            )
                        )
                    },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("canvas_save_button"),
                ) {
                    Icon(Icons.Rounded.Save, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Save Design")
                }

                OutlinedButton(
                    onClick = {
                        val summary = buildString {
                            appendLine("📌 $designTitle ($templateType)")
                            appendLine(tagline)
                            appendLine()
                            nodes.forEachIndexed { idx, n ->
                                appendLine("${idx + 1}. ${n.title} — ${n.body}")
                            }
                            appendLine()
                            append("Created in AI Naksha Canvas Studio")
                        }
                        val shareIntent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_SUBJECT, designTitle)
                            putExtra(Intent.EXTRA_TEXT, summary)
                        }
                        context.startActivity(Intent.createChooser(shareIntent, "Share Canvas Blueprint"))
                    },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("canvas_share_button"),
                ) {
                    Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Share")
                }
            }
        }

        // Saved Cloud Designs Gallery
        item {
            Text(
                text = "Saved Designs (${savedDesigns.size})",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
            )
        }

        if (savedDesigns.isEmpty()) {
            item {
                Text(
                    text = "Generate or save a roadmap above to keep it in your cloud studio.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        } else {
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(savedDesigns, key = { it.id.ifBlank { it.title } }) { item ->
                        val itemPal = CareerEngine.canvasPalettes.firstOrNull { it.key == item.paletteKey }
                            ?: CareerEngine.canvasPalettes.first()
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = parseHexColor(itemPal.backgroundHex, Color(0xFF141A2E)),
                            border = BorderStroke(
                                width = if (item.id == activeDesignId) 2.dp else 1.dp,
                                color = if (item.id == activeDesignId) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant,
                            ),
                            modifier = Modifier
                                .width(176.dp)
                                .clickable {
                                    activeDesignId = item.id
                                    designTitle = item.title
                                    tagline = item.tagline
                                    templateType = item.templateType
                                    paletteKey = item.paletteKey
                                    aiGenerated = item.aiGenerated
                                    nodes.clear()
                                    nodes.addAll(item.parsedNodes())
                                    selectedNodeId = null
                                },
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = if (item.aiGenerated) "AI · ${item.templateType}" else item.templateType,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color(0xFFF6B73C),
                                    )
                                    Text(
                                        text = item.title,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = parseHexColor(itemPal.inkHex, Color.White),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                    Text(
                                        text = "${item.nodes.size} cards",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = parseHexColor(itemPal.inkHex, Color.White).copy(alpha = 0.72f),
                                    )
                                }
                                IconButton(onClick = { onDeleteDesign(item.id) }) {
                                    Icon(
                                        imageVector = Icons.Rounded.DeleteOutline,
                                        contentDescription = "Delete design",
                                        tint = parseHexColor(itemPal.inkHex, Color.White).copy(alpha = 0.75f),
                                        modifier = Modifier.size(18.dp),
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    val currentEdit = editingNode
    if (currentEdit != null) {
        EditNodeDialog(
            node = currentEdit,
            swatches = palette.swatches,
            onDismiss = { editingNode = null },
            onDelete = {
                nodes.removeAll { it.nodeId == currentEdit.nodeId }
                editingNode = null
            },
            onSave = { updated ->
                val idx = nodes.indexOfFirst { it.nodeId == updated.nodeId }
                if (idx >= 0) nodes[idx] = updated
                editingNode = null
            },
        )
    }
}

@Composable
private fun EditNodeDialog(
    node: CanvasNode,
    swatches: List<String>,
    onDismiss: () -> Unit,
    onDelete: () -> Unit,
    onSave: (CanvasNode) -> Unit,
) {
    var title by remember(node) { mutableStateOf(node.title) }
    var body by remember(node) { mutableStateOf(node.body) }
    var colorHex by remember(node) { mutableStateOf(node.colorHex) }
    var shape by remember(node) { mutableStateOf(node.shape) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Edit Canvas Card") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it.take(32) },
                    label = { Text("Title") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    value = body,
                    onValueChange = { body = it.take(72) },
                    label = { Text("Description") },
                    maxLines = 2,
                    modifier = Modifier.fillMaxWidth(),
                )
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    swatches.forEach { hex ->
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(parseHexColor(hex, Color(0xFF2347E8)))
                                .border(
                                    width = if (colorHex == hex) 3.dp else 1.dp,
                                    color = if (colorHex == hex) MaterialTheme.colorScheme.onSurface else Color.Transparent,
                                    shape = CircleShape,
                                )
                                .clickable { colorHex = hex },
                        )
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("CARD", "ROUNDED", "PILL").forEach { s ->
                        FilterChip(
                            selected = shape == s,
                            onClick = { shape = s },
                            label = { Text(s, style = MaterialTheme.typography.labelSmall) },
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onSave(node.copy(title = title.ifBlank { "Step" }, body = body, colorHex = colorHex, shape = shape)) }
            ) { Text("Update") }
        },
        dismissButton = {
            Row {
                TextButton(onClick = onDelete) {
                    Text("Delete", color = MaterialTheme.colorScheme.error)
                }
                TextButton(onClick = onDismiss) { Text("Cancel") }
            }
        },
    )
}

private fun parseHexColor(hex: String, fallback: Color): Color = try {
    Color(android.graphics.Color.parseColor(hex))
} catch (_: Exception) {
    fallback
}
```

## app/src/main/java/com/example/ui/screens/CareersScreen.kt

```kotlin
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
```

## app/src/main/java/com/example/ui/screens/CopilotScreen.kt

```kotlin
package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.AiStreamState
import com.example.data.CopilotMessage
import com.example.data.UserProfile

@Composable
fun CopilotScreen(
    profile: UserProfile,
    messages: List<CopilotMessage>,
    streamState: AiStreamState,
    onSendPrompt: (mode: String, prompt: String) -> Unit,
    onClearChat: () -> Unit,
) {
    var mode by remember { mutableStateOf("TUTOR") }
    var inputText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    val modes = listOf(
        "TUTOR" to "Ask Tutor",
        "EXPLAIN_CODE" to "Explain Code",
        "FIND_BUGS" to "Find Bugs",
        "QUIZ_ME" to "Quiz Me",
    )

    val quickPrompts = remember(mode) {
        when (mode) {
            "EXPLAIN_CODE" -> listOf(
                "Explain Java Streams filter + map",
                "Explain std::unique_ptr in C++",
                "Explain Python list comprehensions",
            )
            "FIND_BUGS" -> listOf(
                "Find bug: for(int i=0;i<=arr.size();i++) sum+=arr[i];",
                "Find bug in Java == string comparison",
                "Why does Python default list arg keep old values?",
            )
            "QUIZ_ME" -> listOf(
                "Quiz me on OOP in Java",
                "Quiz me on pointers & RAII in C++",
                "Quiz me on overfitting in ML",
            )
            else -> listOf(
                "30-day plan for Java Developer",
                "How do I start Machine Learning?",
                "Compare C++ vs Java for placements",
            )
        }
    }

    LaunchedEffect(messages.size, streamState) {
        val total = messages.size + if (streamState is AiStreamState.Streaming || streamState is AiStreamState.Loading) 1 else 0
        if (total > 0) listState.animateScrollToItem(total - 1)
    }

    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_copilot_banner_1798303651716)
    } else {
        null
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        // Header Banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(92.dp)
                .clip(RoundedCornerShape(20.dp)),
        ) {
            AsyncImage(
                model = R.drawable.img_copilot_banner_1798303651716,
                contentDescription = "AI Naksha Learning Copilot banner",
                placeholder = previewPainter,
                error = previewPainter,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
            )
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0x99172554))
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Icon(
                            Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = Color(0xFFF6B73C),
                            modifier = Modifier.size(16.dp),
                        )
                        Text(
                            text = "GEMINI AI CONNECTED",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFF6B73C),
                        )
                    }
                    Text(
                        text = "Learning Copilot",
                        style = MaterialTheme.typography.headlineSmall,
                        color = Color.White,
                    )
                    Text(
                        text = "Java · C++ · Python · ML · Careers (${profile.language})",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.85f),
                    )
                }
                if (messages.isNotEmpty()) {
                    IconButton(
                        onClick = onClearChat,
                        modifier = Modifier.testTag("copilot_clear_button"),
                    ) {
                        Icon(
                            Icons.Rounded.DeleteSweep,
                            contentDescription = "Clear conversation",
                            tint = Color.White,
                        )
                    }
                }
            }
        }

        // Mode Pills
        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            items(modes) { (code, label) ->
                FilterChip(
                    selected = mode == code,
                    onClick = { mode = code },
                    label = { Text(label, style = MaterialTheme.typography.labelSmall) },
                    modifier = Modifier.testTag("copilot_mode_$code"),
                )
            }
        }

        // Chat Stream Area
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(vertical = 4.dp),
        ) {
            if (messages.isEmpty() && streamState is AiStreamState.Idle) {
                item {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Text(
                                text = "Try a quick starter prompt",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            quickPrompts.forEach { sample ->
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            onSendPrompt(mode, sample)
                                        },
                                ) {
                                    Text(
                                        text = sample,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        modifier = Modifier.padding(12.dp),
                                    )
                                }
                            }
                        }
                    }
                }
            }

            items(messages, key = { it.id.ifBlank { "${it.sender}_${it.content.hashCode()}" } }) { msg ->
                ChatBubble(
                    isUser = msg.sender == "USER",
                    mode = msg.mode,
                    text = msg.content,
                )
            }

            when (streamState) {
                is AiStreamState.Loading -> {
                    item {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                                Text("Thinking...", style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
                is AiStreamState.Streaming -> {
                    item {
                        ChatBubble(isUser = false, mode = mode, text = streamState.text)
                    }
                }
                is AiStreamState.Error -> {
                    item {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.errorContainer,
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text(
                                text = streamState.message,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                modifier = Modifier.padding(12.dp),
                            )
                        }
                    }
                }
                else -> {}
            }
        }

        // Composer Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            OutlinedTextField(
                value = inputText,
                onValueChange = { inputText = it },
                placeholder = { Text("Ask a question or paste code...") },
                maxLines = 3,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .weight(1f)
                    .testTag("copilot_prompt_input"),
            )
            IconButton(
                onClick = {
                    val prompt = inputText.trim()
                    if (prompt.isNotEmpty()) {
                        inputText = ""
                        onSendPrompt(mode, prompt)
                    }
                },
                enabled = streamState !is AiStreamState.Loading && streamState !is AiStreamState.Streaming,
                colors = IconButtonDefaults.filledIconButtonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                ),
                modifier = Modifier
                    .size(50.dp)
                    .testTag("copilot_send_button"),
            ) {
                Icon(Icons.AutoMirrored.Rounded.Send, contentDescription = "Send prompt")
            }
        }
    }
}

@Composable
private fun ChatBubble(isUser: Boolean, mode: String, text: String) {
    val alignment = if (isUser) Alignment.CenterEnd else Alignment.CenterStart
    val container = if (isUser) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface
    val contentColor = if (isUser) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = alignment) {
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = container,
            border = if (isUser) null else BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth(if (isUser) 0.84f else 0.94f),
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                if (!isUser) {
                    Text(
                        text = mode.replace("_", " "),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }
                Text(
                    text = text,
                    style = if (mode == "EXPLAIN_CODE" || mode == "FIND_BUGS") {
                        MaterialTheme.typography.bodySmall
                    } else {
                        MaterialTheme.typography.bodyMedium
                    },
                    color = contentColor,
                )
            }
        }
    }
}
```

## app/src/main/java/com/example/ui/screens/HomeScreen.kt

```kotlin
package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Brush
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.TrendingUp
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.core.NakshaCopy
import com.example.data.CareerEngine
import com.example.data.QuizAttempt
import com.example.data.StudyTask
import com.example.data.UserProfile

@Composable
fun HomeScreen(
    profile: UserProfile,
    tasks: List<StudyTask>,
    attempts: List<QuizAttempt>,
    onToggleTask: (StudyTask) -> Unit,
    onDeleteTask: (String) -> Unit,
    onAddTask: (String, String, Int, String, String) -> Unit,
    onTriggerRecovery: () -> Unit,
    onLanguageChange: (String) -> Unit,
    onNavigateToCareers: () -> Unit,
    onNavigateToCanvas: () -> Unit,
    onNavigateToCopilot: () -> Unit,
    onNavigateToHub: () -> Unit = {},
) {
    val lang = profile.language
    val matches = remember(profile) { CareerEngine.matchAll(profile) }
    val topMatch = matches.firstOrNull()
    val futureReady = remember(profile, tasks, attempts) {
        CareerEngine.futureReadyScore(profile, tasks, attempts)
    }
    val riskAlert = remember(profile, tasks) { CareerEngine.gentleRiskAlert(tasks, profile) }
    val animatedScore by animateFloatAsState(
        targetValue = futureReady / 100f,
        animationSpec = spring(stiffness = 180f),
        label = "readyScore",
    )

    var showAddDialog by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            item {
                val logoPreviewPainter = if (LocalInspectionMode.current) {
                    painterResource(R.drawable.img_naksha_logo)
                } else {
                    null
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Row(
                        modifier = Modifier.weight(1f),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color(0xFFFDFFFC),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        ) {
                            AsyncImage(
                                model = R.drawable.img_naksha_logo,
                                contentDescription = "AI Naksha logo",
                                placeholder = logoPreviewPainter,
                                error = logoPreviewPainter,
                                contentScale = ContentScale.Fit,
                                modifier = Modifier
                                    .size(44.dp)
                                    .padding(3.dp)
                                    .clip(RoundedCornerShape(8.dp)),
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = NakshaCopy.label(lang, "greeting").uppercase(),
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary,
                            )
                            Text(
                                text = "Hi, ${profile.displayName.substringBefore(" ")}",
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Text(
                                text = "${profile.stageDetail.ifBlank { profile.educationLevel }} · ${profile.dailyMinutesGoal}m goal",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                    LanguagePillRow(selected = lang, onSelect = onLanguageChange)
                }
            }

            // Hero Future-Ready Score & Streak card
            item {
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    tonalElevation = 1.dp,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(18.dp),
                    ) {
                        Box(
                            modifier = Modifier.size(104.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            val trackColor = MaterialTheme.colorScheme.surfaceVariant
                            val arcColor = when {
                                futureReady >= 75 -> MaterialTheme.colorScheme.secondary
                                futureReady >= 50 -> MaterialTheme.colorScheme.primary
                                else -> MaterialTheme.colorScheme.tertiary
                            }
                            Canvas(modifier = Modifier.fillMaxSize()) {
                                val stroke = 11.dp.toPx()
                                val inset = stroke / 2f
                                val arcSize = Size(size.width - stroke, size.height - stroke)
                                drawArc(
                                    color = trackColor,
                                    startAngle = 140f,
                                    sweepAngle = 260f,
                                    useCenter = false,
                                    topLeft = Offset(inset, inset),
                                    size = arcSize,
                                    style = Stroke(width = stroke, cap = StrokeCap.Round),
                                )
                                drawArc(
                                    color = arcColor,
                                    startAngle = 140f,
                                    sweepAngle = 260f * animatedScore.coerceIn(0f, 1f),
                                    useCenter = false,
                                    topLeft = Offset(inset, inset),
                                    size = arcSize,
                                    style = Stroke(width = stroke, cap = StrokeCap.Round),
                                )
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "$futureReady",
                                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                                Text(
                                    text = "/100",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }

                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Text(
                                text = NakshaCopy.label(lang, "future_ready"),
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                StatMiniBadge(
                                    icon = Icons.Rounded.LocalFireDepartment,
                                    value = "${profile.streakDays}d",
                                    tint = MaterialTheme.colorScheme.tertiary,
                                    container = MaterialTheme.colorScheme.tertiaryContainer,
                                )
                                StatMiniBadge(
                                    icon = Icons.Rounded.Bolt,
                                    value = "${profile.xp} XP",
                                    tint = MaterialTheme.colorScheme.primary,
                                    container = MaterialTheme.colorScheme.primaryContainer,
                                )
                            }
                            Text(
                                text = "${tasks.count { it.completed }}/${tasks.size} tasks completed · ${attempts.size} quizzes",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }

            // Gentle risk alert + 1-tap Study Recovery
            if (riskAlert != null) {
                item {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.72f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.35f)),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.FavoriteBorder,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.error,
                                    modifier = Modifier.size(18.dp),
                                )
                                Text(
                                    text = NakshaCopy.label(lang, "risk_gentle"),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onErrorContainer,
                                )
                            }
                            Text(
                                text = riskAlert,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                            )
                            Button(
                                onClick = onTriggerRecovery,
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.error,
                                    contentColor = MaterialTheme.colorScheme.onError,
                                ),
                                modifier = Modifier.testTag("study_recovery_button"),
                            ) {
                                Text(NakshaCopy.label(lang, "study_recovery"))
                            }
                        }
                    }
                }
            }

            // Quick launch tiles: Canvas AI & Copilot
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    QuickActionTile(
                        title = "Canvas AI",
                        subtitle = "Design roadmap",
                        icon = Icons.Rounded.Brush,
                        container = MaterialTheme.colorScheme.primaryContainer,
                        content = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_open_canvas"),
                        onClick = onNavigateToCanvas,
                    )
                    QuickActionTile(
                        title = "Copilot",
                        subtitle = "Code & bug help",
                        icon = Icons.Rounded.AutoAwesome,
                        container = MaterialTheme.colorScheme.secondaryContainer,
                        content = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_open_copilot"),
                        onClick = onNavigateToCopilot,
                    )
                }
            }

            // Quick link to Skill Passport & Daily Adaptive Test
            item {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = onNavigateToHub)
                        .testTag("home_open_passport"),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Verified,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp),
                            )
                            Column {
                                Text("Skill Passport & Naksha Daily", style = MaterialTheme.typography.titleSmall)
                                Text(
                                    text = "View verified evidence, coding challenges & adaptive tests",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                    }
                }
            }

            // Top career match card
            if (topMatch != null) {
                item {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(onClick = onNavigateToCareers)
                            .testTag("home_top_career_card"),
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.TrendingUp,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.secondary,
                                        modifier = Modifier.size(18.dp),
                                    )
                                    Text(
                                        text = NakshaCopy.label(lang, "career_matches").uppercase(),
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.secondary,
                                    )
                                }
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = MaterialTheme.colorScheme.secondaryContainer,
                                ) {
                                    Text(
                                        text = "${topMatch.matchPercent}% MATCH",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                    )
                                }
                            }
                            Text(
                                text = topMatch.career.title,
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Text(
                                text = topMatch.topReasons.firstOrNull() ?: topMatch.career.summary,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = NakshaCopy.label(lang, "today_plan"),
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    TextButton(
                        onClick = onTriggerRecovery,
                        modifier = Modifier.testTag("plan_recovery_chip"),
                    ) {
                        Text(NakshaCopy.label(lang, "study_recovery"))
                    }
                }
            }

            if (tasks.isEmpty()) {
                item {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(
                            text = "No study tasks yet. Tap + to add one or launch Study Recovery.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(18.dp),
                        )
                    }
                }
            } else {
                items(tasks, key = { it.id.ifBlank { it.title + it.dayLabel } }) { task ->
                    StudyTaskCard(
                        task = task,
                        onToggle = { onToggleTask(task) },
                        onDelete = { if (task.id.isNotBlank()) onDeleteTask(task.id) },
                    )
                }
            }
        }

        FloatingActionButton(
            onClick = { showAddDialog = true },
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(18.dp)
                .testTag("add_task_fab"),
        ) {
            Icon(Icons.Rounded.Add, contentDescription = "Add study task")
        }
    }

    if (showAddDialog) {
        AddTaskDialog(
            onDismiss = { showAddDialog = false },
            onSave = { title, subject, mins, priority, day ->
                onAddTask(title, subject, mins, priority, day)
                showAddDialog = false
            },
        )
    }
}

@Composable
private fun LanguagePillRow(selected: String, onSelect: (String) -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        listOf("EN" to "EN", "HI" to "हिं", "TE" to "తె").forEach { (code, label) ->
            val active = selected == code
            FilterChip(
                selected = active,
                onClick = { onSelect(code) },
                label = {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelSmall,
                    )
                },
                modifier = Modifier.testTag("lang_$code"),
            )
        }
    }
}

@Composable
private fun StatMiniBadge(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    value: String,
    tint: androidx.compose.ui.graphics.Color,
    container: androidx.compose.ui.graphics.Color,
) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = container,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(14.dp))
            Text(value, style = MaterialTheme.typography.labelMedium, color = tint)
        }
    }
}

@Composable
private fun QuickActionTile(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    container: androidx.compose.ui.graphics.Color,
    content: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = container,
        modifier = modifier.clickable(onClick = onClick),
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(content.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(icon, contentDescription = null, tint = content, modifier = Modifier.size(20.dp))
            }
            Column {
                Text(title, style = MaterialTheme.typography.titleSmall, color = content)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = content.copy(alpha = 0.8f))
            }
        }
    }
}

@Composable
private fun StudyTaskCard(
    task: StudyTask,
    onToggle: () -> Unit,
    onDelete: () -> Unit,
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            1.dp,
            if (task.recovery) MaterialTheme.colorScheme.tertiary.copy(alpha = 0.5f)
            else MaterialTheme.colorScheme.outlineVariant,
        ),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(
                onClick = onToggle,
                modifier = Modifier.testTag("toggle_task_${task.id}"),
            ) {
                Icon(
                    imageVector = if (task.completed) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                    contentDescription = if (task.completed) "Mark incomplete" else "Mark complete",
                    tint = if (task.completed) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outline,
                    modifier = Modifier.size(24.dp),
                )
            }
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 4.dp),
                verticalArrangement = Arrangement.spacedBy(3.dp),
            ) {
                Text(
                    text = task.title,
                    style = MaterialTheme.typography.titleSmall.copy(
                        textDecoration = if (task.completed) TextDecoration.LineThrough else TextDecoration.None,
                    ),
                    color = if (task.completed) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface,
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "${task.subject} · ${task.durationMinutes}m · +${task.xpReward} XP",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    if (task.recovery) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = MaterialTheme.colorScheme.tertiaryContainer,
                        ) {
                            Text(
                                text = "RECOVERY",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                            )
                        }
                    }
                }
            }
            IconButton(
                onClick = onDelete,
                modifier = Modifier.testTag("delete_task_${task.id}"),
            ) {
                Icon(
                    imageVector = Icons.Rounded.DeleteOutline,
                    contentDescription = "Delete task",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(20.dp),
                )
            }
        }
    }
}

@Composable
private fun AddTaskDialog(
    onDismiss: () -> Unit,
    onSave: (String, String, Int, String, String) -> Unit,
) {
    var title by remember { mutableStateOf("") }
    var subject by remember { mutableStateOf("Java") }
    var duration by remember { mutableStateOf("30") }
    var priority by remember { mutableStateOf("MEDIUM") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Study Task") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Task title") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("add_task_title_input"),
                )
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("Java", "C++", "Python", "ML").forEach { s ->
                        FilterChip(
                            selected = subject == s,
                            onClick = { subject = s },
                            label = { Text(s, style = MaterialTheme.typography.labelSmall) },
                        )
                    }
                }
                OutlinedTextField(
                    value = duration,
                    onValueChange = { duration = it.filter(Char::isDigit).take(3) },
                    label = { Text("Minutes (5–360)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("HIGH", "MEDIUM", "LOW").forEach { p ->
                        FilterChip(
                            selected = priority == p,
                            onClick = { priority = p },
                            label = { Text(p, style = MaterialTheme.typography.labelSmall) },
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val mins = (duration.toIntOrNull() ?: 30).coerceIn(5, 360)
                    onSave(title, subject, mins, priority, "Today")
                },
                modifier = Modifier.testTag("save_task_button"),
            ) {
                Text("Add")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        },
    )
}
```

## app/src/main/java/com/example/ui/screens/HubScreen.kt

```kotlin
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
```

## app/src/main/java/com/example/ui/screens/PassportAndAssessSections.kt

```kotlin
package com.example.ui.screens

import android.content.Intent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoGraph
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.OpenInNew
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.CanvasDesign
import com.example.data.ChallengeSubmission
import com.example.data.CodingChallenge
import com.example.data.InterviewLog
import com.example.data.NakshaEvidenceEngine
import com.example.data.PassportProject
import com.example.data.QuizAttempt
import com.example.data.StudyTask
import com.example.data.UserProfile

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PassportSection(
    profile: UserProfile,
    attempts: List<QuizAttempt>,
    challenges: List<ChallengeSubmission>,
    projects: List<PassportProject>,
    designs: List<CanvasDesign>,
    interviews: List<InterviewLog>,
    onAddProject: (title: String, description: String, skills: List<String>, repoUrl: String) -> Unit,
    onDeleteProject: (String) -> Unit,
) {
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current
    var showAddProject by remember { mutableStateOf(false) }

    val demonstrated = remember(attempts, challenges, projects, interviews) {
        NakshaEvidenceEngine.computeDemonstratedSkills(attempts, challenges, projects, interviews)
    }
    val selfReported = remember(profile) { profile.skillsMap() }
    val badges = remember(profile, attempts, challenges, projects, designs, interviews) {
        NakshaEvidenceEngine.computeBadges(profile, attempts, challenges, projects, designs, interviews)
    }
    val earnedCount = badges.count { it.earned }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Passport Hero Summary & Share
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
            modifier = Modifier.fillMaxWidth(),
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
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Verified,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(22.dp),
                        )
                        Column {
                            Text(
                                text = "NAKSHA SKILL PASSPORT",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                            )
                            Text(
                                text = profile.displayName,
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                            )
                        }
                    }
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.surface,
                    ) {
                        Text(
                            text = "${profile.xp} XP",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        )
                    }
                }
                Text(
                    text = "${profile.stageDetail.ifBlank { profile.educationLevel }} · ${projects.size} projects · ${challenges.count { it.passed }} challenges passed · $earnedCount/${badges.size} badges",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
                Button(
                    onClick = {
                        val summary = buildString {
                            appendLine("AI Naksha Skill Passport — ${profile.displayName}")
                            appendLine("Stage: ${profile.stageDetail} | Learning: ${profile.learningPreference}")
                            appendLine("XP: ${profile.xp} | Streak: ${profile.streakDays} days | Badges: $earnedCount/${badges.size}")
                            appendLine()
                            appendLine("Demonstrated (Evidence-Backed) Skills:")
                            demonstrated.forEach { (k, v) ->
                                val sr = selfReported[k] ?: 0
                                appendLine("• $k: $v% verified (self-reported: $sr%)")
                            }
                            if (projects.isNotEmpty()) {
                                appendLine()
                                appendLine("Projects (${projects.size}):")
                                projects.forEach { p ->
                                    appendLine("• ${p.title} [${p.skills.joinToString(", ")}]")
                                }
                            }
                            appendLine()
                            appendLine(NakshaEvidenceEngine.RESPONSIBLE_USE_NOTE)
                        }
                        val sendIntent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_SUBJECT, "AI Naksha Skill Passport — ${profile.displayName}")
                            putExtra(Intent.EXTRA_TEXT, summary)
                        }
                        context.startActivity(Intent.createChooser(sendIntent, "Share Skill Passport"))
                    },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("share_passport_button"),
                ) {
                    Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Share Skill Passport")
                }
            }
        }

        // Evidence-Backed vs Self-Reported Comparison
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
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Icon(
                        Icons.Rounded.AutoGraph,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(18.dp),
                    )
                    Text("Demonstrated vs Self-Reported", style = MaterialTheme.typography.titleMedium)
                }
                Text(
                    text = "Verified scores come strictly from quizzes, coding challenges, projects, and mock interviews.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    Text("■ Verified Evidence", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                    Text("■ Self-Reported", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                }
                demonstrated.forEach { (skill, evScore) ->
                    val selfScore = selfReported[skill] ?: 0
                    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Text(skill, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium)
                            Text(
                                text = "Evidence $evScore% · Self $selfScore%",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        LinearProgressIndicator(
                            progress = { (evScore / 100f).coerceIn(0f, 1f) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp),
                            color = MaterialTheme.colorScheme.secondary,
                            trackColor = MaterialTheme.colorScheme.surfaceVariant,
                        )
                        LinearProgressIndicator(
                            progress = { (selfScore / 100f).coerceIn(0f, 1f) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(4.dp),
                            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.7f),
                            trackColor = MaterialTheme.colorScheme.surfaceVariant,
                        )
                    }
                }
            }
        }

        // Projects Portfolio CRUD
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
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Portfolio Projects", style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = "Each project adds +18% evidence boost to its tagged skills",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    OutlinedButton(
                        onClick = { showAddProject = true },
                        shape = RoundedCornerShape(10.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("add_passport_project_button"),
                    ) {
                        Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Add")
                    }
                }

                if (projects.isEmpty()) {
                    Text(
                        text = "No projects added yet. Add a school, hackathon, or GitHub project to strengthen your Skill Passport.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                } else {
                    projects.forEach { proj ->
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Text(
                                        text = proj.title,
                                        style = MaterialTheme.typography.titleSmall,
                                        modifier = Modifier.weight(1f),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                    IconButton(
                                        onClick = { if (proj.id.isNotBlank()) onDeleteProject(proj.id) },
                                        modifier = Modifier.testTag("delete_project_${proj.id}"),
                                    ) {
                                        Icon(
                                            Icons.Rounded.DeleteOutline,
                                            contentDescription = "Delete project",
                                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.size(18.dp),
                                        )
                                    }
                                }
                                if (proj.description.isNotBlank()) {
                                    Text(
                                        text = proj.description,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                                if (proj.skills.isNotEmpty()) {
                                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        proj.skills.forEach { skill ->
                                            Surface(
                                                shape = RoundedCornerShape(6.dp),
                                                color = MaterialTheme.colorScheme.secondaryContainer,
                                            ) {
                                                Text(
                                                    text = skill,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                                )
                                            }
                                        }
                                    }
                                }
                                if (proj.repoUrl.startsWith("https://")) {
                                    TextButton(
                                        onClick = { runCatching { uriHandler.openUri(proj.repoUrl) } },
                                        contentPadding = PaddingValues(0.dp),
                                    ) {
                                        Icon(Icons.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(14.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Open Project Link", style = MaterialTheme.typography.labelSmall)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Earned Badges Grid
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
                Text("Achievements & Badges ($earnedCount/${badges.size})", style = MaterialTheme.typography.titleMedium)
                badges.chunked(2).forEach { rowBadges ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        rowBadges.forEach { badge ->
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = if (badge.earned) MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.7f)
                                else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                                modifier = Modifier.weight(1f),
                            ) {
                                Row(
                                    modifier = Modifier.padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    Icon(
                                        imageVector = if (badge.earned) Icons.Rounded.EmojiEvents else Icons.Rounded.Lock,
                                        contentDescription = null,
                                        tint = if (badge.earned) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.outline,
                                        modifier = Modifier.size(20.dp),
                                    )
                                    Column {
                                        Text(
                                            text = badge.title,
                                            style = MaterialTheme.typography.labelMedium,
                                            color = if (badge.earned) MaterialTheme.colorScheme.onTertiaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                        )
                                        Text(
                                            text = badge.subtitle,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 2,
                                        )
                                    }
                                }
                            }
                        }
                        if (rowBadges.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }

    if (showAddProject) {
        AddPassportProjectDialog(
            onDismiss = { showAddProject = false },
            onSave = { title, desc, skills, repo ->
                onAddProject(title, desc, skills, repo)
                showAddProject = false
            },
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AddPassportProjectDialog(
    onDismiss: () -> Unit,
    onSave: (String, String, List<String>, String) -> Unit,
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var repoUrl by remember { mutableStateOf("") }
    val selectedSkills = remember { mutableStateListOf("Python") }
    val skillOptions = listOf("Java", "C++", "Python", "ML", "DSA", "Math", "Web", "Communication")

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Project Evidence") },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Project title") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("project_title_input"),
                )
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("What did you build & measure?") },
                    minLines = 2,
                    maxLines = 3,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    value = repoUrl,
                    onValueChange = { repoUrl = it },
                    label = { Text("GitHub / Demo URL (optional)") },
                    placeholder = { Text("https://github.com/...") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                Text("Tag Demonstrated Skills (up to 4)", style = MaterialTheme.typography.labelSmall)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    skillOptions.forEach { sk ->
                        val active = sk in selectedSkills
                        FilterChip(
                            selected = active,
                            onClick = {
                                if (active) selectedSkills.remove(sk)
                                else if (selectedSkills.size < 4) selectedSkills.add(sk)
                            },
                            label = { Text(sk, style = MaterialTheme.typography.labelSmall) },
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onSave(title, description, selectedSkills.toList(), repoUrl) },
                modifier = Modifier.testTag("save_project_button"),
            ) { Text("Save (+75 XP)") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        },
    )
}

@Composable
fun WeeklyReviewCard(
    profile: UserProfile,
    tasks: List<StudyTask>,
    attempts: List<QuizAttempt>,
    challenges: List<ChallengeSubmission>,
) {
    val review = remember(profile, tasks, attempts, challenges) {
        NakshaEvidenceEngine.buildWeeklyReview(profile, tasks, attempts, challenges)
    }

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f)),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = "WEEKLY REVIEW SUMMARY",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.secondary,
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                ReviewMetric("Tasks", "${review.tasksCompleted}/${review.totalTasks}")
                ReviewMetric("Avg Quiz", if (review.quizAttempts == 0) "—" else "${review.avgQuizScore}%")
                ReviewMetric("Code Passed", "${review.challengesPassed}")
            }
            Text(
                text = "Strongest: ${review.strongestSkill} · Focus Gap: ${review.weakestSkill}",
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSecondaryContainer,
            )
            Text(
                text = review.nextWeekFocus,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.85f),
            )
        }
    }
}

@Composable
private fun ReviewMetric(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSecondaryContainer)
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.78f))
    }
}

@Composable
fun DailyAdaptiveQuizCard(
    profile: UserProfile,
    attempts: List<QuizAttempt>,
    onQuizCompleted: (subject: String, correct: Int, total: Int) -> Unit,
) {
    var questionCount by remember { mutableIntStateOf(5) }
    var activeRun by remember { mutableStateOf(false) }
    val questions = remember(activeRun, questionCount, profile.targetCareerId, attempts.size) {
        NakshaEvidenceEngine.buildAdaptiveDailyQuiz(profile, attempts, questionCount)
    }
    var qIndex by remember(activeRun, questionCount) { mutableIntStateOf(0) }
    var selectedOption by remember(activeRun, qIndex) { mutableIntStateOf(-1) }
    var correctCount by remember(activeRun, questionCount) { mutableIntStateOf(0) }
    var finished by remember(activeRun, questionCount) { mutableStateOf(false) }

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Icon(Icons.Rounded.Quiz, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                Text("NAKSHA DAILY · ADAPTIVE TEST", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
            }

            if (!activeRun) {
                Text(
                    text = "Targets your weakest subjects across Aptitude, Math, Coding & Communication.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(5, 10, 15).forEach { count ->
                        FilterChip(
                            selected = questionCount == count,
                            onClick = { questionCount = count },
                            label = { Text("$count Qs") },
                            modifier = Modifier.testTag("daily_count_$count"),
                        )
                    }
                }
                Button(
                    onClick = {
                        activeRun = true
                        finished = false
                        qIndex = 0
                        correctCount = 0
                        selectedOption = -1
                    },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("start_daily_test_button"),
                ) {
                    Text("Start $questionCount-Question Daily Test")
                }
            } else if (finished || questions.isEmpty()) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Icon(Icons.Rounded.EmojiEvents, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary, modifier = Modifier.size(36.dp))
                    Text("Daily Adaptive Test Complete!", style = MaterialTheme.typography.titleLarge)
                    Text(
                        text = "Score: $correctCount / ${questions.size} (+${correctCount * 25 + 10} XP)",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.secondary,
                    )
                    OutlinedButton(onClick = { activeRun = false }) { Text("Done") }
                }
            } else {
                val q = questions[qIndex]
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text("Q ${qIndex + 1} / ${questions.size}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                    Text(q.subject, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                LinearProgressIndicator(
                    progress = { (qIndex + 1f) / questions.size.coerceAtLeast(1) },
                    modifier = Modifier.fillMaxWidth().height(5.dp),
                )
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
                    Text(q.explanation, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Button(
                        onClick = {
                            if (qIndex + 1 < questions.size) {
                                qIndex++
                                selectedOption = -1
                            } else {
                                finished = true
                                onQuizCompleted("Daily Adaptive", correctCount, questions.size)
                            }
                        },
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                    ) {
                        Text(if (qIndex + 1 < questions.size) "Next Question" else "Finish & Save XP")
                    }
                }
            }
        }
    }
}

@Composable
fun CodingChallengesSection(
    submissions: List<ChallengeSubmission>,
    onSubmitChallenge: (challenge: CodingChallenge, language: String, solutionText: String) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        NakshaEvidenceEngine.codingChallenges.forEach { challenge ->
            var showHint by remember(challenge.id) { mutableStateOf(false) }
            var language by remember(challenge.id) { mutableStateOf(challenge.skill.takeIf { it in listOf("Java", "C++", "Python", "ML") } ?: "Java") }
            var solution by remember(challenge.id) { mutableStateOf("") }
            val (previewScore, previewPass) = remember(solution, challenge) {
                NakshaEvidenceEngine.scoreChallenge(solution, challenge.expectedKeywords)
            }
            val alreadyPassed = submissions.any { it.challengeId == challenge.id && it.passed }

            Surface(
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(
                    width = if (alreadyPassed) 1.5.dp else 1.dp,
                    color = if (alreadyPassed) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outlineVariant,
                ),
                modifier = Modifier.fillMaxWidth(),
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
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.weight(1f),
                        ) {
                            Icon(
                                imageVector = if (alreadyPassed) Icons.Rounded.CheckCircle else Icons.Rounded.Code,
                                contentDescription = null,
                                tint = if (alreadyPassed) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp),
                            )
                            Text(challenge.title, style = MaterialTheme.typography.titleMedium)
                        }
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.primaryContainer,
                        ) {
                            Text(
                                text = "${challenge.skill} · ${challenge.difficulty}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                            )
                        }
                    }

                    Text(challenge.prompt, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(listOf("Java", "C++", "Python", "ML")) { langOpt ->
                            FilterChip(
                                selected = language == langOpt,
                                onClick = { language = langOpt },
                                label = { Text(langOpt, style = MaterialTheme.typography.labelSmall) },
                            )
                        }
                    }

                    OutlinedTextField(
                        value = solution,
                        onValueChange = { solution = it },
                        label = { Text("Your approach or pseudocode") },
                        placeholder = { Text("Describe steps, data structures & complexity...") },
                        minLines = 3,
                        maxLines = 5,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("challenge_input_${challenge.id}"),
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "Objective preview: $previewScore/100 ${if (previewPass) "✓ Pass" else ""}",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (previewPass) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        TextButton(onClick = { showHint = !showHint }) {
                            Icon(Icons.Rounded.Lightbulb, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(if (showHint) "Hide Hint" else "Hint", style = MaterialTheme.typography.labelSmall)
                        }
                    }

                    if (showHint) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.6f),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text(
                                text = challenge.starterHint,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.padding(10.dp),
                            )
                        }
                    }

                    Button(
                        onClick = { onSubmitChallenge(challenge, language, solution) },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("submit_challenge_${challenge.id}"),
                    ) {
                        Text("Submit Solution (+${challenge.xpReward} XP)")
                    }
                }
            }
        }

        if (submissions.isNotEmpty()) {
            Text("Recent Submissions", style = MaterialTheme.typography.titleMedium)
            submissions.take(5).forEach { sub ->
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
                        Column {
                            Text(
                                text = "${sub.challengeId.replace("_", " ").uppercase()} · ${sub.language}",
                                style = MaterialTheme.typography.labelMedium,
                            )
                            Text(
                                text = if (sub.passed) "Passed · Verified evidence" else "Attempt saved",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (sub.passed) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        Text(
                            text = "${sub.score}/100 (+${sub.xpEarned} XP)",
                            style = MaterialTheme.typography.labelMedium,
                            color = if (sub.passed) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary,
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProfilePreferencesDialog(
    profile: UserProfile,
    onDismiss: () -> Unit,
    onSave: (displayName: String, stageDetail: String, learningPreference: String, dailyMinutesGoal: Int) -> Unit,
) {
    var displayName by remember { mutableStateOf(profile.displayName) }
    var stageDetail by remember { mutableStateOf(profile.stageDetail) }
    var learningPref by remember { mutableStateOf(profile.learningPreference) }
    var dailyMins by remember { mutableStateOf(profile.dailyMinutesGoal.toString()) }

    val stagePresets = listOf("Class 8", "Class 9", "Class 10", "Inter 11–12", "College Yr 1–2", "College Yr 3–4")
    val prefOptions = listOf("VISUAL" to "Visual", "HANDS_ON" to "Hands-On", "READING" to "Reading", "PRACTICE" to "Practice")

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Profile & Learning Preferences") },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                OutlinedTextField(
                    value = displayName,
                    onValueChange = { displayName = it },
                    label = { Text("Display Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("pref_display_name_input"),
                )
                OutlinedTextField(
                    value = stageDetail,
                    onValueChange = { stageDetail = it },
                    label = { Text("Education Stage") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    stagePresets.forEach { preset ->
                        FilterChip(
                            selected = stageDetail == preset,
                            onClick = { stageDetail = preset },
                            label = { Text(preset, style = MaterialTheme.typography.labelSmall) },
                        )
                    }
                }
                Text("Learning Preference", style = MaterialTheme.typography.labelSmall)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    prefOptions.forEach { (code, label) ->
                        FilterChip(
                            selected = learningPref == code,
                            onClick = { learningPref = code },
                            label = { Text(label, style = MaterialTheme.typography.labelSmall) },
                        )
                    }
                }
                OutlinedTextField(
                    value = dailyMins,
                    onValueChange = { dailyMins = it.filter(Char::isDigit).take(3) },
                    label = { Text("Daily Study Goal (10–480 min)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val mins = (dailyMins.toIntOrNull() ?: 90).coerceIn(10, 480)
                    onSave(displayName, stageDetail, learningPref, mins)
                    onDismiss()
                },
                modifier = Modifier.testTag("save_profile_prefs_button"),
            ) { Text("Save") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        },
    )
}
```

## app/src/main/java/com/example/ui/theme/Color.kt

```kotlin
package com.example.ui.theme

import androidx.compose.ui.graphics.Color

// Blueprint Editorial & Warm Atelier Palette for AI Naksha
val InkNavy = Color(0xFF141A2E)
val BlueprintNight = Color(0xFF0E1322)
val DraftingSlate = Color(0xFF161D31)
val DraftingSlateHigh = Color(0xFF1E2740)

val ParchmentBg = Color(0xFFF7F6F2)
val ParchmentSurface = Color(0xFFFFFFFF)
val ParchmentVariant = Color(0xFFEFEDE6)
val ParchmentOutline = Color(0xFFDCD9CE)
val ParchmentOutlineSubtle = Color(0xFFE9E6DC)

val CobaltPrimary = Color(0xFF2347E8)
val CobaltDark = Color(0xFF172554)
val CobaltSoft = Color(0xFFE8EDFF)
val CobaltBright = Color(0xFF7B96FF)
val CobaltContainerDark = Color(0xFF1E2E6B)

val EmeraldSecondary = Color(0xFF0F8A6D)
val EmeraldSoft = Color(0xFFDDF5EE)
val EmeraldBright = Color(0xFF39CFA5)
val EmeraldContainerDark = Color(0xFF103C33)

val MarigoldTertiary = Color(0xFFE09114)
val MarigoldSoft = Color(0xFFFFF3DC)
val MarigoldBright = Color(0xFFF6B73C)
val MarigoldContainerDark = Color(0xFF47330B)

val TerracottaAlert = Color(0xFFD14F3A)
val TerracottaSoft = Color(0xFFFDECE9)
val TerracottaBright = Color(0xFFFF8A75)
val TerracottaContainerDark = Color(0xFF4A1D16)

val MutedInk = Color(0xFF5A627A)
val MutedInkDark = Color(0xFFA7B0C9)
val DarkOutline = Color(0xFF2A3452)
val DarkOutlineSubtle = Color(0xFF202A45)
```

## app/src/main/java/com/example/ui/theme/Theme.kt

```kotlin
package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = CobaltPrimary,
    onPrimary = Color.White,
    primaryContainer = CobaltSoft,
    onPrimaryContainer = CobaltDark,
    secondary = EmeraldSecondary,
    onSecondary = Color.White,
    secondaryContainer = EmeraldSoft,
    onSecondaryContainer = Color(0xFF064E3B),
    tertiary = MarigoldTertiary,
    onTertiary = Color.White,
    tertiaryContainer = MarigoldSoft,
    onTertiaryContainer = Color(0xFF5C3800),
    error = TerracottaAlert,
    onError = Color.White,
    errorContainer = TerracottaSoft,
    onErrorContainer = Color(0xFF6B1A0D),
    background = ParchmentBg,
    onBackground = InkNavy,
    surface = ParchmentSurface,
    onSurface = InkNavy,
    surfaceVariant = ParchmentVariant,
    onSurfaceVariant = MutedInk,
    outline = ParchmentOutline,
    outlineVariant = ParchmentOutlineSubtle,
)

private val DarkColorScheme = darkColorScheme(
    primary = CobaltBright,
    onPrimary = CobaltDark,
    primaryContainer = CobaltContainerDark,
    onPrimaryContainer = Color(0xFFDCE4FF),
    secondary = EmeraldBright,
    onSecondary = Color(0xFF043025),
    secondaryContainer = EmeraldContainerDark,
    onSecondaryContainer = Color(0xFFC2F5E5),
    tertiary = MarigoldBright,
    onTertiary = Color(0xFF3A2400),
    tertiaryContainer = MarigoldContainerDark,
    onTertiaryContainer = Color(0xFFFFE6B3),
    error = TerracottaBright,
    onError = Color(0xFF470D04),
    errorContainer = TerracottaContainerDark,
    onErrorContainer = Color(0xFFFFD8D0),
    background = BlueprintNight,
    onBackground = Color(0xFFF2F4F8),
    surface = DraftingSlate,
    onSurface = Color(0xFFF2F4F8),
    surfaceVariant = DraftingSlateHigh,
    onSurfaceVariant = MutedInkDark,
    outline = DarkOutline,
    outlineVariant = DarkOutlineSubtle,
)

val NakshaShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

@Composable
fun AiNakshaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = NakshaShapes,
        content = content,
    )
}
```

## app/src/main/java/com/example/ui/theme/Type.kt

```kotlin
package com.example.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.R

val DisplayFontFamily = FontFamily(
    Font(R.font.space_grotesk, FontWeight.Normal),
    Font(R.font.space_grotesk, FontWeight.Medium),
    Font(R.font.space_grotesk, FontWeight.SemiBold),
    Font(R.font.space_grotesk, FontWeight.Bold),
)

val BodyFontFamily = FontFamily(
    Font(R.font.plus_jakarta_sans, FontWeight.Normal),
    Font(R.font.plus_jakarta_sans, FontWeight.Medium),
    Font(R.font.plus_jakarta_sans, FontWeight.SemiBold),
    Font(R.font.plus_jakarta_sans, FontWeight.Bold),
)

val MonoFontFamily = FontFamily(
    Font(R.font.jetbrains_mono, FontWeight.Normal),
    Font(R.font.jetbrains_mono, FontWeight.Medium),
    Font(R.font.jetbrains_mono, FontWeight.Bold),
)

val Typography = Typography(
    displaySmall = TextStyle(
        fontFamily = DisplayFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 32.sp,
        lineHeight = 38.sp,
        letterSpacing = (-0.5).sp,
    ),
    headlineLarge = TextStyle(
        fontFamily = DisplayFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 26.sp,
        lineHeight = 32.sp,
        letterSpacing = (-0.4).sp,
    ),
    headlineMedium = TextStyle(
        fontFamily = DisplayFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = (-0.25).sp,
    ),
    headlineSmall = TextStyle(
        fontFamily = DisplayFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
        lineHeight = 24.sp,
    ),
    titleLarge = TextStyle(
        fontFamily = DisplayFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
        lineHeight = 24.sp,
    ),
    titleMedium = TextStyle(
        fontFamily = BodyFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 15.sp,
        lineHeight = 21.sp,
        letterSpacing = 0.1.sp,
    ),
    titleSmall = TextStyle(
        fontFamily = BodyFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 13.sp,
        lineHeight = 18.sp,
        letterSpacing = 0.1.sp,
    ),
    bodyLarge = TextStyle(
        fontFamily = BodyFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 22.sp,
    ),
    bodyMedium = TextStyle(
        fontFamily = BodyFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 13.sp,
        lineHeight = 19.sp,
    ),
    bodySmall = TextStyle(
        fontFamily = BodyFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    ),
    labelLarge = TextStyle(
        fontFamily = BodyFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.1.sp,
    ),
    labelMedium = TextStyle(
        fontFamily = MonoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 15.sp,
        letterSpacing = 0.4.sp,
    ),
    labelSmall = TextStyle(
        fontFamily = MonoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 10.sp,
        lineHeight = 14.sp,
        letterSpacing = 0.4.sp,
    ),
)
```

## app/src/main/res/drawable/ic_launcher_background.xml

```xml
<?xml version="1.0" encoding="utf-8"?>
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="108dp"
    android:height="108dp"
    android:viewportWidth="108"
    android:viewportHeight="108">
    <path
        android:fillColor="#FDFFFC"
        android:pathData="M0,0h108v108h-108z" />
</vector>
```

## app/src/main/res/drawable/ic_launcher_foreground.xml

```xml
<?xml version="1.0" encoding="utf-8"?>
<layer-list xmlns:android="http://schemas.android.com/apk/res/android">
    <item
        android:width="66dp"
        android:height="66dp"
        android:drawable="@drawable/ic_naksha_fg"
        android:gravity="center" />
</layer-list>
```

## app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml

```xml
<?xml version="1.0" encoding="utf-8"?>
<adaptive-icon xmlns:android="http://schemas.android.com/apk/res/android">
    <background android:drawable="@drawable/ic_launcher_background" />
    <foreground android:drawable="@drawable/ic_launcher_foreground" />
</adaptive-icon>
```

## app/src/main/res/mipmap-anydpi-v26/ic_launcher_round.xml

```xml
<?xml version="1.0" encoding="utf-8"?>
<adaptive-icon xmlns:android="http://schemas.android.com/apk/res/android">
    <background android:drawable="@drawable/ic_launcher_background" />
    <foreground android:drawable="@drawable/ic_launcher_foreground" />
</adaptive-icon>
```

## app/src/main/res/values/colors.xml

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <color name="purple_200">#FFBB86FC</color>
    <color name="purple_500">#FF6200EE</color>
    <color name="purple_700">#FF3700B3</color>
    <color name="teal_200">#FF03DAC5</color>
    <color name="teal_700">#FF018786</color>
    <color name="black">#FF000000</color>
    <color name="white">#FFFFFFFF</color>
</resources>
```

## app/src/main/res/values/strings.xml

```xml
<resources>
    <string name="app_name">AI Naksha</string>
</resources>
```

## app/src/main/res/values/themes.xml

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>

    <style name="Theme.MyApplication" parent="android:Theme.DeviceDefault.NoActionBar" />
</resources>
```

## app/src/main/res/xml/backup_rules.xml

```xml
<?xml version="1.0" encoding="utf-8"?><!--
   Sample backup rules file; uncomment and customize as necessary.
   See https://developer.android.com/guide/topics/data/autobackup
   for details.
   Note: This file is ignored for devices older than API 31
   See https://developer.android.com/about/versions/12/backup-restore
-->
<full-backup-content>
    <!--
   <include domain="sharedpref" path="."/>
   <exclude domain="sharedpref" path="device.xml"/>
-->
</full-backup-content>
```

## app/src/main/res/xml/data_extraction_rules.xml

```xml
<?xml version="1.0" encoding="utf-8"?><!--
   Sample data extraction rules file; uncomment and customize as necessary.
   See https://developer.android.com/about/versions/12/backup-restore#xml-changes
   for details.
-->
<data-extraction-rules>
    <cloud-backup>
        <!-- TODO: Use <include> and <exclude> to control what is backed up.
        <include .../>
        <exclude .../>
        -->
    </cloud-backup>
    <!--
    <device-transfer>
        <include .../>
        <exclude .../>
    </device-transfer>
    -->
</data-extraction-rules>
```

## app/src/test/java/com/example/ExampleRobolectricTest.kt

```kotlin
package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertTrue("Expected non-blank app_name", appName.isNotBlank())
  }
}
```

## app/src/test/java/com/example/ExampleUnitTest.kt

```kotlin
package com.example

import org.junit.Assert.*
import org.junit.Test

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
  @Test
  fun addition_isCorrect() {
    assertEquals(4, 2 + 2)
  }
}
```

## app/src/test/resources/robolectric.properties

```properties
# Robolectric 4.16.1 supports up to API 36; pin default SDK until Robolectric supports API 37.
sdk=36
```

## build.gradle.kts

```kotlin
// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
  alias(libs.plugins.android.application) apply false
  alias(libs.plugins.kotlin.compose) apply false
  alias(libs.plugins.google.devtools.ksp) apply false
  alias(libs.plugins.secrets) apply false
  alias(libs.plugins.google.services) apply false
}
```

## firebase-blueprint.json

```json
{
  "entities": {
    "UserProfile": {
      "title": "UserProfile",
      "description": "Student profile, skills, interests, learning preferences, language preference, XP, and role preview settings.",
      "type": "object",
      "properties": {
        "userId": { "type": "string", "description": "Owner Firebase Auth UID." },
        "displayName": { "type": "string" },
        "educationLevel": { "type": "string", "enum": ["CLASS_10", "INTER_MPC", "BTECH_AIML", "OTHER"] },
        "stageDetail": { "type": "string", "description": "Optional detailed stage like Class 9, Inter 11-12, College Yr 2." },
        "learningPreference": { "type": "string", "enum": ["VISUAL", "HANDS_ON", "READING", "PRACTICE"] },
        "language": { "type": "string", "enum": ["EN", "HI", "TE"] },
        "roleView": { "type": "string", "enum": ["STUDENT", "TEACHER", "PARENT", "ADMIN"] },
        "xp": { "type": "integer" },
        "streakDays": { "type": "integer" },
        "marksPercent": { "type": "integer" },
        "dailyMinutesGoal": { "type": "integer" },
        "skillJava": { "type": "integer" },
        "skillCpp": { "type": "integer" },
        "skillPython": { "type": "integer" },
        "skillMl": { "type": "integer" },
        "skillMath": { "type": "integer" },
        "skillDsa": { "type": "integer" },
        "skillWeb": { "type": "integer" },
        "skillGameDev": { "type": "integer" },
        "interestCoding": { "type": "integer" },
        "interestAi": { "type": "integer" },
        "interestMath": { "type": "integer" },
        "interestDesign": { "type": "integer" },
        "targetCareerId": { "type": "string" },
        "leaderboardOptIn": { "type": "boolean" },
        "createdAt": { "type": "string", "format": "date-time" },
        "updatedAt": { "type": "string", "format": "date-time" }
      },
      "required": ["userId", "displayName", "educationLevel", "language", "roleView", "xp", "streakDays", "marksPercent", "dailyMinutesGoal", "targetCareerId", "leaderboardOptIn", "createdAt", "updatedAt"]
    },
    "StudyTask": {
      "title": "StudyTask",
      "description": "Personalized study plan task or Study Recovery task.",
      "type": "object",
      "properties": {
        "userId": { "type": "string" },
        "title": { "type": "string" },
        "subject": { "type": "string" },
        "durationMinutes": { "type": "integer" },
        "xpReward": { "type": "integer" },
        "priority": { "type": "string", "enum": ["HIGH", "MEDIUM", "LOW"] },
        "completed": { "type": "boolean" },
        "recovery": { "type": "boolean" },
        "dayLabel": { "type": "string" },
        "createdAt": { "type": "string", "format": "date-time" },
        "updatedAt": { "type": "string", "format": "date-time" }
      },
      "required": ["userId", "title", "subject", "durationMinutes", "xpReward", "priority", "completed", "recovery", "dayLabel", "createdAt", "updatedAt"]
    },
    "CanvasDesign": {
      "title": "CanvasDesign",
      "description": "Interactive Canva-style AI roadmap, mind map, pitch card, or badge design with native node list.",
      "type": "object",
      "properties": {
        "userId": { "type": "string" },
        "title": { "type": "string" },
        "templateType": { "type": "string", "enum": ["ROADMAP", "MINDMAP", "PITCH", "BADGE"] },
        "paletteKey": { "type": "string" },
        "tagline": { "type": "string" },
        "nodes": { "type": "array" },
        "aiGenerated": { "type": "boolean" },
        "createdAt": { "type": "string", "format": "date-time" },
        "updatedAt": { "type": "string", "format": "date-time" }
      },
      "required": ["userId", "title", "templateType", "paletteKey", "tagline", "nodes", "aiGenerated", "createdAt", "updatedAt"]
    },
    "CopilotMessage": {
      "title": "CopilotMessage",
      "description": "Persisted Learning Copilot conversation entry.",
      "type": "object",
      "properties": {
        "userId": { "type": "string" },
        "sender": { "type": "string", "enum": ["USER", "AI"] },
        "mode": { "type": "string", "enum": ["TUTOR", "EXPLAIN_CODE", "FIND_BUGS", "QUIZ_ME"] },
        "content": { "type": "string" },
        "createdAt": { "type": "string", "format": "date-time" }
      },
      "required": ["userId", "sender", "mode", "content", "createdAt"]
    },
    "QuizAttempt": {
      "title": "QuizAttempt",
      "description": "Completed practice or adaptive daily quiz result.",
      "type": "object",
      "properties": {
        "userId": { "type": "string" },
        "subject": { "type": "string" },
        "score": { "type": "integer" },
        "totalQuestions": { "type": "integer" },
        "correctCount": { "type": "integer" },
        "xpEarned": { "type": "integer" },
        "createdAt": { "type": "string", "format": "date-time" }
      },
      "required": ["userId", "subject", "score", "totalQuestions", "correctCount", "xpEarned", "createdAt"]
    },
    "InterviewLog": {
      "title": "InterviewLog",
      "description": "Mock interview answer with rubric score and Gemini AI feedback.",
      "type": "object",
      "properties": {
        "userId": { "type": "string" },
        "careerId": { "type": "string" },
        "question": { "type": "string" },
        "answer": { "type": "string" },
        "rubricScore": { "type": "integer" },
        "aiFeedback": { "type": "string" },
        "createdAt": { "type": "string", "format": "date-time" }
      },
      "required": ["userId", "careerId", "question", "answer", "rubricScore", "aiFeedback", "createdAt"]
    },
    "PassportProject": {
      "title": "PassportProject",
      "description": "Student project evidence entry for Naksha Skill Passport.",
      "type": "object",
      "properties": {
        "userId": { "type": "string" },
        "title": { "type": "string" },
        "description": { "type": "string" },
        "skills": { "type": "array" },
        "repoUrl": { "type": "string" },
        "completed": { "type": "boolean" },
        "createdAt": { "type": "string", "format": "date-time" },
        "updatedAt": { "type": "string", "format": "date-time" }
      },
      "required": ["userId", "title", "description", "skills", "repoUrl", "completed", "createdAt", "updatedAt"]
    },
    "ChallengeSubmission": {
      "title": "ChallengeSubmission",
      "description": "Verified coding challenge evidence entry.",
      "type": "object",
      "properties": {
        "userId": { "type": "string" },
        "challengeId": { "type": "string" },
        "skill": { "type": "string" },
        "language": { "type": "string" },
        "solutionText": { "type": "string" },
        "score": { "type": "integer" },
        "passed": { "type": "boolean" },
        "xpEarned": { "type": "integer" },
        "createdAt": { "type": "string", "format": "date-time" }
      },
      "required": ["userId", "challengeId", "skill", "language", "solutionText", "score", "passed", "xpEarned", "createdAt"]
    }
  },
  "firestore": {
    "/users/{userId}": { "schema": { "$ref": "#/entities/UserProfile" }, "description": "Owner-isolated student profile." },
    "/users/{userId}/study_tasks/{taskId}": { "schema": { "$ref": "#/entities/StudyTask" }, "description": "Owner-isolated study tasks." },
    "/users/{userId}/canvas_designs/{designId}": { "schema": { "$ref": "#/entities/CanvasDesign" }, "description": "Owner-isolated Canvas AI designs." },
    "/users/{userId}/copilot_messages/{messageId}": { "schema": { "$ref": "#/entities/CopilotMessage" }, "description": "Owner-isolated Copilot history." },
    "/users/{userId}/quiz_attempts/{attemptId}": { "schema": { "$ref": "#/entities/QuizAttempt" }, "description": "Owner-isolated quiz attempts." },
    "/users/{userId}/interview_logs/{logId}": { "schema": { "$ref": "#/entities/InterviewLog" }, "description": "Owner-isolated interview logs." },
    "/users/{userId}/projects/{projectId}": { "schema": { "$ref": "#/entities/PassportProject" }, "description": "Owner-isolated Naksha Passport project evidence." },
    "/users/{userId}/coding_challenges/{challengeId}": { "schema": { "$ref": "#/entities/ChallengeSubmission" }, "description": "Owner-isolated coding challenge submissions." }
  }
}
```

## firebase.json

```json
{
  "firestore": [
    {
      "database": "ai-studio-android-ainaksha-db78705d-4671-45dd-a46e-8d7c6f626351",
      "rules": "firestore.rules"
    }
  ],
  "emulators": {
    "firestore": {
      "host": "127.0.0.1",
      "port": 8085
    },
    "ui": {
      "enabled": false
    }
  }
}
```

## firestore.rules

```javascript
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {

    match /{document=**} {
      allow read, write: if false;
    }

    function isSignedIn() {
      return request.auth != null;
    }

    function isOwner(userId) {
      return isSignedIn() && request.auth.uid == userId;
    }

    function isValidId(id) {
      return id is string && id.size() >= 1 && id.size() <= 128 && id.matches('^[a-zA-Z0-9_\\-]+$');
    }

    function incoming() {
      return request.resource.data;
    }

    function existing() {
      return resource.data;
    }

    function isValidPct(v) {
      return v is int && v >= 0 && v <= 100;
    }

    function isValidTimestamp(t) {
      return t is timestamp && t <= request.time;
    }

    function isValidUserProfile(data, userId) {
      return data.userId == userId &&
        data.displayName is string && data.displayName.size() >= 1 && data.displayName.size() <= 80 &&
        data.educationLevel in ['CLASS_10', 'INTER_MPC', 'BTECH_AIML', 'OTHER'] &&
        (!('stageDetail' in data) || (data.stageDetail is string && data.stageDetail.size() <= 40)) &&
        (!('learningPreference' in data) || data.learningPreference in ['VISUAL', 'HANDS_ON', 'READING', 'PRACTICE']) &&
        data.language in ['EN', 'HI', 'TE'] &&
        data.roleView in ['STUDENT', 'TEACHER', 'PARENT', 'ADMIN'] &&
        data.xp is int && data.xp >= 0 && data.xp <= 1000000 &&
        data.streakDays is int && data.streakDays >= 0 && data.streakDays <= 3650 &&
        isValidPct(data.marksPercent) &&
        data.dailyMinutesGoal is int && data.dailyMinutesGoal >= 10 && data.dailyMinutesGoal <= 480 &&
        (!('skillJava' in data) || isValidPct(data.skillJava)) &&
        (!('skillCpp' in data) || isValidPct(data.skillCpp)) &&
        (!('skillPython' in data) || isValidPct(data.skillPython)) &&
        (!('skillMl' in data) || isValidPct(data.skillMl)) &&
        (!('skillMath' in data) || isValidPct(data.skillMath)) &&
        (!('skillDsa' in data) || isValidPct(data.skillDsa)) &&
        (!('skillWeb' in data) || isValidPct(data.skillWeb)) &&
        (!('skillGameDev' in data) || isValidPct(data.skillGameDev)) &&
        (!('interestCoding' in data) || isValidPct(data.interestCoding)) &&
        (!('interestAi' in data) || isValidPct(data.interestAi)) &&
        (!('interestMath' in data) || isValidPct(data.interestMath)) &&
        (!('interestDesign' in data) || isValidPct(data.interestDesign)) &&
        data.targetCareerId is string && data.targetCareerId.size() >= 1 && data.targetCareerId.size() <= 64 &&
        data.leaderboardOptIn is bool;
    }

    function isValidStudyTask(data, userId) {
      return data.userId == userId &&
        data.title is string && data.title.size() >= 1 && data.title.size() <= 120 &&
        data.subject is string && data.subject.size() >= 1 && data.subject.size() <= 40 &&
        data.durationMinutes is int && data.durationMinutes >= 5 && data.durationMinutes <= 360 &&
        data.xpReward is int && data.xpReward >= 5 && data.xpReward <= 500 &&
        data.priority in ['HIGH', 'MEDIUM', 'LOW'] &&
        data.completed is bool &&
        data.recovery is bool &&
        data.dayLabel is string && data.dayLabel.size() >= 1 && data.dayLabel.size() <= 24;
    }

    function isValidCanvasDesign(data, userId) {
      return data.userId == userId &&
        data.title is string && data.title.size() >= 1 && data.title.size() <= 100 &&
        data.templateType in ['ROADMAP', 'MINDMAP', 'PITCH', 'BADGE'] &&
        data.paletteKey is string && data.paletteKey.size() >= 1 && data.paletteKey.size() <= 32 &&
        data.tagline is string && data.tagline.size() <= 160 &&
        data.nodes is list && data.nodes.size() <= 24 &&
        (data.nodes.size() == 0 || data.nodes[0] is map) &&
        data.aiGenerated is bool;
    }

    function isValidCopilotMessage(data, userId) {
      return data.userId == userId &&
        data.sender in ['USER', 'AI'] &&
        data.mode in ['TUTOR', 'EXPLAIN_CODE', 'FIND_BUGS', 'QUIZ_ME'] &&
        data.content is string && data.content.size() >= 1 && data.content.size() <= 12000;
    }

    function isValidQuizAttempt(data, userId) {
      return data.userId == userId &&
        data.subject is string && data.subject.size() >= 1 && data.subject.size() <= 40 &&
        isValidPct(data.score) &&
        data.totalQuestions is int && data.totalQuestions >= 1 && data.totalQuestions <= 50 &&
        data.correctCount is int && data.correctCount >= 0 && data.correctCount <= data.totalQuestions &&
        data.xpEarned is int && data.xpEarned >= 0 && data.xpEarned <= 1000;
    }

    function isValidInterviewLog(data, userId) {
      return data.userId == userId &&
        data.careerId is string && data.careerId.size() >= 1 && data.careerId.size() <= 64 &&
        data.question is string && data.question.size() >= 1 && data.question.size() <= 500 &&
        data.answer is string && data.answer.size() >= 1 && data.answer.size() <= 4000 &&
        isValidPct(data.rubricScore) &&
        data.aiFeedback is string && data.aiFeedback.size() <= 6000;
    }

    function isValidPassportProject(data, userId) {
      return data.userId == userId &&
        data.title is string && data.title.size() >= 1 && data.title.size() <= 100 &&
        data.description is string && data.description.size() <= 400 &&
        data.skills is list && data.skills.size() <= 8 &&
        (data.skills.size() == 0 || data.skills[0] is string) &&
        data.repoUrl is string && data.repoUrl.size() <= 300 &&
        data.completed is bool;
    }

    function isValidChallengeSubmission(data, userId) {
      return data.userId == userId &&
        data.challengeId is string && data.challengeId.size() >= 1 && data.challengeId.size() <= 64 &&
        data.skill is string && data.skill.size() >= 1 && data.skill.size() <= 40 &&
        data.language is string && data.language.size() >= 1 && data.language.size() <= 32 &&
        data.solutionText is string && data.solutionText.size() >= 1 && data.solutionText.size() <= 4000 &&
        isValidPct(data.score) &&
        data.passed is bool &&
        data.xpEarned is int && data.xpEarned >= 0 && data.xpEarned <= 500;
    }

    match /users/{userId} {
      allow get: if isOwner(userId) && isValidId(userId);
      allow list: if false;

      allow create: if isOwner(userId) &&
        isValidId(userId) &&
        incoming().keys().hasAll([
          'userId', 'displayName', 'educationLevel', 'language', 'roleView',
          'xp', 'streakDays', 'marksPercent', 'dailyMinutesGoal',
          'targetCareerId', 'leaderboardOptIn', 'createdAt', 'updatedAt'
        ]) &&
        incoming().keys().hasOnly([
          'userId', 'displayName', 'educationLevel', 'stageDetail', 'learningPreference',
          'language', 'roleView', 'xp', 'streakDays', 'marksPercent', 'dailyMinutesGoal',
          'skillJava', 'skillCpp', 'skillPython', 'skillMl', 'skillMath',
          'skillDsa', 'skillWeb', 'skillGameDev',
          'interestCoding', 'interestAi', 'interestMath', 'interestDesign',
          'targetCareerId', 'leaderboardOptIn', 'createdAt', 'updatedAt'
        ]) &&
        isValidTimestamp(incoming().createdAt) &&
        isValidTimestamp(incoming().updatedAt) &&
        isValidUserProfile(incoming(), userId);

      allow update: if isOwner(userId) &&
        isValidId(userId) &&
        isValidUserProfile(incoming(), userId) &&
        incoming().userId == existing().userId &&
        incoming().createdAt == existing().createdAt &&
        isValidTimestamp(incoming().updatedAt) &&
        incoming().diff(existing()).affectedKeys().hasOnly([
          'displayName', 'educationLevel', 'stageDetail', 'learningPreference',
          'language', 'roleView', 'xp', 'streakDays', 'marksPercent', 'dailyMinutesGoal',
          'skillJava', 'skillCpp', 'skillPython', 'skillMl', 'skillMath',
          'skillDsa', 'skillWeb', 'skillGameDev',
          'interestCoding', 'interestAi', 'interestMath', 'interestDesign',
          'targetCareerId', 'leaderboardOptIn', 'updatedAt'
        ]);

      allow delete: if isOwner(userId) && isValidId(userId);

      match /study_tasks/{taskId} {
        allow get: if isOwner(userId) && isValidId(taskId);
        allow list: if isOwner(userId);

        allow create: if isOwner(userId) &&
          isValidId(taskId) &&
          incoming().keys().hasAll([
            'userId', 'title', 'subject', 'durationMinutes', 'xpReward',
            'priority', 'completed', 'recovery', 'dayLabel', 'createdAt', 'updatedAt'
          ]) &&
          incoming().keys().hasOnly([
            'userId', 'title', 'subject', 'durationMinutes', 'xpReward',
            'priority', 'completed', 'recovery', 'dayLabel', 'createdAt', 'updatedAt'
          ]) &&
          isValidTimestamp(incoming().createdAt) &&
          isValidTimestamp(incoming().updatedAt) &&
          isValidStudyTask(incoming(), userId);

        allow update: if isOwner(userId) &&
          isValidId(taskId) &&
          isValidStudyTask(incoming(), userId) &&
          incoming().userId == existing().userId &&
          incoming().createdAt == existing().createdAt &&
          isValidTimestamp(incoming().updatedAt) &&
          incoming().diff(existing()).affectedKeys().hasOnly([
            'title', 'subject', 'durationMinutes', 'xpReward',
            'priority', 'completed', 'recovery', 'dayLabel', 'updatedAt'
          ]);

        allow delete: if isOwner(userId) && isValidId(taskId);
      }

      match /canvas_designs/{designId} {
        allow get: if isOwner(userId) && isValidId(designId);
        allow list: if isOwner(userId);

        allow create: if isOwner(userId) &&
          isValidId(designId) &&
          incoming().keys().hasAll([
            'userId', 'title', 'templateType', 'paletteKey', 'tagline',
            'nodes', 'aiGenerated', 'createdAt', 'updatedAt'
          ]) &&
          incoming().keys().hasOnly([
            'userId', 'title', 'templateType', 'paletteKey', 'tagline',
            'nodes', 'aiGenerated', 'createdAt', 'updatedAt'
          ]) &&
          isValidTimestamp(incoming().createdAt) &&
          isValidTimestamp(incoming().updatedAt) &&
          isValidCanvasDesign(incoming(), userId);

        allow update: if isOwner(userId) &&
          isValidId(designId) &&
          isValidCanvasDesign(incoming(), userId) &&
          incoming().userId == existing().userId &&
          incoming().createdAt == existing().createdAt &&
          isValidTimestamp(incoming().updatedAt) &&
          incoming().diff(existing()).affectedKeys().hasOnly([
            'title', 'templateType', 'paletteKey', 'tagline',
            'nodes', 'aiGenerated', 'updatedAt'
          ]);

        allow delete: if isOwner(userId) && isValidId(designId);
      }

      match /copilot_messages/{messageId} {
        allow get: if isOwner(userId) && isValidId(messageId);
        allow list: if isOwner(userId);

        allow create: if isOwner(userId) &&
          isValidId(messageId) &&
          incoming().keys().hasAll(['userId', 'sender', 'mode', 'content', 'createdAt']) &&
          incoming().keys().hasOnly(['userId', 'sender', 'mode', 'content', 'createdAt']) &&
          isValidTimestamp(incoming().createdAt) &&
          isValidCopilotMessage(incoming(), userId);

        allow update: if false;
        allow delete: if isOwner(userId) && isValidId(messageId);
      }

      match /quiz_attempts/{attemptId} {
        allow get: if isOwner(userId) && isValidId(attemptId);
        allow list: if isOwner(userId);

        allow create: if isOwner(userId) &&
          isValidId(attemptId) &&
          incoming().keys().hasAll([
            'userId', 'subject', 'score', 'totalQuestions',
            'correctCount', 'xpEarned', 'createdAt'
          ]) &&
          incoming().keys().hasOnly([
            'userId', 'subject', 'score', 'totalQuestions',
            'correctCount', 'xpEarned', 'createdAt'
          ]) &&
          isValidTimestamp(incoming().createdAt) &&
          isValidQuizAttempt(incoming(), userId);

        allow update: if false;
        allow delete: if isOwner(userId) && isValidId(attemptId);
      }

      match /interview_logs/{logId} {
        allow get: if isOwner(userId) && isValidId(logId);
        allow list: if isOwner(userId);

        allow create: if isOwner(userId) &&
          isValidId(logId) &&
          incoming().keys().hasAll([
            'userId', 'careerId', 'question', 'answer',
            'rubricScore', 'aiFeedback', 'createdAt'
          ]) &&
          incoming().keys().hasOnly([
            'userId', 'careerId', 'question', 'answer',
            'rubricScore', 'aiFeedback', 'createdAt'
          ]) &&
          isValidTimestamp(incoming().createdAt) &&
          isValidInterviewLog(incoming(), userId);

        allow update: if false;
        allow delete: if isOwner(userId) && isValidId(logId);
      }

      match /projects/{projectId} {
        allow get: if isOwner(userId) && isValidId(projectId);
        allow list: if isOwner(userId);

        allow create: if isOwner(userId) &&
          isValidId(projectId) &&
          incoming().keys().hasAll([
            'userId', 'title', 'description', 'skills', 'repoUrl',
            'completed', 'createdAt', 'updatedAt'
          ]) &&
          incoming().keys().hasOnly([
            'userId', 'title', 'description', 'skills', 'repoUrl',
            'completed', 'createdAt', 'updatedAt'
          ]) &&
          isValidTimestamp(incoming().createdAt) &&
          isValidTimestamp(incoming().updatedAt) &&
          isValidPassportProject(incoming(), userId);

        allow update: if isOwner(userId) &&
          isValidId(projectId) &&
          isValidPassportProject(incoming(), userId) &&
          incoming().userId == existing().userId &&
          incoming().createdAt == existing().createdAt &&
          isValidTimestamp(incoming().updatedAt) &&
          incoming().diff(existing()).affectedKeys().hasOnly([
            'title', 'description', 'skills', 'repoUrl', 'completed', 'updatedAt'
          ]);

        allow delete: if isOwner(userId) && isValidId(projectId);
      }

      match /coding_challenges/{challengeId} {
        allow get: if isOwner(userId) && isValidId(challengeId);
        allow list: if isOwner(userId);

        allow create: if isOwner(userId) &&
          isValidId(challengeId) &&
          incoming().keys().hasAll([
            'userId', 'challengeId', 'skill', 'language', 'solutionText',
            'score', 'passed', 'xpEarned', 'createdAt'
          ]) &&
          incoming().keys().hasOnly([
            'userId', 'challengeId', 'skill', 'language', 'solutionText',
            'score', 'passed', 'xpEarned', 'createdAt'
          ]) &&
          isValidTimestamp(incoming().createdAt) &&
          isValidChallengeSubmission(incoming(), userId);

        allow update: if false;
        allow delete: if isOwner(userId) && isValidId(challengeId);
      }
    }
  }
}
```

## firestore.test.js

```javascript
const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_123";
const BOB_UID = "bob_456";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

function sampleProfile(uid, ts) {
  return {
    userId: uid,
    displayName: "Ananya",
    educationLevel: "BTECH_AIML",
    language: "EN",
    roleView: "STUDENT",
    xp: 240,
    streakDays: 5,
    marksPercent: 86,
    dailyMinutesGoal: 90,
    skillJava: 70,
    skillCpp: 60,
    skillPython: 85,
    skillMl: 72,
    skillMath: 80,
    skillDsa: 65,
    skillWeb: 58,
    skillGameDev: 35,
    interestCoding: 88,
    interestAi: 92,
    interestMath: 78,
    interestDesign: 64,
    targetCareerId: "ai_ml_engineer",
    leaderboardOptIn: true,
    createdAt: ts,
    updatedAt: ts,
  };
}

test("Unauthenticated user cannot read or write any collection", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const ts = new Date(Date.now() - 1000);
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).set(sampleProfile(ALICE_UID, ts)));
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("study_tasks").get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("canvas_designs").get());
});

test("Owner can create, read, and partially update own profile", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const ts = new Date(Date.now() - 5000);
  const ref = aliceDb.collection("users").doc(ALICE_UID);

  await assertSucceeds(ref.set(sampleProfile(ALICE_UID, ts)));
  await assertSucceeds(ref.get());
  await assertSucceeds(
    ref.update({
      xp: 300,
      language: "HI",
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject ghost field
  await assertFails(
    ref.update({
      isAdmin: true,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject createdAt mutation
  await assertFails(
    ref.update({
      createdAt: new Date(Date.now() - 1000),
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject future timestamp
  await assertFails(
    ref.update({
      xp: 310,
      updatedAt: new Date(Date.now() + 60000),
    })
  );

  // Reject cross-user profile read/write
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).update({ xp: 999, updatedAt: new Date(Date.now() - 1000) }));
});

test("Study tasks CRUD and isolation", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const ts = new Date(Date.now() - 3000);
  const col = aliceDb.collection("users").doc(ALICE_UID).collection("study_tasks");

  await assertSucceeds(
    col.doc("task_1").set({
      userId: ALICE_UID,
      title: "Practice Java Streams",
      subject: "Java",
      durationMinutes: 30,
      xpReward: 40,
      priority: "HIGH",
      completed: false,
      recovery: false,
      dayLabel: "Today",
      createdAt: ts,
      updatedAt: ts,
    })
  );

  await assertSucceeds(col.get());
  await assertSucceeds(col.doc("task_1").update({ completed: true, updatedAt: new Date(Date.now() - 1000) }));

  // Reject extra @DocumentId field inside payload
  await assertFails(
    col.doc("task_2").set({
      id: "task_2",
      userId: ALICE_UID,
      title: "Invalid ID key",
      subject: "Java",
      durationMinutes: 25,
      xpReward: 30,
      priority: "LOW",
      completed: false,
      recovery: false,
      dayLabel: "Today",
      createdAt: ts,
      updatedAt: ts,
    })
  );

  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("study_tasks").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("study_tasks").doc("task_1").delete());
});

test("Canvas designs, copilot messages, quiz attempts, and interview logs", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const ts = new Date(Date.now() - 2000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("canvas_designs").doc("design_1").set({
      userId: ALICE_UID,
      title: "AI Engineer Roadmap",
      templateType: "ROADMAP",
      paletteKey: "COBALT_BLUEPRINT",
      tagline: "Step by step to ML mastery",
      nodes: [
        {
          nodeId: "n1",
          title: "Python & Math",
          body: "NumPy, Linear Algebra",
          xRatio: 0.1,
          yRatio: 0.15,
          colorHex: "#2347E8",
          shape: "ROUNDED",
        },
      ],
      aiGenerated: true,
      createdAt: ts,
      updatedAt: ts,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("copilot_messages").doc("msg_1").set({
      userId: ALICE_UID,
      sender: "USER",
      mode: "EXPLAIN_CODE",
      content: "Explain recursion in C++",
      createdAt: ts,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("quiz_attempts").doc("quiz_1").set({
      userId: ALICE_UID,
      subject: "Java",
      score: 80,
      totalQuestions: 5,
      correctCount: 4,
      xpEarned: 80,
      createdAt: ts,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("interview_logs").doc("log_1").set({
      userId: ALICE_UID,
      careerId: "java_developer",
      question: "What is the JVM?",
      answer: "Java Virtual Machine runs bytecode across platforms.",
      rubricScore: 78,
      aiFeedback: "Clear core definition. Mention JIT compilation for extra depth.",
      createdAt: ts,
    })
  );

  // Immutable append-only logs cannot be updated
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("copilot_messages").doc("msg_1").update({ content: "tampered" })
  );
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("quiz_attempts").doc("quiz_1").update({ score: 100 })
  );
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("interview_logs").doc("log_1").update({ rubricScore: 100 })
  );
});

test("Naksha Passport projects, coding challenges, and profile preferences", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const ts = new Date(Date.now() - 2000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      ...sampleProfile(ALICE_UID, ts),
      stageDetail: "College Year 2",
      learningPreference: "HANDS_ON",
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("projects").doc("proj_1").set({
      userId: ALICE_UID,
      title: "AI Naksha Android App",
      description: "Kotlin + Compose + Firestore career mentor",
      skills: ["Java", "Python", "ML"],
      repoUrl: "https://github.com/example/ai-naksha",
      completed: true,
      createdAt: ts,
      updatedAt: ts,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("coding_challenges").doc("sub_1").set({
      userId: ALICE_UID,
      challengeId: "two_sum",
      skill: "DSA",
      language: "Java",
      solutionText: "Use HashMap to store seen values and check complement in O(n).",
      score: 90,
      passed: true,
      xpEarned: 60,
      createdAt: ts,
    })
  );

  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("coding_challenges").doc("sub_1").update({ score: 100 })
  );

  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("projects").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("coding_challenges").get());
});

```

## gradle/libs.versions.toml

```toml
[versions]
agp = "9.1.1"
coreKtx = "1.18.0"
junit = "4.13.2"
junitVersion = "1.3.0"
espressoCore = "3.7.0"
lifecycleRuntimeKtx = "2.8.7"
lifecycleViewmodelCompose = "2.8.7"
lifecycleRuntimeCompose = "2.8.7"
activityCompose = "1.10.1"
kotlin = "2.4.21"
composeBom = "2026.06.01"
googleDevtoolsKsp = "2.3.14"
navigationCompose = "2.8.9"
roomRuntime = "2.7.0"
roomKtx = "2.7.0"
roomCompiler = "2.7.0"
kotlinxCoroutinesTest = "1.10.2"
core = "1.6.1"
runner = "1.6.2"
coilCompose = "2.7.0"
retrofit = "2.12.0"
converterMoshi = "2.12.0"
kotlinxCoroutinesAndroid = "1.10.2"
kotlinxCoroutinesCore = "1.10.2"
accompanistPermissions = "0.37.3"
playServicesLocation = "21.3.0"
cameraCamera2 = "1.5.0"
cameraLifecycle = "1.5.0"
cameraView = "1.5.0"
cameraCore = "1.5.0"
loggingInterceptor = "4.10.0"
okhttp = "4.10.0"
moshiKotlin = "1.15.2"
moshiKotlinCodegen = "1.15.2"
datastorePreferences = "1.1.7"
robolectric = "4.16.1"
firebaseBom = "35.1.0"
secretsGradlePlugin = "2.0.1"
googleServices = "4.5.0"
credentials = "1.5.0"
googleid = "1.1.1"


[libraries]
androidx-core-ktx = { group = "androidx.core", name = "core-ktx", version.ref = "coreKtx" }
junit = { group = "junit", name = "junit", version.ref = "junit" }
androidx-junit = { group = "androidx.test.ext", name = "junit", version.ref = "junitVersion" }
androidx-espresso-core = { group = "androidx.test.espresso", name = "espresso-core", version.ref = "espressoCore" }
androidx-lifecycle-runtime-ktx = { group = "androidx.lifecycle", name = "lifecycle-runtime-ktx", version.ref = "lifecycleRuntimeKtx" }
androidx-lifecycle-viewmodel-compose = { group = "androidx.lifecycle", name = "lifecycle-viewmodel-compose", version.ref = "lifecycleViewmodelCompose" }
androidx-lifecycle-runtime-compose = { group = "androidx.lifecycle", name = "lifecycle-runtime-compose", version.ref = "lifecycleRuntimeCompose" }
androidx-activity-compose = { group = "androidx.activity", name = "activity-compose", version.ref = "activityCompose" }
androidx-compose-bom = { group = "androidx.compose", name = "compose-bom", version.ref = "composeBom" }
androidx-compose-ui = { group = "androidx.compose.ui", name = "ui" }
androidx-compose-ui-graphics = { group = "androidx.compose.ui", name = "ui-graphics" }
androidx-compose-ui-tooling = { group = "androidx.compose.ui", name = "ui-tooling" }
androidx-compose-ui-tooling-preview = { group = "androidx.compose.ui", name = "ui-tooling-preview" }
androidx-compose-ui-test-manifest = { group = "androidx.compose.ui", name = "ui-test-manifest" }
androidx-compose-ui-test-junit4 = { group = "androidx.compose.ui", name = "ui-test-junit4" }
androidx-navigation-compose = { group = "androidx.navigation", name = "navigation-compose", version.ref = "navigationCompose" }
androidx-room-runtime = { group = "androidx.room", name = "room-runtime", version.ref = "roomRuntime" }
androidx-room-ktx = { group = "androidx.room", name = "room-ktx", version.ref = "roomKtx" }
androidx-room-compiler = { group = "androidx.room", name = "room-compiler", version.ref = "roomCompiler" }
kotlinx-coroutines-test = { group = "org.jetbrains.kotlinx", name = "kotlinx-coroutines-test", version.ref = "kotlinxCoroutinesTest" }
androidx-core = { group = "androidx.test", name = "core", version.ref = "core" }
androidx-runner = { group = "androidx.test", name = "runner", version.ref = "runner" }
androidx-compose-material3 = { group = "androidx.compose.material3", name = "material3" }
androidx-compose-material-icons-core = { group = "androidx.compose.material", name = "material-icons-core" }
androidx-compose-material-icons-extended = { group = "androidx.compose.material", name = "material-icons-extended" }
coil-compose = { group = "io.coil-kt", name = "coil-compose", version.ref = "coilCompose" }
retrofit = { group = "com.squareup.retrofit2", name = "retrofit", version.ref = "retrofit" }
converter-moshi = { group = "com.squareup.retrofit2", name = "converter-moshi", version.ref = "converterMoshi" }
kotlinx-coroutines-android = { group = "org.jetbrains.kotlinx", name = "kotlinx-coroutines-android", version.ref = "kotlinxCoroutinesAndroid" }
kotlinx-coroutines-core = { group = "org.jetbrains.kotlinx", name = "kotlinx-coroutines-core", version.ref = "kotlinxCoroutinesCore" }
accompanist-permissions = { group = "com.google.accompanist", name = "accompanist-permissions", version.ref = "accompanistPermissions" }
play-services-location = { group = "com.google.android.gms", name = "play-services-location", version.ref = "playServicesLocation" }
androidx-camera-camera2 = { group = "androidx.camera", name = "camera-camera2", version.ref = "cameraCamera2" }
androidx-camera-lifecycle = { group = "androidx.camera", name = "camera-lifecycle", version.ref = "cameraLifecycle" }
androidx-camera-view = { group = "androidx.camera", name = "camera-view", version.ref = "cameraView" }
androidx-camera-core = { group = "androidx.camera", name = "camera-core", version.ref = "cameraCore" }
logging-interceptor = { group = "com.squareup.okhttp3", name = "logging-interceptor", version.ref = "loggingInterceptor" }
okhttp = { group = "com.squareup.okhttp3", name = "okhttp", version.ref = "okhttp" }
moshi-kotlin = { group = "com.squareup.moshi", name = "moshi-kotlin", version.ref = "moshiKotlin" }
moshi-kotlin-codegen = { group = "com.squareup.moshi", name = "moshi-kotlin-codegen", version.ref = "moshiKotlinCodegen" }
androidx-datastore-preferences = { group = "androidx.datastore", name = "datastore-preferences", version.ref = "datastorePreferences" }
robolectric = { group = "org.robolectric", name = "robolectric", version.ref = "robolectric" }
firebase-bom = { group = "com.google.firebase", name = "firebase-bom", version.ref = "firebaseBom" }
firebase-ai = { group = "com.google.firebase", name = "firebase-ai" }
firebase-appcheck-recaptcha = { group = "com.google.firebase", name = "firebase-appcheck-recaptcha" }
firebase-appcheck-debug = { group = "com.google.firebase", name = "firebase-appcheck-debug" }
firebase-firestore = { group = "com.google.firebase", name = "firebase-firestore" }
firebase-auth = { group = "com.google.firebase", name = "firebase-auth" }
androidx-credentials = { group = "androidx.credentials", name = "credentials", version.ref = "credentials" }
androidx-credentials-play-services = { group = "androidx.credentials", name = "credentials-play-services-auth", version.ref = "credentials" }
googleid = { group = "com.google.android.libraries.identity.googleid", name = "googleid", version.ref = "googleid" }


[plugins]
android-application = { id = "com.android.application", version.ref = "agp" }
kotlin-compose = { id = "org.jetbrains.kotlin.plugin.compose", version.ref = "kotlin" }
google-devtools-ksp = { id = "com.google.devtools.ksp", version.ref = "googleDevtoolsKsp" }
secrets = { id = "com.google.android.libraries.mapsplatform.secrets-gradle-plugin", version.ref = "secretsGradlePlugin" }
google-services = { id = "com.google.gms.google-services", version.ref = "googleServices" }
```

## gradle/wrapper/gradle-wrapper.properties

```properties
distributionBase=GRADLE_USER_HOME
distributionPath=wrapper/dists
distributionUrl=https\://services.gradle.org/distributions/gradle-9.3.1-bin.zip
networkTimeout=10000
validateDistributionUrl=true
zipStoreBase=GRADLE_USER_HOME
zipStorePath=wrapper/dists
```

## gradle.properties

```properties
# Project-wide Gradle settings.
# IDE (e.g. Android Studio) users:
# Gradle settings configured through the IDE *will override*
# any settings specified in this file.
# For more details on how to configure your build environment visit
# http://www.gradle.org/docs/current/userguide/build_environment.html
# Specifies the JVM arguments used for the daemon process.
# The setting is particularly useful for tweaking memory settings.
org.gradle.jvmargs=-Xmx4g -Dfile.encoding=UTF-8
# When configured, Gradle will run in incubating parallel mode.
# This option should only be used with decoupled projects. For more details, visit
# https://developer.android.com/r/tools/gradle-multi-project-decoupled-projects
org.gradle.parallel=true
# Kotlin code style for this project: "official" or "obsolete":
kotlin.code.style=official
# Enables namespacing of each library's R class so that its R class includes only the
# resources declared in the library itself and none from the library's dependencies,
# thereby reducing the size of the R class for that library
android.nonTransitiveRClass=true
org.gradle.caching=true
org.gradle.configuration-cache=true
# Set the maximum number of workers to 4 to avoid overloading the machine.
org.gradle.workers.max=4
# Set the Kotlin compiler execution strategy to in-process to avoid "Could not
# connect to Kotlin compile daemon" error.
kotlin.compiler.execution.strategy=in-process
# Allow the google-services plugin to work even if the google-services.json is not present.
googleServices.missing.passthrough=true
```

## metadata.json

```json
{
  "name": "AI Naksha",
  "description": "Smart Career Recommendation, Intelligent Study Planner, AI Learning Copilot & Mock Interview",
  "requestFramePermissions": [],
  "majorCapabilities": ["MAJOR_CAPABILITY_SERVER_SIDE_GEMINI_API"]
}
```

## settings.gradle.kts

```kotlin
pluginManagement {
  repositories {
    google {
      content {
        includeGroupByRegex("com\\.android.*")
        includeGroupByRegex("com\\.google.*")
        includeGroupByRegex("androidx.*")
      }
    }
    mavenCentral()
    gradlePluginPortal()
  }
}

plugins { id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0" }

dependencyResolutionManagement {
  repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
  repositories {
    google()
    mavenCentral()
  }
}

rootProject.name = "AI Naksha"

include(":app")
```

