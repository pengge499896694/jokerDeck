<template>
  <main class="admin-login-page">
    <div class="bg-grid"></div>
    <div class="bg-orbs">
      <div class="orb orb-1"></div>
      <div class="orb orb-2"></div>
      <div class="orb orb-3"></div>
    </div>

    <div class="login-container">
      <RouterLink to="/" class="login-logo">
        <svg width="28" height="28" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><polygon points="12 2 22 7 22 17 12 22 2 17 2 7 12 2"/><line x1="12" y1="22" x2="12" y2="12"/><line x1="22" y1="7" x2="12" y2="12"/><line x1="2" y1="7" x2="12" y2="12"/></svg>
        <span>JokerDeck</span>
      </RouterLink>

      <div class="login-card glass">
        <div class="card-header">
          <div class="card-avatar">
            <svg width="28" height="28" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><rect x="3" y="3" width="18" height="18" rx="2" ry="2"/><path d="M3 9h18"/><path d="M9 21V9"/></svg>
          </div>
          <h1>后台管理</h1>
          <p>管理员专享入口</p>
        </div>

        <div class="form-body">
          <el-form label-position="top" @keyup.enter="submitLogin">
            <el-form-item label="管理员账号">
              <el-input v-model="loginForm.username" placeholder="请输入账号" autocomplete="off" />
            </el-form-item>
            <el-form-item label="密码">
              <el-input v-model="loginForm.password" type="password" show-password placeholder="请输入密码" autocomplete="new-password" />
            </el-form-item>
          </el-form>
          <el-button type="primary" :loading="loading" class="wide-btn" @click="submitLogin">
            进入后台
          </el-button>
          <p class="toggle-text">
            <RouterLink to="/login">← 返回前台登录</RouterLink>
          </p>
        </div>
      </div>
    </div>
  </main>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { RouterLink, useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { login } from '../../api/auth'

const route = useRoute()
const router = useRouter()
const loading = ref(false)
const loginForm = ref({ username: '', password: '' })

async function submitLogin() {
  if (!loginForm.value.username || !loginForm.value.password) {
    ElMessage.warning('请输入管理员账号和密码')
    return
  }
  loading.value = true
  try {
    const user = await login(loginForm.value)
    if (!['超级管理员', '管理员'].includes(user.roleName)) {
      ElMessage.error('该账号不是管理员，不能进入后台')
      await router.push('/')
      return
    }
    ElMessage.success('后台登录成功')
    await router.push(String(route.query.redirect || '/admin'))
  } catch (e: any) {
    const msg = e?.response?.data?.message || e?.message || '登录失败，请检查账号密码'
    ElMessage.error(msg)
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.admin-login-page {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: var(--bg-primary);
  position: relative;
  overflow: hidden;
  padding: 24px;
}
.bg-grid {
  position: fixed; inset: 0;
  background-image: radial-gradient(var(--border) 1px, transparent 1px);
  background-size: 32px 32px;
  opacity: 0.25;
  pointer-events: none;
}
.bg-orbs { position: fixed; inset: 0; pointer-events: none; overflow: hidden; }
.orb {
  position: absolute;
  border-radius: 50%;
  filter: blur(80px);
  opacity: 0.12;
  animation: orbFloat 12s ease-in-out infinite;
}
.orb-1 { width: 400px; height: 400px; background: var(--accent); top: -120px; left: -120px; }
.orb-2 { width: 350px; height: 350px; background: #7c3aed; bottom: -60px; right: -60px; animation-delay: -4s; }
.orb-3 { width: 300px; height: 300px; background: #06b6d4; top: 50%; left: 50%; transform: translate(-50%,-50%); animation-delay: -8s; }
@keyframes orbFloat {
  0%, 100% { transform: translate(0, 0) scale(1); }
  33% { transform: translate(30px, -30px) scale(1.05); }
  66% { transform: translate(-20px, 20px) scale(0.95); }
}

.login-container {
  position: relative;
  z-index: 1;
  width: 100%;
  max-width: 420px;
}

.login-logo {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 10px;
  color: var(--text-primary);
  text-decoration: none;
  font-size: 22px;
  font-weight: 800;
  margin-bottom: 28px;
}
.login-logo svg { color: var(--accent); }

.login-card {
  padding: 36px 32px 32px;
  border-radius: 20px;
  background: var(--glass-bg);
  backdrop-filter: blur(20px);
  border: 1px solid var(--border);
}

.card-header {
  text-align: center;
  margin-bottom: 28px;
}
.card-avatar {
  width: 56px; height: 56px;
  border-radius: 16px;
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
  display: flex; align-items: center; justify-content: center;
  margin: 0 auto 16px;
  color: #fff;
}
.card-header h1 { font-size: 22px; font-weight: 700; color: var(--text-primary); margin: 0 0 8px; }
.card-header p { font-size: 14px; color: var(--text-secondary); margin: 0; }

.form-body { display: flex; flex-direction: column; gap: 16px; }
.wide-btn { width: 100%; height: 44px; font-size: 15px; border-radius: 10px; }
.toggle-text { text-align: center; font-size: 14px; color: var(--text-secondary); margin: 0; }
.toggle-text a { color: var(--accent); text-decoration: none; font-weight: 600; }
.toggle-text a:hover { text-decoration: underline; }
</style>
