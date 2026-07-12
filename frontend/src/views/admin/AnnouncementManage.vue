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
        <section class="data-panel">
          <div class="panel-body">
            <el-table :data="announcements" style="width: 100%" v-loading="loading">
              <el-table-column prop="title" label="标题" min-width="200" show-overflow-tooltip />
              <el-table-column prop="category" label="分类" width="130" />
              <el-table-column label="状态" width="110">
                <template #default="{ row }">
                  <el-tag :type="statusType(row.status)" size="small">{{ row.status }}</el-tag>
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
              <el-button @click="cancelEdit">取消</el-button>
              <el-button :loading="draftSaving" @click="saveDraft">暂存草稿</el-button>
              <el-button type="primary" :loading="saving" @click="submit">
                {{ editing ? '保存' : '发布并推送' }}
              </el-button>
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
            <span class="muted">手动添加的订阅者无需邮箱验证码，直接加入推送列表。</span>
            <el-button type="primary" size="small" :icon="Plus" @click="openAddSub">添加订阅者</el-button>
          </div>
          <div class="panel-body">
            <el-table :data="subscribers" style="width: 100%" v-loading="loadingSubs">
              <el-table-column prop="email" label="邮箱" min-width="240" />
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

    <el-dialog v-model="pushVisible" title="推送公告" width="500px">
      <p class="muted" style="margin-top:0">
        推送「<strong>{{ pushRow?.title }}</strong>」到订阅者邮箱。
      </p>
      <el-radio-group v-model="pushMode" style="margin-bottom: 14px">
        <el-radio value="all">全部已订阅 ({{ activeSubscribers.length }})</el-radio>
        <el-radio value="pick">指定订阅者</el-radio>
      </el-radio-group>
      <div v-if="pushMode === 'pick'" class="push-picker">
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
          :disabled="pushMode === 'pick' && !pushTargets.length"
          @click="confirmPush"
        >
          确认推送{{ pushMode === 'pick' ? ` (${pushTargets.length})` : '' }}
        </el-button>
      </template>
    </el-dialog>
  </section>
</template>

<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus } from '@element-plus/icons-vue'
import { adminApi, type AnnouncementRow, type SubscriberRow, type SaveAnnouncementRequest, type MailSettingRow } from '../../api/admin'
import { getAuthUser } from '../../api/auth'
import RichEditor from '../../components/RichEditor.vue'

const categoryOptions = ['羊毛福利', '配置文档', '公告', '教程更新', '失效提醒']

const activeTab = ref('announcements')
const announcements = ref<AnnouncementRow[]>([])
const subscribers = ref<SubscriberRow[]>([])
const loading = ref(false)
const loadingSubs = ref(false)

const editing = ref(false)
const saving = ref(false)
const draftSaving = ref(false)
const editId = ref<number | null>(null)
const form = ref<SaveAnnouncementRequest>({
  title: '', category: '羊毛福利', content: '', status: '有效', expiresAt: null, createdBy: ''
})

// 推送目标选择
const pushVisible = ref(false)
const pushing = ref(false)
const pushRow = ref<AnnouncementRow | null>(null)
const pushMode = ref<'all' | 'pick'>('all')
const pushTargets = ref<string[]>([])
const activeSubscribers = computed(() => subscribers.value.filter(s => s.status === '已订阅'))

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
    announcements.value = await adminApi.announcements()
  } finally {
    loading.value = false
  }
}

async function loadSubscribers() {
  loadingSubs.value = true
  try {
    subscribers.value = await adminApi.subscribers()
  } finally {
    loadingSubs.value = false
  }
}

function openCreate() {
  editing.value = false
  editId.value = null
  form.value = { title: '', category: '羊毛福利', content: '', status: '有效', expiresAt: null, createdBy: getAuthUser()?.username || 'admin' }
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
  const payload = { ...form.value, status }
  if (isDraft) { draftSaving.value = true } else { saving.value = true }
  try {
    if (editing.value && editId.value != null) {
      await adminApi.updateAnnouncement(editId.value, payload)
      ElMessage.success(isDraft ? '已暂存为草稿' : '已保存')
    } else {
      await adminApi.createAnnouncement(payload)
      ElMessage.success(isDraft ? '已暂存为草稿，可稍后编辑发布'
        : (status === '有效' ? '已发布，将推送给订阅者' : '已保存'))
    }
    activeTab.value = 'announcements'
    await loadAnnouncements()
  } catch (e: any) {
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
  pushVisible.value = true
}

async function confirmPush() {
  if (!pushRow.value) return
  pushing.value = true
  try {
    const emails = pushMode.value === 'pick' ? pushTargets.value : undefined
    const res = await adminApi.pushAnnouncement(pushRow.value.id, emails)
    const count = res.data?.data?.recipients ?? 0
    ElMessage.success(count > 0 ? `已推送给 ${count} 位订阅者` : '推送完成（当前无可推送邮箱或邮件服务未开启）')
    pushVisible.value = false
    await loadAnnouncements()
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || '推送失败')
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

async function remove(row: AnnouncementRow) {
  try {
    await ElMessageBox.confirm(`确定删除公告「${row.title}」？`, '确认删除', { type: 'warning' })
  } catch { return }
  try {
    await adminApi.deleteAnnouncement(row.id)
    ElMessage.success('已删除')
    await loadAnnouncements()
  } catch {
    ElMessage.error('删除失败')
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
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || '操作失败')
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
  } catch {
    ElMessage.error('删除失败')
  }
}

onMounted(() => {
  loadAnnouncements()
  loadSubscribers()
  loadMail()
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
.editor-panel { padding: 8px 4px; width: 100%; }
.editor-grid { display: grid; grid-template-columns: 1fr 1fr 1.4fr; gap: 8px 20px; }
.editor-grid :deep(.el-form-item) { margin-bottom: 14px; }
.editor-body-item { margin-bottom: 14px; }
.editor-body-item :deep(.el-form-item__content) { display: block; }
.editor-actions { display: flex; justify-content: flex-end; gap: 10px; margin-top: 12px; }
.push-picker { max-height: 300px; overflow-y: auto; border: 1px solid #ebeef5; border-radius: 8px; padding: 10px 14px; }
.push-item { display: flex; width: 100%; margin: 0 0 6px; }
.push-log { display: flex; flex-direction: column; gap: 3px; }
.push-log-meta { font-size: 12px; color: #909399; }
</style>
