<template>
  <main class="tutorial-page">
    <div class="bg-grid" />
    <div class="bg-orbs">
      <div class="orb orb-1" />
      <div class="orb orb-2" />
      <div class="orb orb-3" />
    </div>

    <header class="tutorial-header glass">
      <RouterLink to="/" class="back-link">
        <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
          <path d="M19 12H5M12 19l-7-7 7-7" />
        </svg>
        返回导航
      </RouterLink>
      <div class="header-center">
        <div class="header-icon">⚡</div>
        <div class="header-info">
          <h1>Codex++ 入门教程</h1>
          <p>Codex 桌面版增强启动器 — 解锁插件 / 会话管理 / 多供应商</p>
        </div>
      </div>
      <button class="theme-btn" @click="toggleTheme" :title="themeLabel">
        <svg v-if="themeIcon === 'sun'" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
          <circle cx="12" cy="12" r="5" />
          <path d="M12 1v2M12 21v2M4.22 4.22l1.42 1.42M18.36 18.36l1.42 1.42M1 12h2M21 12h2M4.22 19.78l1.42-1.42M18.36 5.64l1.42-1.42" />
        </svg>
        <svg v-else width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
          <path d="M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z" />
        </svg>
      </button>
    </header>

    <section class="content">
      <!-- Hero -->
      <div class="hero-section">
        <p class="section-label">CODEX++ GUIDE</p>
        <h2 class="section-title">Codex++ 入门教程</h2>
        <p class="section-desc">Codex 桌面版增强启动器 — 解锁官方版本缺失的插件系统、会话管理、多供应商切换等实用功能</p>
        <div class="quick-stats">
          <div><strong>⚡</strong><span>插件解锁</span></div>
          <div><strong>💬</strong><span>会话管理</span></div>
          <div><strong>🔄</strong><span>多供应商</span></div>
        </div>
      </div>

      <!-- Sections -->
      <div class="sections-list">
        <div v-for="sec in sections" :key="sec.id" class="section-card glass glow-card">
          <div class="section-card-header" @click="toggleSection(sec.id)">
            <span class="section-icon">{{ sec.icon }}</span>
            <div class="section-title-wrap">
              <strong class="section-title-text">{{ sec.title }}</strong>
              <span class="section-subtitle">{{ sec.subtitle }}</span>
            </div>
            <svg class="section-chevron" :class="{ open: openSections.includes(sec.id) }" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <path d="M6 9l6 6 6-6" />
            </svg>
          </div>

          <div class="section-card-body" v-show="openSections.includes(sec.id)">

            <!-- 介绍 -->
            <div v-if="sec.id === 'intro'">
              <p class="body-text">
                <strong>Codex++</strong> 是 OpenAI Codex 桌面版的<strong>外部增强启动器（Launcher）</strong>，在保留原生 Codex 体验的基础上，解锁官方版本缺失的实用功能。
              </p>
              <div class="highlight-box glass-success" style="margin-top: 12px;">
                <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                  <path d="M22 11.08V12a10 10 0 1 1-5.93-9.14" />
                  <polyline points="22 4 12 14.01 9 11.01" />
                </svg>
                <span><strong>开源免费</strong>：项目地址 <a href="https://github.com/BigPizzaV3/CodexPlusPlus" target="_blank" style="color: var(--accent)">BigPizzaV3/CodexPlusPlus</a> · 所有安装包从 Releases 页面下载</span>
              </div>
            </div>

            <!-- 核心功能 -->
            <div v-if="sec.id === 'features'">
              <div class="sub-section">
                <h4>🔌 插件入口解锁</h4>
                <p>即使在 API Key 模式下也能安装和使用 Codex 插件（官方版本仅在 Plus 订阅下可用，截至 2026 年，以 OpenAI 官方策略为准），让你的编辑器功能更强大。</p>
              </div>
              <div class="sub-section">
                <h4>💬 会话删除 &amp; Markdown 导出</h4>
                <p>原生 Codex 不支持删除单个会话或导出对话记录。Codex++ 添加了右键删除、批量导出为 Markdown 功能。</p>
              </div>
              <div class="sub-section">
                <h4>🔄 中转注入模式</h4>
                <p>内置 API 中转代理，一键切换不同的 API 提供商（OpenAI / Azure / 国内中转等），无需修改环境变量。</p>
              </div>
              <div class="sub-section">
                <h4>📡 Provider Sync（供应商同步）</h4>
                <p>切换 API 供应商后，之前的旧会话仍然可见并可继续使用，不会因切换而丢失历史对话。</p>
              </div>
            </div>

            <!-- 安装方式 -->
            <div v-if="sec.id === 'install'">
              <div class="sub-section">
                <h4>📥 推荐方式：从 Releases 页面下载（小白首选）</h4>
                <div class="steps-list">
                  <div class="step-item"><strong>Step 1</strong> — 打开项目 <a href="https://github.com/BigPizzaV3/CodexPlusPlus/releases" target="_blank" style="color: var(--accent)">Releases 页面</a></div>
                  <div class="step-item"><strong>Step 2</strong> — 下载对应系统的文件（Windows 选 .msi，macOS 选 .dmg）</div>
                  <div class="step-item"><strong>Step 3</strong> — 双击下载的文件，按提示完成安装，然后启动 Codex++ Launcher（macOS 首次启动需在 系统设置 → 隐私与安全性 中允许）</div>
                </div>
              </div>
              <div class="highlight-box glass-warning" style="margin: 12px 0;">
                <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                  <path d="M10.29 3.86L1.82 18a2 2 0 0 0 1.71 3h16.94a2 2 0 0 0 1.71-3L13.71 3.86a2 2 0 0 0-3.42 0z" />
                  <line x1="12" y1="9" x2="12" y2="13" />
                  <line x1="12" y1="17" x2="12.01" y2="17" />
                </svg>
                <span>以项目 Releases 页面的实际文件名为准，直链可能因版本变化而失效。下方命令中的 <strong>latest/download</strong> 直链文件名如与实际不符会导致 404，请以页面显示为准。</span>
              </div>
              <div class="sub-section">
                <h4>🪟 Windows（可选：命令行下载）</h4>
                <div class="code-block"><code># 下载安装包（文件名以 Releases 页面为准）
curl -LO https://github.com/BigPizzaV3/CodexPlusPlus/releases/latest/download/CodexPlusPlus.msi
# 双击安装，按提示完成
# 启动 Codex++ Launcher</code></div>
              </div>
              <div class="sub-section">
                <h4>🍎 macOS（可选：命令行下载）</h4>
                <div class="code-block"><code># 下载 .dmg（文件名以 Releases 页面为准）
curl -LO https://github.com/BigPizzaV3/CodexPlusPlus/releases/latest/download/CodexPlusPlus.dmg
# 挂载并安装
open CodexPlusPlus.dmg
# 首次启动需在 系统设置 → 隐私与安全性 中允许</code></div>
              </div>
            </div>

            <!-- 快速上手 -->
            <div v-if="sec.id === 'usage'">
              <div class="steps-list">
                <div class="step-item"><strong>Step 1</strong> — 启动 Codex++ Launcher（不是直接启动 Codex 桌面版），Launcher 会先检测你的 Codex 安装状态</div>
                <div class="step-item"><strong>Step 2</strong> — 配置 API 提供商，选择 OpenAI 官方、Azure OpenAI 或国内中转服务，填入 Base URL 和 API Key。Base URL 和 API Key 来自你的 API 供应商 / 中转服务（在其后台获取），格式类似 https://... 和 sk-...</div>
                <div class="step-item"><strong>Step 3</strong> — 点击「启动 Codex」，Codex++ 会用你的配置自动启动 Codex 桌面版，你将看到插件市场、会话管理、供应商切换等额外功能</div>
              </div>
              <p class="body-text" style="margin-top: 8px;">GitHub 仓库：<a href="https://github.com/BigPizzaV3/CodexPlusPlus" target="_blank" style="color: var(--accent)">BigPizzaV3/CodexPlusPlus</a></p>
            </div>

            <!-- 常见问题 -->
            <div v-if="sec.id === 'faq'">
              <div v-for="faq in faqs" :key="faq.q" class="faq-item">
                <strong>{{ faq.q }}</strong>
                <p>{{ faq.a }}</p>
              </div>
            </div>

          </div>
        </div>
      </div>

      <footer class="page-footer">
        <p>基于 Codex++ 官方文档整理 · 2026-06</p>
        <div class="cross-links">
          <span>相关工具：</span>
          <RouterLink to="/tool/ollama">Ollama</RouterLink>
          <RouterLink to="/tool/cursor">Cursor</RouterLink>
          <RouterLink to="/tool/claude-setup">Claude 配置</RouterLink>
        </div>
      </footer>
    </section>
  </main>
</template>

<script setup lang="ts">
import { computed, ref } from 'vue'
import { useTheme } from '../../composables/useTheme'
import { useCodeCopy } from '../../composables/useCodeCopy'
import { useScrollReveal } from '../../composables/useScrollReveal'

const { toggle: toggleTheme, current } = useTheme()
useCodeCopy()
useScrollReveal('.section-card, .sub-section, .faq-item, .code-block')

const themeIcon = computed(() => current.value === 'dark' ? 'sun' : 'moon')
const themeLabel = computed(() => current.value === 'dark' ? '切换日间模式' : '切换暗黑模式')

const openSections = ref<string[]>(['intro'])

function toggleSection(id: string) {
  const idx = openSections.value.indexOf(id)
  if (idx >= 0) openSections.value.splice(idx, 1)
  else openSections.value.push(id)
}

const sections = [
  { id: 'intro', icon: '⚡', title: 'Codex++ 是什么', subtitle: '桌面版增强启动器，解锁实用功能' },
  { id: 'features', icon: '🔌', title: '核心功能', subtitle: '插件解锁 / 会话管理 / 多供应商切换' },
  { id: 'install', icon: '📥', title: '安装方式', subtitle: 'Windows / macOS 下载安装' },
  { id: 'usage', icon: '🚀', title: '快速上手', subtitle: '安装后 3 步开始使用' },
  { id: 'faq', icon: '❓', title: '常见问题', subtitle: '使用、兼容性等问题解答' },
]

const faqs = [
  { q: '❓ Codex++ 需要先安装 Codex 桌面版吗？', a: '建议先安装官方 Codex 桌面版，Codex++ Launcher 会检测并关联你的安装。如果你没有 Codex，Launcher 也会引导你下载。' },
  { q: '❓ 使用 Codex++ 会被封号吗？', a: 'Codex++ 是外部启动器，不修改 Codex 核心文件，仅在运行时注入增强功能。但需要提醒：使用第三方 / 非官方客户端本身存在账号风险，可能违反 OpenAI 使用条款，重要账号请谨慎使用，建议先用小号或测试账号评估后再决定。' },
  { q: '❓ 是否支持 Linux？', a: '目前 Codex++ 主要支持 Windows 和 macOS。Linux 版本正在开发中。' },
  { q: '❓ 插件市场有哪些插件？', a: '包括代码审查、格式校验、Markdown 美化、AI 翻译、版本号自动生成等社区插件，持续更新中。' },
]
</script>

<style scoped>
/* 使用共享样式，仅保留页面特有样式 */
</style>
