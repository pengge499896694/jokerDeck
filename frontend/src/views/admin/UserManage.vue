<template>
  <section>
    <div class="toolbar">
      <div>
        <h1 class="section-heading">用户管理</h1>
        <p class="muted">维护账号、角色、会员计划和学习等级。</p>
      </div>
      <div class="user-tools">
        <el-input v-model="keyword" placeholder="搜索用户名或昵称" :prefix-icon="Search" clearable />
        <el-button type="primary" :icon="Plus" @click="openCreateDialog">新增用户</el-button>
      </div>
    </div>

    <section class="data-panel">
      <div class="panel-header">
        <div>
          <h2 class="panel-title">用户列表</h2>
          <p class="panel-subtitle">默认读取接口，失败时使用本地 mock 数据。</p>
        </div>
      </div>
      <div class="panel-body">
        <el-table :data="filteredUsers" style="width: 100%" row-key="id">
          <el-table-column prop="username" label="用户名" min-width="140" />
          <el-table-column prop="nickname" label="昵称" min-width="150" />
          <el-table-column prop="roleName" label="角色" min-width="120">
            <template #default="{ row }">
              <el-tag :type="row.roleName === '超级管理员' ? 'danger' : 'info'">{{ row.roleName }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="memberPlan" label="会员" min-width="130" />
          <el-table-column prop="memberExpiresAt" label="到期时间" min-width="130" />
          <el-table-column prop="levelName" label="等级" min-width="130" />
          <el-table-column prop="status" label="状态" min-width="100">
            <template #default="{ row }">
              <span class="status-dot">{{ row.status }}</span>
            </template>
          </el-table-column>
          <el-table-column label="操作" width="250" fixed="right">
            <template #default="{ row }">
              <el-button size="small" :icon="Edit" text @click="openEditDialog(row)">编辑</el-button>
              <el-button size="small" :icon="Key" text @click="openAuthorizeDialog(row)">授权</el-button>
              <el-button size="small" :icon="Timer" text @click="openExtendDialog(row)">延长</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </section>

    <el-dialog v-model="userDialogVisible" :title="editingUserId ? '编辑用户' : '新增用户'" width="520px">
      <el-form label-position="top">
        <el-form-item v-if="!editingUserId" label="用户名">
          <el-input v-model="userForm.username" placeholder="请输入用户名" />
        </el-form-item>
        <el-form-item label="昵称">
          <el-input v-model="userForm.nickname" placeholder="请输入昵称" />
        </el-form-item>
        <el-form-item label="角色">
          <el-select v-model="userForm.roleName" style="width: 100%">
            <el-option v-for="role in roleOptions" :key="role" :label="role" :value="role" />
          </el-select>
        </el-form-item>
        <el-form-item label="会员计划">
          <el-select v-model="userForm.memberPlan" style="width: 100%">
            <el-option v-for="plan in planOptions" :key="plan" :label="plan" :value="plan" />
          </el-select>
        </el-form-item>
        <el-form-item label="学习等级">
          <el-select v-model="userForm.levelName" style="width: 100%">
            <el-option v-for="level in levelOptions" :key="level" :label="level" :value="level" />
          </el-select>
        </el-form-item>
        <el-form-item v-if="editingUserId" label="状态">
          <el-select v-model="userForm.status" style="width: 100%">
            <el-option v-for="status in statusOptions" :key="status" :label="status" :value="status" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="userDialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="savingUser" @click="submitUser">保存</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="authorizeDialogVisible" title="用户授权" width="420px">
      <el-form label-position="top">
        <el-form-item label="用户">
          <el-input :model-value="authorizeTarget?.username" disabled />
        </el-form-item>
        <el-form-item label="角色">
          <el-select v-model="authorizeRoleName" style="width: 100%">
            <el-option v-for="role in roleOptions" :key="role" :label="role" :value="role" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="authorizeDialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="savingAuthorize" @click="submitAuthorize">确认授权</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="extendDialogVisible" title="延长会员" width="420px">
      <el-form label-position="top">
        <el-form-item label="用户">
          <el-input :model-value="extendTarget?.username" disabled />
        </el-form-item>
        <el-form-item label="当前会员">
          <el-input :model-value="extendTarget?.memberPlan" disabled />
        </el-form-item>
        <el-form-item label="到期时间">
          <el-input :model-value="extendTarget?.memberExpiresAt || '-'" disabled />
        </el-form-item>
        <el-form-item label="目标会员">
          <el-select v-model="extendForm.planName" style="width: 100%">
            <el-option v-for="plan in extendPlanOptions" :key="plan" :label="plan" :value="plan" />
          </el-select>
        </el-form-item>
        <el-form-item label="延长天数">
          <el-input-number v-model="extendForm.days" :min="1" :max="3650" style="width: 100%" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="extendDialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="savingExtend" @click="submitExtend">确认延长</el-button>
      </template>
    </el-dialog>
  </section>
</template>

<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { Edit, Key, Plus, Search, Timer } from '@element-plus/icons-vue'
import { adminApi, type UserRow } from '../../api/admin'

const users = ref<UserRow[]>([])
const keyword = ref('')
const userDialogVisible = ref(false)
const authorizeDialogVisible = ref(false)
const savingUser = ref(false)
const savingAuthorize = ref(false)
const editingUserId = ref<number | null>(null)
const authorizeTarget = ref<UserRow | null>(null)
const authorizeRoleName = ref('普通用户')

const roleOptions = ['超级管理员', '管理员', '普通用户']
const planOptions = ['普通用户', '体验会员', '月度会员', '年度会员', '永久会员']
const levelOptions = ['入门 Lv.1', '进阶 Lv.3', '大师 Lv.5']
const statusOptions = ['启用', '禁用']

const userForm = ref({
  username: '',
  nickname: '',
  roleName: '普通用户',
  memberPlan: '体验会员',
  levelName: '入门 Lv.1',
  status: '启用'
})

const filteredUsers = computed(() => {
  const text = keyword.value.trim().toLowerCase()
  if (!text) return users.value
  return users.value.filter((user) =>
    [user.username, user.nickname, user.roleName, user.memberPlan].some((value) =>
      value.toLowerCase().includes(text)
    )
  )
})

async function loadUsers() {
  users.value = await adminApi.users()
}

function resetUserForm() {
  userForm.value = {
    username: '',
    nickname: '',
    roleName: '普通用户',
    memberPlan: '体验会员',
    levelName: '入门 Lv.1',
    status: '启用'
  }
}

function openCreateDialog() {
  editingUserId.value = null
  resetUserForm()
  userDialogVisible.value = true
}

function openEditDialog(row: UserRow) {
  editingUserId.value = row.id
  userForm.value = {
    username: row.username,
    nickname: row.nickname,
    roleName: row.roleName,
    memberPlan: row.memberPlan,
    levelName: row.levelName,
    status: row.status
  }
  userDialogVisible.value = true
}

async function submitUser() {
  if (!userForm.value.nickname.trim() || (!editingUserId.value && !userForm.value.username.trim())) {
    ElMessage.warning('请填写完整用户信息')
    return
  }

  savingUser.value = true
  try {
    if (editingUserId.value) {
      await adminApi.updateUser(editingUserId.value, {
        nickname: userForm.value.nickname,
        roleName: userForm.value.roleName,
        memberPlan: userForm.value.memberPlan,
        levelName: userForm.value.levelName,
        status: userForm.value.status
      })
      ElMessage.success('用户已更新')
    } else {
      await adminApi.createUser({
        username: userForm.value.username,
        nickname: userForm.value.nickname,
        roleName: userForm.value.roleName,
        memberPlan: userForm.value.memberPlan,
        levelName: userForm.value.levelName
      })
      ElMessage.success('用户已新增')
    }
    userDialogVisible.value = false
    await loadUsers()
  } catch {
    ElMessage.error('保存失败，请确认后端服务已启动')
  } finally {
    savingUser.value = false
  }
}

function openAuthorizeDialog(row: UserRow) {
  authorizeTarget.value = row
  authorizeRoleName.value = row.roleName
  authorizeDialogVisible.value = true
}

async function submitAuthorize() {
  if (!authorizeTarget.value) return

  savingAuthorize.value = true
  try {
    await adminApi.authorizeUser(authorizeTarget.value.id, authorizeRoleName.value)
    ElMessage.success('授权已更新')
    authorizeDialogVisible.value = false
    await loadUsers()
  } catch {
    ElMessage.error('授权失败，请确认后端服务已启动')
  } finally {
    savingAuthorize.value = false
  }
}

const extendPlanOptions = ['体验会员', '月度会员', '年度会员', '永久会员']

const extendDialogVisible = ref(false)
const extendTarget = ref<UserRow | null>(null)
const savingExtend = ref(false)
const extendForm = ref({ days: 30, planName: '月度会员' })

function openExtendDialog(row: UserRow) {
  extendTarget.value = row
  extendForm.value = { days: 30, planName: '月度会员' }
  extendDialogVisible.value = true
}

async function submitExtend() {
  if (!extendTarget.value) return
  savingExtend.value = true
  try {
    await adminApi.extendMember(extendTarget.value.id, extendForm.value)
    ElMessage.success(`会员已延长 ${extendForm.value.days} 天`)
    extendDialogVisible.value = false
    await loadUsers()
  } catch {
    ElMessage.error('延长失败')
  } finally {
    savingExtend.value = false
  }
}

onMounted(loadUsers)
</script>

<style scoped>
.user-tools {
  display: flex;
  gap: 10px;
  align-items: center;
}

.user-tools .el-input {
  width: 260px;
}

@media (max-width: 640px) {
  .user-tools {
    width: 100%;
    flex-direction: column;
    align-items: stretch;
  }

  .user-tools .el-input {
    width: 100%;
  }
}
</style>
