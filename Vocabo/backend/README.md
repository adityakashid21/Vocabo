# Vocabo Backend

Express + MongoDB backend for Vocabo (language learning app).

## Features
- Auth: Register/Login with JWT
- Lessons: CRUD (basic) and listing by level/language
- Progress: SRS reviews, lesson completion awards (XP, streaks, achievements)
- Leaderboard: Top users by XP
- AI: Tutor chat and sentence generation (OpenAI)

## Setup
1. Clone repo and cd into `backend/`
2. Copy `.env.example` to `.env` and fill values
3. Install deps
```bash
npm install
```
4. Start MongoDB locally or provide a `MONGODB_URI`
5. Run dev server
```bash
npm run dev
```
Server runs at http://localhost:4000

### Healthcheck
GET /api/health

### Auth
POST /api/auth/register { email, password, displayName }
POST /api/auth/login { email, password }

### Lessons
GET /api/lessons?level=A1&language=de
GET /api/lessons/:id
POST /api/lessons (auth)
PUT /api/lessons/:id (auth)
DELETE /api/lessons/:id (auth)

### Progress
GET /api/progress/me (auth)
POST /api/progress/srs/review (auth) { termId, term, meaning, grade: 0..5 }
POST /api/progress/lessons/:lessonId/complete (auth) { score? }

### Leaderboard
GET /api/leaderboard?limit=50

### AI
POST /api/ai/chat (auth) { messages: [ { role, content } ], level }
GET /api/ai/sentence (auth) ?topic=&level=

## Notes
- Protect admin endpoints in production (RBAC/claims)
- Consider Firebase Auth integration if using Firebase on mobile
- Do not commit real secrets
