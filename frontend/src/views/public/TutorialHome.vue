<template>
  <main class="tutorial-home">
    <section class="hero">
      <img class="hero-image" src="/assets/codex-hero.png" alt="Codex AI 教程工作台" />
      <div class="hero-shade" />
      <nav class="top-nav" aria-label="主导航">
        <strong>Codex 学习中心</strong>
        <div>
          <a href="#courses">课程</a>
          <a v-if="!currentUser" href="#membership">会员</a>
          <button v-if="!currentUser" class="nav-button" @click="registerDialogVisible = true">注册</button>
          <RouterLink v-if="!currentUser" to="/login">登录</RouterLink>
          <RouterLink v-if="showAdminEntry" to="/admin">后台</RouterLink>
          <div v-if="currentUser" class="nav-profile">
            <strong>{{ currentUser.nickname }}</strong>
            <span>{{ currentUser.memberPlan }} · {{ currentUser.memberExpiresAt }}</span>
          </div>
          <button v-if="currentUser" class="nav-button" @click="logout">退出</button>
        </div>
      </nav>
      <div class="hero-content">
        <p class="eyebrow">AI 编程实战教程</p>
        <h1>Codex 学习中心</h1>
        <p class="hero-copy">
          从提示词、代码理解到项目交付，把 AI 编程能力拆成可练习、可复盘、可升级的课程路径。
        </p>
        <div class="hero-actions">
          <el-button type="primary" size="large" @click="startLearning">
            <el-icon><Reading /></el-icon>
            开始学习
          </el-button>
          <el-button size="large" plain @click="redeemDialogVisible = true">
            <el-icon><Ticket /></el-icon>
            兑换会员
          </el-button>
        </div>
      </div>
    </section>

    <section id="courses" class="course-band">
      <div class="section-inner">
        <div class="toolbar">
          <div>
            <p class="eyebrow dark">精选路径</p>
            <h2 class="section-heading">从入门到独立交付</h2>
          </div>
          <el-segmented v-model="activeTrack" :options="tracks" />
        </div>

        <div class="course-grid">
          <article v-for="course in visibleCourses" :key="course.title" class="course-card">
            <div class="course-icon">
              <el-icon><component :is="courseIcon(course.icon)" /></el-icon>
            </div>
            <div>
              <p class="course-level">{{ course.level }}</p>
              <h3>{{ course.title }}</h3>
              <p>{{ course.description }}</p>
            </div>
            <el-progress :percentage="course.progress" :stroke-width="8" />
          </article>
        </div>

        <div class="lesson-block">
          <div class="toolbar">
            <div>
              <p class="eyebrow dark">具体教程</p>
              <h2 class="section-heading">按会员等级解锁</h2>
            </div>
            <el-tag>{{ currentUser?.memberPlan || '未登录' }}</el-tag>
          </div>

          <div v-if="!currentUser" class="login-required">
            <strong>登录后开始学习</strong>
            <p>请先登录或注册普通会员，再根据会员身份查看课程。</p>
            <el-button type="primary" @click="$router.push('/login?redirect=/#courses')">去登录</el-button>
          </div>

          <div v-else-if="visibleLessons.length" class="lesson-grid">
            <article
              v-for="lesson in visibleLessons"
              :key="lesson.id"
              class="lesson-card"
            >
              <div>
                <p class="course-level">{{ lesson.difficulty }} / {{ lesson.requiredPlan }}</p>
                <h3>{{ lesson.title }}</h3>
                <p>{{ lesson.summary }}</p>
              </div>
              <el-button type="primary" @click="openLesson(lesson)">查看教程</el-button>
            </article>
          </div>
          <div v-else class="login-required">
            <strong>当前会员暂无可学课程</strong>
            <p>请兑换会员码解锁入门、进阶或高级课程。</p>
            <el-button type="primary" @click="redeemDialogVisible = true">兑换会员</el-button>
          </div>
        </div>
      </div>
    </section>

    <section id="membership" class="membership-band">
      <div class="section-inner membership-layout">
        <div>
          <p class="eyebrow dark">会员权益</p>
          <h2 class="section-heading">课程、案例和后台运营一体化</h2>
          <p class="membership-copy">
            支持体验会员、月度会员、年度会员和兑换码分配，方便个人学习和团队批量开通。
          </p>
        </div>
        <div class="benefit-list">
          <div v-for="item in benefits" :key="item" class="benefit-item">
            <el-icon><CircleCheck /></el-icon>
            <span>{{ item }}</span>
          </div>
        </div>
      </div>
    </section>

    <el-dialog v-model="redeemDialogVisible" title="兑换会员" width="420px">
      <el-form label-position="top">
        <el-form-item label="用户名">
          <el-input v-model="redeemForm.username" placeholder="请输入用户名，例如 student01" />
        </el-form-item>
        <el-form-item label="兑换码">
          <el-input v-model="redeemForm.code" placeholder="请输入兑换码" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="redeemDialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="redeemLoading" @click="submitRedeem">确认兑换</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="registerDialogVisible" title="注册普通会员" width="420px">
      <el-form label-position="top">
        <el-form-item label="用户名">
          <el-input v-model="registerForm.username" placeholder="请输入用户名" />
        </el-form-item>
        <el-form-item label="昵称">
          <el-input v-model="registerForm.nickname" placeholder="请输入昵称" />
        </el-form-item>
        <el-form-item label="邮箱">
          <el-input v-model="registerForm.email" placeholder="请输入邮箱" />
        </el-form-item>
        <el-form-item label="密码">
          <el-input v-model="registerForm.password" type="password" show-password placeholder="至少 6 位" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="registerDialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="registerLoading" @click="submitRegister">注册</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="lessonDialogVisible" :title="activeLesson?.title" width="640px">
      <div v-if="activeLesson" class="lesson-detail">
        <p>{{ activeLesson.summary }}</p>
        <ol>
          <li v-for="step in activeLesson.steps" :key="step">{{ step }}</li>
        </ol>
      </div>
    </el-dialog>
  </main>
</template>

<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'
import { RouterLink, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { CircleCheck, Cpu, Files, Reading, Ticket, Tools } from '@element-plus/icons-vue'
import { clearAuthUser, getAuthUser, register as registerAccount, setAuthUser, type AuthUser } from '../../api/auth'
import { publicApi, type CourseLessonRow, type CourseRow } from '../../api/public'

const activeTrack = ref('基础')
const router = useRouter()
const tracks = ref<string[]>([])
const courses = ref<CourseRow[]>([])
const lessons = ref<CourseLessonRow[]>([])
const benefits = ref<string[]>([])
const currentUser = ref<AuthUser | null>(getAuthUser())
const redeemDialogVisible = ref(false)
const registerDialogVisible = ref(false)
const lessonDialogVisible = ref(false)
const redeemLoading = ref(false)
const registerLoading = ref(false)
const activeLesson = ref<CourseLessonRow | null>(null)
const redeemForm = ref({
  username: currentUser.value?.username || '',
  code: ''
})
const registerForm = ref({
  username: '',
  nickname: '',
  email: '',
  password: ''
})

const iconMap = {
  CircleCheck,
  Cpu,
  Files,
  Reading,
  Ticket,
  Tools
}

const visibleCourses = computed(() => courses.value.filter((course) => course.track === activeTrack.value))
const showAdminEntry = computed(() => ['超级管理员', '管理员'].includes(currentUser.value?.roleName || ''))
const visibleLessons = computed(() =>
  lessons.value.filter((lesson) => lesson.track === activeTrack.value && canAccessLesson(lesson.requiredPlan))
)

function courseIcon(name: string) {
  return iconMap[name as keyof typeof iconMap] ?? Reading
}

function startLearning() {
  if (!currentUser.value) {
    router.push('/login?redirect=/#courses')
    return
  }
  document.getElementById('courses')?.scrollIntoView({ behavior: 'smooth', block: 'start' })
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

function canAccessLesson(requiredPlan: string) {
  return planRank(currentUser.value?.memberPlan || '未开通') >= planRank(requiredPlan)
}

function openLesson(lesson: CourseLessonRow) {
  activeLesson.value = lesson
  lessonDialogVisible.value = true
}

function logout() {
  clearAuthUser()
  currentUser.value = null
  redeemForm.value.username = ''
  ElMessage.success('已退出登录')
}

async function submitRedeem() {
  if (!redeemForm.value.username.trim() || !redeemForm.value.code.trim()) {
    ElMessage.warning('请填写用户名和兑换码')
    return
  }

  redeemLoading.value = true
  try {
    const response = await publicApi.redeem({
      username: redeemForm.value.username.trim(),
      code: redeemForm.value.code.trim()
    })
    if (currentUser.value && currentUser.value.username === redeemForm.value.username.trim()) {
      currentUser.value = {
        ...currentUser.value,
        memberPlan: response.data.data.planName,
        memberExpiresAt: response.data.data.expiresAt
      }
      setAuthUser(currentUser.value)
    }
    ElMessage.success('兑换成功')
    redeemDialogVisible.value = false
    redeemForm.value.code = ''
  } catch {
    ElMessage.error('兑换失败，请检查兑换码状态')
  } finally {
    redeemLoading.value = false
  }
}

async function submitRegister() {
  if (!registerForm.value.username || !registerForm.value.nickname || !registerForm.value.email || registerForm.value.password.length < 6) {
    ElMessage.warning('请填写完整注册信息，密码至少 6 位')
    return
  }

  registerLoading.value = true
  try {
    currentUser.value = await registerAccount(registerForm.value)
    redeemForm.value.username = currentUser.value.username
    ElMessage.success('注册成功，请兑换会员码解锁课程')
    registerDialogVisible.value = false
  } catch {
    ElMessage.error('注册失败，用户名可能已存在')
  } finally {
    registerLoading.value = false
  }
}

onMounted(async () => {
  const data = await publicApi.home()
  tracks.value = data.tracks
  courses.value = data.courses
  lessons.value = data.lessons
  benefits.value = data.benefits
  activeTrack.value = data.tracks[0] ?? '基础'
})
</script>

<style scoped>
.tutorial-home {
  min-height: 100vh;
  background: #f5f7fb;
}

.hero {
  position: relative;
  display: flex;
  min-height: min(760px, 92vh);
  padding: 84px clamp(20px, 6vw, 80px) 96px;
  overflow: hidden;
  color: #fff;
}

.hero-image,
.hero-shade {
  position: absolute;
  inset: 0;
}

.hero-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.hero-shade {
  background:
    linear-gradient(90deg, rgb(10 18 31 / 88%) 0%, rgb(10 18 31 / 58%) 48%, rgb(10 18 31 / 22%) 100%),
    linear-gradient(0deg, rgb(245 247 251 / 100%) 0%, rgb(245 247 251 / 0%) 22%);
}

.top-nav {
  position: absolute;
  z-index: 2;
  top: 0;
  right: 0;
  left: 0;
  display: flex;
  gap: 18px;
  align-items: center;
  justify-content: space-between;
  padding: 22px clamp(20px, 6vw, 80px);
}

.top-nav strong {
  font-size: 18px;
}

.top-nav > div {
  display: flex;
  gap: 18px;
  align-items: center;
  color: rgb(255 255 255 / 86%);
  font-size: 14px;
}

.nav-profile {
  display: grid;
  gap: 2px;
  justify-items: end;
  color: rgb(255 255 255 / 92%);
  font-size: 13px;
}

.nav-profile strong {
  font-size: 14px;
}

.nav-profile span {
  color: rgb(255 255 255 / 72%);
}

.nav-button {
  border: 0;
  padding: 0;
  background: transparent;
  color: inherit;
  cursor: pointer;
}

.hero-content {
  position: relative;
  z-index: 1;
  align-self: center;
  width: min(720px, 100%);
}

.eyebrow {
  margin: 0 0 12px;
  color: #8fd7ff;
  font-size: 13px;
  font-weight: 760;
}

.eyebrow.dark {
  color: #1c7c84;
}

.hero h1 {
  margin: 0;
  font-size: clamp(44px, 7vw, 84px);
  line-height: 0.98;
  letter-spacing: 0;
}

.hero-copy {
  width: min(620px, 100%);
  margin: 24px 0 30px;
  color: rgb(255 255 255 / 88%);
  font-size: 19px;
  line-height: 1.8;
}

.hero-actions {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
}

.member-line {
  margin: 18px 0 0;
  color: rgb(255 255 255 / 82%);
  font-size: 14px;
}

.course-band,
.membership-band {
  padding: 72px clamp(18px, 5vw, 70px);
}

.section-inner {
  width: min(1180px, 100%);
  margin: 0 auto;
}

.course-grid {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 16px;
}

.course-card {
  display: grid;
  grid-template-columns: 48px 1fr;
  gap: 16px;
  min-height: 196px;
  padding: 20px;
  border: 1px solid #e1e7f0;
  border-radius: 8px;
  background: #fff;
  box-shadow: 0 18px 44px rgb(20 33 61 / 8%);
}

.course-card .el-progress {
  grid-column: 1 / -1;
  align-self: end;
}

.course-icon {
  display: grid;
  width: 48px;
  height: 48px;
  place-items: center;
  border-radius: 8px;
  background: #eaf6f1;
  color: #177e62;
  font-size: 24px;
}

.course-level {
  margin: 0 0 8px;
  color: #1c7c84;
  font-size: 13px;
  font-weight: 700;
}

.course-card h3 {
  margin: 0 0 10px;
  color: #151922;
  font-size: 19px;
}

.course-card p {
  line-height: 1.65;
}

.lesson-block {
  margin-top: 42px;
}

.lesson-grid {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 16px;
}

.lesson-card {
  display: grid;
  gap: 16px;
  align-content: space-between;
  min-height: 218px;
  padding: 20px;
  border: 1px solid #e1e7f0;
  border-radius: 8px;
  background: #fff;
  box-shadow: 0 18px 44px rgb(20 33 61 / 8%);
}

.lesson-card h3 {
  margin: 0 0 10px;
  color: #151922;
  font-size: 19px;
}

.login-required {
  display: grid;
  min-height: 190px;
  place-items: center;
  padding: 28px;
  border: 1px solid #e1e7f0;
  border-radius: 8px;
  background: #fff;
  text-align: center;
  box-shadow: 0 18px 44px rgb(20 33 61 / 8%);
}

.login-required strong {
  color: #151922;
  font-size: 20px;
}

.login-required p {
  margin: 0;
  color: #657083;
}

.lesson-card p {
  color: #606b7b;
  line-height: 1.65;
}

.lesson-detail p {
  color: #5f6878;
  line-height: 1.8;
}

.lesson-detail li {
  margin-bottom: 10px;
  line-height: 1.7;
}

.membership-band {
  background: #eaf0f7;
}

.membership-layout {
  display: grid;
  grid-template-columns: minmax(0, 1.1fr) minmax(320px, 0.9fr);
  gap: 32px;
  align-items: start;
}

.membership-copy {
  max-width: 620px;
  color: #5f6878;
  font-size: 16px;
  line-height: 1.8;
}

.benefit-list {
  display: grid;
  gap: 12px;
}

.benefit-item {
  display: flex;
  gap: 12px;
  align-items: center;
  min-height: 54px;
  padding: 0 16px;
  border: 1px solid #dbe3ee;
  border-radius: 8px;
  background: #fff;
  color: #20242b;
  font-weight: 650;
}

.benefit-item .el-icon {
  color: #1f9d68;
  font-size: 20px;
}

@media (max-width: 780px) {
  .top-nav {
    align-items: flex-start;
  }

  .top-nav > div {
    flex-wrap: wrap;
    justify-content: flex-end;
  }

  .hero {
    min-height: 86vh;
    padding-top: 108px;
  }

  .course-grid,
  .lesson-grid,
  .membership-layout {
    grid-template-columns: 1fr;
  }
}
</style>
