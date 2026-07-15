<template>
  <section>
    <div class="toolbar">
      <div>
        <h1 class="section-heading">公告推送</h1>
        <p class="muted">发布羊毛福利、配置文档等公告，前台可免费查看；点击「推送」可向全部或指定订阅者群发通知。</p>
      </div>
      <el-button v-if="activeTab !== 'editor'" type="primary" :icon="Plus" @click="openCreate">发布公告</el-button>
    </div>

    <el-tabs v-model="activeTab">
      <el-tab-pane label="公告管理" name="announcements">
        <section v-if="pushTasks.length" class="data-panel push-log-panel">
          <div class="panel-header push-log-head">
            <div>
              <strong>推送日志</strong>
              <span class="muted">发送后可关闭弹窗，结果会在这里更新。</span>
            </div>
            <el-button size="small" text @click="pushTasks = []">清空</el-button>
          </div>
          <div class="push-task-list">
            <div v-for="task in pushTasks" :key="task.id" class="push-task" :class="task.status">
              <span class="push-task-dot" />
              <div class="push-task-main">
                <strong>{{ task.title }}</strong>
                <span>{{ task.target }}</span>
                <small>{{ task.startedAt }} · {{ task.detail }}</small>
              </div>
              <el-tag size="small" :type="task.status === 'success' ? 'success' : (task.status === 'error' ? 'danger' : 'warning')">
                {{ task.status === 'success' ? '成功' : (task.status === 'error' ? '失败' : '发送中') }}
              </el-tag>
            </div>
          </div>
        </section>
        <section class="data-panel">
          <div class="panel-header ann-toolbar">
            <div class="ann-filters">
              <el-radio-group v-model="statusFilter" size="small">
                <el-radio-button v-for="opt in statusFilterOptions" :key="opt.value" :value="opt.value">
                  {{ opt.label }} ({{ statusCount(opt.value) }})
                </el-radio-button>
              </el-radio-group>
              <el-input
                v-model="keyword"
                size="small"
                clearable
                placeholder="搜索标题 / 分类"
                :prefix-icon="Search"
                style="width: 220px"
              />
            </div>
            <div class="ann-batch-actions">
              <el-button size="small" plain @click="selectAllValid">一键选中有效 ({{ validCount }})</el-button>
              <el-button
                type="warning"
                size="small"
                plain
                :disabled="!selectedRows.length"
                @click="openBatchPush"
              >
                批量推送{{ selectedRows.length ? ` (${selectedRows.length})` : '' }}
              </el-button>
              <el-button
                type="danger"
                size="small"
                plain
                :icon="Delete"
                :disabled="!selectedRows.length"
                :loading="batchDeleting"
                @click="batchRemove"
              >
                批量删除{{ selectedRows.length ? ` (${selectedRows.length})` : '' }}
              </el-button>
            </div>
          </div>
          <div class="panel-body">
            <el-table ref="annTableRef" :data="filteredAnnouncements" style="width: 100%" v-loading="loading" @selection-change="onSelectionChange">
              <el-table-column type="selection" width="46" />
              <el-table-column prop="title" label="标题" min-width="200" show-overflow-tooltip />
              <el-table-column prop="category" label="分类" width="130" />
              <el-table-column label="状态" width="110">
                <template #default="{ row }">
                  <el-tag :type="statusType(row.status)" size="small">{{ row.status }}</el-tag>
                </template>
              </el-table-column>
              <el-table-column label="置顶" width="90">
                <template #default="{ row }">
                  <el-tag v-if="row.pinned" size="small" type="danger" effect="plain">置顶</el-tag>
                  <span v-else class="muted">否</span>
                </template>
              </el-table-column>
              <el-table-column prop="expiresAt" label="失效时间" width="150">
                <template #default="{ row }">{{ row.expiresAt || '长期有效' }}</template>
              </el-table-column>
              <el-table-column prop="createdAt" label="发布时间" width="150" />
              <el-table-column label="推送记录" width="180">
                <template #default="{ row }">
                  <template v-if="row.pushCount > 0">
                    <div class="push-log">
                      <el-tag size="small" type="warning" effect="plain">已推送 {{ row.pushCount }} 次</el-tag>
                      <span class="push-log-meta">最近 {{ row.lastPushAt }} · {{ row.lastPushRecipients }} 人</span>
                    </div>
                  </template>
                  <span v-else class="muted">未推送</span>
                </template>
              </el-table-column>
              <el-table-column label="操作" width="280" fixed="right">
                <template #default="{ row }">
                  <el-button size="small" text type="primary" @click="openEdit(row)">编辑</el-button>
                  <el-button size="small" text type="warning" @click="openPush(row)">推送</el-button>
                  <el-button size="small" text :type="row.pinned ? 'info' : 'danger'" @click="togglePinned(row)">
                    {{ row.pinned ? '取消置顶' : '置顶' }}
                  </el-button>
                  <el-button size="small" text @click="toggleStatus(row)">
                    {{ row.status === '有效' ? '设为失效' : '设为有效' }}
                  </el-button>
                  <el-button size="small" text type="danger" @click="remove(row)">删除</el-button>
                </template>
              </el-table-column>
            </el-table>
          </div>
        </section>
      </el-tab-pane>

      <el-tab-pane v-if="activeTab === 'editor'" :label="editing ? '编辑公告' : '发布公告'" name="editor">
        <section class="data-panel">
          <el-form label-position="top" class="panel-body editor-panel">
            <el-form-item label="标题">
              <el-input v-model="form.title" size="large" placeholder="如：某某镜像站羊毛福利上线" />
            </el-form-item>
            <div class="editor-grid">
              <el-form-item label="分类">
                <el-select v-model="form.category" style="width: 100%">
                  <el-option v-for="c in categoryOptions" :key="c" :label="c" :value="c" />
                </el-select>
              </el-form-item>
              <el-form-item label="状态">
                <el-select v-model="form.status" style="width: 100%">
                  <el-option label="有效" value="有效" />
                  <el-option label="草稿" value="草稿" />
                  <el-option label="已失效" value="已失效" />
                </el-select>
              </el-form-item>
              <el-form-item label="前台弹窗">
                <el-switch v-model="form.pinned" active-text="置顶提醒" inactive-text="普通公告" />
              </el-form-item>
              <el-form-item label="自动失效时间（可选，到点自动置为失效）">
                <el-date-picker
                  v-model="form.expiresAt"
                  type="datetime"
                  placeholder="留空则长期有效"
                  format="YYYY-MM-DD HH:mm"
                  value-format="YYYY-MM-DD HH:mm:ss"
                  style="width: 100%"
                />
              </el-form-item>
            </div>
            <el-form-item label="正文（支持富文本、图片）" class="editor-body-item">
              <RichEditor v-model="form.content" placeholder="填写公告正文，可加粗、插图、贴链接…" />
            </el-form-item>
            <div class="editor-actions">
              <label v-if="!editing" class="push-toggle">
                <el-switch v-model="pushEmailOnPublish" />
                <span class="push-toggle-text">发布时同时邮件推送给订阅者</span>
              </label>
              <div class="editor-actions-btns">
                <el-button @click="cancelEdit">取消</el-button>
                <el-button :loading="draftSaving" @click="saveDraft">暂存草稿</el-button>
                <el-button type="primary" :loading="saving" @click="submit">
                  {{ editing ? '保存' : (pushEmailOnPublish ? '发布并推送' : '仅发布') }}
                </el-button>
              </div>
            </div>
          </el-form>
        </section>
      </el-tab-pane>

      <el-tab-pane label="邮件设置" name="mail">
        <section class="data-panel">
          <div class="panel-body mail-panel">
            <el-alert
              type="info"
              :closable="false"
              show-icon
              style="margin-bottom: 20px"
            >
              <template #title>
                填写发件邮箱和授权码后开启推送。QQ/163 邮箱用的是「授权码」不是登录密码 —— 在邮箱设置里开启 SMTP 服务即可获取。保存后可先发测试邮件验证。
              </template>
            </el-alert>
            <el-form label-position="top" style="max-width: 520px">
              <el-form-item label="开启邮件推送">
                <el-switch v-model="mail.enabled" />
                <span class="mail-hint">关闭时验证码会打印到后端日志，不真正发邮件</span>
              </el-form-item>
              <div class="form-row">
                <el-form-item label="SMTP 服务器" style="flex: 2">
                  <el-input v-model="mail.host" placeholder="如 smtp.qq.com / smtp.163.com" />
                </el-form-item>
                <el-form-item label="端口" style="flex: 1">
                  <el-input v-model.number="mail.port" placeholder="465" />
                </el-form-item>
              </div>
              <el-form-item label="使用 SSL">
                <el-switch v-model="mail.sslEnable" />
                <span class="mail-hint">465 端口用 SSL；587 端口关闭 SSL（走 STARTTLS）</span>
              </el-form-item>
              <el-form-item label="发件邮箱">
                <el-input v-model="mail.username" placeholder="你的邮箱@qq.com" />
              </el-form-item>
              <el-form-item label="授权码 / 密码">
                <el-input v-model="mail.password" type="password" show-password placeholder="留空则不修改已保存的授权码" />
              </el-form-item>
              <el-form-item label="发件人显示名">
                <el-input v-model="mail.fromName" placeholder="JokerDeck" />
              </el-form-item>
              <div class="mail-actions">
                <el-button type="primary" :loading="savingMail" @click="saveMail">保存设置</el-button>
                <el-input v-model="testEmail" placeholder="测试收件邮箱" style="width: 220px" />
                <el-button :loading="testingMail" @click="sendTest">发送测试邮件</el-button>
              </div>
              <p v-if="mail.updatedAt" class="mail-hint" style="margin-top: 12px">最后更新：{{ mail.updatedAt }}</p>
            </el-form>
          </div>
        </section>
      </el-tab-pane>

      <el-tab-pane :label="`订阅者 (${subscribers.length})`" name="subscribers">
        <section class="data-panel">
          <div class="panel-header sub-toolbar">
            <div class="ann-filters">
              <el-radio-group v-model="subStatusFilter" size="small">
                <el-radio-button v-for="opt in subStatusFilterOptions" :key="opt.value" :value="opt.value">
                  {{ opt.label }} ({{ subStatusCount(opt.value) }})
                </el-radio-button>
              </el-radio-group>
              <el-input
                v-model="subKeyword"
                size="small"
                clearable
                placeholder="搜索邮箱 / 备注"
                :prefix-icon="Search"
                style="width: 220px"
              />
            </div>
            <div class="ann-batch-actions">
              <el-button size="small" plain :icon="Plus" @click="openGroupCreate">新增分组</el-button>
              <el-button type="primary" size="small" :icon="Plus" @click="openAddSub">添加订阅者</el-button>
            </div>
          </div>
          <div class="panel-body">
            <div class="group-board" v-loading="loadingGroups">
              <div class="group-board-head">
                <div>
                  <strong>订阅者分组</strong>
                  <span class="muted">拖动邮箱到分组卡片，或点「编辑成员」精细调整。</span>
                </div>
                <span class="muted">{{ groups.length }} 个分组</span>
              </div>
              <div v-if="groups.length" class="group-list">
                <article
                  v-for="group in groups"
                  :key="group.id"
                  class="group-card"
                  :class="{ over: dragOverGroupId === group.id }"
                  @dragover.prevent
                  @dragenter.prevent="dragOverGroupId = group.id"
                  @dragleave="dragOverGroupId = null"
                  @drop="dropSubscriberToGroup(group)"
                >
                  <div class="group-card-head">
                    <div>
                      <strong>{{ group.name }}</strong>
                      <span>{{ group.memberCount }} 人</span>
                    </div>
                    <div class="group-card-actions">
                      <el-button size="small" text type="primary" @click="openGroupEdit(group)">编辑成员</el-button>
                      <el-button size="small" text @click="renameGroup(group)">重命名</el-button>
                      <el-button size="small" text type="danger" @click="removeGroup(group)">删除</el-button>
                    </div>
                  </div>
                  <div v-if="groupMembers(group).length" class="group-members">
                    <span v-for="sub in groupMembers(group)" :key="sub.id" class="member-chip">
                      {{ sub.remark || sub.email }}
                      <button type="button" title="移出分组" @click="removeMemberFromGroup(group, sub.id)">×</button>
                    </span>
                  </div>
                  <div v-else class="group-empty">把订阅者邮箱拖到这里</div>
                </article>
              </div>
              <div v-else class="group-empty-board">
                暂无分组，先点右上角「新增分组」。
              </div>
            </div>
            <el-table :data="filteredSubscribers" style="width: 100%" v-loading="loadingSubs">
              <el-table-column label="邮箱" min-width="220">
                <template #default="{ row }">
                  <div
                    class="sub-email-drag"
                    draggable="true"
                    @dragstart="startDragSubscriber(row, $event)"
                    @dragend="clearDragSubscriber"
                  >
                    <span class="drag-handle">⋮⋮</span>
                    <span>{{ row.email }}</span>
                  </div>
                </template>
              </el-table-column>
              <el-table-column label="备注" min-width="160">
                <template #default="{ row }">
                  <el-input
                    v-model="row.remark"
                    size="small"
                    placeholder="点此备注名称"
                    @blur="saveRemark(row)"
                    @keyup.enter="saveRemark(row)"
                  />
                </template>
              </el-table-column>
              <el-table-column label="状态" width="120">
                <template #default="{ row }">
                  <el-tag :type="subStatusType(row.status)" size="small">{{ row.status }}</el-tag>
                </template>
              </el-table-column>
              <el-table-column label="可接收推送" width="110">
                <template #default="{ row }">
                  <span :class="row.status === '已订阅' ? 'recv-yes' : 'recv-no'">
                    {{ row.status === '已订阅' ? '是' : '否' }}
                  </span>
                </template>
              </el-table-column>
              <el-table-column prop="createdAt" label="订阅时间" width="170" />
              <el-table-column label="操作" width="260" fixed="right">
                <template #default="{ row }">
                  <el-button v-if="row.status !== '已订阅'" size="small" text type="success" @click="setSubStatus(row, '已订阅')">
                    {{ row.status === '已拉黑' ? '解除拉黑' : '恢复接收' }}
                  </el-button>
                  <el-button v-if="row.status === '已订阅'" size="small" text type="warning" @click="setSubStatus(row, '已退订')">停止推送</el-button>
                  <el-button v-if="row.status !== '已拉黑'" size="small" text type="danger" @click="blockSub(row)">拉黑</el-button>
                  <el-button size="small" text type="danger" @click="removeSub(row)">删除</el-button>
                </template>
              </el-table-column>
            </el-table>
          </div>
        </section>
      </el-tab-pane>
    </el-tabs>

    <el-dialog v-model="addSubVisible" title="添加订阅者" width="440px">
      <el-form label-position="top">
        <el-form-item label="邮箱地址">
          <el-input v-model="newSubEmail" placeholder="如 someone@qq.com" @keyup.enter="submitAddSub" />
        </el-form-item>
        <p class="muted" style="margin: 0; font-size: 12px">支持 126 / 163 / qq / foxmail / gmail / outlook / hotmail 邮箱。</p>
      </el-form>
      <template #footer>
        <el-button @click="addSubVisible = false">取消</el-button>
        <el-button type="primary" :loading="addingSub" @click="submitAddSub">确认添加</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="groupDialogVisible" :title="editingGroupId ? '编辑分组成员' : '新增分组'" width="560px">
      <el-form label-position="top">
        <el-form-item label="分组名称">
          <el-input v-model="groupFormName" placeholder="如：内测用户 / 年费会员 / 朋友" @keyup.enter="submitGroup" />
        </el-form-item>
        <el-form-item label="分组成员">
          <div class="group-member-picker">
            <div v-if="!subscribers.length" class="muted">当前还没有订阅者。</div>
            <el-checkbox-group v-else v-model="groupFormMemberIds">
              <el-checkbox v-for="s in subscribers" :key="s.id" :value="s.id" class="push-item">
                {{ s.email }}<span v-if="s.remark" class="muted"> · {{ s.remark }}</span>
              </el-checkbox>
            </el-checkbox-group>
          </div>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="groupDialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="savingGroup" @click="submitGroup">保存分组</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="pushVisible" title="推送公告" width="500px">
      <p class="muted" style="margin-top:0">
        推送「<strong>{{ pushRow?.title }}</strong>」到订阅者邮箱。
      </p>
      <el-radio-group v-model="pushMode" style="margin-bottom: 14px">
        <el-radio value="all">全部已订阅 ({{ activeSubscribers.length }})</el-radio>
        <el-radio value="group">指定分组</el-radio>
        <el-radio value="pick">指定订阅者</el-radio>
      </el-radio-group>
      <div v-if="pushMode === 'group'" class="push-picker">
        <div v-if="!groups.length" class="muted">还没有创建分组，可到订阅者页新建。</div>
        <el-checkbox-group v-else v-model="pushGroupIds">
          <el-checkbox v-for="g in groups" :key="g.id" :value="g.id" class="push-item">
            {{ g.name }} ({{ g.memberCount }} 人)
          </el-checkbox>
        </el-checkbox-group>
      </div>
      <div v-else-if="pushMode === 'pick'" class="push-picker">
        <div v-if="!activeSubscribers.length" class="muted">当前没有可推送的已订阅邮箱。</div>
        <el-checkbox-group v-else v-model="pushTargets">
          <el-checkbox v-for="s in activeSubscribers" :key="s.id" :value="s.email" class="push-item">
            {{ s.email }}
          </el-checkbox>
        </el-checkbox-group>
      </div>
      <template #footer>
        <el-button @click="pushVisible = false">取消</el-button>
        <el-button
          type="warning"
          :loading="pushing"
          :disabled="(pushMode === 'pick' && !pushTargets.length) || (pushMode === 'group' && !pushGroupIds.length)"
          @click="confirmPush"
        >
          确认推送
        </el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="batchPushVisible" title="批量推送公告" width="520px">
      <p class="muted" style="margin-top:0">
        将把选中的 <strong>{{ selectedRows.length }}</strong> 条公告分别推送给下列收件人（每条各发一封，收件人自动去重）。
      </p>
      <el-radio-group v-model="batchPushMode" style="margin-bottom: 14px">
        <el-radio value="all">全部已订阅 ({{ activeSubscribers.length }})</el-radio>
        <el-radio value="group">指定分组</el-radio>
        <el-radio value="pick">指定订阅者</el-radio>
      </el-radio-group>
      <div v-if="batchPushMode === 'group'" class="push-picker">
        <div v-if="!groups.length" class="muted">还没有创建分组，可到订阅者分组里新建。</div>
        <el-checkbox-group v-else v-model="batchPushGroupIds">
          <el-checkbox v-for="g in groups" :key="g.id" :value="g.id" class="push-item">
            {{ g.name }} ({{ g.memberCount }} 人)
          </el-checkbox>
        </el-checkbox-group>
      </div>
      <div v-else-if="batchPushMode === 'pick'" class="push-picker">
        <div v-if="!activeSubscribers.length" class="muted">当前没有可推送的已订阅邮箱。</div>
        <el-checkbox-group v-else v-model="batchPushTargets">
          <el-checkbox v-for="s in activeSubscribers" :key="s.id" :value="s.email" class="push-item">
            {{ s.email }}<span v-if="s.remark" class="muted"> · {{ s.remark }}</span>
          </el-checkbox>
        </el-checkbox-group>
      </div>
      <template #footer>
        <el-button @click="batchPushVisible = false">取消</el-button>
        <el-button
          type="warning"
          :loading="batchPushing"
          :disabled="(batchPushMode === 'pick' && !batchPushTargets.length) || (batchPushMode === 'group' && !batchPushGroupIds.length)"
          @click="confirmBatchPush"
        >
          确认推送{{ selectedRows.length ? ` (${selectedRows.length} 条)` : '' }}
        </el-button>
      </template>
    </el-dialog>
  </section>
</template>

<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus, Delete, Search } from '@element-plus/icons-vue'
import { adminApi, type AnnouncementRow, type SubscriberRow, type SaveAnnouncementRequest, type MailSettingRow, type SubscriberGroupRow } from '../../api/admin'
import { getAuthUser } from '../../api/auth'
import RichEditor from '../../components/RichEditor.vue'

const categoryOptions = ['羊毛福利', '配置文档', '公告', '教程更新', '失效提醒']

const activeTab = ref('announcements')
const announcements = ref<AnnouncementRow[]>([])
const subscribers = ref<SubscriberRow[]>([])
const loading = ref(false)
const loadingSubs = ref(false)

// 公告按状态分组筛选 + 关键词查询（全量已在前端，纯客户端过滤）
const statusFilter = ref('all')
const keyword = ref('')
const statusFilterOptions = [
  { label: '全部', value: 'all' },
  { label: '有效', value: '有效' },
  { label: '草稿', value: '草稿' },
  { label: '已失效', value: '已失效' }
]
function statusCount(value: string) {
  if (value === 'all') return announcements.value.length
  return announcements.value.filter(a => a.status === value).length
}
const filteredAnnouncements = computed(() => {
  const kw = keyword.value.trim().toLowerCase()
  return announcements.value.filter(a => {
    if (statusFilter.value !== 'all' && a.status !== statusFilter.value) return false
    if (kw) {
      const hay = `${a.title || ''} ${a.category || ''}`.toLowerCase()
      if (!hay.includes(kw)) return false
    }
    return true
  })
})

const editing = ref(false)
const saving = ref(false)
const draftSaving = ref(false)
const editId = ref<number | null>(null)
// 发布时是否同时邮件推送，默认关闭（单纯发公告不打扰订阅者）
const pushEmailOnPublish = ref(false)
const form = ref<SaveAnnouncementRequest>({
  title: '', category: '羊毛福利', content: '', status: '有效', pinned: false, expiresAt: null, createdBy: ''
})

// 推送目标选择
const pushVisible = ref(false)
const pushing = ref(false)
const pushRow = ref<AnnouncementRow | null>(null)
const pushMode = ref<'all' | 'group' | 'pick'>('all')
const pushTargets = ref<string[]>([])
const pushGroupIds = ref<number[]>([])
const activeSubscribers = computed(() => subscribers.value.filter(s => s.status === '已订阅'))

type PushTask = {
  id: number
  title: string
  target: string
  status: 'pending' | 'success' | 'error'
  startedAt: string
  detail: string
}
const pushTasks = ref<PushTask[]>([])
let pushTaskSeq = 1

function nowText() {
  return new Date().toLocaleTimeString('zh-CN', { hour12: false })
}

function addPushTask(title: string, target: string) {
  const task: PushTask = {
    id: pushTaskSeq++,
    title,
    target,
    status: 'pending',
    startedAt: nowText(),
    detail: '请求已提交，等待服务器返回结果'
  }
  pushTasks.value.unshift(task)
  return task
}

function targetLabel(mode: 'all' | 'group' | 'pick', emails: string[], groupIds: number[]) {
  if (mode === 'pick') return `指定订阅者 ${emails.length} 人`
  if (mode === 'group') {
    const names = groups.value.filter(g => groupIds.includes(g.id)).map(g => g.name)
    return names.length ? `指定分组：${names.join('、')}` : `指定分组 ${groupIds.length} 个`
  }
  return `全部已订阅 ${activeSubscribers.value.length} 人`
}

// 订阅者按状态分组筛选 + 关键词查询（纯客户端过滤）
const subStatusFilter = ref('all')
const subKeyword = ref('')
const subStatusFilterOptions = [
  { label: '全部', value: 'all' },
  { label: '已订阅', value: '已订阅' },
  { label: '已退订', value: '已退订' },
  { label: '已拉黑', value: '已拉黑' }
]
function subStatusCount(value: string) {
  if (value === 'all') return subscribers.value.length
  return subscribers.value.filter(s => s.status === value).length
}
const filteredSubscribers = computed(() => {
  const kw = subKeyword.value.trim().toLowerCase()
  return subscribers.value.filter(s => {
    if (subStatusFilter.value !== 'all' && s.status !== subStatusFilter.value) return false
    if (kw) {
      const hay = `${s.email || ''} ${s.remark || ''}`.toLowerCase()
      if (!hay.includes(kw)) return false
    }
    return true
  })
})

// 订阅者分组：拖拽落组 + 弹窗精细编辑
const loadingGroups = ref(false)
const savingGroup = ref(false)
const groupDialogVisible = ref(false)
const editingGroupId = ref<number | null>(null)
const groupFormName = ref('')
const groupFormMemberIds = ref<number[]>([])
const draggingSubscriberId = ref<number | null>(null)
const dragOverGroupId = ref<number | null>(null)

function groupMembers(group: SubscriberGroupRow) {
  const ids = new Set(group.memberIds || [])
  return subscribers.value.filter(s => ids.has(s.id))
}

function openGroupCreate() {
  editingGroupId.value = null
  groupFormName.value = ''
  groupFormMemberIds.value = []
  groupDialogVisible.value = true
}

function openGroupEdit(group: SubscriberGroupRow) {
  editingGroupId.value = group.id
  groupFormName.value = group.name
  groupFormMemberIds.value = [...(group.memberIds || [])]
  groupDialogVisible.value = true
}

async function submitGroup() {
  const name = groupFormName.value.trim()
  if (!name) {
    ElMessage.warning('请填写分组名称')
    return
  }
  savingGroup.value = true
  try {
    let id = editingGroupId.value
    if (id) {
      await adminApi.renameGroup(id, name)
    } else {
      const res = await adminApi.createGroup(name)
      id = Number(res.data?.data?.id)
    }
    if (id) await adminApi.setGroupMembers(id, groupFormMemberIds.value)
    ElMessage.success(editingGroupId.value ? '分组已保存' : '分组已创建')
    groupDialogVisible.value = false
    await loadGroups()
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || '保存分组失败')
  } finally {
    savingGroup.value = false
  }
}

async function renameGroup(group: SubscriberGroupRow) {
  try {
    const { value } = await ElMessageBox.prompt('请输入新的分组名称', '重命名分组', {
      inputValue: group.name,
      confirmButtonText: '保存',
      cancelButtonText: '取消',
      inputValidator: v => !!String(v || '').trim() || '分组名称不能为空'
    })
    await adminApi.renameGroup(group.id, String(value).trim())
    ElMessage.success('已重命名')
    await loadGroups()
  } catch (e: any) {
    if (e !== 'cancel' && e !== 'close') ElMessage.error(e?.response?.data?.message || '重命名失败')
  }
}

async function removeGroup(group: SubscriberGroupRow) {
  try {
    await ElMessageBox.confirm(`确定删除分组「${group.name}」？成员不会被删除。`, '确认删除', { type: 'warning' })
  } catch { return }
  try {
    await adminApi.deleteGroup(group.id)
    ElMessage.success('分组已删除')
    await loadGroups()
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || '删除分组失败')
  }
}

function startDragSubscriber(row: SubscriberRow, event: DragEvent) {
  draggingSubscriberId.value = row.id
  event.dataTransfer?.setData('text/plain', String(row.id))
  if (event.dataTransfer) event.dataTransfer.effectAllowed = 'copy'
}

function clearDragSubscriber() {
  draggingSubscriberId.value = null
  dragOverGroupId.value = null
}

async function dropSubscriberToGroup(group: SubscriberGroupRow) {
  const subscriberId = draggingSubscriberId.value
  clearDragSubscriber()
  if (!subscriberId) return
  if ((group.memberIds || []).includes(subscriberId)) {
    ElMessage.info('该订阅者已在这个分组里')
    return
  }
  try {
    await adminApi.setGroupMembers(group.id, [...(group.memberIds || []), subscriberId])
    ElMessage.success('已加入分组')
    await loadGroups()
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || '加入分组失败')
  }
}

async function removeMemberFromGroup(group: SubscriberGroupRow, subscriberId: number) {
  try {
    await adminApi.setGroupMembers(group.id, (group.memberIds || []).filter(id => id !== subscriberId))
    ElMessage.success('已移出分组')
    await loadGroups()
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || '移出失败')
  }
}

// 邮件设置
const mail = ref<MailSettingRow>({
  id: 1, enabled: false, host: 'smtp.qq.com', port: 465,
  username: '', password: '', sslEnable: true, fromName: 'JokerDeck', updatedAt: ''
})
const savingMail = ref(false)
const testingMail = ref(false)
const testEmail = ref('')

function statusType(status: string) {
  if (status === '有效') return 'success'
  if (status === '草稿') return 'warning'
  return 'info'
}

function subStatusType(status: string) {
  if (status === '已订阅') return 'success'
  if (status === '已拉黑') return 'danger'
  return 'info'
}

async function loadMail() {
  try {
    const res = await adminApi.mailSettings()
    if (res.data?.data) mail.value = res.data.data
  } catch { /* 忽略 */ }
}

async function saveMail() {
  savingMail.value = true
  try {
    const res = await adminApi.saveMailSettings({
      enabled: mail.value.enabled,
      host: mail.value.host,
      port: Number(mail.value.port) || 465,
      username: mail.value.username,
      password: mail.value.password,
      sslEnable: mail.value.sslEnable,
      fromName: mail.value.fromName
    })
    if (res.data?.data) mail.value = res.data.data
    ElMessage.success('已保存邮件设置')
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || '保存失败')
  } finally {
    savingMail.value = false
  }
}

async function sendTest() {
  if (!testEmail.value.trim()) {
    ElMessage.warning('请填写测试收件邮箱')
    return
  }
  testingMail.value = true
  try {
    await adminApi.testMail(testEmail.value.trim())
    ElMessage.success('测试邮件已发送，请查收')
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || '发送失败')
  } finally {
    testingMail.value = false
  }
}

async function loadAnnouncements() {
  loading.value = true
  try {
    const rows = await adminApi.announcements()
    // requestOrMock 在请求失败时返回空数组；仅在真拿到数据或本地本来就为空时才覆盖，
    // 避免一次网络抖动把整张列表清空，造成“删除后列表变空”的错觉
    if (rows.length || !announcements.value.length) {
      announcements.value = rows
    }
  } finally {
    loading.value = false
  }
}

async function loadSubscribers() {
  loadingSubs.value = true
  try {
    const rows = await adminApi.subscribers()
    // 加载失败时 requestOrMock 会返回空数组；此时若已有数据则保留，避免"首次进入只剩空/少量"的错觉
    if (rows.length || !subscribers.value.length) {
      subscribers.value = rows
    }
  } finally {
    loadingSubs.value = false
  }
}

function openCreate() {
  editing.value = false
  editId.value = null
  pushEmailOnPublish.value = false
  form.value = { title: '', category: '羊毛福利', content: '', status: '有效', pinned: false, expiresAt: null, createdBy: getAuthUser()?.username || 'admin' }
  activeTab.value = 'editor'
}

async function openEdit(row: AnnouncementRow) {
  editing.value = true
  editId.value = row.id
  // 列表不再返回正文大字段，编辑时按 id 拉取完整内容
  let content = row.content || ''
  try {
    const res = await adminApi.getAnnouncement(row.id)
    if (res.data?.data?.content != null) content = res.data.data.content
  } catch { /* 拉取失败则用列表里的空正文，仍可编辑其他字段 */ }
  form.value = {
    title: row.title,
    category: row.category,
    content,
    status: row.status,
    pinned: !!row.pinned,
    expiresAt: row.expiresAt,
    createdBy: row.createdBy || getAuthUser()?.username || 'admin'
  }
  activeTab.value = 'editor'
}

function cancelEdit() {
  activeTab.value = 'announcements'
}

function stripHtml(html: string) {
  const tmp = document.createElement('div')
  tmp.innerHTML = html
  return (tmp.textContent || tmp.innerText || '').trim()
}

// mode='publish' 发布(有效，新建时推送)；mode='draft' 暂存(草稿，不推送、前台不显示)
async function save(mode: 'publish' | 'draft') {
  if (!form.value.title.trim() || !stripHtml(form.value.content)) {
    ElMessage.warning('请填写标题和正文')
    return
  }
  const isDraft = mode === 'draft'
  // 暂存固定存草稿；发布时若当前是草稿则转为有效，否则沿用表单状态
  const status = isDraft ? '草稿' : (form.value.status === '草稿' ? '有效' : form.value.status)
  // 仅新建+发布(有效)+勾选了开关时才带 pushEmail=true；暂存/编辑一律不推
  const willPush = !isDraft && !editing.value && status === '有效' && pushEmailOnPublish.value
  const payload = { ...form.value, status, pushEmail: willPush }
  const task = willPush ? addPushTask(form.value.title.trim(), targetLabel('all', [], [])) : null
  if (isDraft) { draftSaving.value = true } else { saving.value = true }
  try {
    if (editing.value && editId.value != null) {
      await adminApi.updateAnnouncement(editId.value, payload)
      ElMessage.success(isDraft ? '已暂存为草稿' : '已保存')
    } else {
      const res = await adminApi.createAnnouncement(payload)
      ElMessage.success(isDraft ? '已暂存为草稿，可稍后编辑发布'
        : (status === '有效' ? (willPush ? '已发布，推送结果见日志' : '已发布（未推送邮件）') : '已保存'))
      if (task) {
        const count = res.data?.data?.lastPushRecipients ?? 0
        task.status = 'success'
        task.detail = count > 0 ? `后台已记录推送给 ${count} 位订阅者` : '公告已发布；邮件服务未开启或暂无可推送邮箱'
      }
    }
    activeTab.value = 'announcements'
    await loadAnnouncements()
  } catch (e: any) {
    if (task) {
      task.status = 'error'
      task.detail = e?.response?.data?.message || '发布或推送失败'
    }
    ElMessage.error(e?.response?.data?.message || '操作失败')
  } finally {
    saving.value = false
    draftSaving.value = false
  }
}

function submit() { save('publish') }
function saveDraft() { save('draft') }

function openPush(row: AnnouncementRow) {
  pushRow.value = row
  pushMode.value = 'all'
  pushTargets.value = []
  pushGroupIds.value = []
  pushVisible.value = true
}

async function confirmPush() {
  if (!pushRow.value) return
  const row = pushRow.value
  const mode = pushMode.value
  const emails = mode === 'pick' ? [...pushTargets.value] : []
  const groupIds = mode === 'group' ? [...pushGroupIds.value] : []
  const task = addPushTask(row.title, targetLabel(mode, emails, groupIds))
  pushVisible.value = false
  activeTab.value = 'announcements'
  pushing.value = false
  try {
    const res = await adminApi.pushAnnouncement(row.id, {
      emails: mode === 'pick' ? emails : undefined,
      groupIds: mode === 'group' ? groupIds : undefined
    })
    const count = res.data?.data?.recipients ?? 0
    task.status = 'success'
    task.detail = count > 0 ? `已推送给 ${count} 位订阅者` : '推送完成，当前无可推送邮箱或邮件服务未开启'
    ElMessage.success(task.detail)
    await loadAnnouncements()
  } catch (e: any) {
    task.status = 'error'
    task.detail = e?.response?.data?.message || '推送失败'
    ElMessage.error(task.detail)
  } finally {
    pushing.value = false
  }
}

async function toggleStatus(row: AnnouncementRow) {
  const next = row.status === '有效' ? '已失效' : '有效'
  try {
    await adminApi.updateAnnouncementStatus(row.id, next)
    ElMessage.success(`已${next === '有效' ? '恢复有效' : '设为失效'}`)
    await loadAnnouncements()
  } catch {
    ElMessage.error('操作失败')
  }
}

async function togglePinned(row: AnnouncementRow) {
  const next = !row.pinned
  try {
    await adminApi.updateAnnouncementPinned(row.id, next)
    ElMessage.success(next ? '已置顶，前台会作为未读弹窗提醒' : '已取消置顶')
    await loadAnnouncements()
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || '置顶操作失败')
  }
}

async function remove(row: AnnouncementRow) {
  try {
    await ElMessageBox.confirm(`确定删除公告「${row.title}」？`, '确认删除', { type: 'warning' })
  } catch { return }
  try {
    await adminApi.deleteAnnouncement(row.id)
    // 本地先移除，避免依赖重新拉取；再后台刷新对齐
    announcements.value = announcements.value.filter(a => a.id !== row.id)
    ElMessage.success('已删除')
    await loadAnnouncements()
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || '删除失败')
  }
}

const selectedRows = ref<AnnouncementRow[]>([])
const batchDeleting = ref(false)
const annTableRef = ref<any>(null)
const validCount = computed(() => filteredAnnouncements.value.filter(a => a.status === '有效').length)

function onSelectionChange(rows: AnnouncementRow[]) {
  selectedRows.value = rows
}

// 一键勾选当前列表里所有「有效」公告
function selectAllValid() {
  const table = annTableRef.value
  if (!table) return
  table.clearSelection()
  const valid = filteredAnnouncements.value.filter(a => a.status === '有效')
  if (!valid.length) {
    ElMessage.warning('当前列表没有「有效」公告')
    return
  }
  for (const row of valid) table.toggleRowSelection(row, true)
}

async function batchRemove() {
  const rows = selectedRows.value
  if (!rows.length) return
  try {
    await ElMessageBox.confirm(`确定删除选中的 ${rows.length} 条公告？此操作不可恢复。`, '批量删除', { type: 'warning' })
  } catch { return }
  batchDeleting.value = true
  try {
    const ids = rows.map(r => r.id)
    const res = await adminApi.batchDeleteAnnouncements(ids)
    const deleted = res.data?.data?.deleted ?? ids.length
    announcements.value = announcements.value.filter(a => !ids.includes(a.id))
    selectedRows.value = []
    ElMessage.success(`已删除 ${deleted} 条公告`)
    await loadAnnouncements()
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || '批量删除失败')
  } finally {
    batchDeleting.value = false
  }
}

// 批量推送选中的多条公告
const batchPushVisible = ref(false)
const batchPushing = ref(false)
const batchPushMode = ref<'all' | 'group' | 'pick'>('all')
const batchPushTargets = ref<string[]>([])
const batchPushGroupIds = ref<number[]>([])
const groups = ref<SubscriberGroupRow[]>([])

async function loadGroups() {
  loadingGroups.value = true
  try {
    groups.value = await adminApi.groups()
  } catch { /* 忽略 */ }
  finally {
    loadingGroups.value = false
  }
}

function openBatchPush() {
  if (!selectedRows.value.length) return
  batchPushMode.value = 'all'
  batchPushTargets.value = []
  batchPushGroupIds.value = []
  batchPushVisible.value = true
}

async function confirmBatchPush() {
  const ids = selectedRows.value.map(r => r.id)
  if (!ids.length) return
  const mode = batchPushMode.value
  const emails = mode === 'pick' ? [...batchPushTargets.value] : []
  const groupIds = mode === 'group' ? [...batchPushGroupIds.value] : []
  const task = addPushTask(`批量推送 ${ids.length} 条公告`, targetLabel(mode, emails, groupIds))
  batchPushVisible.value = false
  activeTab.value = 'announcements'
  batchPushing.value = false
  try {
    const opts: { emails?: string[]; groupIds?: number[] } = {}
    if (mode === 'pick') opts.emails = emails
    else if (mode === 'group') opts.groupIds = groupIds
    const res = await adminApi.batchPushAnnouncements(ids, opts)
    const pushed = res.data?.data?.announcements ?? ids.length
    const recipients = res.data?.data?.recipients ?? 0
    task.status = 'success'
    task.detail = `已推送 ${pushed} 条公告给 ${recipients} 位收件人`
    ElMessage.success(task.detail)
    await loadAnnouncements()
  } catch (e: any) {
    task.status = 'error'
    task.detail = e?.response?.data?.message || '批量推送失败'
    ElMessage.error(task.detail)
  } finally {
    batchPushing.value = false
  }
}

// 手动添加订阅者
const addSubVisible = ref(false)
const addingSub = ref(false)
const newSubEmail = ref('')

function openAddSub() {
  newSubEmail.value = ''
  addSubVisible.value = true
}

async function submitAddSub() {
  const email = newSubEmail.value.trim()
  if (!email) {
    ElMessage.warning('请填写邮箱地址')
    return
  }
  addingSub.value = true
  try {
    await adminApi.addSubscriber(email)
    ElMessage.success('已添加订阅者')
    addSubVisible.value = false
    await loadSubscribers()
    await loadGroups()
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || '添加失败')
  } finally {
    addingSub.value = false
  }
}

async function setSubStatus(row: SubscriberRow, status: string) {
  try {
    await adminApi.updateSubscriberStatus(row.id, status)
    ElMessage.success('已更新状态')
    await loadSubscribers()
    await loadGroups()
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || '操作失败')
  }
}

async function saveRemark(row: SubscriberRow) {
  try {
    await adminApi.updateSubscriberRemark(row.id, row.remark || '')
    ElMessage.success('备注已保存')
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || '保存失败')
    await loadSubscribers()
  }
}

async function blockSub(row: SubscriberRow) {
  try {
    await ElMessageBox.confirm(`确定拉黑 ${row.email}？拉黑后该邮箱收不到推送，且无法重新订阅。`, '确认拉黑', { type: 'warning' })
  } catch { return }
  await setSubStatus(row, '已拉黑')
}

async function removeSub(row: SubscriberRow) {
  try {
    await ElMessageBox.confirm(`确定删除订阅者 ${row.email}？删除后对方可重新订阅，如需永久屏蔽请用「拉黑」。`, '确认删除', { type: 'warning' })
  } catch { return }
  try {
    await adminApi.deleteSubscriber(row.id)
    ElMessage.success('已删除')
    await loadSubscribers()
    await loadGroups()
  } catch {
    ElMessage.error('删除失败')
  }
}

onMounted(() => {
  loadAnnouncements()
  loadSubscribers()
  loadMail()
  loadGroups()
})
</script>

<style scoped>
.toolbar {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  gap: 10px;
  margin-bottom: 24px;
}
.form-row { display: flex; gap: 16px; }
.mail-panel { padding: 8px 4px; }
.mail-hint { margin-left: 12px; font-size: 12px; color: #909399; }
.mail-actions { display: flex; align-items: center; gap: 12px; flex-wrap: wrap; margin-top: 8px; }
.recv-yes { color: #67c23a; font-weight: 600; }
.recv-no { color: #909399; }
.sub-toolbar { display: flex; align-items: center; justify-content: space-between; gap: 12px; margin-bottom: 12px; }
.ann-toolbar { display: flex; align-items: center; justify-content: space-between; gap: 12px; margin-bottom: 12px; flex-wrap: wrap; }
.ann-batch-actions { display: flex; align-items: center; gap: 8px; flex-wrap: wrap; }
.ann-filters { display: flex; align-items: center; gap: 12px; flex-wrap: wrap; }
.editor-panel { padding: 8px 4px; width: 100%; }
.editor-grid { display: grid; grid-template-columns: 1fr 1fr 1.4fr; gap: 8px 20px; }
.editor-grid :deep(.el-form-item) { margin-bottom: 14px; }
.editor-body-item { margin-bottom: 14px; }
.editor-body-item :deep(.el-form-item__content) { display: block; }
.editor-actions { display: flex; align-items: center; justify-content: space-between; gap: 10px; margin-top: 12px; flex-wrap: wrap; }
.editor-actions-btns { display: flex; gap: 10px; margin-left: auto; }
.push-toggle { display: flex; align-items: center; gap: 8px; cursor: pointer; }
.push-toggle-text { font-size: 13px; color: #606266; }
.push-picker { max-height: 300px; overflow-y: auto; border: 1px solid #ebeef5; border-radius: 8px; padding: 10px 14px; }
.push-item { display: flex; width: 100%; margin: 0 0 6px; }
.push-log { display: flex; flex-direction: column; gap: 3px; }
.push-log-meta { font-size: 12px; color: #909399; }
.push-log-panel { margin-bottom: 14px; }
.push-log-head { display: flex; align-items: center; justify-content: space-between; gap: 12px; padding: 12px 16px 0; }
.push-log-head > div { display: flex; align-items: baseline; gap: 10px; flex-wrap: wrap; }
.push-task-list { display: grid; gap: 8px; padding: 12px 16px 16px; }
.push-task {
  display: grid; grid-template-columns: auto minmax(0, 1fr) auto; align-items: center; gap: 10px;
  padding: 10px 12px; border-radius: 8px; border: 1px solid #ebeef5; background: #fff;
}
.push-task.pending { background: #fdf6ec; border-color: #faecd8; }
.push-task.success { background: #f0f9eb; border-color: #e1f3d8; }
.push-task.error { background: #fef0f0; border-color: #fde2e2; }
.push-task-dot { width: 8px; height: 8px; border-radius: 50%; background: #e6a23c; }
.push-task.success .push-task-dot { background: #67c23a; }
.push-task.error .push-task-dot { background: #f56c6c; }
.push-task-main { min-width: 0; display: grid; gap: 2px; }
.push-task-main strong, .push-task-main span, .push-task-main small { overflow: hidden; text-overflow: ellipsis; white-space: nowrap; }
.push-task-main span { font-size: 12px; color: #606266; }
.push-task-main small { font-size: 12px; color: #909399; }
.group-board { margin-bottom: 16px; padding: 14px; border: 1px solid #ebeef5; border-radius: 8px; background: #fafafa; }
.group-board-head { display: flex; align-items: center; justify-content: space-between; gap: 12px; margin-bottom: 12px; }
.group-board-head > div { display: grid; gap: 2px; }
.group-list { display: grid; grid-template-columns: repeat(auto-fill, minmax(260px, 1fr)); gap: 10px; }
.group-card {
  min-height: 118px; padding: 12px; border-radius: 8px; border: 1px solid #dcdfe6;
  background: #fff; transition: border-color 0.18s, box-shadow 0.18s, transform 0.18s;
}
.group-card.over { border-color: #409eff; box-shadow: 0 8px 24px rgba(64, 158, 255, 0.16); transform: translateY(-1px); }
.group-card-head { display: flex; justify-content: space-between; align-items: flex-start; gap: 8px; margin-bottom: 10px; }
.group-card-head strong { display: block; color: #303133; }
.group-card-head span { font-size: 12px; color: #909399; }
.group-card-actions { display: flex; gap: 2px; flex-wrap: wrap; justify-content: flex-end; }
.group-members { display: flex; flex-wrap: wrap; gap: 6px; }
.member-chip {
  display: inline-flex; align-items: center; gap: 5px; max-width: 100%;
  padding: 3px 8px; border-radius: 999px; background: #f4f4f5; color: #606266; font-size: 12px;
}
.member-chip button { border: 0; background: transparent; color: #909399; cursor: pointer; padding: 0; font-size: 14px; line-height: 1; }
.member-chip button:hover { color: #f56c6c; }
.group-empty, .group-empty-board { color: #909399; font-size: 13px; border: 1px dashed #dcdfe6; border-radius: 8px; padding: 18px 10px; text-align: center; }
.group-member-picker { max-height: 300px; overflow-y: auto; border: 1px solid #ebeef5; border-radius: 8px; padding: 10px 14px; }
.sub-email-drag { display: inline-flex; align-items: center; gap: 8px; max-width: 100%; cursor: grab; }
.sub-email-drag:active { cursor: grabbing; }
.drag-handle { color: #c0c4cc; font-size: 13px; letter-spacing: -2px; }
</style>

