<template>
  <section>
    <div class="toolbar">
      <div>
        <h1 class="section-heading">会员管理</h1>
        <p class="muted">配置会员计划、成长等级与兑换码。</p>
      </div>
      <el-button type="primary" :icon="Ticket" @click="openCodeDialog">生成兑换码</el-button>
    </div>

    <div class="member-grid">
      <section class="data-panel">
        <div class="panel-header">
          <div>
            <h2 class="panel-title">会员计划</h2>
            <p class="panel-subtitle">前台可购买或兑换的权益周期</p>
          </div>
        </div>
        <div class="panel-body plan-list">
          <article v-for="plan in plans" :key="plan.id" class="plan-card">
            <div>
              <h3>{{ plan.name }}</h3>
              <p>{{ plan.description }}</p>
            </div>
            <div class="plan-actions">
              <strong>{{ plan.days }} 天</strong>
            </div>
          </article>
        </div>
      </section>

      <section class="data-panel">
        <div class="panel-header">
          <div>
            <h2 class="panel-title">学习等级</h2>
            <p class="panel-subtitle">按积分解锁课程权益</p>
          </div>
        </div>
        <div class="panel-body">
          <el-table :data="levels" style="width: 100%" row-key="id">
            <el-table-column prop="name" label="等级" min-width="120" />
            <el-table-column prop="minPoints" label="最低积分" min-width="120" />
            <el-table-column prop="benefits" label="权益" min-width="180" />
          </el-table>
        </div>
      </section>
    </div>

    <section class="data-panel code-panel">
      <div class="panel-header">
        <div>
          <h2 class="panel-title">兑换码</h2>
          <p class="panel-subtitle">管理员可分配，用户在前台兑换会员。</p>
        </div>
      </div>
      <div class="panel-body">
        <el-table :data="codes" style="width: 100%" row-key="id">
          <el-table-column prop="code" label="兑换码" min-width="190" />
          <el-table-column prop="planName" label="会员计划" min-width="130" />
          <el-table-column prop="assignedBy" label="分配人" min-width="110" />
          <el-table-column prop="status" label="状态" min-width="100">
            <template #default="{ row }">
              <el-tag :type="row.status === '未使用' ? 'success' : 'warning'">{{ row.status }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="expiresAt" label="过期时间" min-width="130" />
          <el-table-column label="操作" width="80" fixed="right">
            <template #default="{ row }">
              <el-button type="danger" :icon="Delete" circle size="small" @click="deleteCode(row)" />
            </template>
          </el-table-column>
        </el-table>
      </div>
    </section>

    <el-dialog v-model="codeDialogVisible" title="生成兑换码" width="520px">
      <el-form label-position="top">
        <el-form-item label="兑换码">
          <el-input v-model="codeForm.code" placeholder="请输入兑换码">
            <template #append>
              <el-button @click="codeForm.code = generateCode()">随机</el-button>
            </template>
          </el-input>
        </el-form-item>
        <el-form-item label="会员计划">
          <el-select v-model="codeForm.planName" style="width: 100%">
            <el-option v-for="plan in plans" :key="plan.id" :label="plan.name" :value="plan.name" />
          </el-select>
        </el-form-item>
        <el-form-item label="分配人">
          <el-input v-model="codeForm.assignedBy" placeholder="例如 admin" />
        </el-form-item>
        <el-form-item label="过期时间">
          <el-date-picker
            v-model="codeForm.expiresAt"
            type="date"
            value-format="YYYY-MM-DD"
            style="width: 100%"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="codeDialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="savingCode" @click="submitCode">保存</el-button>
      </template>
    </el-dialog>

    <section class="data-panel tool-panel">
      <div class="panel-header">
        <div>
          <h2 class="panel-title">工具管理</h2>
          <p class="panel-subtitle">配置首页工具卡片、访问权限与会员等级隔离</p>
        </div>
        <el-button type="primary" :icon="Plus" @click="openToolDialog">添加工具</el-button>
      </div>
      <div class="panel-body">
        <el-table :data="tools" style="width: 100%" row-key="id">
          <el-table-column prop="name" label="工具名称" min-width="130" />
          <el-table-column prop="categoryName" label="分类" min-width="100" />
          <el-table-column prop="requiredPlan" label="所需会员" min-width="110">
            <template #default="{ row }">
              <el-tag :type="planTagType(row.requiredPlan)">{{ row.requiredPlan }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="route" label="路由" min-width="130" />
          <el-table-column label="操作" width="160" fixed="right">
            <template #default="{ row }">
              <el-button type="primary" :icon="Edit" circle size="small" @click="editTool(row)" />
              <el-button type="danger" :icon="Delete" circle size="small" @click="deleteTool(row)" />
            </template>
          </el-table-column>
        </el-table>
      </div>
    </section>

    <el-dialog v-model="toolDialogVisible" :title="toolForm.id ? '编辑工具' : '添加工具'" width="600px">
      <el-form label-position="top">
        <el-form-item label="工具名称">
          <el-input v-model="toolForm.name" placeholder="例如 CC Switch 教程" />
        </el-form-item>
        <el-form-item label="分类">
          <el-select v-model="toolForm.categoryName" style="width: 100%">
            <el-option label="AI 工具" value="AI 工具" />
            <el-option label="DevOps 工具" value="DevOps 工具" />
            <el-option label="开发教程" value="开发教程" />
          </el-select>
        </el-form-item>
        <el-form-item label="描述">
          <el-input v-model="toolForm.description" type="textarea" :rows="2" placeholder="工具功能简介" />
        </el-form-item>
        <el-form-item label="图标名">
          <el-input v-model="toolForm.icon" placeholder="例如 Cpu / Tools / Reading" />
        </el-form-item>
        <el-form-item label="路由">
          <el-input v-model="toolForm.route" placeholder="例如 /tool/ccswitch" />
        </el-form-item>
        <el-form-item label="所需会员等级">
          <el-select v-model="toolForm.requiredPlan" style="width: 100%">
            <el-option v-for="plan in plans" :key="plan.id" :label="plan.name" :value="plan.name" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="toolDialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="savingTool" @click="submitTool">保存</el-button>
      </template>
    </el-dialog>
  </section>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Delete, Edit, Plus, Ticket } from '@element-plus/icons-vue'
import {
  adminApi,
  type LevelRow,
  type MemberPlan,
  type RedeemCodeRow,
  type ToolItemRow
} from '../../api/admin'

const plans = ref<MemberPlan[]>([])
const levels = ref<LevelRow[]>([])
const codes = ref<RedeemCodeRow[]>([])
const tools = ref<ToolItemRow[]>([])
const codeDialogVisible = ref(false)
const savingCode = ref(false)
const codeForm = ref({
  code: '',
  planName: '',
  assignedBy: 'admin',
  expiresAt: '2026-12-31'
})
const toolDialogVisible = ref(false)
const savingTool = ref(false)
const toolForm = ref<ToolItemRow>({
  id: 0,
  categoryName: '开发教程',
  name: '',
  description: '',
  icon: 'Reading',
  route: '',
  requiredPlan: '体验会员'
})

async function loadMembers() {
  const [planRows, levelRows, codeRows, toolRows] = await Promise.all([
    adminApi.plans(),
    adminApi.levels(),
    adminApi.codes(),
    adminApi.tools()
  ])
  plans.value = planRows
  levels.value = levelRows
  codes.value = codeRows
  tools.value = toolRows
}

function generateCode() {
  return `CODEX-${Math.random().toString(36).slice(2, 8).toUpperCase()}`
}

function openCodeDialog() {
  codeForm.value = {
    code: generateCode(),
    planName: plans.value[0]?.name ?? '体验会员',
    assignedBy: 'admin',
    expiresAt: '2026-12-31'
  }
  codeDialogVisible.value = true
}

async function submitCode() {
  if (!codeForm.value.code.trim() || !codeForm.value.planName || !codeForm.value.assignedBy.trim() || !codeForm.value.expiresAt) {
    ElMessage.warning('请填写完整兑换码信息')
    return
  }

  savingCode.value = true
  try {
    await adminApi.createCode({
      code: codeForm.value.code.trim(),
      planName: codeForm.value.planName,
      assignedBy: codeForm.value.assignedBy.trim(),
      expiresAt: codeForm.value.expiresAt
    })
    ElMessage.success('兑换码已生成')
    codeDialogVisible.value = false
    await loadMembers()
  } catch {
    ElMessage.error('生成失败，请确认后端服务已启动')
  } finally {
    savingCode.value = false
  }
}

async function deleteCode(row: RedeemCodeRow) {
  try {
    await ElMessageBox.confirm(`确定删除兑换码「${row.code}」吗？`, '确认删除', { confirmButtonText: '删除', cancelButtonText: '取消', type: 'warning' })
    await adminApi.deleteCode(row.id)
    ElMessage.success('兑换码已删除')
    await loadMembers()
  } catch { /* cancelled or error */ }
}

function planTagType(plan: string) {
  if (plan === '普通用户') return 'info'
  if (plan === '体验会员') return 'success'
  if (plan === '月度会员') return 'warning'
  if (plan === '年度会员' || plan === '永久会员') return 'danger'
  return 'info'
}

function openToolDialog() {
  toolForm.value = { id: 0, categoryName: '开发教程', name: '', description: '', icon: 'Reading', route: '', requiredPlan: '普通用户' }
  toolDialogVisible.value = true
}

function editTool(row: ToolItemRow) {
  toolForm.value = { ...row }
  toolDialogVisible.value = true
}

async function submitTool() {
  if (!toolForm.value.name.trim() || !toolForm.value.route.trim()) {
    ElMessage.warning('请填写工具名称和路由')
    return
  }
  savingTool.value = true
  try {
    if (toolForm.value.id) {
      await adminApi.updateTool(toolForm.value.id, toolForm.value)
      ElMessage.success('工具已更新')
    } else {
      await adminApi.createTool(toolForm.value)
      ElMessage.success('工具已添加')
    }
    toolDialogVisible.value = false
    await loadMembers()
  } catch {
    ElMessage.error('操作失败，请确认后端服务已启动')
  } finally {
    savingTool.value = false
  }
}

async function deleteTool(row: ToolItemRow) {
  try {
    await ElMessageBox.confirm(`确定删除「${row.name}」吗？`, '确认删除', { confirmButtonText: '删除', cancelButtonText: '取消', type: 'warning' })
    await adminApi.deleteTool(row.id)
    ElMessage.success('工具已删除')
    await loadMembers()
  } catch { /* cancelled or error */ }
}

onMounted(loadMembers)
</script>

<style scoped>
.member-grid {
  display: grid;
  grid-template-columns: minmax(320px, 0.8fr) minmax(0, 1.2fr);
  gap: 18px;
}

.plan-list {
  display: grid;
  gap: 14px;
}

.plan-card {
  display: flex;
  gap: 14px;
  align-items: center;
  justify-content: space-between;
  padding: 16px;
  border: 1px solid #e3e8f0;
  border-radius: 8px;
  background: #fbfcff;
}
.plan-actions { display: flex; align-items: center; gap: 10px; }

.plan-card h3 {
  margin: 0 0 8px;
  color: #172033;
}

.plan-card p {
  margin: 0;
  color: #6f7787;
  line-height: 1.6;
}

.plan-card strong {
  color: #1c7c84;
  white-space: nowrap;
}

.code-panel {
  margin-top: 18px;
}

.tool-panel {
  margin-top: 18px;
}

@media (max-width: 900px) {
  .member-grid {
    grid-template-columns: 1fr;
  }
}
</style>
