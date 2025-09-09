# Vocabo

A modern, animated, gamified German learning companion (Android + Node.js backend).

## Structure
- `app/` – Android app (Java, Material, RecyclerView, MPAndroidChart, Firebase-ready)
- `backend/` – Node.js + Express + MongoDB API (Auth, Lessons, Progress/SRS, Leaderboard, AI)

## Prerequisites
- Android Studio (latest) + Android SDK 36
- Java 11 toolchain for Android build
- Node.js 20+
- MongoDB (local or Atlas)
- OpenAI API key (for AI features)

## Android App (app/)
1. Open the project root (`Vocabo/`) in Android Studio.
2. Let Gradle sync. We added dependencies for RecyclerView, CardView, Lottie (ready), MPAndroidChart, and Firebase BOM.
3. Run the app on an emulator or device. You should see sample flashcards in `MainActivity` with Text‑to‑Speech.

Notes:
- Permissions declared in `app/src/main/AndroidManifest.xml` for Internet and microphone.
- Sample UI components in `res/layout/`: `item_flashcard.xml`, `item_lesson.xml`, `item_progress_ring.xml`, `item_leaderboard.xml`.
- Core models and logic in `com.example.vocabo.model` and `com.example.vocabo.core`.

## Backend API (backend/)
1. Copy environment file and edit:
   ```bash
   cd backend
   cp .env.example .env
   # set MONGODB_URI, JWT_SECRET, OPENAI_API_KEY
   ```
2. Install dependencies and start dev server:
   ```bash
   npm install
   npm run dev
   ```
3. API runs at http://localhost:4000
4. Healthcheck: `GET /api/health`

### Key Endpoints
- Auth: `POST /api/auth/register`, `POST /api/auth/login`
- Lessons: `GET /api/lessons?level=A1&language=de`, `GET /api/lessons/:id`
- Progress (auth): `GET /api/progress/me`, `POST /api/progress/srs/review`, `POST /api/progress/lessons/:lessonId/complete`
- Leaderboard: `GET /api/leaderboard`
- AI (auth): `POST /api/ai/chat`, `GET /api/ai/sentence`

## Roadmap (short)
- Hook Android to backend (Retrofit) and Firebase Auth/Firestore
- Add motion/flip animations (MotionLayout) to flashcards
- Add confetti and celebration screens (Lottie) after lessons
- Implement offline-first sync and caching
- Add pronunciation scoring (Speech-to-Text) and AI feedback UI

## Design Notes
- Visual identity: Deep Blue→Purple gradient with red/gold accents
- Rounded cards, subtle elevation, smooth transitions
- Keep copy concise and motivational; reinforce streaks and progress
