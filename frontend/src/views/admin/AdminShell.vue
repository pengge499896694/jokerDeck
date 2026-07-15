<template>
  <el-container class="admin-shell">
    <el-aside class="admin-aside" width="244px">
      <RouterLink class="brand" to="/">
        <span class="brand-mark">C</span>
        <span>
          <strong>JokerDeck</strong>
          <small>运营后台</small>
        </span>
      </RouterLink>

      <el-menu :default-active="activePath" router class="admin-menu">
        <el-menu-item index="/admin">
          <el-icon><DataBoard /></el-icon>
          <span>概览</span>
        </el-menu-item>
        <el-menu-item index="/admin/users">
          <el-icon><User /></el-icon>
          <span>用户管理</span>
        </el-menu-item>
        <el-menu-item index="/admin/rbac">
          <el-icon><Lock /></el-icon>
          <span>角色权限</span>
        </el-menu-item>
        <el-menu-item index="/admin/members">
          <el-icon><Medal /></el-icon>
          <span>会员管理</span>
        </el-menu-item>
        <el-menu-item index="/admin/ip">
          <el-icon><Monitor /></el-icon>
          <span>IP 管理</span>
        </el-menu-item>
        <el-sub-menu index="content">
          <template #title>
            <el-icon><Bell /></el-icon>
            <span>内容运营</span>
          </template>
          <el-menu-item index="/admin/announcements">公告推送</el-menu-item>
          <el-menu-item index="/admin/documents">配置文档</el-menu-item>
          <el-menu-item index="/admin/wool-tokens">羊毛 Token</el-menu-item>
          <el-menu-item index="/admin/knowledge">知识教学</el-menu-item>
          <el-menu-item index="/admin/site-settings">网站介绍</el-menu-item>
        </el-sub-menu>
      </el-menu>
    </el-aside>

    <el-container>
      <el-header class="admin-header">
        <div>
          <p>当前账号</p>
          <strong>{{ currentUser?.username || '未登录' }} / {{ currentUser?.roleName || '-' }}</strong>
        </div>
        <div class="header-actions">
          <el-button :icon="Bell" circle />
          <el-button type="primary" :icon="HomeFilled" @click="$router.push('/')">前台</el-button>
          <el-button @click="logout">退出</el-button>
        </div>
      </el-header>
      <el-main class="admin-main">
        <RouterView />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import { RouterLink, RouterView, useRoute, useRouter } from 'vue-router'
import { Bell, DataBoard, HomeFilled, Lock, Medal, Monitor, User } from '@element-plus/icons-vue'
import { clearAuthUser, getAuthUser } from '../../api/auth'

const route = useRoute()
const router = useRouter()
const activePath = computed(() => route.path)
const currentUser = computed(() => getAuthUser())

async function logout() {
  clearAuthUser()
  await router.push('/')
}
</script>

<style scoped>
.admin-shell {
  min-height: 100vh;
  background: #f5f7fb;
}

.admin-aside {
  position: sticky;
  top: 0;
  height: 100vh;
  border-right: 1px solid #e2e8f0;
  background: #fff;
}

.brand {
  display: flex;
  gap: 12px;
  align-items: center;
  height: 76px;
  padding: 0 20px;
  border-bottom: 1px solid #e8edf5;
}

.brand-mark {
  display: grid;
  width: 40px;
  height: 40px;
  place-items: center;
  border-radius: 8px;
  background: #172033;
  color: #fff;
  font-weight: 800;
}

.brand strong,
.brand small {
  display: block;
}

.brand small {
  margin-top: 3px;
  color: #768093;
}

.admin-menu {
  border-right: 0;
  padding: 12px;
}

.admin-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: 76px;
  border-bottom: 1px solid #e2e8f0;
  background: rgb(255 255 255 / 86%);
  backdrop-filter: blur(12px);
}

.admin-header p {
  margin: 0 0 4px;
  color: #717784;
  font-size: 12px;
}

.admin-header strong {
  color: #172033;
}

.header-actions {
  display: flex;
  gap: 10px;
  align-items: center;
}

.admin-main {
  padding: 24px;
}

@media (max-width: 760px) {
  .admin-shell {
    display: block;
  }

  .admin-aside {
    position: static;
    width: 100% !important;
    height: auto;
  }

  .admin-menu {
    display: grid;
    grid-template-columns: repeat(2, minmax(0, 1fr));
  }

  .admin-header {
    padding: 12px 16px;
  }

  .admin-main {
    padding: 16px;
  }
}
</style>
