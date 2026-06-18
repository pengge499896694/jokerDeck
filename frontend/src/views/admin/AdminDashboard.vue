<template>
  <section>
    <div class="toolbar">
      <div>
        <h1 class="section-heading">运营概览</h1>
        <p class="muted">课程、会员、权限和兑换码的关键指标。</p>
      </div>
      <el-button type="primary" :icon="Refresh" @click="load">刷新</el-button>
    </div>

    <div class="metric-grid dashboard-metrics">
      <div class="metric-card" v-for="metric in metrics" :key="metric.label">
        <p class="metric-label">{{ metric.label }}</p>
        <p class="metric-value">{{ metric.value }}</p>
        <span class="metric-note">{{ metric.note }}</span>
      </div>
    </div>

    <div class="dashboard-grid">
      <section class="data-panel">
        <div class="panel-header">
          <div>
            <h2 class="panel-title">会员结构</h2>
            <p class="panel-subtitle">不同计划的学习用户分布</p>
          </div>
        </div>
        <div class="panel-body chart-list">
          <div v-for="item in planStats" :key="item.name" class="chart-row">
            <span>{{ item.name }}</span>
            <el-progress :percentage="item.percent" :stroke-width="10" />
          </div>
        </div>
      </section>

      <section class="data-panel">
        <div class="panel-header">
          <div>
            <h2 class="panel-title">近期动作</h2>
            <p class="panel-subtitle">后台运营建议</p>
          </div>
        </div>
        <div class="panel-body action-list">
          <div v-for="item in actions" :key="item.title" class="action-item">
            <el-icon><component :is="item.icon" /></el-icon>
            <div>
              <strong>{{ item.title }}</strong>
              <p>{{ item.text }}</p>
            </div>
          </div>
        </div>
      </section>
    </div>
  </section>
</template>

<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'
import { CircleCheck, Key, Refresh, Ticket, User } from '@element-plus/icons-vue'
import { adminApi, type MemberPlan, type RedeemCodeRow, type RoleRow, type UserRow } from '../../api/admin'

const users = ref<UserRow[]>([])
const roles = ref<RoleRow[]>([])
const plans = ref<MemberPlan[]>([])
const codes = ref<RedeemCodeRow[]>([])

async function load() {
  const [userRows, roleRows, planRows, codeRows] = await Promise.all([
    adminApi.users(),
    adminApi.roles(),
    adminApi.plans(),
    adminApi.codes()
  ])
  users.value = userRows
  roles.value = roleRows
  plans.value = planRows
  codes.value = codeRows
}

const metrics = computed(() => [
  { label: '注册用户', value: users.value.length, note: '含管理员与学员' },
  { label: '角色数量', value: roles.value.length, note: 'RBAC 已配置' },
  { label: '会员计划', value: plans.value.length, note: '可用于兑换码' },
  { label: '兑换码', value: codes.value.length, note: '支持分配和核销' }
])

const planStats = computed(() => {
  const total = users.value.length
  if (total === 0) return []
  const counts: Record<string, number> = {}
  for (const u of users.value) {
    const plan = u.memberPlan || '未开通'
    counts[plan] = (counts[plan] || 0) + 1
  }
  return Object.entries(counts).map(([name, count]) => ({
    name,
    percent: Math.round((count / total) * 100)
  }))
})

const actions = [
  { title: '检查超级管理员', text: '确认 admin 账号保留全部权限。', icon: Key },
  { title: '补充会员兑换码', text: '为课程管理员分配年度码。', icon: Ticket },
  { title: '跟进新用户学习', text: '体验会员可引导进入基础路径。', icon: User },
  { title: '复盘课程完成率', text: '优先优化进阶项目交付模块。', icon: CircleCheck }
]

onMounted(load)
</script>

<style scoped>
.dashboard-metrics {
  margin-bottom: 18px;
}

.metric-note {
  display: block;
  margin-top: 14px;
  color: #738094;
  font-size: 13px;
}

.dashboard-grid {
  display: grid;
  grid-template-columns: minmax(0, 1.15fr) minmax(340px, 0.85fr);
  gap: 18px;
}

.chart-list {
  display: grid;
  gap: 20px;
}

.chart-row {
  display: grid;
  grid-template-columns: 96px 1fr;
  gap: 16px;
  align-items: center;
}

.action-list {
  display: grid;
  gap: 14px;
}

.action-item {
  display: grid;
  grid-template-columns: 38px 1fr;
  gap: 12px;
  align-items: start;
}

.action-item .el-icon {
  display: grid;
  width: 38px;
  height: 38px;
  place-items: center;
  border-radius: 8px;
  background: #eaf6f1;
  color: #177e62;
}

.action-item strong {
  color: #172033;
}

.action-item p {
  margin: 5px 0 0;
  color: #70798a;
}

@media (max-width: 900px) {
  .dashboard-grid {
    grid-template-columns: 1fr;
  }
}
</style>
