<template>
  <section>
    <div class="toolbar">
      <div>
        <h1 class="section-heading">知识教学</h1>
        <p class="muted">维护名词科普、入门知识（如「K12 是什么」），前台「知识教学」板块免费展示。</p>
      </div>
      <el-button v-if="activeTab !== 'editor'" type="primary" :icon="Plus" @click="openCreate">新增文章</el-button>
    </div>

    <el-tabs v-model="activeTab">
      <el-tab-pane label="文章管理" name="list">
        <section class="data-panel">
          <div class="panel-body">
            <el-table :data="articles" style="width: 100%" v-loading="loading">
              <el-table-column prop="title" label="标题" min-width="220" show-overflow-tooltip />
              <el-table-column prop="category" label="分类" width="130" />
              <el-table-column prop="summary" label="摘要" min-width="220" show-overflow-tooltip>
                <template #default="{ row }">
                  <span :class="{ muted: !row.summary }">{{ row.summary || '—' }}</span>
                </template>
              </el-table-column>
              <el-table-column label="状态" width="110">
                <template #default="{ row }">
                  <el-tag :type="row.status === '有效' ? 'success' : 'info'" size="small">{{ row.status }}</el-tag>
                </template>
              </el-table-column>
              <el-table-column prop="sortOrder" label="排序" width="80" align="center" />
              <el-table-column prop="createdAt" label="发布时间" width="150" />
              <el-table-column label="操作" width="240" fixed="right">
                <template #default="{ row }">
                  <el-button size="small" text type="primary" @click="openEdit(row)">编辑</el-button>
                  <el-button size="small" text @click="toggleStatus(row)">
                    {{ row.status === '有效' ? '下线' : '上线' }}
                  </el-button>
                  <el-button size="small" text type="danger" @click="remove(row)">删除</el-button>
                </template>
              </el-table-column>
              <template #empty>
                <span class="muted">还没有知识文章，点右上角「新增文章」添加。</span>
              </template>
            </el-table>
          </div>
        </section>
      </el-tab-pane>

      <el-tab-pane v-if="activeTab === 'editor'" :label="editing ? '编辑文章' : '新增文章'" name="editor">
        <section class="data-panel">
          <el-form label-position="top" class="panel-body editor-panel">
            <el-form-item label="标题">
              <el-input v-model="form.title" size="large" placeholder="如：K12 是什么？一文讲清" />
            </el-form-item>
            <div class="editor-grid">
              <el-form-item label="分类">
                <el-select v-model="form.category" style="width: 100%" allow-create filterable default-first-option>
                  <el-option v-for="c in categoryOptions" :key="c" :label="c" :value="c" />
                </el-select>
              </el-form-item>
              <el-form-item label="状态">
                <el-select v-model="form.status" style="width: 100%">
                  <el-option label="有效" value="有效" />
                  <el-option label="已下线" value="已下线" />
                </el-select>
              </el-form-item>
              <el-form-item label="排序（越小越前）">
                <el-input-number v-model="form.sortOrder" :min="0" controls-position="right" style="width: 100%" />
              </el-form-item>
            </div>
            <el-form-item label="摘要（列表与卡片展示，一句话说明）">
              <el-input v-model="form.summary" type="textarea" :rows="2" placeholder="如：K12 指从幼儿园到 12 年级的基础教育阶段…" />
            </el-form-item>
            <el-form-item label="正文（支持富文本、图片）" class="editor-body-item">
              <RichEditor v-model="form.content" placeholder="填写正文，可加粗、插图、贴链接…" />
            </el-form-item>
            <div class="editor-actions">
              <el-button @click="cancelEdit">取消</el-button>
              <el-button type="primary" :loading="saving" @click="submit">{{ editing ? '保存' : '发布' }}</el-button>
            </div>
          </el-form>
        </section>
      </el-tab-pane>
    </el-tabs>
  </section>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus } from '@element-plus/icons-vue'
import { adminApi, type KnowledgeRow, type SaveKnowledgeRequest } from '../../api/admin'
import { getAuthUser } from '../../api/auth'
import RichEditor from '../../components/RichEditor.vue'

const categoryOptions = ['名词科普', '入门知识', 'AI 常识', '避坑指南', '其他']

const activeTab = ref('list')
const articles = ref<KnowledgeRow[]>([])
const loading = ref(false)

const editing = ref(false)
const saving = ref(false)
const editId = ref<number | null>(null)
const form = ref<SaveKnowledgeRequest>({
  title: '', category: '名词科普', summary: '', content: '', status: '有效', sortOrder: 0, createdBy: ''
})

async function loadArticles() {
  loading.value = true
  try {
    const rows = await adminApi.knowledge()
    if (rows.length || !articles.value.length) articles.value = rows
  } finally {
    loading.value = false
  }
}

function openCreate() {
  editing.value = false
  editId.value = null
  form.value = { title: '', category: '名词科普', summary: '', content: '', status: '有效', sortOrder: 0, createdBy: getAuthUser()?.username || 'admin' }
  activeTab.value = 'editor'
}

async function openEdit(row: KnowledgeRow) {
  editing.value = true
  editId.value = row.id
  // 列表不返回正文大字段，编辑时按 id 拉取完整内容
  let content = row.content || ''
  try {
    const res = await adminApi.getKnowledge(row.id)
    if (res.data?.data?.content != null) content = res.data.data.content
  } catch { /* 拉取失败则用列表里的空正文 */ }
  form.value = {
    title: row.title,
    category: row.category,
    summary: row.summary,
    content,
    status: row.status,
    sortOrder: row.sortOrder ?? 0,
    createdBy: row.createdBy || getAuthUser()?.username || 'admin'
  }
  activeTab.value = 'editor'
}

function cancelEdit() {
  activeTab.value = 'list'
}

function stripHtml(html: string) {
  const tmp = document.createElement('div')
  tmp.innerHTML = html
  return (tmp.textContent || tmp.innerText || '').trim()
}

async function submit() {
  if (!form.value.title.trim() || !stripHtml(form.value.content)) {
    ElMessage.warning('请填写标题和正文')
    return
  }
  saving.value = true
  try {
    if (editing.value && editId.value != null) {
      await adminApi.updateKnowledge(editId.value, form.value)
      ElMessage.success('已保存')
    } else {
      await adminApi.createKnowledge(form.value)
      ElMessage.success('已发布')
    }
    activeTab.value = 'list'
    await loadArticles()
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || '操作失败')
  } finally {
    saving.value = false
  }
}

async function toggleStatus(row: KnowledgeRow) {
  const next = row.status === '有效' ? '已下线' : '有效'
  try {
    await adminApi.updateKnowledgeStatus(row.id, next)
    ElMessage.success(next === '有效' ? '已上线' : '已下线')
    await loadArticles()
  } catch {
    ElMessage.error('操作失败')
  }
}

async function remove(row: KnowledgeRow) {
  try {
    await ElMessageBox.confirm(`确定删除文章「${row.title}」？`, '确认删除', { type: 'warning' })
  } catch { return }
  try {
    await adminApi.deleteKnowledge(row.id)
    articles.value = articles.value.filter(a => a.id !== row.id)
    ElMessage.success('已删除')
    await loadArticles()
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || '删除失败')
  }
}

onMounted(loadArticles)
</script>

<style scoped>
.toolbar {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  gap: 10px;
  margin-bottom: 24px;
}
.editor-panel { padding: 8px 4px; width: 100%; }
.editor-grid { display: grid; grid-template-columns: 1fr 1fr 1fr; gap: 8px 20px; }
.editor-grid :deep(.el-form-item) { margin-bottom: 14px; }
.editor-body-item { margin-bottom: 14px; }
.editor-body-item :deep(.el-form-item__content) { display: block; }
.editor-actions { display: flex; justify-content: flex-end; gap: 10px; margin-top: 12px; }
</style>
