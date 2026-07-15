<template>
  <div class="rich-editor" :class="{ focused }">
    <div class="re-toolbar">
      <button type="button" title="加粗" @mousedown.prevent="exec('bold')"><b>B</b></button>
      <button type="button" title="斜体" @mousedown.prevent="exec('italic')"><i>I</i></button>
      <button type="button" title="下划线" @mousedown.prevent="exec('underline')"><u>U</u></button>
      <span class="re-sep" />
      <button type="button" title="标题" @mousedown.prevent="exec('formatBlock', 'H3')">H</button>
      <button type="button" title="无序列表" @mousedown.prevent="exec('insertUnorderedList')">• 列表</button>
      <button type="button" title="有序列表" @mousedown.prevent="exec('insertOrderedList')">1. 列表</button>
      <button type="button" title="引用" @mousedown.prevent="exec('formatBlock', 'BLOCKQUOTE')">❝</button>
      <button type="button" title="代码块" @mousedown.prevent="insertCodeBlock">&lt;/&gt;</button>
      <button type="button" title="表格" @mousedown.prevent="insertTable">表格</button>
      <span class="re-sep" />
      <button type="button" title="插入链接" @mousedown.prevent="addLink">🔗 链接</button>
      <button type="button" title="插入图片" @mousedown.prevent="pickImage">🖼 图片</button>
      <button type="button" title="图片宽度 50%" @mousedown.prevent="resizeSelectedImage('50%')">图 50%</button>
      <button type="button" title="图片宽度 100%" @mousedown.prevent="resizeSelectedImage('100%')">图 100%</button>
      <button type="button" title="清除格式" @mousedown.prevent="exec('removeFormat')">✕ 清格式</button>
      <input ref="fileInput" type="file" accept="image/*" style="display:none" @change="onFile" />
    </div>
    <div
      ref="editable"
      class="re-body"
      contenteditable="true"
      :data-placeholder="placeholder"
      @input="onInput"
      @paste="onPaste"
      @click="onBodyClick"
      @focus="focused = true"
      @blur="focused = false"
    />
    <div class="re-hint">支持粘贴图片、代码块、表格；点中图片后可用「图 50% / 图 100%」调整显示宽度。</div>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref, watch } from 'vue'

const props = defineProps<{ modelValue: string; placeholder?: string }>()
const emit = defineEmits<{ (e: 'update:modelValue', v: string): void }>()

const editable = ref<HTMLDivElement>()
const fileInput = ref<HTMLInputElement>()
const focused = ref(false)
const selectedImage = ref<HTMLImageElement | null>(null)

onMounted(() => {
  if (editable.value) editable.value.innerHTML = props.modelValue || ''
})

// 外部值变化（如打开编辑）时同步，但避免打断正在输入
watch(() => props.modelValue, (v) => {
  if (editable.value && editable.value.innerHTML !== v && !focused.value) {
    editable.value.innerHTML = v || ''
  }
})

function emitChange() {
  emit('update:modelValue', editable.value?.innerHTML || '')
}

function onInput() { emitChange() }

function exec(cmd: string, val?: string) {
  document.execCommand(cmd, false, val)
  editable.value?.focus()
  emitChange()
}

function addLink() {
  const url = window.prompt('输入链接地址', 'https://')
  if (url) exec('createLink', url)
}

function insertHtml(html: string) {
  editable.value?.focus()
  document.execCommand('insertHTML', false, html)
  emitChange()
}

function insertCodeBlock() {
  const code = window.prompt('粘贴代码内容')
  if (code == null) return
  insertHtml(`<pre><code>${escapeHtml(code) || 'code'}</code></pre><p><br></p>`)
}

function insertTable() {
  const rows = Math.min(Math.max(Number(window.prompt('行数', '3')) || 3, 1), 10)
  const cols = Math.min(Math.max(Number(window.prompt('列数', '3')) || 3, 1), 8)
  const head = `<tr>${Array.from({ length: cols }, (_, i) => `<th>标题 ${i + 1}</th>`).join('')}</tr>`
  const body = Array.from({ length: Math.max(rows - 1, 0) }, () =>
    `<tr>${Array.from({ length: cols }, () => '<td><br></td>').join('')}</tr>`
  ).join('')
  insertHtml(`<table>${head}${body}</table><p><br></p>`)
}

function onBodyClick(e: MouseEvent) {
  const target = e.target
  selectedImage.value = target instanceof HTMLImageElement ? target : null
}

function resizeSelectedImage(width: string) {
  if (!selectedImage.value) {
    window.alert('请先点击正文里的图片，再调整宽度')
    return
  }
  selectedImage.value.style.width = width
  selectedImage.value.style.maxWidth = '100%'
  selectedImage.value.style.height = 'auto'
  emitChange()
}

function pickImage() { fileInput.value?.click() }

function onFile(e: Event) {
  const file = (e.target as HTMLInputElement).files?.[0]
  if (file) insertImageFile(file)
  ;(e.target as HTMLInputElement).value = ''
}

function escapeHtml(s: string) {
  return s.replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;')
}

// 把纯文本里的网址转成可点击超链接，其余文本原样保留
function linkify(text: string) {
  return escapeHtml(text)
    .replace(/(https?:\/\/[^\s<]+)/g, (m) => `<a href="${m}" target="_blank" rel="noopener noreferrer">${m}</a>`)
    .replace(/\r?\n/g, '<br>')
}

function onPaste(e: ClipboardEvent) {
  const data = e.clipboardData
  if (!data) return
  // 1) 优先处理粘贴图片
  for (const it of data.items) {
    if (it.type.startsWith('image/')) {
      e.preventDefault()
      const file = it.getAsFile()
      if (file) insertImageFile(file)
      return
    }
  }
  // 2) 纯文本（无 HTML）且含网址时，转成超链接插入；
  //    从网页复制带 HTML 的内容走默认粘贴，本身已自带链接
  const html = data.getData('text/html')
  const text = data.getData('text/plain')
  if (!html && text && /https?:\/\/[^\s<]+/.test(text)) {
    e.preventDefault()
    editable.value?.focus()
    document.execCommand('insertHTML', false, linkify(text))
    emitChange()
  }
}

// 插入前先把图片压缩、缩放到合理尺寸再转 base64 内嵌。
// 原图（尤其手机截图）动辄数 MB，base64 内嵌会让正文体积暴涨，导致后台
// 发布/编辑/加载都很卡；这里统一缩放到最长边 1280px、JPEG 质量 0.82，
// 一张几 MB 的图通常能压到几十~一两百 KB。
const MAX_EDGE = 1280
const JPEG_QUALITY = 0.82

function insertImageFile(file: File) {
  if (file.size > 12 * 1024 * 1024) {
    window.alert('图片过大（超过 12MB），请先压缩再插入')
    return
  }
  const reader = new FileReader()
  reader.onload = () => {
    const raw = reader.result as string
    compressDataUrl(raw, file.type).then((dataUrl) => {
      editable.value?.focus()
      insertHtml(`<img src="${dataUrl}" style="max-width:100%;height:auto;border-radius:8px;margin:8px 0;" />`)
    })
  }
  reader.readAsDataURL(file)
}

// 把 dataURL 图片按最长边缩放并重新编码；失败时退回原图，保证功能不受影响
function compressDataUrl(dataUrl: string, mime: string): Promise<string> {
  return new Promise((resolve) => {
    const img = new Image()
    img.onload = () => {
      const { width, height } = img
      const scale = Math.min(1, MAX_EDGE / Math.max(width, height))
      // 已经很小、且是常见有损格式时直接用原图，避免无谓再编码
      if (scale >= 1 && dataUrl.length < 300 * 1024) {
        resolve(dataUrl)
        return
      }
      const canvas = document.createElement('canvas')
      canvas.width = Math.round(width * scale)
      canvas.height = Math.round(height * scale)
      const ctx = canvas.getContext('2d')
      if (!ctx) { resolve(dataUrl); return }
      ctx.drawImage(img, 0, 0, canvas.width, canvas.height)
      // PNG 透明图保留 PNG，其余统一转 JPEG 以获得更小体积
      const keepPng = mime === 'image/png'
      try {
        const out = keepPng
          ? canvas.toDataURL('image/png')
          : canvas.toDataURL('image/jpeg', JPEG_QUALITY)
        // 若压缩后反而更大（少见），用原图
        resolve(out.length < dataUrl.length ? out : dataUrl)
      } catch {
        resolve(dataUrl)
      }
    }
    img.onerror = () => resolve(dataUrl)
    img.src = dataUrl
  })
}
</script>

<style scoped>
.rich-editor { border: 1px solid var(--el-border-color, #dcdfe6); border-radius: 8px; overflow: hidden; transition: border-color .2s; }
.rich-editor.focused { border-color: var(--el-color-primary, #409eff); }
.re-toolbar { display: flex; flex-wrap: wrap; gap: 4px; padding: 8px; background: #f7f8fa; border-bottom: 1px solid #ebeef5; }
.re-toolbar button {
  border: 1px solid transparent; background: transparent; border-radius: 6px;
  padding: 4px 10px; font-size: 13px; cursor: pointer; color: #4b5563; transition: all .15s;
}
.re-toolbar button:hover { background: #fff; border-color: #dcdfe6; color: var(--el-color-primary, #409eff); }
.re-sep { width: 1px; background: #dcdfe6; margin: 2px 4px; }
.re-body { min-height: 440px; max-height: 70vh; overflow-y: auto; padding: 24px 28px; font-size: 15px; line-height: 1.9; color: #1f2937; outline: none; }
.re-body:empty::before { content: attr(data-placeholder); color: #9ca3af; }
.re-body :deep(img) { max-width: 100%; border-radius: 8px; }
.re-body :deep(pre) { margin: 10px 0; padding: 12px 14px; border-radius: 8px; background: #111827; color: #e5e7eb; overflow-x: auto; line-height: 1.6; }
.re-body :deep(code) { font-family: 'Consolas', 'Monaco', monospace; }
.re-body :deep(table) { width: 100%; border-collapse: collapse; margin: 12px 0; table-layout: fixed; }
.re-body :deep(th), .re-body :deep(td) { border: 1px solid #d1d5db; padding: 8px 10px; vertical-align: top; word-break: break-word; }
.re-body :deep(th) { background: #f3f4f6; font-weight: 700; }
.re-body :deep(blockquote) { margin: 8px 0; padding: 8px 14px; border-left: 3px solid var(--el-color-primary, #409eff); background: #f3f4f6; color: #4b5563; }
.re-body :deep(h3) { font-size: 17px; margin: 12px 0 8px; }
.re-body :deep(a) { color: var(--el-color-primary, #409eff); }
.re-hint { padding: 6px 12px; font-size: 12px; color: #9ca3af; background: #fafafa; border-top: 1px solid #f0f0f0; }
</style>
