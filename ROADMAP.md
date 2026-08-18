# ROADMAP — Headache

This document is the emergency handoff and developer roadmap for Headache (foxwoodacademy/Headache-). If you need to move to another contributor or model, this file contains the context, scope, architecture, priorities, how to build, and next steps.

---

## Project summary
Headache is an Android-first field estimator and job-management app for small lawn, tree, and landscaping crews. Goals:
- Quickly create bids/estimates in the field
- Calculate travel/fuel, labor, disposal, and materials costs
- Print short receipts/estimates to inexpensive thermal ESC/POS printers
- Store jobs locally (offline-first) and export for bookkeeping
- Use free/open mapping/routing services (MapLibre, OSM, Nominatim, ORS/OSRM) for distance calculations
- Keep the initial product free-tier friendly; add cloud sync and ML later

---

## Repo structure (high level)
- /app: Android app module (Kotlin, Jetpack Compose)
  - src/main/java/com/foxwoodacademy/headache/
    - data: Room entities, DAOs, AppDatabase
    - repo: repositories to access DB
    - ui: Compose screens
    - util: estimator, CSV export, etc.
- /docs: design docs, backlog, roadmap (older)
- README.md, ROADMAP.md, LICENSE, .gitignore

---

## Tech stack
- Language: Kotlin (Android)
- UI: Jetpack Compose
- Local DB: Room (Room + Flow + Coroutines)
- Maps: MapLibre (OSM tiles) + Nominatim geocoding
- Routing: OpenRouteService (ORS) or OSRM (self-host or free tier)
- Printing: ESC/POS over Bluetooth (Android BluetoothSocket RFCOMM)
- Build: Gradle (Kotlin DSL)
- Optional future: Firebase or Supabase for cloud sync/auth

---

## Free-tier / API notes
- Map tiles: OpenStreetMap via MapLibre (no per-request billing). Respect tile usage policies.
- Geocoding: Nominatim (free; rate-limited — cache results and add user-editable fallback addresses).
- Routing: OpenRouteService has free tier; OSRM public instances exist but reliability varies. Consider running a cheap OSRM server if scaling.
- Gas prices: EIA has weekly state averages (free); seed defaults and allow manual entry per-job.
- Dump fees/materials: no universal free API. Store configurable regional defaults and allow editing per provider.

---

## Data model (current)
- Job (jobs table)
  - id, customerName, address, lat, lon, notes, estimatedHours, createdAt
- Settings (settings table)
  - id(0), defaultHourlyRate, truckMpg, defaultDumpFee, gasPricePerGallon

Notes: This is intentionally minimal. Expand later to include:
- Customers (separate entity) with contact info
- Crew members, timesheets, roles
- Equipment and trailers with hourly costs
- Photos and attachments (store locally or in cloud storage)

---

## How to build & run (dev)
1. Clone: git clone https://github.com/foxwoodacademy/Headache-.git
2. Open in Android Studio (Chipmunk or later) and let Gradle sync
3. Build & Run on device/emulator (min SDK 24)
4. For Bluetooth ESC/POS testing: either pair a printer with the device or use the simulated print helper in docs/esc_pos_printer.md

---

## Handoff checklist (what a new dev needs immediately)
- Java/Kotlin 1.9+ and Android Studio
- Understand Jetpack Compose and coroutines/Flow
- API keys (if switching to commercial routing/maps) — currently app uses free services
- Test devices (Android tablet preferred) or emulator
- Cheap ESC/POS printer for integration testing (optional; printing can be simulated)
- This ROADMAP.md and docs/ folder for references

---

## Immediate priorities (Phase 1 - Month 1)
1. Job Intake (done basic): address, customer, notes, estimated hours, photo notes placeholder
2. Local DB (Room) and CSV export (done basic)
3. Estimator UI: inputs for labor hours, hourly rate (editable in Settings), vehicle MPG, gas price (editable), dump fee, materials cost, margin percent; show breakdown and total (next)
4. Job List and Job Details screen (next)
5. Map routing integration: geocode address and compute round-trip miles using ORS/OSRM; persist distance for job (next)
6. ESC/POS print helper: simulation mode now, real BT helper next

Estimates: 4–7 days of focused development to get items 3–6 working end-to-end as a prototype.

---

## Phase 2 (after prototype)
- Cloud sync and authentication (Firebase or Supabase)
- Crew scheduling: assign crew/trucks/equipment to jobs; simple route day planner
- CSV and accounting exports for 1099/payroll bookkeeping
- Route optimization (simple TSP heuristic for daily runs)
- Basic payments integration (Square/Stripe)
- UI polish, onboarding, in-app settings editor

---

## Phase 3 (stretch)
- Species recognition (ML): build a mobile classifier (TFLite/CoreML) using transfer learning on public datasets (iNaturalist, PlantNet), on-device inference and crowd-sourced corrections. Expect significant data work.
- Admin web dashboard for fleet managers
- Materials ordering & supplier integrations

---

## Species recognition — quick plan
- Start as Phase 3. Steps:
  1. Select target species list (50–100 common local species first)
  2. Acquire images (iNaturalist, PlantNet, public domain) and clean labels
  3. Train a lightweight model (MobileNet/ EfficientNet-lite) with transfer learning
  4. Convert to TFLite for Android and integrate on-device with fallback to cloud API
  5. UX: require multiple photos (leaf, bark, whole tree); show confidence and allow corrections

Cost/time: a first pass for ~30 species: 4–8 weeks (data + model + integration). A production-grade classifier is months and requires ongoing labeling.

---

## Printing strategy
- Implement print simulation first (console log & save formatted text file)
- Implement Bluetooth RFCOMM print helper that sends ESC/POS bytes to paired devices
- Keep printer formatting simple: header, item lines, totals, small logo bitmap (optional)
- Provide Settings to calibrate paper width and font sizing

---

## Configuration & defaults
All rates and defaults must be editable from the Settings screen in-app. Do not hardcode. Examples of settings to include:
- Hourly rate presets per role (crew member, lead, climber)
- Crew size default for quick estimates
- Truck MPG and fuel cost per gallon
- Dump fee per cubic yard or per ton (regionally configurable)
- Equipment hourly/minute costs
- Margin percent presets

---

## Testing & QA
- Unit tests for estimator math and CSV export logic
- Integration tests for Room DB operations
- Manual testing for Map routing (geocoding edge cases) and printing
- Test on multiple Android OS versions (24+) and different screen sizes

---

## CI/CD and releases
- Add GitHub Actions workflow to build the APK on push, run lint, and upload artifacts (recommended next step)
- Create releases for test APKs (Add as GitHub release CI job)

---

## Security & privacy
- Do not store PII in plaintext externally; local storage OK for MVP but plan secure cloud storage later
- If adding authentication or payment, use secure token storage (Android Keystore)

---

## Ownership & license
- Repo uses MIT license (see LICENSE).

---

## Next actions I will take (unless you tell me otherwise)
1. Implement Job List and Job Details screens with ability to view saved jobs and export CSV per-job (2–3 days)
2. Implement Estimator UI and wire to Estimator util (2–3 days)
3. Integrate OpenRouteService routing to fetch round-trip distance and store it on the job (2–3 days)
4. Add simulated print preview and a Bluetooth print helper skeleton (2 days)

If you prefer a different order, say so. I will proceed now with (1) Job List & Details and (2) Estimator UI.

---

If anyone new needs to pick this up: fork the repo, build in Android Studio, read this file and docs/, and start with the `app` module. If you have questions, open issues in the repository with the `help-wanted` label.
