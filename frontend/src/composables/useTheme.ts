import { ref, watch } from 'vue'

const STORAGE_KEY = 'toolnav_theme'
type Theme = 'light' | 'dark'

const current = ref<Theme>('light')

function apply(theme: Theme) {
  document.documentElement.setAttribute('data-theme', theme)
  current.value = theme
}

function init() {
  const stored = localStorage.getItem(STORAGE_KEY) as Theme | null
  const prefersDark = window.matchMedia('(prefers-color-scheme: dark)').matches
  const theme = stored || (prefersDark ? 'dark' : 'light')
  apply(theme)
}

function toggle() {
  const next = current.value === 'dark' ? 'light' : 'dark'
  apply(next)
  localStorage.setItem(STORAGE_KEY, next)
}

export function useTheme() {
  return { current, init, toggle }
}
