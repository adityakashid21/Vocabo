import mongoose from 'mongoose'

const contentBlockSchema = new mongoose.Schema({
  type: { type: String, enum: ['text', 'grammar', 'example', 'quiz'], required: true },
  title: String,
  body: String,
  question: String,
  options: [String],
  answer: String
}, { _id: false })

const lessonSchema = new mongoose.Schema({
  language: { type: String, default: 'de' },
  title: { type: String, required: true },
  level: { type: String, enum: ['A1', 'A2', 'B1', 'B2', 'C1', 'C2'], default: 'A1' },
  tags: { type: [String], default: [] },
  content: { type: [contentBlockSchema], default: [] },
  xpReward: { type: Number, default: 10 },
  isPublished: { type: Boolean, default: true }
}, { timestamps: true })

export default mongoose.model('Lesson', lessonSchema)
