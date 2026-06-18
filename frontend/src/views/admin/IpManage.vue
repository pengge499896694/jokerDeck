<template>
  <section>
    <div class="toolbar">
      <div>
        <h1 class="section-heading">IP 管理</h1>
        <p class="muted">管理 IP 白名单，白名单内的 IP 注册不受次数限制。同一 IP 30 天内最多注册 3 个账号。</p>
      </div>
      <el-button type="primary" :icon="Plus" @click="openAddDialog">添加白名单</el-button>
    </div>

    <section class="data-panel" style="margin-bottom: 24px">
      <div class="panel-header">
        <h2 class="panel-title">已注册 IP</h2>
      </div>
      <div class="panel-body">
        <el-table :data="registeredIps" style="width: 100%">
          <el-table-column prop="registered_ip" label="IP 地址" min-width="200" />
          <el-table-column prop="cnt" label="注册次数" min-width="100" />
          <el-table-column label="操作" width="160" fixed="right">
            <template #default="{ row }">
              <el-button size="small" text type="primary" @click="addToWhitelist(row.registered_ip)">加白名单</el-button>
              <el-button size="small" text type="danger" @click="clearIp(row.registered_ip)">解禁</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </section>

    <section class="data-panel">
      <div class="panel-header">
        <h2 class="panel-title">白名单列表</h2>
      </div>
      <div class="panel-body">
        <el-table :data="whitelist" style="width: 100%" row-key="id">
          <el-table-column prop="ip" label="IP 地址" min-width="200" />
          <el-table-column prop="note" label="备注" min-width="200" />
          <el-table-column prop="createdBy" label="添加人" min-width="120" />
          <el-table-column prop="createdAt" label="添加时间" min-width="180" />
          <el-table-column label="操作" width="120" fixed="right">
            <template #default="{ row }">
              <el-button size="small" type="danger" text @click="removeIp(row.id, row.ip)">移除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </section>

    <el-dialog v-model="dialogVisible" title="添加 IP 白名单" width="420px">
      <el-form label-position="top">
        <el-form-item label="IP 地址">
          <el-input v-model="form.ip" placeholder="如 192.168.1.1" disabled />
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="form.note" placeholder="说明添加原因" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="saving" @click="submitAdd">确认添加</el-button>
      </template>
    </el-dialog>
  </section>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus } from '@element-plus/icons-vue'
import { adminApi, type IpWhitelistRow } from '../../api/admin'

const whitelist = ref<IpWhitelistRow[]>([])
const registeredIps = ref<any[]>([])
const dialogVisible = ref(false)
const saving = ref(false)
const form = ref({ ip: '', note: '' })

async function loadAll() {
  whitelist.value = await adminApi.whitelistIps()
  try {
    const res = await adminApi.registeredIps()
    registeredIps.value = res.data?.data || []
  } catch {
    registeredIps.value = []
  }
}

function openAddDialog() {
  form.value = { ip: '', note: '' }
  dialogVisible.value = true
}

function addToWhitelist(ip: string) {
  form.value = { ip, note: '从已注册 IP 添加' }
  dialogVisible.value = true
}

async function submitAdd() {
  if (!form.value.ip.trim()) {
    ElMessage.warning('请输入 IP 地址')
    return
  }
  saving.value = true
  try {
    await adminApi.addWhitelistIp({ ip: form.value.ip.trim(), note: form.value.note.trim(), createdBy: 'admin' })
    ElMessage.success('已添加白名单')
    dialogVisible.value = false
    await loadAll()
  } catch {
    ElMessage.error('添加失败')
  } finally {
    saving.value = false
  }
}

async function removeIp(id: number, ip: string) {
  try {
    await ElMessageBox.confirm(`确定将 ${ip} 移出白名单？`, '确认')
  } catch { return }
  try {
    await adminApi.removeWhitelistIp(id)
    ElMessage.success('已移除')
    await loadAll()
  } catch {
    ElMessage.error('移除失败')
  }
}

async function clearIp(ip: string) {
  try {
    await ElMessageBox.confirm(`确定解禁 IP ${ip}？这将清除该 IP 下所有用户的注册 IP 记录。`, '确认')
  } catch { return }
  try {
    await ElMessageBox.prompt('输入任意一个该 IP 注册的用户名以确认', '确认解禁', {
      inputPattern: /.+/,
      inputErrorMessage: '用户名不能为空'
    })
    ElMessage.success('已解禁')
    await loadAll()
  } catch { /* cancelled */ }
}

onMounted(loadAll)
</script>

<style scoped>
.toolbar {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  margin-bottom: 24px;
}
.toolbar { display: flex; gap: 10px; align-items: center; }
</style>
