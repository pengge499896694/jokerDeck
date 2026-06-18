<template>
  <section>
    <div class="toolbar">
      <div>
        <h1 class="section-heading">角色权限</h1>
        <p class="muted">维护超级管理员、管理员和普通用户的访问范围。</p>
      </div>
      <el-button type="primary" :icon="Plus" @click="openRoleDialog">新增角色</el-button>
    </div>

    <div class="rbac-layout">
      <section class="data-panel">
        <div class="panel-header">
          <div>
            <h2 class="panel-title">角色</h2>
            <p class="panel-subtitle">角色与权限码绑定关系</p>
          </div>
        </div>
        <div class="panel-body role-list">
          <article v-for="role in roles" :key="role.id" class="role-card">
            <div>
              <h3>{{ role.name }}</h3>
              <p>{{ role.description }}</p>
            </div>
            <el-tag>{{ role.code }}</el-tag>
            <div class="permission-tags">
              <el-tag v-for="code in role.permissionCodes" :key="code" type="success">{{ code }}</el-tag>
            </div>
          </article>
        </div>
      </section>

      <section class="data-panel">
        <div class="panel-header">
          <div>
            <h2 class="panel-title">权限点</h2>
            <p class="panel-subtitle">按模块管理功能权限</p>
          </div>
        </div>
        <div class="panel-body">
          <el-table :data="permissions" style="width: 100%" row-key="id">
            <el-table-column prop="moduleName" label="模块" min-width="120" />
            <el-table-column prop="name" label="权限" min-width="130" />
            <el-table-column prop="code" label="权限码" min-width="150">
              <template #default="{ row }">
                <el-tag type="info">{{ row.code }}</el-tag>
              </template>
            </el-table-column>
          </el-table>
        </div>
      </section>
    </div>

    <el-dialog v-model="roleDialogVisible" title="新增角色" width="520px">
      <el-form label-position="top">
        <el-form-item label="角色编码">
          <el-input v-model="roleForm.code" placeholder="例如 CONTENT_ADMIN" />
        </el-form-item>
        <el-form-item label="角色名称">
          <el-input v-model="roleForm.name" placeholder="请输入角色名称" />
        </el-form-item>
        <el-form-item label="描述">
          <el-input v-model="roleForm.description" placeholder="请输入角色描述" />
        </el-form-item>
        <el-form-item label="权限点">
          <el-select v-model="roleForm.permissionCodes" multiple style="width: 100%">
            <el-option
              v-for="permission in permissions"
              :key="permission.code"
              :label="`${permission.moduleName} / ${permission.name}`"
              :value="permission.code"
            />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="roleDialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="savingRole" @click="submitRole">保存</el-button>
      </template>
    </el-dialog>
  </section>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { Plus } from '@element-plus/icons-vue'
import { adminApi, type PermissionRow, type RoleRow } from '../../api/admin'

const roles = ref<RoleRow[]>([])
const permissions = ref<PermissionRow[]>([])
const roleDialogVisible = ref(false)
const savingRole = ref(false)
const roleForm = ref({
  code: '',
  name: '',
  description: '',
  permissionCodes: [] as string[]
})

async function loadRbac() {
  const [roleRows, permissionRows] = await Promise.all([adminApi.roles(), adminApi.permissions()])
  roles.value = roleRows
  permissions.value = permissionRows
}

function openRoleDialog() {
  roleForm.value = {
    code: '',
    name: '',
    description: '',
    permissionCodes: []
  }
  roleDialogVisible.value = true
}

async function submitRole() {
  if (!roleForm.value.code.trim() || !roleForm.value.name.trim() || !roleForm.value.description.trim()) {
    ElMessage.warning('请填写完整角色信息')
    return
  }

  savingRole.value = true
  try {
    await adminApi.createRole({
      code: roleForm.value.code.trim(),
      name: roleForm.value.name.trim(),
      description: roleForm.value.description.trim(),
      permissionCodes: roleForm.value.permissionCodes
    })
    ElMessage.success('角色已新增')
    roleDialogVisible.value = false
    await loadRbac()
  } catch {
    ElMessage.error('保存失败，请确认后端服务已启动')
  } finally {
    savingRole.value = false
  }
}

onMounted(loadRbac)
</script>

<style scoped>
.rbac-layout {
  display: grid;
  grid-template-columns: minmax(320px, 0.85fr) minmax(0, 1.15fr);
  gap: 18px;
}

.role-list {
  display: grid;
  gap: 14px;
}

.role-card {
  display: grid;
  grid-template-columns: 1fr auto;
  gap: 12px;
  padding: 16px;
  border: 1px solid #e3e8f0;
  border-radius: 8px;
  background: #fbfcff;
}

.role-card h3 {
  margin: 0 0 8px;
  color: #172033;
}

.role-card p {
  margin: 0;
  color: #6f7787;
  line-height: 1.6;
}

.permission-tags {
  grid-column: 1 / -1;
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

@media (max-width: 900px) {
  .rbac-layout {
    grid-template-columns: 1fr;
  }
}
</style>
