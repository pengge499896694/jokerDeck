<template>
  <main class="home">
    <canvas ref="canvasRef" class="particle-canvas" />

    <header class="hero">
      <div class="hero-bg">
        <div class="hero-grid" />
        <div class="hero-glow" />
      </div>
      <nav class="topnav">
        <div class="topnav-left">
          <button class="sidebar-mobile-toggle" :class="{ active: sidebarOpen }" @click="sidebarOpen = !sidebarOpen" title="功能目录">
            <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><line x1="3" y1="6" x2="21" y2="6"/><line x1="3" y1="12" x2="21" y2="12"/><line x1="3" y1="18" x2="21" y2="18"/></svg>
          </button>
          <span class="logo">
            <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><polygon points="12 2 22 7 22 17 12 22 2 17 2 7 12 2"/><line x1="12" y1="22" x2="12" y2="12"/><line x1="22" y1="7" x2="12" y2="12"/><line x1="2" y1="7" x2="12" y2="12"/></svg>
            JokerDeck
          </span>
        </div>
        <div class="topnav-right">
          <button class="theme-btn" @click="toggleTheme" :title="themeLabel">
            <svg v-if="themeIcon==='sun'" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="5"/><path d="M12 1v2M12 21v2M4.22 4.22l1.42 1.42M18.36 18.36l1.42 1.42M1 12h2M21 12h2M4.22 19.78l1.42-1.42M18.36 5.64l1.42-1.42"/></svg>
            <svg v-else width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z"/></svg>
          </button>
          <RouterLink v-if="!user" to="/login" class="nav-link">登录</RouterLink>
          <RouterLink v-if="!user" to="/admin/login" class="nav-link">后台登录</RouterLink>
          <RouterLink v-if="showAdmin" to="/admin" class="nav-link">管理</RouterLink>
          <div v-if="user" class="user-badge">
            <span class="badge-name">{{ user.nickname }}</span>
            <span class="badge-plan">{{ user.memberPlan }}</span>
            <span v-if="expiryDays !== null" :class="['badge-expiry', { expired: expiryDays <= 0 }]">
              {{ expiryDays > 0 ? `剩余 ${expiryDays} 天` : '已过期' }}
            </span>
          </div>
          <button v-if="user" class="nav-btn" @click="redeemDialogVisible = true">兑换会员</button>
          <button v-if="user" class="logout-btn" @click="logout">退出</button>
        </div>
      </nav>
      <!-- Persistent sidebar -->
      <div class="sidebar-backdrop" :class="{ open: sidebarOpen }" @click="sidebarOpen = false" />
      <aside class="sidebar" :class="{ open: sidebarOpen }">
        <div class="sidebar-header">
          <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="11" cy="11" r="8"/><path d="M21 21l-4.35-4.35"/></svg>
          <input v-model="sidebarSearch" class="sidebar-search" placeholder="搜索功能名称、描述..." autocomplete="off" />
          <button v-if="sidebarSearch" class="sidebar-clear" @click="sidebarSearch = ''">&times;</button>
        </div>
        <div class="sidebar-body">
          <div v-for="cat in categories" :key="cat.id" class="sidebar-cat">
            <div class="sidebar-cat-name">{{ cat.name }}</div>
            <div
              v-for="t in filteredSidebarTools.filter(t => t.categoryName === cat.name)"
              :key="t.id"
              class="sidebar-item"
              @click="handleSidebarClick(t)"
            >
              <span class="sidebar-item-name">{{ t.name }}</span>
              <span class="sidebar-item-plan" :class="planClass(t.requiredPlan)">{{ t.requiredPlan }}</span>
            </div>
          </div>
          <div v-if="!filteredSidebarTools.length" class="sidebar-empty">未找到匹配功能</div>
        </div>
      </aside>

      <div class="hero-content">
        <div class="hero-badge">by jokerPeng</div>
        <h1 class="hero-title">
          <span class="title-line"><span class="gradient-text">Joker</span>Deck</span>
          <span class="title-line type-line"><span class="type-cursor">_</span></span>
        </h1>
        <p class="hero-desc">{{ typedText }}<span class="cursor-blink">|</span></p>
        <div class="hero-actions">
          <button class="btn-primary" @click="scrollToTools">
            浏览工具 →
            <span class="btn-glow" />
          </button>
          <button class="btn-ghost" @click="scrollToFooter">了解更多</button>
        </div>
        <div class="hero-stats">
          <div v-for="s in stats" :key="s.label" class="stat-item">
            <span class="stat-num">{{ s.value }}</span>
            <span class="stat-label">{{ s.label }}</span>
          </div>
        </div>
      </div>
    </header>

    <section ref="toolsSection" class="tools-section">
      <div class="section-header">
        <span class="section-tag">/tools</span>
        <h2>工具集</h2>
        <p>全部工具即开即用</p>
      </div>

      <div v-if="filteredTools.length" class="tools-groups" ref="cardGrid">
        <div v-for="group in groupedTools" :key="group.category" class="tool-group">
          <div class="group-header">
            <span class="group-dot" :style="{ background: group.color }" />
            <h3 class="group-title">{{ group.category }}</h3>
            <span class="group-count">{{ group.tools.length }} 个工具</span>
            <div class="group-line" :style="{ background: `linear-gradient(90deg, ${group.color}40, transparent)` }" />
          </div>
          <div class="card-grid">
            <article
              v-for="tool in group.tools"
              :key="tool.id"
              :ref="el => { if (el) cardRefs[tool._idx] = el as HTMLElement }"
              class="tool-card"
              :style="{ '--idx': tool._idx, '--accent-c': tool.color || group.color }"
              @mouseenter="onCardEnter($event, tool._idx)"
              @mouseleave="onCardLeave(tool._idx)"
              @mousemove="onCardMove($event, tool._idx)"
              @click="handleToolClick(tool)"
            >
              <div class="card-glow" ref="glowRefs" />
              <div class="card-bg-pattern" />
              <div class="card-top">
                <div class="card-icon" :style="{ background: (tool.color || group.color) + '18' }">
                  <svg v-if="tool.name.includes('AI')" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5"><path d="M12 2L2 7l10 5 10-5-10-5zM2 17l10 5 10-5M2 12l10 5 10-5"/></svg>
                  <svg v-else-if="tool.name.includes('Docker')" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5"><path d="M22 12h-8M2 12h2M6 12h2M10 12h2M14 12h2M4 8h2M8 8h2M4 16h2M8 16h2M3 20h18a1 1 0 001-1V5a1 1 0 00-1-1H3a1 1 0 00-1 1v14a1 1 0 001 1z"/></svg>
                  <svg v-else-if="tool.name.includes('Codex')" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5"><polyline points="16 18 22 12 16 6"/><polyline points="8 6 2 12 8 18"/></svg>
                  <svg v-else-if="tool.name.includes('OpenCode')" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5"><polyline points="4 17 10 11 4 5"/><line x1="12" y1="19" x2="20" y2="19"/></svg>
                  <svg v-else width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5"><circle cx="12" cy="12" r="10"/><path d="M2 12h20M12 2a15.3 15.3 0 014 10 15.3 15.3 0 01-4 10 15.3 15.3 0 01-4-10 15.3 15.3 0 014-10z"/></svg>
                </div>
                <div class="card-plan-badge" :class="planClass(tool.requiredPlan)">{{ tool.requiredPlan }}</div>
              </div>
              <h3 class="card-title">{{ tool.name }}</h3>
              <p class="card-desc">{{ tool.description }}</p>
              <div class="card-footer">
                <span class="card-cta">进入 <svg width="12" height="12" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M5 12h14M12 5l7 7-7 7"/></svg></span>
              </div>
            </article>
          </div>
        </div>
      </div>
      <div v-else class="empty-filter">
        <p>当前会员等级暂无可用工具，<RouterLink to="/login">升级会员</RouterLink> 解锁更多功能</p>
      </div>
    </section>

    <!-- Upgrade Dialog -->
    <div v-if="showUpgradeDialog" class="modal-overlay" @click.self="showUpgradeDialog = false">
      <div class="modal-box">
        <button class="modal-close" @click="showUpgradeDialog = false">&times;</button>
        <div class="modal-icon">
          <svg width="40" height="40" viewBox="0 0 24 24" fill="none" stroke="var(--accent)" stroke-width="1.5"><path d="M12 2L2 7l10 5 10-5-10-5zM2 17l10 5 10-5M2 12l10 5 10-5"/></svg>
        </div>
        <h3 class="modal-title">需要升级会员</h3>
        <p class="modal-desc">该工具需要 <strong>{{ upgradeTargetPlan }}</strong> 及以上权限，当前会员等级不足。</p>
        <div class="modal-actions">
          <button class="btn-secondary" @click="showUpgradeDialog = false">暂不升级</button>
          <button class="btn-primary" @click="showUpgradeDialog = false; redeemDialogVisible = true">去兑换会员</button>
          <button v-if="!user" class="btn-primary" @click="showUpgradeDialog = false; $router.push('/login')">去登录</button>
        </div>
      </div>
    </div>

    <!-- Redeem Dialog -->
    <div v-if="redeemDialogVisible" class="modal-overlay" @click.self="redeemDialogVisible = false">
      <div class="modal-box">
        <button class="modal-close" @click="redeemDialogVisible = false">&times;</button>
        <div class="modal-icon">
          <svg width="40" height="40" viewBox="0 0 24 24" fill="none" stroke="var(--accent)" stroke-width="1.5"><rect x="2" y="7" width="20" height="14" rx="2"/><path d="M16 21V5a2 2 0 00-2-2h-4a2 2 0 00-2 2v16"/></svg>
        </div>
        <h3 class="modal-title">兑换会员</h3>
        <p class="modal-desc">输入兑换码升级会员，解锁更多工具。</p>
        <div class="modal-form">
          <input v-model="redeemForm.username" class="modal-input" placeholder="用户名（如 student01）" autocomplete="off" />
          <input v-model="redeemForm.code" class="modal-input" placeholder="兑换码" autocomplete="off" @keyup.enter="submitRedeem" />
        </div>
        <div class="modal-actions">
          <button class="btn-secondary" @click="redeemDialogVisible = false">取消</button>
          <button class="btn-primary" :disabled="redeemLoading" @click="submitRedeem">{{ redeemLoading ? '兑换中...' : '确认兑换' }}</button>
        </div>
        <p v-if="redeemError" class="modal-error">{{ redeemError }}</p>
        <p v-if="redeemOk" class="modal-success">{{ redeemOk }}</p>
      </div>
    </div>

    <footer ref="footerRef" class="footer">
      <div class="footer-glow" />
      <p>JokerDeck · by jokerPeng</p>
    </footer>
  </main>
</template>

<script setup lang="ts">
import { computed, onMounted, onUnmounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import { getAuthUser, clearAuthUser, type AuthUser } from '../../api/auth'
import { publicApi, type ToolItem } from '../../api/public'
import { useTheme } from '../../composables/useTheme'

const theme = useTheme()
const toggleTheme = theme.toggle
const themeIcon = computed(() => theme.current.value === 'dark' ? 'sun' : 'moon')
const themeLabel = computed(() => theme.current.value === 'dark' ? '切换日间模式' : '切换暗黑模式')

const router = useRouter()
const user = ref<AuthUser | null>(getAuthUser())
const showAdmin = computed(() => ['超级管理员', '管理员'].includes(user.value?.roleName || ''))

const categories = ref<{ id: number; name: string; icon?: string; sortOrder?: number }[]>([])
const tools = ref<ToolItem[]>([])
const sidebarOpen = ref(false)
const sidebarSearch = ref('')
const cardRefs = ref<HTMLElement[]>([])
const glowRefs = ref<HTMLElement[]>([])
const canvasRef = ref<HTMLCanvasElement>()
const toolsSection = ref<HTMLElement>()
const footerRef = ref<HTMLElement>()
const cardGrid = ref<HTMLElement>()

const filteredTools = computed(() => tools.value)

const groupedTools = computed(() => {
  const groups: { category: string; icon: string; color: string; tools: (ToolItem & { _idx: number })[] }[] = []
  let globalIdx = 0
  for (const cat of categories.value) {
    const catTools = filteredTools.value.filter(t => t.categoryName === cat.name)
    if (catTools.length) {
      const colorMap: Record<string, string> = {
        'AI 编程': '#8b5cf6',
        'AI 图像': '#ec4899',
        'AI 视频': '#f59e0b',
        'AI 对话': '#3b82f6',
        'AI 平台': '#10b981',
        '办公效率': '#06b6d4',
        'DevOps': '#6366f1',
        '提示词与模型': '#f97316',
      }
      groups.push({
        category: cat.name,
        icon: cat.icon || 'Box',
        color: colorMap[cat.name] || '#3b82f6',
        tools: catTools.map(t => ({ ...t, _idx: globalIdx++ }))
      })
    }
  }
  return groups
})

const filteredSidebarTools = computed(() => {
  if (!sidebarSearch.value.trim()) return tools.value
  const q = sidebarSearch.value.trim().toLowerCase()
  return tools.value.filter(t =>
    t.name.toLowerCase().includes(q) ||
    t.description.toLowerCase().includes(q) ||
    t.categoryName.toLowerCase().includes(q)
  )
})

const showUpgradeDialog = ref(false)
const upgradeTargetPlan = ref('')

const redeemDialogVisible = ref(false)
const redeemLoading = ref(false)
const redeemError = ref('')
const redeemOk = ref('')
const redeemForm = ref({ username: '', code: '' })

const expiryDays = computed(() => {
  if (!user.value?.memberExpiresAt || user.value.memberExpiresAt === '-') return null
  const diff = new Date(user.value.memberExpiresAt).getTime() - Date.now()
  return Math.ceil(diff / 86400000)
})

const stats = [
  { label: '工具数量', value: '18+' },
  { label: '全部免费', value: '15' },
  { label: '全平台', value: '✓' },
]

// ----- Typing effect -----
const typedText = ref('')
const fullText = 'AI 模型工坊 · Docker 实战 · OpenCode 教程 · Cursor AI · ComfyUI 工作流 · Suno AI 音乐 — 18+ 工具全部即开即用。'
let typeIdx = 0
let typeTimer: number | undefined

function startTyping() {
  typedText.value = ''
  typeIdx = 0
  const tick = () => {
    if (typeIdx < fullText.length) {
      typedText.value += fullText[typeIdx]
      typeIdx++
      typeTimer = window.setTimeout(tick, 40)
    }
  }
  tick()
}

// ----- 3D tilt cards -----
function onCardEnter(e: MouseEvent, i: number) {
  const card = cardRefs.value[i]
  if (!card) return
  card.style.transition = 'transform 0.1s'
}

function onCardLeave(i: number) {
  const card = cardRefs.value[i]
  if (!card) return
  card.style.transition = 'transform 0.5s ease'
  card.style.transform = 'perspective(800px) rotateX(0deg) rotateY(0deg)'
  const glow = (card.querySelector('.card-glow') as HTMLElement)
  if (glow) glow.style.opacity = '0'
}

function onCardMove(e: MouseEvent, i: number) {
  const card = cardRefs.value[i]
  if (!card) return
  const rect = card.getBoundingClientRect()
  const x = e.clientX - rect.left
  const y = e.clientY - rect.top
  const centerX = rect.width / 2
  const centerY = rect.height / 2
  const rotateX = ((y - centerY) / centerY) * -8
  const rotateY = ((x - centerX) / centerX) * 8
  card.style.transform = `perspective(800px) rotateX(${rotateX}deg) rotateY(${rotateY}deg)`

  const glow = (card.querySelector('.card-glow') as HTMLElement)
  if (glow) {
    glow.style.opacity = '1'
    glow.style.background = `radial-gradient(circle at ${x / rect.width * 100}% ${y / rect.height * 100}%, color-mix(in srgb, var(--accent-c, #3b82f6) 20%, transparent) 0%, transparent 60%)`
  }
}

function planRank(planName: string) {
  const ranks: Record<string, number> = {
    未开通: -1,
    普通用户: 0,
    体验会员: 1,
    月度会员: 2,
    年度会员: 3,
    永久会员: 4
  }
  return ranks[planName] ?? -1
}

function planClass(plan: string) {
  if (plan === '普通用户') return 'plan-basic'
  if (plan === '体验会员') return 'plan-trial'
  if (plan === '月度会员') return 'plan-monthly'
  if (plan === '年度会员') return 'plan-yearly'
  return ''
}

function handleToolClick(tool: ToolItem) {
  const userRank = user.value ? planRank(user.value.memberPlan || '未开通') : planRank('普通用户')
  if (userRank < planRank(tool.requiredPlan)) {
    upgradeTargetPlan.value = tool.requiredPlan
    showUpgradeDialog.value = true
    return
  }
  if (tool.route) router.push(tool.route)
}

function navigateToTool(tool: ToolItem) {
  if (tool.route) router.push(tool.route)
}

function handleSidebarClick(tool: ToolItem) {
  sidebarOpen.value = false
  handleToolClick(tool)
}

async function submitRedeem() {
  redeemError.value = ''
  redeemOk.value = ''
  if (!redeemForm.value.username.trim() || !redeemForm.value.code.trim()) {
    redeemError.value = '请填写用户名和兑换码'
    return
  }
  redeemLoading.value = true
  try {
    const response = await publicApi.redeem({
      username: redeemForm.value.username.trim(),
      code: redeemForm.value.code.trim()
    })
    redeemOk.value = response.data?.message || '兑换成功！'
    if (user.value && user.value.username === redeemForm.value.username.trim()) {
      user.value.memberPlan = response.data?.planName || user.value.memberPlan
      user.value.memberExpiresAt = response.data?.expiresAt || user.value.memberExpiresAt
    }
    setTimeout(() => { redeemDialogVisible.value = false }, 2000)
  } catch (e: any) {
    redeemError.value = e?.response?.data?.message || e?.message || '兑换失败'
  } finally {
    redeemLoading.value = false
  }
}

function logout() {
  clearAuthUser()
  user.value = null
  router.push('/')
}

function scrollToTools() {
  toolsSection.value?.scrollIntoView({ behavior: 'smooth', block: 'start' })
}

function scrollToFooter() {
  footerRef.value?.scrollIntoView({ behavior: 'smooth' })
}

// ----- Particle canvas -----
let animId = 0
interface Particle {
  x: number; y: number; vx: number; vy: number; r: number; alpha: number
}

function initParticles() {
  const canvas = canvasRef.value
  if (!canvas) return
  const ctx = canvas.getContext('2d')
  if (!ctx) return

  let w = canvas.width = window.innerWidth
  let h = canvas.height = window.innerHeight

  const particles: Particle[] = []
  const count = Math.min(Math.floor(w * h / 12000), 80)

  for (let i = 0; i < count; i++) {
    particles.push({
      x: Math.random() * w, y: Math.random() * h,
      vx: (Math.random() - 0.5) * 0.4,
      vy: (Math.random() - 0.5) * 0.4,
      r: Math.random() * 1.5 + 0.5,
      alpha: Math.random() * 0.5 + 0.2,
    })
  }

  function draw() {
    if (!ctx) return

    ctx.clearRect(0, 0, w, h)

    for (const p of particles) {
      p.x += p.vx
      p.y += p.vy
      if (p.x < 0 || p.x > w) p.vx *= -1
      if (p.y < 0 || p.y > h) p.vy *= -1
      ctx.beginPath()
      ctx.arc(p.x, p.y, p.r, 0, Math.PI * 2)
      ctx.fillStyle = `rgba(59, 130, 246, ${p.alpha})`
      ctx.fill()
    }

    for (let i = 0; i < particles.length; i++) {
      for (let j = i + 1; j < particles.length; j++) {
        const dx = particles[i].x - particles[j].x
        const dy = particles[i].y - particles[j].y
        const dist = Math.sqrt(dx * dx + dy * dy)
        if (dist < 150) {
          ctx.beginPath()
          ctx.moveTo(particles[i].x, particles[i].y)
          ctx.lineTo(particles[j].x, particles[j].y)
          ctx.strokeStyle = `rgba(59, 130, 246, ${0.08 * (1 - dist / 150)})`
          ctx.lineWidth = 0.5
          ctx.stroke()
        }
      }
    }

    animId = requestAnimationFrame(draw)
  }

  const onResize = () => {
    w = canvas.width = window.innerWidth
    h = canvas.height = window.innerHeight
  }
  window.addEventListener('resize', onResize)

  draw()

  return () => {
    cancelAnimationFrame(animId)
    window.removeEventListener('resize', onResize)
  }
}

onMounted(async () => {
  try {
    const data = await publicApi.navigation()
    categories.value = data.categories
    tools.value = data.tools.map(t => {
      const colors: Record<string, string> = {
        'AI 编程': '#8b5cf6',
        'AI 图像': '#ec4899',
        'AI 视频': '#f59e0b',
        'AI 对话': '#3b82f6',
        'AI 平台': '#10b981',
        '办公效率': '#06b6d4',
        'DevOps': '#6366f1',
        '提示词与模型': '#f97316',
      }
      return { ...t, color: colors[t.categoryName] || '#3b82f6' }
    })
  } catch { /* fallback handled in api layer */ }

  const cleanup = initParticles()
  startTyping()
  onUnmounted(() => cleanup?.())
})
</script>

<style scoped>
.home { position: relative; min-height: 100vh; background: var(--bg-primary); overflow-x: hidden; }

/* ===== Particle Canvas ===== */
.particle-canvas { position: fixed; inset: 0; z-index: 0; pointer-events: none; }

/* ===== Hero ===== */
.hero { position: relative; z-index: 1; min-height: 100vh; display: flex; flex-direction: column; padding: 0 24px; overflow: hidden; }
.hero-bg { position: absolute; inset: 0; pointer-events: none; }
.hero-grid {
  position: absolute; inset: 0;
  background-image: linear-gradient(var(--grid-color) 1px, transparent 1px), linear-gradient(90deg, var(--grid-color) 1px, transparent 1px);
  background-size: 50px 50px;
  mask-image: radial-gradient(ellipse 80% 60% at 50% 45%, black 20%, transparent 60%);
  -webkit-mask-image: radial-gradient(ellipse 80% 60% at 50% 45%, black 20%, transparent 60%);
}
.hero-glow {
  position: absolute; inset: 0;
  background: radial-gradient(ellipse 60% 45% at 50% 40%, color-mix(in srgb, var(--accent) 8%, transparent) 0%, transparent 60%);
}

.topnav { display: flex; align-items: center; justify-content: space-between; padding: 18px 24px; position: relative; z-index: 2; }
.topnav-left { display: flex; align-items: center; gap: 10px; }
.logo { display: flex; align-items: center; gap: 8px; font-weight: 700; font-size: 16px; color: var(--text-primary); }

/* ===== Slide-in Sidebar ===== */
.sidebar {
  position: fixed; top: 0; left: 0; bottom: 0; width: 280px; z-index: 150;
  background: var(--glass-bg);
  backdrop-filter: blur(24px) saturate(180%);
  -webkit-backdrop-filter: blur(24px) saturate(180%);
  border-right: 1px solid var(--glass-border);
  display: flex; flex-direction: column;
  box-shadow: 4px 0 32px rgba(0, 0, 0, 0.12);
  transform: translateX(-100%);
  transition: transform 0.35s cubic-bezier(0.4, 0, 0.2, 1);
}

.sidebar.open { transform: translateX(0); }

.sidebar::before {
  content: '';
  position: absolute; top: 0; left: 0; right: 0; height: 2px;
  background: linear-gradient(90deg, var(--accent), #a78bfa, var(--accent));
  background-size: 200% 100%;
  animation: sidebarTopGlow 3s linear infinite;
  opacity: 0.6;
}

@keyframes sidebarTopGlow {
  0% { background-position: 200% 0; }
  100% { background-position: -200% 0; }
}

.sidebar-header {
  display: flex; align-items: center; gap: 10px; padding: 16px 18px;
  border-bottom: 1px solid var(--border); color: var(--text-muted);
  position: relative;
}

.sidebar-header::after {
  content: '';
  position: absolute; bottom: -1px; left: 20px; right: 20px; height: 1px;
  background: linear-gradient(90deg, transparent, color-mix(in srgb, var(--accent) 40%, transparent), transparent);
}

.sidebar-search {
  flex: 1; border: none; background: none; outline: none;
  color: var(--text-primary); font-size: 14px;
}
.sidebar-search::placeholder { color: var(--text-muted); }
.sidebar-clear {
  width: 22px; height: 22px; border-radius: 50%; border: none;
  background: var(--bg-secondary); color: var(--text-muted); cursor: pointer;
  font-size: 14px; display: grid; place-items: center;
}
.sidebar-clear:hover { background: var(--border); color: var(--text-primary); }

.sidebar-body { flex: 1; overflow-y: auto; padding: 12px 0; }
.sidebar-body::-webkit-scrollbar { width: 4px; }
.sidebar-body::-webkit-scrollbar-track { background: transparent; }
.sidebar-body::-webkit-scrollbar-thumb { background: color-mix(in srgb, var(--accent) 30%, transparent); border-radius: 2px; }
.sidebar-body::-webkit-scrollbar-thumb:hover { background: var(--accent); }

.sidebar-cat { padding: 4px 0; }
.sidebar-cat-name {
  font-size: 10px; font-weight: 700; text-transform: uppercase; letter-spacing: 1.5px;
  color: var(--accent); padding: 14px 18px 6px;
  text-shadow: 0 0 12px color-mix(in srgb, var(--accent) 30%, transparent);
}

.sidebar-item {
  display: flex; align-items: center; justify-content: space-between;
  padding: 9px 18px; cursor: pointer; transition: all 0.2s;
  border-left: 2px solid transparent;
  position: relative;
}

.sidebar-item::before {
  content: '';
  position: absolute; left: 0; top: 0; bottom: 0; width: 0;
  background: linear-gradient(90deg, color-mix(in srgb, var(--accent) 15%, transparent), transparent);
  transition: width 0.3s;
}

.sidebar-item:hover {
  background: color-mix(in srgb, var(--accent) 6%, transparent);
  border-left-color: var(--accent);
  padding-left: 22px;
}

.sidebar-item:hover::before { width: 100%; }

.sidebar-item-name {
  font-size: 14px; color: var(--text-primary); font-weight: 500;
  position: relative; z-index: 1;
  transition: color 0.2s;
}

.sidebar-item:hover .sidebar-item-name {
  color: var(--accent);
  text-shadow: 0 0 8px color-mix(in srgb, var(--accent) 40%, transparent);
}

.sidebar-item-plan { font-size: 10px; font-weight: 700; padding: 2px 8px; border-radius: 100px; flex-shrink: 0; position: relative; z-index: 1; }
.sidebar-empty { text-align: center; padding: 32px 16px; color: var(--text-muted); font-size: 14px; }

.topnav-right { display: flex; align-items: center; gap: 14px; }
.theme-btn {
  display: grid; place-items: center; width: 34px; height: 34px; border-radius: 10px;
  border: 1px solid var(--border); background: var(--glass-bg); color: var(--text-secondary);
  cursor: pointer; transition: all 0.2s;
}
.theme-btn:hover { border-color: var(--accent); color: var(--accent); }
.nav-link { color: var(--text-secondary); font-size: 14px; font-weight: 600; text-decoration: none; transition: color 0.2s; }
.nav-link:hover { color: var(--accent); }
.user-badge {
  display: flex; align-items: center; gap: 6px; padding: 3px 12px; border-radius: 100px;
  background: var(--accent-light); color: var(--accent); font-size: 12px; font-weight: 600;
}
.badge-name { font-weight: 700; }
.badge-plan { opacity: 0.7; }
.badge-expiry { font-size: 11px; padding: 1px 6px; border-radius: 100px; background: rgba(255,255,255,0.3); color: var(--accent); font-weight: 700; }
.badge-expiry.expired { background: rgba(239,68,68,0.15); color: #ef4444; }
.logout-btn {
  padding: 4px 12px; border-radius: 100px; border: 1px solid var(--border);
  background: transparent; color: var(--text-secondary); font-size: 12px; font-weight: 600;
  cursor: pointer; transition: all 0.2s; white-space: nowrap;
}
.logout-btn:hover { border-color: #ef4444; color: #ef4444; }
.nav-btn {
  padding: 4px 14px; border-radius: 100px; border: 1px solid var(--accent);
  background: var(--accent-light); color: var(--accent); font-size: 12px; font-weight: 700;
  cursor: pointer; transition: all 0.2s; white-space: nowrap;
}
.nav-btn:hover { background: var(--accent); color: #fff; }

.hero-content { flex: 1; display: flex; flex-direction: column; justify-content: center; max-width: 820px; margin: 0 auto; width: 100%; position: relative; z-index: 1; padding: 40px 0; }
.hero-badge {
  display: inline-flex; width: fit-content; padding: 4px 14px; border-radius: 100px;
  border: 1px solid color-mix(in srgb, var(--accent) 20%, transparent);
  background: var(--accent-light); color: var(--accent); font-size: 12px; font-weight: 700;
  letter-spacing: 0.5px; text-transform: uppercase; margin-bottom: 20px;
}
.hero-title { margin: 0 0 16px; }
.title-line { display: block; font-size: clamp(36px, 8vw, 64px); font-weight: 800; line-height: 1.05; letter-spacing: -1.5px; color: var(--text-primary); }
.gradient-text {
  background: var(--accent-gradient);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
}
.type-line { color: var(--text-muted); font-size: clamp(20px, 4vw, 36px); font-weight: 600; }
.type-cursor { animation: blink 1s steps(2) infinite; color: var(--accent); }
@keyframes blink { 50% { opacity: 0; } }

.hero-desc { font-size: 16px; line-height: 1.7; color: var(--text-secondary); max-width: 560px; margin: 0 0 32px; min-height: 1.7em; }
.cursor-blink { animation: blink 0.8s steps(2) infinite; color: var(--accent); font-weight: 700; }

.hero-actions { display: flex; gap: 12px; flex-wrap: wrap; margin-bottom: 48px; }
.btn-primary {
  position: relative; display: inline-flex; align-items: center; gap: 8px; overflow: hidden;
  padding: 12px 28px; border: 0; border-radius: 12px;
  background: var(--accent-gradient); color: #fff; font-size: 15px; font-weight: 700; cursor: pointer;
  transition: transform 0.2s, box-shadow 0.2s;
}
.btn-primary:hover { transform: translateY(-2px); box-shadow: 0 8px 30px color-mix(in srgb, var(--accent) 35%, transparent); }
.btn-glow { position: absolute; inset: 0; background: linear-gradient(90deg, transparent, rgba(255,255,255,0.15), transparent); transform: translateX(-100%); transition: transform 0.6s; pointer-events: none; }
.btn-primary:hover .btn-glow { transform: translateX(100%); }

.btn-ghost { padding: 12px 24px; border: 1px solid var(--border); border-radius: 12px; background: transparent; color: var(--text-secondary); font-size: 15px; font-weight: 600; cursor: pointer; transition: all 0.2s; }
.btn-ghost:hover { border-color: var(--accent); color: var(--accent); }

.hero-stats { display: flex; gap: 40px; }
.stat-item { display: grid; gap: 2px; }
.stat-num { font-size: 28px; font-weight: 800; color: var(--text-primary); }
.stat-label { font-size: 13px; color: var(--text-muted); }

/* ===== Tools Section ===== */
.tools-section { position: relative; z-index: 1; padding: 80px 24px 60px; max-width: 1100px; margin: 0 auto; }
.section-header { text-align: center; margin-bottom: 32px; }
.section-tag { display: inline-block; font-size: 12px; font-weight: 700; letter-spacing: 2px; color: var(--accent); text-transform: uppercase; margin-bottom: 8px; }
.section-header h2 { margin: 0 0 8px; font-size: 32px; font-weight: 800; color: var(--text-primary); }
.section-header p { margin: 0; color: var(--text-secondary); font-size: 15px; }

.filter-bar { display: flex; justify-content: center; gap: 6px; flex-wrap: wrap; margin-bottom: 32px; }

.tools-groups { display: flex; flex-direction: column; gap: 40px; }
.tool-group { }
.group-header { display: flex; align-items: center; gap: 10px; margin-bottom: 16px; }
.group-dot { width: 8px; height: 8px; border-radius: 50%; flex-shrink: 0; box-shadow: 0 0 12px currentColor; }
.group-title { margin: 0; font-size: 18px; font-weight: 700; color: var(--text-primary); }
.group-count { font-size: 12px; color: var(--text-muted); background: var(--glass-bg); padding: 2px 8px; border-radius: 6px; border: 1px solid var(--glass-border); }
.group-line { flex: 1; height: 1px; }

.card-grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(280px, 1fr)); gap: 16px; }

.tool-card {
  position: relative; border-radius: 16px; padding: 24px;
  background: var(--glass-bg); backdrop-filter: blur(12px); -webkit-backdrop-filter: blur(12px);
  border: 1px solid var(--glass-border);
  cursor: pointer; overflow: hidden;
  transform: perspective(800px) rotateX(0) rotateY(0);
  transition: transform 0.3s ease, box-shadow 0.3s, border-color 0.3s;
  animation: cardIn 0.6s ease backwards;
  animation-delay: calc(var(--idx) * 0.08s);
}
@keyframes cardIn {
  from { opacity: 0; transform: translateY(30px) scale(0.96); }
  to { opacity: 1; transform: translateY(0) scale(1); }
}
.tool-card:hover { border-color: color-mix(in srgb, var(--accent-c, #3b82f6) 35%, transparent); box-shadow: 0 20px 60px rgba(0,0,0,0.08); }

.card-glow { position: absolute; inset: 0; border-radius: 16px; opacity: 0; transition: opacity 0.3s; pointer-events: none; z-index: 0; }
.card-bg-pattern {
  position: absolute; inset: 0; opacity: 0.03;
  background-image: radial-gradient(circle at 1px 1px, var(--text-primary) 1px, transparent 0);
  background-size: 16px 16px; pointer-events: none;
}
.card-top { display: flex; align-items: flex-start; justify-content: space-between; margin-bottom: 14px; position: relative; z-index: 1; }
.card-icon { width: 40px; height: 40px; border-radius: 10px; display: grid; place-items: center; color: var(--accent-c, var(--accent)); }
.card-plan-badge { font-size: 11px; font-weight: 700; padding: 3px 10px; border-radius: 100px; }
.plan-basic { background: var(--glass-bg); color: var(--text-secondary); border: 1px solid var(--border); }
.plan-trial { background: var(--green-bg); color: var(--green); }
.plan-monthly { background: var(--amber-bg); color: var(--amber); }
.plan-yearly { background: var(--purple-bg); color: var(--purple); }

.card-title { margin: 0 0 8px; font-size: 17px; font-weight: 700; color: var(--text-primary); position: relative; z-index: 1; }
.card-desc { margin: 0 0 16px; font-size: 13px; line-height: 1.6; color: var(--text-secondary); position: relative; z-index: 1; display: -webkit-box; -webkit-line-clamp: 2; -webkit-box-orient: vertical; overflow: hidden; }
.card-footer { position: relative; z-index: 1; }
.card-cta { display: inline-flex; align-items: center; gap: 4px; font-size: 13px; font-weight: 600; color: var(--accent-c, var(--accent)); transition: gap 0.2s; }
.tool-card:hover .card-cta { gap: 8px; }

.empty-filter { text-align: center; padding: 48px 16px; color: var(--text-secondary); font-size: 14px; }
.empty-filter a { color: var(--accent); font-weight: 600; }

/* ===== Modal ===== */
.modal-overlay {
  position: fixed; inset: 0; z-index: 1000;
  background: rgba(0,0,0,0.5); backdrop-filter: blur(4px);
  display: flex; align-items: center; justify-content: center;
  animation: fadeIn 0.2s ease;
}
@keyframes fadeIn { from { opacity: 0 } to { opacity: 1 } }
.modal-box {
  background: var(--bg-primary); border: 1px solid var(--border);
  border-radius: 20px; padding: 32px; max-width: 400px; width: 90%;
  position: relative; animation: modalIn 0.25s ease;
}
@keyframes modalIn { from { transform: scale(0.92) translateY(10px); opacity: 0 } to { transform: scale(1) translateY(0); opacity: 1 } }
.modal-close {
  position: absolute; top: 12px; right: 16px; font-size: 24px; line-height: 1;
  background: none; border: none; color: var(--text-muted); cursor: pointer;
}
.modal-close:hover { color: var(--text-primary); }
.modal-icon { display: flex; justify-content: center; margin-bottom: 16px; }
.modal-title { margin: 0 0 8px; font-size: 20px; font-weight: 800; text-align: center; color: var(--text-primary); }
.modal-desc { margin: 0 0 20px; font-size: 14px; text-align: center; color: var(--text-secondary); line-height: 1.6; }
.modal-desc strong { color: var(--accent); }
.modal-form { display: flex; flex-direction: column; gap: 10px; margin-bottom: 16px; }
.modal-input {
  padding: 10px 14px; border-radius: 10px; border: 1px solid var(--border);
  background: var(--bg-secondary); color: var(--text-primary); font-size: 14px;
  outline: none; transition: border-color 0.2s;
}
.modal-input:focus { border-color: var(--accent); }
.modal-actions { display: flex; gap: 6px; justify-content: center; flex-wrap: nowrap; }
.modal-actions .btn-primary,
.modal-actions .btn-secondary { padding: 8px 14px; font-size: 13px; white-space: nowrap; }
.btn-secondary {
  padding: 10px 20px; border-radius: 10px; border: 1px solid var(--border);
  background: transparent; color: var(--text-secondary); font-size: 14px; font-weight: 600;
  cursor: pointer; transition: all 0.2s;
}
.btn-secondary:hover { border-color: var(--accent); color: var(--accent); }
.modal-error { margin: 12px 0 0; font-size: 13px; color: #ef4444; text-align: center; }
.modal-success { margin: 12px 0 0; font-size: 13px; color: var(--green, #10b981); text-align: center; }

/* ===== Footer ===== */
.footer { position: relative; z-index: 1; text-align: center; padding: 40px 24px 32px; color: var(--text-muted); font-size: 13px; }
.footer-glow { position: absolute; top: 0; left: 50%; width: 400px; height: 1px; transform: translateX(-50%); background: radial-gradient(ellipse, color-mix(in srgb, var(--accent) 20%, transparent) 0%, transparent 70%); }

@media (max-width: 640px) {
  .hero-stats { gap: 24px; }
  .card-grid { grid-template-columns: 1fr; }
  .hero-content { padding: 20px 0; }
}

@media (max-width: 1024px) {
  .sidebar { width: 260px; }
  .topnav { padding: 18px 24px; }
  .hero { padding: 0 24px; }
  .tools-section { padding: 80px 24px 60px; }
  .footer { padding: 40px 24px 32px; }
}

.sidebar-mobile-toggle {
  display: grid;
  place-items: center; width: 36px; height: 36px; border-radius: 10px;
  border: 1px solid var(--border); background: var(--glass-bg); color: var(--text-secondary);
  cursor: pointer; transition: all 0.2s;
}
.sidebar-mobile-toggle:hover { border-color: var(--accent); color: var(--accent); box-shadow: 0 0 12px color-mix(in srgb, var(--accent) 30%, transparent); }
.sidebar-mobile-toggle.active { border-color: var(--accent); color: var(--accent); background: color-mix(in srgb, var(--accent) 8%, transparent); }

.sidebar-backdrop {
  display: none;
  position: fixed; inset: 0; z-index: 140; background: rgba(0,0,0,0.4);
  backdrop-filter: blur(4px);
}

.sidebar-backdrop.open { display: block; }
</style>
