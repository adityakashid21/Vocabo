import mongoose from 'mongoose'

const srsItemSchema = new mongoose.Schema({
  termId: { type: String, required: true },
  term: String,
  meaning: String,
  easeFactor: { type: Number, default: 2.5 },
  interval: { type: Number, default: 1 }, // days
  repetitions: { type: Number, default: 0 },
  due: { type: Date, default: Date.now }
}, { _id: false })

const lessonProgressSchema = new mongoose.Schema({
  lesson: { type: mongoose.Schema.Types.ObjectId, ref: 'Lesson', required: true },
  completed: { type: Boolean, default: false },
  score: { type: Number, default: 0 },
  completedAt: { type: Date }
}, { _id: false })

const progressSchema = new mongoose.Schema({
  user: { type: mongoose.Schema.Types.ObjectId, ref: 'User', required: true, index: true },
  language: { type: String, default: 'de' },
  srs: { type: [srsItemSchema], default: [] },
  lessons: { type: [lessonProgressSchema], default: [] }
}, { timestamps: true })

export default mongoose.model('Progress', progressSchema)
