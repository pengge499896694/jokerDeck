<template>
  <div class="rich-editor" :class="{ focused }">
    <div class="re-toolbar">
      <button type="button" title="加粗" @mousedown.prevent="exec('bold')"><b>B</b></button>
      <button type="button" title="斜体" @mousedown.prevent="exec('italic')"><i>I</i></button>
      <button type="button" title="下划线" @mousedown.prevent="exec('underline')"><u>U</u></button>
      <span class="re-sep" />
      <button type="button" title="标题" @mousedown.prevent="exec('formatBlock', 'H3')">H</button>
      <button type="button" title="无序列表" @mousedown.prevent="exec('insertUnorderedList')">• 列表</button>
      <button type="button" title="引用" @mousedown.prevent="exec('formatBlock', 'BLOCKQUOTE')">❝</button>
      <span class="re-sep" />
      <button type="button" title="插入链接" @mousedown.prevent="addLink">🔗 链接</button>
      <button type="button" title="插入图片" @mousedown.prevent="pickImage">🖼 图片</button>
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
      @focus="focused = true"
      @blur="focused = false"
    />
    <div class="re-hint">支持粘贴图片（Ctrl+V），或点「图片」上传。图片会内嵌进正文。</div>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref, watch } from 'vue'

const props = defineProps<{ modelValue: string; placeholder?: string }>()
const emit = defineEmits<{ (e: 'update:modelValue', v: string): void }>()

const editable = ref<HTMLDivElement>()
const fileInput = ref<HTMLInputElement>()
const focused = ref(false)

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

function insertImageFile(file: File) {
  if (file.size > 3 * 1024 * 1024) {
    window.alert('图片过大，请压缩到 3MB 以内再插入')
    return
  }
  const reader = new FileReader()
  reader.onload = () => {
    const dataUrl = reader.result as string
    editable.value?.focus()
    document.execCommand('insertHTML', false, `<img src="${dataUrl}" style="max-width:100%;border-radius:8px;margin:8px 0;" />`)
    emitChange()
  }
  reader.readAsDataURL(file)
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
.re-body :deep(blockquote) { margin: 8px 0; padding: 8px 14px; border-left: 3px solid var(--el-color-primary, #409eff); background: #f3f4f6; color: #4b5563; }
.re-body :deep(h3) { font-size: 17px; margin: 12px 0 8px; }
.re-body :deep(a) { color: var(--el-color-primary, #409eff); }
.re-hint { padding: 6px 12px; font-size: 12px; color: #9ca3af; background: #fafafa; border-top: 1px solid #f0f0f0; }
</style>
