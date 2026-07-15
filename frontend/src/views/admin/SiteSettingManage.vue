<template>
  <section>
    <div class="toolbar">
      <div>
        <h1 class="section-heading">网站介绍</h1>
        <p class="muted">配置前台「网站介绍」弹框的内容。访客在首页点「网站介绍」按钮时弹出，支持富文本、图片、链接。</p>
      </div>
    </div>

    <section class="data-panel">
      <el-form label-position="top" class="panel-body editor-panel" v-loading="loading">
        <el-form-item label="弹框标题">
          <el-input v-model="form.introTitle" size="large" placeholder="如：关于 JokerDeck" />
        </el-form-item>
        <el-form-item label="介绍正文（支持富文本、图片、链接）" class="editor-body-item">
          <RichEditor v-model="form.introContent" placeholder="介绍网站定位、能做什么、怎么用…" />
        </el-form-item>
        <div class="editor-actions">
          <el-button type="primary" :loading="saving" @click="submit">保存</el-button>
        </div>
        <p v-if="form.updatedAt" class="muted" style="margin-top: 8px">最后更新：{{ form.updatedAt }}</p>
      </el-form>
    </section>
  </section>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { adminApi } from '../../api/admin'
import RichEditor from '../../components/RichEditor.vue'

const loading = ref(false)
const saving = ref(false)
const form = ref({ introTitle: '网站介绍', introContent: '', updatedAt: '' })

async function load() {
  loading.value = true
  try {
    const res = await adminApi.siteSettings()
    if (res.data?.data) form.value = res.data.data
  } catch { /* 忽略 */ } finally {
    loading.value = false
  }
}

async function submit() {
  saving.value = true
  try {
    const res = await adminApi.saveSiteSettings({
      introTitle: form.value.introTitle,
      introContent: form.value.introContent
    })
    if (res.data?.data) form.value = res.data.data
    ElMessage.success('已保存网站介绍')
  } catch (e: any) {
    ElMessage.error(e?.response?.data?.message || '保存失败')
  } finally {
    saving.value = false
  }
}

onMounted(load)
</script>

<style scoped>
.toolbar { display: flex; justify-content: space-between; align-items: flex-start; gap: 10px; margin-bottom: 24px; }
.editor-panel { padding: 8px 4px; width: 100%; }
.editor-body-item { margin-bottom: 14px; }
.editor-body-item :deep(.el-form-item__content) { display: block; }
.editor-actions { display: flex; justify-content: flex-end; gap: 10px; margin-top: 12px; }
</style>
