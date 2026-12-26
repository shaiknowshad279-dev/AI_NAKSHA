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

