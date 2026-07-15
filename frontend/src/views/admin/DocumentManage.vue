<template>
  <section>
    <div class="toolbar">
      <div>
        <h1 class="section-heading">配置文档</h1>
        <p class="muted">发布 AI 工具配置文档供前台免费查看；点击「推送」可向全部或指定订阅者群发通知。</p>
      </div>
      <div v-if="activeTab !== 'editor'" class="toolbar-actions">
        <el-button type="primary" :icon="Plus" @click="openCreate">发布文档</el-button>
      </div>
    </div>

    <el-tabs v-model="activeTab">
      <el-tab-pane label="文档管理" name="documents">
        <section class="data-panel">
          <div class="panel-body">
            <el-table :data="documents" style="width: 100%" v-loading="loading">
              <el-table-column prop="title" label="标题" min-width="200" show-overflow-tooltip />
              <el-table-column prop="category" label="分类" width="130" />
              <el-table-column label="状态" width="110">
                <template #default="{ row }">
                  <el-tag :type="statusType(row.status)" size="small">{{ row.status }}</el-tag>
                </template>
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

      <el-tab-pane v-if="activeTab === 'editor'" :label="editing ? '编辑文档' : '发布文档'" name="editor">
        <section class="data-panel">
          <el-form label-position="top" class="panel-body editor-panel">
            <el-form-item label="标题">
              <el-input v-model="form.title" size="large" placeholder="如：Claude Code CLI 配置文档" />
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
            </div>
            <el-form-item label="正文（支持富文本、图片）" class="editor-body-item">
              <RichEditor v-model="form.content" placeholder="填写文档正文，可加粗、插图、贴链接…" />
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
    </el-tabs>

    <el-dialog v-model="pushVisible" title="推送文档" width="500px">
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
import { adminApi, type DocumentRow, type SubscriberRow, type SaveDocumentRequest } from '../../api/admin'
import { getAuthUser } from '../../api/auth'
import RichEditor from '../../components/RichEditor.vue'

const categoryOptions = ['配置文档', '安装教程', '使用技巧', '常见问题', '其他']

const activeTab = ref('documents')
const documents = ref<DocumentRow[]>([])
const subscribers = ref<SubscriberRow[]>([])
const loading = ref(false)

const editing = ref(false)
const saving = ref(false)
const draftSaving = ref(false)
const editId = ref<number | null>(null)
const form = ref<SaveDocumentRequest>({
  title: '', category: '配置文档', content: '', status: '有效', createdBy: ''
})

// 推送目标选择
const pushVisible = ref(false)
const pushing = ref(false)
const pushRow = ref<DocumentRow | null>(null)
const pushMode = ref<'all' | 'pick'>('all')
const pushTargets = ref<string[]>([])
const activeSubscribers = computed(() => subscribers.value.filter(s => s.status === '已订阅'))

function statusType(status: string) {
  if (status === '有效') return 'success'
  if (status === '草稿') return 'warning'
  return 'info'
}

async function loadDocuments() {
  loading.value = true
  try {
    documents.value = await adminApi.documents()
  } finally {
    loading.value = false
  }
}

async function loadSubscribers() {
  try {
    subscribers.value = await adminApi.subscribers()
  } catch { /* 忽略 */ }
}

function openCreate() {
  editing.value = false
  editId.value = null
  form.value = { title: '', category: '配置文档', content: '', status: '有效', createdBy: getAuthUser()?.username || 'admin' }
  activeTab.value = 'editor'
}

async function openEdit(row: DocumentRow) {
  editing.value = true
  editId.value = row.id
  // 列表不返回正文大字段，编辑时按 id 拉取完整内容
  let content = row.content || ''
  try {
    const res = await adminApi.getDocument(row.id)
    if (res.data?.data?.content != null) content = res.data.data.content
  } catch { /* 拉取失败则用列表里的空正文，仍可编辑其他字段 */ }
  form.value = {
    title: row.title,
    category: row.category,
    content,
    status: row.status,
    createdBy: row.createdBy || getAuthUser()?.username || 'admin'
  }
  activeTab.value = 'editor'
}

function cancelEdit() {
  activeTab.value = 'documents'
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
      await adminApi.updateDocument(editId.value, payload)
      ElMessage.success(isDraft ? '已暂存为草稿' : '已保存')
    } else {
      await adminApi.createDocument(payload)
      ElMessage.success(isDraft ? '已暂存为草稿，可稍后编辑发布'
        : (status === '有效' ? '已发布，将推送给订阅者' : '已保存'))
    }
    activeTab.value = 'documents'
    await loadDocuments()
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || '操作失败')
  } finally {
    saving.value = false
    draftSaving.value = false
  }
}

function submit() { save('publish') }
function saveDraft() { save('draft') }

function openPush(row: DocumentRow) {
  pushRow.value = row
  pushMode.value = 'all'
  pushTargets.value = []
  pushVisible.value = true
}

async function confirmPush() {
  if (!pushRow.value) return
  pushing.value = true
  try {
    const opts = pushMode.value === 'pick' ? { emails: pushTargets.value } : undefined
    const res = await adminApi.pushDocument(pushRow.value.id, opts)
    const count = res.data?.data?.recipients ?? 0
    ElMessage.success(count > 0 ? `已推送给 ${count} 位订阅者` : '推送完成（当前无可推送邮箱或邮件服务未开启）')
    pushVisible.value = false
    await loadDocuments()
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || '推送失败')
  } finally {
    pushing.value = false
  }
}

async function toggleStatus(row: DocumentRow) {
  const next = row.status === '有效' ? '已失效' : '有效'
  try {
    await adminApi.updateDocumentStatus(row.id, next)
    ElMessage.success(`已${next === '有效' ? '恢复有效' : '设为失效'}`)
    await loadDocuments()
  } catch {
    ElMessage.error('操作失败')
  }
}

async function remove(row: DocumentRow) {
  try {
    await ElMessageBox.confirm(`确定删除文档「${row.title}」？`, '确认删除', { type: 'warning' })
  } catch { return }
  try {
    await adminApi.deleteDocument(row.id)
    ElMessage.success('已删除')
    await loadDocuments()
  } catch {
    ElMessage.error('删除失败')
  }
}

onMounted(() => {
  loadDocuments()
  loadSubscribers()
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
.toolbar-actions { display: flex; gap: 10px; }
.editor-panel { padding: 8px 4px; width: 100%; }
.editor-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 8px 20px; }
.editor-grid :deep(.el-form-item) { margin-bottom: 14px; }
.editor-body-item { margin-bottom: 14px; }
.editor-body-item :deep(.el-form-item__content) { display: block; }
.editor-actions { display: flex; justify-content: flex-end; gap: 10px; margin-top: 12px; }
.push-picker { max-height: 300px; overflow-y: auto; border: 1px solid #ebeef5; border-radius: 8px; padding: 10px 14px; }
.push-item { display: flex; width: 100%; margin: 0 0 6px; }
.push-log { display: flex; flex-direction: column; gap: 3px; }
.push-log-meta { font-size: 12px; color: #909399; }
</style>

