# DEV_NOTES

This file lists quick developer notes for the Headache project and how to continue stubbing features.

- Use JobRepository and AppDatabase.getInstance(context) to access DB in UI previews and activities.
- Many UI components are stubs and should be wired through a proper NavHost (Navigation Compose) if desired.
- RouteService is a tiny Retrofit stub for OpenRouteService. Provide an API key via headers or a custom OkHttp interceptor when integrating.
- PrintSimulator writes a plain text preview to app files/ for sharing or inspection.
- Add proper error handling and coroutine scoping (ViewModel) for production.

Suggested next dev tasks (short):
- Wire JobList -> JobDetails -> Estimator using a simple nav state (MainActivity already shows a small nav switcher).
- Add photo capture (use AndroidX CameraX or ACTION_IMAGE_CAPTURE intent) and attach to Job.
- Add unit tests for Estimator util and CsvExport.
- Replace the ORS stub models with full response parsing and add API key handling.
