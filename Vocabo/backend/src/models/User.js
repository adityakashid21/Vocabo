import mongoose from 'mongoose'
import bcrypt from 'bcryptjs'

const achievementSchema = new mongoose.Schema({
  key: { type: String, required: true },
  name: { type: String, required: true },
  earnedAt: { type: Date, default: Date.now }
}, { _id: false })

const userSchema = new mongoose.Schema({
  email: { type: String, required: true, unique: true, index: true },
  passwordHash: { type: String },
  displayName: { type: String },
  provider: { type: String, enum: ['password', 'google', 'firebase'], default: 'password' },
  avatarUrl: { type: String },
  xp: { type: Number, default: 0 },
  streak: { type: Number, default: 0 },
  lastActive: { type: Date },
  achievements: { type: [achievementSchema], default: [] }
}, { timestamps: true })

userSchema.methods.setPassword = async function (password) {
  const salt = await bcrypt.genSalt(10)
  this.passwordHash = await bcrypt.hash(password, salt)
}

userSchema.methods.validatePassword = async function (password) {
  if (!this.passwordHash) return false
  return bcrypt.compare(password, this.passwordHash)
}

export default mongoose.model('User', userSchema)
