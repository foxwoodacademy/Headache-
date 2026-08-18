# Headache

Headache — field estimator & job-management app for small lawn/tree/landscaping crews. Android-first MVP: job intake, estimator, MapLibre routing, Room DB, ESC/POS printing, CSV export.

Goals
- Android (Kotlin, Jetpack Compose) first
- Offline-first local DB (Room) with CSV export
- MapLibre for maps (OSM tiles) + Nominatim geocoding
- OpenRouteService or OSRM for routing/distance calculations
- Bluetooth ESC/POS thermal printing support
- Free-tier friendly: use OSS and free public APIs where possible

Quick start (dev)
1. Clone the repo
2. Open in Android Studio (Chipmunk or later)
3. Build and run the `app` module on an emulator or device (min SDK API 24+)

What I pushed in this commit
- Minimal Android app scaffold (Jetpack Compose MainActivity)
- README, LICENSE, .gitignore
- Docs: roadmap, backlog, ESC/POS notes

Next steps
- Implement Room schema and sample seed data
- Implement Job Intake and Estimator screens
- Add MapLibre + geocoding + routing example
- Add ESC/POS print helper and test with a cheap Bluetooth printer

If you want I can add a working demo APK in the releases once core features are implemented.
