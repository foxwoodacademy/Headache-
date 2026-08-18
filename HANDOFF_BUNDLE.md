# HANDOFF_BUNDLE — Headache (emergency)

This file is a compact handoff package with exact commands, snippets, and notes so anyone (or another model) can pick up development without chatting.

Repo: https://github.com/foxwoodacademy/Headache-

---

1) Quick goals of the bundle
- Ensure you can build an APK locally (gradle wrapper instructions)
- Provide steps to run the app and download CI artifact
- Provide key code snippets for Room migration, ORS integration, and print simulation
- Prioritized next tasks and exact file locations for implementation

---

2) Build & run locally (exact commands)
- Install JDK 17 and Android Studio.
- In repo root, generate Gradle wrapper if missing:
  - macOS / Linux:
    - curl -sS https://services.gradle.org/distributions/gradle-8.4-bin.zip -o gradle-8.4-bin.zip
    - unzip gradle-8.4-bin.zip -d gradle-wrapper-temp
    - mkdir -p gradle/wrapper
    - cp gradle-wrapper-temp/gradle-8.4/bin/gradle gradlew || true
    - chmod +x gradlew
  - or simpler (if gradle installed): gradle wrapper --gradle-version 8.4
- Build APK locally:
  - ./gradlew assembleDebug --no-daemon
  - APK path: app/build/outputs/apk/debug/app-debug.apk
- If you don't want to build, download the artifact from the latest Actions run (Actions → Headache- → recent run → Artifacts → Headache-debug-apk).

---

3) CI notes (Actions)
- Workflow file: .github/workflows/android.yml
- The CI creates a placeholder APK if the wrapper is missing. If you want a real build in CI, add gradlew to the repo or enable Gradle caching and proper Gradle wrapper files.

To add Gradle wrapper to repo (recommended):
- Run locally: ./gradlew wrapper --gradle-version 8.4
- Commit generated files: gradle/wrapper/gradle-wrapper.jar, gradle/wrapper/gradle-wrapper.properties, gradlew, gradlew.bat

---

4) Room migration snippet (apply when changing Job entity)
- Current Job entity: app/src/main/java/.../data/Job.kt
- Migration example (Kotlin) — add this to AppDatabase companion when bumping version:

val MIGRATION_1_2 = object : Migration(1, 2) {
  override fun migrate(database: SupportSQLiteDatabase) {
    // Add new columns with defaults
    database.execSQL("ALTER TABLE jobs ADD COLUMN totalEstimate REAL DEFAULT 0.0 NOT NULL")
    database.execSQL("ALTER TABLE jobs ADD COLUMN miles REAL DEFAULT 0.0 NOT NULL")
    database.execSQL("ALTER TABLE jobs ADD COLUMN laborCost REAL DEFAULT 0.0 NOT NULL")
    database.execSQL("ALTER TABLE jobs ADD COLUMN fuelCost REAL DEFAULT 0.0 NOT NULL")
    database.execSQL("ALTER TABLE jobs ADD COLUMN materialsCost REAL DEFAULT 0.0 NOT NULL")
    database.execSQL("ALTER TABLE jobs ADD COLUMN estimateSavedAt INTEGER DEFAULT 0 NOT NULL")
  }
}

// then when building DB:
Room.databaseBuilder(...)
  .addMigrations(MIGRATION_1_2)
  .build()

---

5) OpenRouteService (ORS) integration snippet (Retrofit)
- File: app/src/main/java/.../network/RouteService.kt (exists)
- Example call (Coroutine scope / suspend):

val service = RouteService.create(apiKey)
val coords = listOf(listOf(lon1, lat1), listOf(lon2, lat2)) // lon,lat
val resp = service.getRoute(OrsRequest(coordinates = coords))
if (resp.isSuccessful) {
  val body = resp.body()
  val distanceMeters = body?.routes?.firstOrNull()?.summary?.distance ?: 0.0
  val distanceMiles = distanceMeters / 1609.344
}

- Note: ORS requires an API key. For free-tier use, either sign up for ORS free plan or use OSRM public server (URL changes and return format differs).
- Cache the computed distance on the Job row to avoid repeated calls.

---

6) Print simulation & real printing notes
- Print simulator saved at: app/src/main/java/.../print/PrintSimulator.kt
- Simulate: write formatted text file and share via Android share intent for quick QA.
- Real printing: implement a Bluetooth RFCOMM connection using Android Bluetooth API and send ESC/POS bytes. Keep formatting simple.
- Sample ESC/POS sequence idea (pseudo):
  - Text lines + newline
  - Feed + cut commands depending on printer

---

7) Key files & where to edit
- MainActivity: app/src/main/java/com/foxwoodacademy/headache/MainActivity.kt
- DB: app/src/main/java/com/foxwoodacademy/headache/data/
- UI screens: app/src/main/java/com/foxwoodacademy/headache/ui/
- Network: app/src/main/java/com/foxwoodacademy/headache/network/
- Print: app/src/main/java/com/foxwoodacademy/headache/print/
- Docs: ROADMAP.md, docs/DEV_NOTES.md, docs/backlog.md

---

8) Priority next tasks (concrete code tasks)
- Wire navigation (Navigation Compose) to replace current simple screen switcher (MainActivity) — file locations: MainActivity + ui/*.kt
- Update Job entity (migration) and update repository and UI to save estimate fields
- Implement route distance compute and cache on job insert/update
- Photo capture & attach to job (CameraX or ACTION_IMAGE_CAPTURE intent)
- Implement per-job CSV export and Android share intent
- Add unit tests for Estimator.estimate and CsvExport

---

9) How to hand off to another dev or model
- Point them to ROADMAP.md and this HANDOFF_BUNDLE
- Tell them to run: ./gradlew assembleDebug (or download Actions artifact)
- Assign tasks from the "Priority next tasks" list with file paths

---

10) Emergency contacts (notes)
- Repo owner: foxwoodacademy (you)
- License: MIT (see LICENSE)

---

Commit this file and use it as the single source-of-truth for handoff.
