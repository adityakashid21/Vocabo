import User from '../models/User.js'

// Simple streak logic: if lastActive is yesterday, increment; if today, keep; else reset
export function updateStreak (user) {
  const now = new Date()
  const last = user.lastActive ? new Date(user.lastActive) : null
  const startOfToday = new Date(now.getFullYear(), now.getMonth(), now.getDate())
  if (!last) {
    user.streak = 1
  } else {
    const startOfLast = new Date(last.getFullYear(), last.getMonth(), last.getDate())
    const diffDays = Math.floor((startOfToday - startOfLast) / (1000 * 60 * 60 * 24))
    if (diffDays === 0) {
      // already active today; keep streak
    } else if (diffDays === 1) {
      user.streak += 1
    } else {
      user.streak = 1
    }
  }
  user.lastActive = now
}

export function addXP (user, amount) {
  user.xp = Math.max(0, (user.xp || 0) + amount)
}

export function checkAchievements (user, { completedLessonCount } = {}) {
  const addOnce = (key, name) => {
    if (!user.achievements.find(a => a.key === key)) {
      user.achievements.push({ key, name, earnedAt: new Date() })
    }
  }
  if ((user.xp || 0) >= 100 && !user.achievements.find(a => a.key === 'xp-100')) {
    addOnce('xp-100', 'Rookie Learner (100 XP)')
  }
  if ((user.streak || 0) >= 10 && !user.achievements.find(a => a.key === 'streak-10')) {
    addOnce('streak-10', '10-day streak')
  }
  if ((completedLessonCount || 0) >= 10 && !user.achievements.find(a => a.key === 'lesson-10')) {
    addOnce('lesson-10', 'Verb Master (10 lessons)')
  }
}

export async function awardForLessonCompletion (userId, xpReward = 10, completedLessonCount = 0) {
  const user = await User.findById(userId)
  if (!user) return null
  addXP(user, xpReward)
  updateStreak(user)
  checkAchievements(user, { completedLessonCount })
  await user.save()
  return user
}
