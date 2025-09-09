import express from 'express'
import { body, validationResult } from 'express-validator'
import Lesson from '../models/Lesson.js'
import { requireAuth } from '../middleware/auth.js'

const router = express.Router()

// List lessons (public, published)
router.get('/', async (req, res) => {
  const { level = 'A1', language = 'de' } = req.query
  const lessons = await Lesson.find({ isPublished: true, level, language }).sort({ createdAt: -1 }).limit(100)
  res.json(lessons)
})

// Get lesson by id
router.get('/:id', async (req, res) => {
  const lesson = await Lesson.findById(req.params.id)
  if (!lesson || !lesson.isPublished) return res.status(404).json({ error: 'Lesson not found' })
  res.json(lesson)
})

// Admin create (placeholder - protect in future)
router.post('/', requireAuth,
  body('title').isString().notEmpty(),
  body('content').isArray(),
  async (req, res) => {
    const errors = validationResult(req)
    if (!errors.isEmpty()) return res.status(400).json({ errors: errors.array() })
    const lesson = await Lesson.create(req.body)
    res.status(201).json(lesson)
  }
)

// Admin update
router.put('/:id', requireAuth,
  async (req, res) => {
    const lesson = await Lesson.findByIdAndUpdate(req.params.id, req.body, { new: true })
    if (!lesson) return res.status(404).json({ error: 'Lesson not found' })
    res.json(lesson)
  }
)

// Admin delete
router.delete('/:id', requireAuth, async (req, res) => {
  const lesson = await Lesson.findByIdAndDelete(req.params.id)
  if (!lesson) return res.status(404).json({ error: 'Lesson not found' })
  res.json({ ok: true })
})

export default router
