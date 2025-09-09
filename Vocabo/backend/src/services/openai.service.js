import OpenAI from 'openai'

let client = null

export function getOpenAI () {
  if (!client) {
    const apiKey = process.env.OPENAI_API_KEY
    if (!apiKey) throw new Error('OPENAI_API_KEY not set')
    client = new OpenAI({ apiKey })
  }
  return client
}

export async function tutorChat (messages, { level = 'A1' } = {}) {
  const client = getOpenAI()
  const system = {
    role: 'system',
    content: `You are Vocabo, a friendly German tutor. Speak mostly in German with simple explanations in English when needed. Level: ${level}. Encourage and correct gently. Keep responses concise.`
  }
  const resp = await client.chat.completions.create({
    model: 'gpt-4o-mini',
    messages: [system, ...messages],
    temperature: 0.7,
    max_tokens: 300
  })
  return resp.choices?.[0]?.message?.content || ''
}

export async function generatePracticeSentence ({ topic = 'daily life', level = 'A1' } = {}) {
  const client = getOpenAI()
  const prompt = `Generate a German practice sentence for level ${level} on topic "${topic}". Provide:
- german: the sentence in German
- english: translation
- blanks: a version with one blank for fill-in-the-blank (replace the key word with ____)
Return JSON.`
  const resp = await client.chat.completions.create({
    model: 'gpt-4o-mini',
    messages: [{ role: 'user', content: prompt }],
    temperature: 0.5,
    max_tokens: 200
  })
  const text = resp.choices?.[0]?.message?.content || '{}'
  try {
    return JSON.parse(text)
  } catch {
    return { german: text, english: '', blanks: '' }
  }
}
