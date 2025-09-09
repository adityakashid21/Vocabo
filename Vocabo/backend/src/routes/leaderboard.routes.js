import express from 'express'
import User from '../models/User.js'

const router = express.Router()

// Public leaderboard (top XP). In production, consider pagination and privacy.
router.get('/', async (req, res) => {
  const { limit = 50 } = req.query
  const top = await User.find({}, 'displayName avatarUrl xp streak achievements')
    .sort({ xp: -1 })
    .limit(Number(limit))
  res.json(top)
})

export default router
