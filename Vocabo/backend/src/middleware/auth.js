import jwt from 'jsonwebtoken'
import User from '../models/User.js'

export function requireAuth (req, res, next) {
  const header = req.headers.authorization || ''
  const token = header.startsWith('Bearer ') ? header.slice(7) : null
  if (!token) return res.status(401).json({ error: 'Missing auth token' })
  try {
    const payload = jwt.verify(token, process.env.JWT_SECRET)
    req.userId = payload.sub
    next()
  } catch (e) {
    return res.status(401).json({ error: 'Invalid token' })
  }
}

export async function getUserFromReq (req) {
  if (!req.userId) return null
  return User.findById(req.userId)
}
