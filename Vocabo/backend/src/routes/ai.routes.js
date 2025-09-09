import express from 'express'
import { body, validationResult } from 'express-validator'
import { requireAuth } from '../middleware/auth.js'
import { tutorChat, generatePracticeSentence } from '../services/openai.service.js'

const router = express.Router()

router.post('/chat', requireAuth,
  body('messages').isArray({ min: 1 }),
  async (req, res) => {
    const errors = validationResult(req)
    if (!errors.isEmpty()) return res.status(400).json({ errors: errors.array() })
    try {
      const { messages, level } = req.body
      const content = await tutorChat(messages, { level })
      res.json({ content })
    } catch (e) {
      res.status(500).json({ error: 'AI error', detail: e.message })
    }
  }
)

router.get('/sentence', requireAuth, async (req, res) => {
  try {
    const { topic = 'daily life', level = 'A1' } = req.query
    const data = await generatePracticeSentence({ topic, level })
    res.json(data)
  } catch (e) {
    res.status(500).json({ error: 'AI error', detail: e.message })
  }
})

export default router
