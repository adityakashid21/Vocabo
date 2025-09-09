import 'dotenv/config'
import express from 'express'
import cors from 'cors'
import morgan from 'morgan'
import { connectDB } from './lib/db.js'
import authRoutes from './routes/auth.routes.js'
import lessonRoutes from './routes/lesson.routes.js'
import progressRoutes from './routes/progress.routes.js'
import leaderboardRoutes from './routes/leaderboard.routes.js'
import aiRoutes from './routes/ai.routes.js'

const app = express()

// Middleware
app.use(cors())
app.use(express.json())
app.use(morgan('dev'))

// Healthcheck
app.get('/api/health', (req, res) => {
  res.json({ ok: true, name: 'vocabo-backend', env: process.env.NODE_ENV || 'dev' })
})

// Routes
app.use('/api/auth', authRoutes)
app.use('/api/lessons', lessonRoutes)
app.use('/api/progress', progressRoutes)
app.use('/api/leaderboard', leaderboardRoutes)
app.use('/api/ai', aiRoutes)

const PORT = process.env.PORT || 4000

// Start server after DB connection attempt (no-crash if no DB provided)
async function start () {
  try {
    await connectDB()
  } catch (e) {
    console.warn('[DB] Continuing without MongoDB. Some endpoints may not work until configured.')
  }
  app.listen(PORT, () => {
    console.log(`Vocabo backend running on http://localhost:${PORT}`)
  })
}

start()
