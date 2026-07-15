import axios from 'axios'

export const http = axios.create({
  baseURL: '/api',
  timeout: 15000
})

http.interceptors.request.use((config) => {
  const userId = localStorage.getItem('codex_user_id')
  if (userId) config.headers['X-User-Id'] = userId
  return config
})

export async function requestOrMock<T>(request: Promise<{ data: { data: T } }>, fallback: T): Promise<T> {
  try {
    const response = await request
    return response.data.data
  } catch {
    return fallback
  }
}
