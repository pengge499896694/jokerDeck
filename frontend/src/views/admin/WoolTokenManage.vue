<template>
  <section>
    <div class="toolbar">
      <div>
        <h1 class="section-heading">羊毛 Token</h1>
        <p class="muted">分享可用的 AI 镜像站 token / apikey，按目标应用分组，带额度与开闸/关闸开关，前台展示时 token 会自动遮掩防爬。</p>
      </div>
      <div style="display:flex;gap:8px;flex-wrap:wrap">
        <el-button @click="openCcSwitchImport">CC Switch 一键导入</el-button>
        <el-button type="primary" :icon="Plus" @click="openCreate">新增 Token</el-button>
      </div>
    </div>

    <section class="data-panel">
      <div class="panel-body">
        <el-table :data="tokens" style="width: 100%" v-loading="loading" row-key="id">
          <el-table-column prop="name" label="名称 / 来源" min-width="150" show-overflow-tooltip />
          <el-table-column label="分组" width="120">
            <template #default="{ row }">
              <el-tag size="small" effect="plain">{{ row.groupName || 'Claude Code' }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="Token / apikey" min-width="240">
            <template #default="{ row }">
              <div class="token-cell">
                <code class="token-text">{{ revealed[row.id] ? row.tokenValue : maskToken(row.tokenValue) }}</code>
                <el-button size="small" text :icon="revealed[row.id] ? Hide : View" @click="toggleReveal(row.id)">
                  {{ revealed[row.id] ? '隐藏' : '显示' }}
                </el-button>
                <el-button size="small" text type="primary" :icon="CopyDocument" @click="copyToken(row.tokenValue)">复制</el-button>
              </div>
            </template>
          </el-table-column>
          <el-table-column label="额度（总/剩余）" width="150">
            <template #default="{ row }">
              <span v-if="row.totalQuota || row.remainingQuota" class="quota-text">
                {{ row.remainingQuota || '?' }} / {{ row.totalQuota || '?' }}
              </span>
              <span v-else class="muted">—</span>
            </template>
          </el-table-column>
          <el-table-column label="API 地址" min-width="160">
            <template #default="{ row }">
              <span v-if="row.baseUrl" class="url-text">{{ row.baseUrl }}</span>
              <span v-else class="muted">—</span>
            </template>
          </el-table-column>
          <el-table-column label="开闸 / 关闸" width="150" align="center">
            <template #default="{ row }">
              <div class="gate-cell">
                <el-switch
                  :model-value="row.status === '可用'"
                  :loading="statusLoading[row.id]"
                  active-text="开"
                  inactive-text="关"
                  inline-prompt
                  style="--el-switch-on-color:#10b981;--el-switch-off-color:#c0c4cc"
                  @change="(val: boolean) => toggleGate(row, val)"
                />
                <el-tag :type="statusType(row.status)" size="small" effect="plain">{{ row.status }}</el-tag>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="expiresAt" label="定时失效" width="150">
            <template #default="{ row }">{{ row.expiresAt || '手动控制' }}</template>
          </el-table-column>
          <el-table-column label="操作" width="300" fixed="right">
            <template #default="{ row }">
              <el-button size="small" text type="primary" @click="openEdit(row)">编辑</el-button>
              <el-button size="small" text type="warning" @click="openPush(row)">推送</el-button>
              <el-button size="small" text type="success" @click="openCommands(row)">命令 / 配置</el-button>
              <el-button size="small" text type="primary" @click="openInCcSwitch(row)">导入 CC Switch</el-button>
              <el-button size="small" text type="warning" @click="openCodexpp(row)">Codex++ 配置</el-button>
              <el-dropdown trigger="click" @command="(s: string) => setStatus(row, s)">
                <el-button size="small" text>更多<el-icon class="el-icon--right"><ArrowDown /></el-icon></el-button>
                <template #dropdown>
                  <el-dropdown-menu>
                    <el-dropdown-item command="已抢空" :disabled="row.status === '已抢空'">设为已抢空</el-dropdown-item>
                    <el-dropdown-item command="已失效" :disabled="row.status === '已失效'">设为已失效</el-dropdown-item>
                    <el-dropdown-item command="__copy_cmdjson" divided>复制 JSON 配置</el-dropdown-item>
                    <el-dropdown-item command="__download">下载 JSON</el-dropdown-item>
                    <el-dropdown-item command="__delete">删除</el-dropdown-item>
                  </el-dropdown-menu>
                </template>
              </el-dropdown>
            </template>
          </el-table-column>
          <template #empty>
            <span class="muted">还没有 Token，点右上角「新增 Token」或「CC Switch 一键导入」添加。</span>
          </template>
        </el-table>
      </div>
    </section>

    <el-dialog v-model="dialogVisible" :title="editing ? '编辑 Token' : '新增 Token'" width="600px">
      <el-form ref="formRef" :model="form" :rules="rules" label-position="top">
        <div class="form-grid">
          <el-form-item label="名称 / 来源" prop="name">
            <el-input v-model="form.name" placeholder="如：某某镜像站" />
          </el-form-item>
          <el-form-item label="目标应用分组" prop="groupName">
            <el-select v-model="form.groupName" style="width: 100%">
              <el-option v-for="g in groupOptions" :key="g" :label="g" :value="g" />
            </el-select>
          </el-form-item>
        </div>
        <div class="form-grid">
          <el-form-item label="分类" prop="category">
            <el-select v-model="form.category" style="width: 100%">
              <el-option v-for="c in categoryOptions" :key="c" :label="c" :value="c" />
            </el-select>
          </el-form-item>
          <el-form-item label="API 地址（可空）">
            <el-input v-model="form.baseUrl" placeholder="如 https://api.example.com/v1" />
          </el-form-item>
        </div>
        <el-form-item label="Token 值 / apikey" prop="tokenValue">
          <el-input v-model="form.tokenValue" type="textarea" :rows="3" placeholder="填写真实的 token 或 apikey，如 sk-..." />
        </el-form-item>
        <div class="form-grid">
          <el-form-item label="总额度（可空，自由填写）">
            <el-input v-model="form.totalQuota" placeholder="如 $5 / 500万 tokens / 无限" />
          </el-form-item>
          <el-form-item label="剩余额度（可空，自由填写）">
            <el-input v-model="form.remainingQuota" placeholder="如 $3.2 / 320万 tokens" />
          </el-form-item>
        </div>
        <el-form-item label="可用模型（可空）">
          <el-input v-model="form.availableModels" type="textarea" :rows="2" placeholder="如 claude-3.5-sonnet, gpt-4o, deepseek-v3；支持逗号或换行分隔" />
        </el-form-item>
        <el-form-item label="可用模型图片（可空）">
          <div class="model-image-editor" tabindex="0" @paste="handleModelImagePaste">
            <input ref="modelImageInput" type="file" accept="image/*" class="model-image-input" @change="handleModelImageSelect" />
            <template v-if="form.modelImage">
              <img :src="form.modelImage" class="model-image-preview" alt="可用模型图片预览" />
              <div class="model-image-actions">
                <el-button size="small" @click="pickModelImage">更换图片</el-button>
                <el-button size="small" type="danger" text @click="form.modelImage = null">移除</el-button>
              </div>
            </template>
            <button v-else type="button" class="model-image-empty" @click="pickModelImage">
              <span>粘贴截图，或点击选择图片</span>
              <small>保存为后台配置图片，前台会随 Token 展示</small>
            </button>
          </div>
        </el-form-item>
        <el-form-item label="说明备注">
          <el-input v-model="form.note" type="textarea" :rows="2" placeholder="限速、有效期、使用注意事项等" />
        </el-form-item>
        <div class="form-grid">
          <el-form-item label="状态">
            <el-select v-model="form.status" style="width: 100%">
              <el-option v-for="s in statusOptions" :key="s" :label="s" :value="s" />
            </el-select>
          </el-form-item>
          <el-form-item label="定时失效时间（可空）">
            <el-date-picker
              v-model="form.expiresAt"
              type="datetime"
              placeholder="留空则手动控制"
              format="YYYY-MM-DD HH:mm"
              value-format="YYYY-MM-DD HH:mm:ss"
              style="width: 100%"
            />
          </el-form-item>
          <el-form-item label="排序（越小越前）">
            <el-input-number v-model="form.sortOrder" :min="0" controls-position="right" style="width: 100%" />
          </el-form-item>
        </div>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="saving" @click="submit">{{ editing ? '保存' : '新增' }}</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="importVisible" title="CC Switch 一键导入" width="520px">
      <p class="muted" style="margin-top:0">把 CC Switch 里的供应商配置文本粘贴进来，后台会解析并导入为一条羊毛 Token。</p>
      <el-input v-model="importText" type="textarea" :rows="6" placeholder="粘贴 CC Switch 的 JSON / 配置文本" />
      <template #footer>
        <el-button @click="importVisible = false">取消</el-button>
        <el-button type="primary" :loading="importing" @click="submitImport">立即导入</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="pushVisible" title="推送 Token 更新" width="520px">
      <p class="muted" style="margin-top:0">
        推送「<strong>{{ pushRow?.name }}</strong>」的额度 / 状态更新到订阅者邮箱。邮件只展示脱敏 Token，不发送完整 apikey。
      </p>
      <el-radio-group v-model="pushMode" style="margin-bottom: 14px">
        <el-radio value="all">全部已订阅 ({{ activeSubscribers.length }})</el-radio>
        <el-radio value="group">指定分组</el-radio>
        <el-radio value="pick">指定订阅者</el-radio>
      </el-radio-group>
      <div v-if="pushMode === 'group'" class="push-picker">
        <div v-if="!groups.length" class="muted">还没有创建分组，可到公告订阅者分组里新建。</div>
        <el-checkbox-group v-else v-model="pushGroupIds">
          <el-checkbox v-for="g in groups" :key="g.id" :value="g.id" class="push-item">
            {{ g.name }} ({{ g.memberCount }})
          </el-checkbox>
        </el-checkbox-group>
      </div>
      <div v-if="pushMode === 'pick'" class="push-picker">
        <div v-if="!activeSubscribers.length" class="muted">当前没有可推送的已订阅邮箱。</div>
        <el-checkbox-group v-else v-model="pushTargets">
          <el-checkbox v-for="s in activeSubscribers" :key="s.id" :value="s.email" class="push-item">
            {{ s.email }}<span v-if="s.remark" class="push-remark">{{ s.remark }}</span>
          </el-checkbox>
        </el-checkbox-group>
      </div>
      <template #footer>
        <el-button @click="pushVisible = false">取消</el-button>
        <el-button
          type="warning"
          :loading="pushing"
          :disabled="(pushMode === 'group' && !pushGroupIds.length) || (pushMode === 'pick' && !pushTargets.length)"
          @click="confirmPush"
        >
          确认推送
        </el-button>
      </template>
    </el-dialog>

    <!-- 命令行 / settings.json 展示 -->
    <el-dialog v-model="cmdVisible" :title="`命令行 / 配置 · ${cmdRow?.name || ''}`" width="720px">
      <p class="muted" style="margin-top:0">
        分组：<strong>{{ cmdRow?.groupName }}</strong>，下面按操作系统给出可直接复制的环境变量命令，以及 settings.json 配置片段。
      </p>
      <el-tabs v-model="cmdOs">
        <el-tab-pane v-for="os in osList" :key="os.value" :label="os.label" :name="os.value">
          <div class="cmd-block">
            <div class="cmd-head">
              <span>环境变量（{{ os.label }}）</span>
              <el-button size="small" text type="primary" :icon="CopyDocument" @click="copyText(envCommand(os.value))">复制</el-button>
            </div>
            <pre class="cmd-pre">{{ envCommand(os.value) }}</pre>
          </div>
        </el-tab-pane>
      </el-tabs>
      <div class="cmd-block">
        <div class="cmd-head">
          <span>settings.json 配置片段</span>
          <el-button size="small" text type="primary" :icon="CopyDocument" @click="copyText(settingsJson())">复制</el-button>
        </div>
        <pre class="cmd-pre">{{ settingsJson() }}</pre>
      </div>
    </el-dialog>

    <!-- Codex++ 配置：展示 Base URL / API Key 供手动粘贴 -->
    <el-dialog v-model="codexppVisible" :title="`导入到 Codex++ · ${codexppRow?.name || ''}`" width="560px">
      <p class="muted" style="margin-top:0">
        Codex++ 是外部启动器，配置在它自己的界面里手动填写。打开 Codex++ Launcher → 配置 API 提供商，把下面两项分别粘贴进去即可。
      </p>
      <div class="codexpp-field">
        <div class="codexpp-label">Base URL</div>
        <div class="codexpp-value">
          <code>{{ codexppRow?.baseUrl || '（该 token 未填 API 地址，请咨询来源）' }}</code>
          <el-button size="small" text type="primary" :icon="CopyDocument" :disabled="!codexppRow?.baseUrl" @click="copyText(codexppRow?.baseUrl || '', 'Base URL 已复制')">复制</el-button>
        </div>
      </div>
      <div class="codexpp-field">
        <div class="codexpp-label">API Key</div>
        <div class="codexpp-value">
          <code>{{ codexppRow?.tokenValue }}</code>
          <el-button size="small" text type="primary" :icon="CopyDocument" @click="copyText(codexppRow?.tokenValue || '', 'API Key 已复制')">复制</el-button>
        </div>
      </div>
      <div class="highlight-tip">
        💡 Codex++ 不支持一键跳转导入，需在其「配置 API 提供商」界面手动粘贴。教程见
        <RouterLink to="/tool/codexpp" target="_blank">Codex++ 入门</RouterLink>。
      </div>
    </el-dialog>
  </section>
</template>

<script setup lang="ts">
import { computed, onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox, type FormInstance, type FormRules } from 'element-plus'
import { Plus, View, Hide, CopyDocument, ArrowDown } from '@element-plus/icons-vue'
import { adminApi, type WoolTokenRow, type SaveWoolTokenRequest, type SubscriberGroupRow, type SubscriberRow } from '../../api/admin'
import { copyToClipboard } from '../../utils/clipboard'

const groupOptions = ['Claude Code', 'Codex', 'GPT', 'Opus', 'Grok', '国产模型', '其他']
const categoryOptions = ['AI镜像站', 'ChatGPT', 'Claude', 'Gemini', 'CCSwitch', '其他']
const statusOptions = ['可用', '不可用', '已抢空', '已失效']

const tokens = ref<WoolTokenRow[]>([])
const loading = ref(false)
const revealed = reactive<Record<number, boolean>>({})
const statusLoading = reactive<Record<number, boolean>>({})

const dialogVisible = ref(false)
const editing = ref(false)
const saving = ref(false)
const editId = ref<number | null>(null)
const formRef = ref<FormInstance>()
const modelImageInput = ref<HTMLInputElement>()
const form = reactive<SaveWoolTokenRequest>({
  name: '', category: 'AI镜像站', groupName: 'Claude Code', tokenValue: '', baseUrl: '',
  note: '', availableModels: '', modelImage: null, totalQuota: '', remainingQuota: '', status: '可用', expiresAt: '', sortOrder: 0
})

const importVisible = ref(false)
const importing = ref(false)
const importText = ref('')

const subscribers = ref<SubscriberRow[]>([])
const groups = ref<SubscriberGroupRow[]>([])
const activeSubscribers = computed(() => subscribers.value.filter(s => s.status === '已订阅'))
const pushVisible = ref(false)
const pushing = ref(false)
const pushRow = ref<WoolTokenRow | null>(null)
const pushMode = ref<'all' | 'group' | 'pick'>('all')
const pushTargets = ref<string[]>([])
const pushGroupIds = ref<number[]>([])

// 命令行 / 配置展示
const cmdVisible = ref(false)
const cmdRow = ref<WoolTokenRow | null>(null)
const cmdOs = ref('mac')
const osList = [
  { value: 'mac', label: 'macOS' },
  { value: 'linux', label: 'Linux' },
  { value: 'cmd', label: 'Windows CMD' },
  { value: 'powershell', label: 'PowerShell' }
]

const rules: FormRules<SaveWoolTokenRequest> = {
  name: [{ required: true, message: '请填写名称 / 来源', trigger: 'blur' }],
  tokenValue: [{ required: true, message: '请填写 Token 值', trigger: 'blur' }]
}

function statusType(status: string) {
  if (status === '可用') return 'success'
  if (status === '已抢空' || status === '已失效') return 'warning'
  return 'info'
}

function maskToken(value: string) {
  if (!value) return '—'
  if (value.length <= 8) return value.slice(0, 2) + '****'
  return value.slice(0, 5) + '****' + value.slice(-4)
}

function toggleReveal(id: number) {
  revealed[id] = !revealed[id]
}

async function copyToken(value: string) {
  await copyText(value, '已复制')
}

async function copyText(value: string, okMsg = '已复制') {
  if (!value) return
  const ok = await copyToClipboard(value)
  if (ok) ElMessage.success(okMsg)
  else ElMessage.error('复制失败，请手动复制')
}

// ---- 命令行 / settings.json 生成 ----
// 环境变量名按分组区分：Claude 系用 ANTHROPIC_*，Codex/GPT 用 OPENAI_*
function envVars(row: WoolTokenRow) {
  const g = row.groupName || 'Claude Code'
  if (g === 'Codex' || g === 'GPT') {
    return [
      { key: 'OPENAI_API_KEY', value: row.tokenValue },
      ...(row.baseUrl ? [{ key: 'OPENAI_BASE_URL', value: row.baseUrl }] : [])
    ]
  }
  if (g === 'Grok') {
    return [
      { key: 'XAI_API_KEY', value: row.tokenValue },
      ...(row.baseUrl ? [{ key: 'XAI_BASE_URL', value: row.baseUrl }] : [])
    ]
  }
  // Claude Code / Opus / 国产 / 其他：默认走 Anthropic 兼容变量
  return [
    { key: 'ANTHROPIC_API_KEY', value: row.tokenValue },
    ...(row.baseUrl ? [{ key: 'ANTHROPIC_BASE_URL', value: row.baseUrl }] : [])
  ]
}

function envCommand(os: string) {
  const row = cmdRow.value
  if (!row) return ''
  const vars = envVars(row)
  return vars.map(v => {
    if (os === 'cmd') return `set ${v.key}=${v.value}`
    if (os === 'powershell') return `$env:${v.key}="${v.value}"`
    return `export ${v.key}="${v.value}"`  // mac / linux
  }).join('\n')
}

function settingsJson() {
  const row = cmdRow.value
  if (!row) return ''
  const env: Record<string, string> = {}
  for (const v of envVars(row)) env[v.key] = v.value
  return JSON.stringify({ env }, null, 2)
}

function openCommands(row: WoolTokenRow) {
  cmdRow.value = row
  cmdOs.value = 'mac'
  cmdVisible.value = true
}

// ---- Codex++ 配置（展示 Base URL / API Key 供手动粘贴）----
const codexppVisible = ref(false)
const codexppRow = ref<WoolTokenRow | null>(null)
function openCodexpp(row: WoolTokenRow) {
  codexppRow.value = row
  codexppVisible.value = true
}

// ---- CC Switch cmdjson ----
function buildCmdJson(row: WoolTokenRow) {
  return JSON.stringify({
    name: row.name,
    provider: row.category || 'CCSwitch',
    group: row.groupName || 'Claude Code',
    apiKey: row.tokenValue,
    baseUrl: row.baseUrl || '',
    note: row.note || ''
  }, null, 2)
}

async function copyCmdJson(row: WoolTokenRow) {
  await copyText(buildCmdJson(row), 'JSON 配置已复制')
}

function downloadCmdJson(row: WoolTokenRow) {
  const blob = new Blob([buildCmdJson(row)], { type: 'application/json;charset=utf-8' })
  const url = URL.createObjectURL(blob)
  const link = document.createElement('a')
  link.href = url
  link.download = `${row.name.replace(/[\\/:*?"<>|]/g, '_') || 'ccswitch'}.json`
  link.click()
  URL.revokeObjectURL(url)
}

// 按官方 V1 协议拼深链：ccswitch://v1/import?resource=provider&app=...
function ccSwitchApp(row: WoolTokenRow) {
  const g = row.groupName || 'Claude Code'
  if (g === 'Codex' || g === 'GPT') return 'codex'
  if (g === 'Grok') return 'claude'
  return 'claude'
}

function openInCcSwitch(row: WoolTokenRow) {
  const params = new URLSearchParams()
  params.set('resource', 'provider')
  params.set('app', ccSwitchApp(row))
  params.set('name', row.name || 'JokerDeck 导入')
  if (row.baseUrl) params.set('endpoint', row.baseUrl)
  params.set('apiKey', row.tokenValue)
  if (row.note) params.set('notes', row.note)
  window.location.href = `ccswitch://v1/import?${params.toString()}`
  window.setTimeout(() => ElMessage.info('若未自动打开，请用「命令 / 配置」里的内容手动导入'), 900)
}

async function loadTokens() {
  loading.value = true
  try {
    tokens.value = await adminApi.woolTokens()
  } catch {
    tokens.value = []
  } finally {
    loading.value = false
  }
}

async function loadPushTargets() {
  try {
    const [subscriberRows, groupRows] = await Promise.all([adminApi.subscribers(), adminApi.groups()])
    subscribers.value = subscriberRows
    groups.value = groupRows
  } catch {
    // 推送目标加载失败不影响 Token 列表编辑。
  }
}

function openCreate() {
  editing.value = false
  editId.value = null
  Object.assign(form, {
    name: '', category: 'AI镜像站', groupName: 'Claude Code', tokenValue: '', baseUrl: '',
    note: '', availableModels: '', modelImage: null, totalQuota: '', remainingQuota: '', status: '可用', expiresAt: '', sortOrder: 0
  })
  formRef.value?.clearValidate()
  dialogVisible.value = true
}

function openEdit(row: WoolTokenRow) {
  editing.value = true
  editId.value = row.id
  Object.assign(form, {
    name: row.name,
    category: row.category || 'AI镜像站',
    groupName: row.groupName || 'Claude Code',
    tokenValue: row.tokenValue,
    baseUrl: row.baseUrl,
    note: row.note,
    availableModels: row.availableModels || '',
    modelImage: row.modelImage || null,
    totalQuota: row.totalQuota || '',
    remainingQuota: row.remainingQuota || '',
    status: row.status || '可用',
    expiresAt: row.expiresAt || '',
    sortOrder: row.sortOrder ?? 0
  })
  formRef.value?.clearValidate()
  dialogVisible.value = true
}

function pickModelImage() {
  modelImageInput.value?.click()
}

function readModelImage(file: File) {
  if (!file.type.startsWith('image/')) {
    ElMessage.warning('请选择图片文件')
    return
  }
  if (file.size > 3 * 1024 * 1024) {
    ElMessage.warning('图片请控制在 3MB 以内')
    return
  }
  const reader = new FileReader()
  reader.onload = () => {
    form.modelImage = typeof reader.result === 'string' ? reader.result : null
  }
  reader.readAsDataURL(file)
}

function handleModelImageSelect(e: Event) {
  const input = e.target as HTMLInputElement
  const file = input.files?.[0]
  if (file) readModelImage(file)
  input.value = ''
}

function handleModelImagePaste(e: ClipboardEvent) {
  const file = [...(e.clipboardData?.files || [])].find(item => item.type.startsWith('image/'))
  if (!file) return
  e.preventDefault()
  readModelImage(file)
}

async function submit() {
  if (!formRef.value) return
  try {
    await formRef.value.validate()
  } catch {
    return
  }
  const payload: SaveWoolTokenRequest = { ...form }
  saving.value = true
  try {
    if (editing.value && editId.value != null) {
      await adminApi.updateWoolToken(editId.value, payload)
      ElMessage.success('已保存')
    } else {
      await adminApi.createWoolToken(payload)
      ElMessage.success('已新增 Token')
    }
    dialogVisible.value = false
    await loadTokens()
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || '操作失败')
  } finally {
    saving.value = false
  }
}

function openCcSwitchImport() {
  importText.value = ''
  importVisible.value = true
}

async function submitImport() {
  const payload = importText.value.trim()
  if (!payload) {
    ElMessage.warning('请先粘贴 CC Switch 配置内容')
    return
  }
  importing.value = true
  try {
    await adminApi.importWoolTokensFromCcSwitch(payload)
    importVisible.value = false
    ElMessage.success('CC Switch 导入成功')
    await loadTokens()
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || '导入失败')
  } finally {
    importing.value = false
  }
}

function openPush(row: WoolTokenRow) {
  pushRow.value = row
  pushMode.value = 'all'
  pushTargets.value = []
  pushGroupIds.value = []
  pushVisible.value = true
  if (!subscribers.value.length && !groups.value.length) loadPushTargets()
}

async function confirmPush() {
  if (!pushRow.value) return
  const opts: { emails?: string[]; groupIds?: number[] } = {}
  if (pushMode.value === 'pick') opts.emails = pushTargets.value
  if (pushMode.value === 'group') opts.groupIds = pushGroupIds.value
  pushing.value = true
  try {
    const res = await adminApi.pushWoolToken(pushRow.value.id, opts)
    const count = res.data?.data?.recipients ?? 0
    ElMessage.success(count > 0 ? `已推送给 ${count} 位订阅者` : '推送完成（当前无可推送邮箱或邮件服务未开启）')
    pushVisible.value = false
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || '推送失败')
  } finally {
    pushing.value = false
  }
}

// 开闸/关闸开关：开=可用，关=不可用
async function toggleGate(row: WoolTokenRow, on: boolean) {
  const status = on ? '可用' : '不可用'
  statusLoading[row.id] = true
  try {
    await adminApi.updateWoolTokenStatus(row.id, status)
    ElMessage.success(on ? '已开闸（可用）' : '已关闸（不可用）')
    await loadTokens()
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || '操作失败')
  } finally {
    statusLoading[row.id] = false
  }
}

async function setStatus(row: WoolTokenRow, command: string) {
  if (command === '__copy_cmdjson') return copyCmdJson(row)
  if (command === '__download') return downloadCmdJson(row)
  if (command === '__delete') return remove(row)
  if (row.status === command) return
  try {
    await adminApi.updateWoolTokenStatus(row.id, command)
    ElMessage.success(`已设为${command}`)
    await loadTokens()
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || '操作失败')
  }
}

async function remove(row: WoolTokenRow) {
  try {
    await ElMessageBox.confirm(`确定删除「${row.name}」这条 Token？`, '确认删除', { type: 'warning' })
  } catch {
    return
  }
  try {
    await adminApi.deleteWoolToken(row.id)
    ElMessage.success('已删除')
    await loadTokens()
  } catch {
    ElMessage.error('删除失败')
  }
}

onMounted(() => {
  loadTokens()
  loadPushTargets()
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
.token-cell { display: flex; align-items: center; gap: 6px; }
.token-text {
  font-family: 'Consolas', 'Monaco', monospace;
  font-size: 13px;
  background: #f4f4f5;
  color: #303133;
  padding: 2px 8px;
  border-radius: 6px;
  max-width: 200px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}
.quota-text { font-size: 13px; color: #303133; font-weight: 600; }
.url-text { font-size: 13px; color: #606266; word-break: break-all; }
.gate-cell { display: flex; flex-direction: column; align-items: center; gap: 4px; }
.form-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 0 16px; }
.model-image-editor { width: 100%; }
.model-image-input { display: none; }
.model-image-empty {
  width: 100%; min-height: 96px; border: 1px dashed #c0c4cc; border-radius: 8px;
  background: #fafafa; color: #606266; cursor: pointer; display: grid; place-items: center; gap: 4px;
}
.model-image-empty span { font-size: 14px; font-weight: 600; }
.model-image-empty small { color: #909399; }
.model-image-empty:hover { border-color: var(--el-color-primary, #409eff); color: var(--el-color-primary, #409eff); }
.model-image-preview { width: 100%; max-height: 220px; object-fit: contain; border-radius: 8px; border: 1px solid #ebeef5; background: #fafafa; }
.model-image-actions { display: flex; justify-content: flex-end; gap: 8px; margin-top: 8px; }
.push-picker {
  max-height: 240px;
  overflow-y: auto;
  padding: 10px 12px;
  border: 1px solid var(--el-border-color-lighter, #ebeef5);
  border-radius: 8px;
  background: var(--el-fill-color-lighter, #fafafa);
}
.push-item { display: block; margin: 4px 0; }
.push-remark { margin-left: 6px; color: #909399; font-size: 12px; }
.cmd-block { margin-top: 12px; }
.cmd-head { display: flex; align-items: center; justify-content: space-between; font-size: 13px; color: #606266; margin-bottom: 4px; }
.cmd-pre {
  margin: 0; padding: 12px 14px; border-radius: 8px; background: #1e1e2e; color: #e4e4e7;
  font-family: 'Consolas', 'Monaco', monospace; font-size: 13px; line-height: 1.6;
  overflow-x: auto; white-space: pre;
}
.codexpp-field { margin-top: 14px; }
.codexpp-label { font-size: 13px; font-weight: 600; color: #606266; margin-bottom: 6px; }
.codexpp-value {
  display: flex; align-items: center; justify-content: space-between; gap: 10px;
  padding: 8px 12px; border-radius: 8px; background: var(--el-fill-color-light, #f5f7fa);
}
.codexpp-value code {
  font-family: 'Consolas', 'Monaco', monospace; font-size: 13px; color: #303133;
  word-break: break-all; flex: 1;
}
.highlight-tip {
  margin-top: 16px; padding: 10px 14px; border-radius: 8px; font-size: 13px; line-height: 1.6;
  background: color-mix(in srgb, var(--el-color-primary, #409eff) 8%, transparent);
  color: #606266;
}
.highlight-tip a { color: var(--el-color-primary, #409eff); }
</style>
