import express from 'express'
import { body, validationResult } from 'express-validator'
import { requireAuth, getUserFromReq } from '../middleware/auth.js'
import Progress from '../models/Progress.js'
import Lesson from '../models/Lesson.js'
import { awardForLessonCompletion } from '../lib/gamification.js'

const router = express.Router()

// Get current user's progress
router.get('/me', requireAuth, async (req, res) => {
  const progress = await Progress.findOne({ user: req.userId })
  res.json(progress || { srs: [], lessons: [] })
})

// Update SRS review for a term (very simplified SM-2 style update)
router.post('/srs/review', requireAuth,
  body('termId').isString(),
  body('grade').isInt({ min: 0, max: 5 }),
  async (req, res) => {
    const errors = validationResult(req)
    if (!errors.isEmpty()) return res.status(400).json({ errors: errors.array() })
    const { termId, term, meaning, grade } = req.body
    let progress = await Progress.findOne({ user: req.userId })
    if (!progress) progress = await Progress.create({ user: req.userId, srs: [], lessons: [] })

    const idx = progress.srs.findIndex(i => i.termId === termId)
    if (idx === -1) {
      progress.srs.push({ termId, term, meaning, easeFactor: 2.5, interval: 1, repetitions: 0, due: new Date() })
    }
    const item = progress.srs.find(i => i.termId === termId)

    // SM-2 inspired
    const q = grade
    let ef = item.easeFactor
    ef = Math.max(1.3, ef + (0.1 - (5 - q) * (0.08 + (5 - q) * 0.02)))
    item.easeFactor = ef
    if (q < 3) {
      item.repetitions = 0
      item.interval = 1
    } else {
      item.repetitions += 1
      if (item.repetitions === 1) item.interval = 1
      else if (item.repetitions === 2) item.interval = 6
      else item.interval = Math.round(item.interval * ef)
    }
    item.due = new Date(Date.now() + item.interval * 24 * 60 * 60 * 1000)

    await progress.save()
    res.json({ ok: true, item })
  }
)

// Mark lesson complete and award XP
router.post('/lessons/:lessonId/complete', requireAuth, async (req, res) => {
  const lesson = await Lesson.findById(req.params.lessonId)
  if (!lesson) return res.status(404).json({ error: 'Lesson not found' })

  let progress = await Progress.findOne({ user: req.userId })
  if (!progress) progress = await Progress.create({ user: req.userId, srs: [], lessons: [] })

  const p = progress.lessons.find(l => l.lesson?.toString() === lesson._id.toString())
  if (p) {
    p.completed = true
    p.score = Math.max(p.score || 0, req.body?.score || 0)
    p.completedAt = new Date()
  } else {
    progress.lessons.push({ lesson: lesson._id, completed: true, score: req.body?.score || 0, completedAt: new Date() })
  }

  await progress.save()

  const completedLessonCount = progress.lessons.filter(l => l.completed).length
  const updatedUser = await awardForLessonCompletion(req.userId, lesson.xpReward || 10, completedLessonCount)

  res.json({ ok: true, lessonId: lesson._id, user: updatedUser })
})

export default router
