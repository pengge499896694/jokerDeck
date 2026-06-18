import { http } from './http'

export type AuthUser = {
  id: number
  username: string
  nickname: string
  roleName: string
  memberPlan: string
  memberExpiresAt: string
  levelName: string
  token: string
}

export type LoginRequest = {
  username: string
  password: string
}

export type RegisterRequest = {
  username: string
  password: string
  nickname: string
  email: string
}

const AUTH_KEY = 'codex_auth_user'

export async function login(payload: LoginRequest) {
  const response = await http.post<{ data: AuthUser }>('/auth/login', payload)
  setAuthUser(response.data.data)
  return response.data.data
}

export async function register(payload: RegisterRequest) {
  const response = await http.post<{ data: AuthUser }>('/auth/register', payload)
  setAuthUser(response.data.data)
  return response.data.data
}

export function setAuthUser(user: AuthUser) {
  localStorage.setItem(AUTH_KEY, JSON.stringify(user))
  localStorage.setItem('codex_user_id', String(user.id))
}

export function getAuthUser(): AuthUser | null {
  const raw = localStorage.getItem(AUTH_KEY)
  if (!raw) return null

  try {
    return JSON.parse(raw) as AuthUser
  } catch {
    clearAuthUser()
    return null
  }
}

export function clearAuthUser() {
  localStorage.removeItem(AUTH_KEY)
  localStorage.removeItem('codex_user_id')
}

export function isSuperAdmin() {
  return getAuthUser()?.roleName === '超级管理员'
}

export function canAccessAdmin() {
  const roleName = getAuthUser()?.roleName
  return roleName === '超级管理员' || roleName === '管理员'
}
