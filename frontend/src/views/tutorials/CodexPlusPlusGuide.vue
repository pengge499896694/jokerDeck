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
                <p>即使在 API Key 模式下也能安装和使用 Codex 插件（官方版本仅在 Plus 订阅下可用），让你的编辑器功能更强大。</p>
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
                <h4>🪟 Windows</h4>
                <div class="code-block"><code># 下载安装包
curl -LO https://github.com/BigPizzaV3/CodexPlusPlus/releases/latest/download/CodexPlusPlus.msi
# 双击安装，按提示完成
# 启动 Codex++ Launcher</code></div>
              </div>
              <div class="sub-section">
                <h4>🍎 macOS</h4>
                <div class="code-block"><code># 下载 .dmg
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
                <div class="step-item"><strong>Step 2</strong> — 配置 API 提供商，选择 OpenAI 官方、Azure OpenAI 或国内中转服务，填入 Base URL 和 API Key</div>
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
  { q: '❓ 使用 Codex++ 会被封号吗？', a: 'Codex++ 是外部启动器，不修改 Codex 核心文件，仅在运行时注入增强功能。但建议你了解 OpenAI 使用条款，自行判断风险。' },
  { q: '❓ 是否支持 Linux？', a: '目前 Codex++ 主要支持 Windows 和 macOS。Linux 版本正在开发中。' },
  { q: '❓ 插件市场有哪些插件？', a: '包括代码审查、格式校验、Markdown 美化、AI 翻译、版本号自动生成等社区插件，持续更新中。' },
]
</script>

<style scoped>
.tutorial-page {
  position: relative;
  min-height: 100vh;
  background: var(--bg-primary);
  overflow-x: hidden;
}
.bg-grid {
  position: fixed; inset: 0; z-index: 0; pointer-events: none;
  background-image:
    linear-gradient(var(--grid-color) 1px, transparent 1px),
    linear-gradient(90deg, var(--grid-color) 1px, transparent 1px);
  background-size: 60px 60px;
}
.bg-orbs {
  position: fixed; inset: 0; z-index: 0; pointer-events: none;
  overflow: hidden;
}
.orb {
  position: absolute; border-radius: 50%; filter: blur(80px);
  animation: orbFloat 20s ease-in-out infinite; opacity: .8;
}
.orb-1 { width: 500px; height: 500px; top: -10%; left: -5%; background: radial-gradient(circle, var(--orb-1) 0%, transparent 70%); }
.orb-2 { width: 400px; height: 400px; bottom: -5%; right: -5%; background: radial-gradient(circle, var(--orb-2) 0%, transparent 70%); animation-delay: -8s; }
.orb-3 { width: 350px; height: 350px; top: 40%; right: 15%; background: radial-gradient(circle, color-mix(in srgb, var(--accent) 6%, transparent) 0%, transparent 70%); animation-delay: -14s; display: block; }
.glass {
  background: var(--glass-bg);
  backdrop-filter: blur(20px);
  -webkit-backdrop-filter: blur(20px);
  border: 1px solid var(--glass-border);
}
.glass-subtle {
  background: color-mix(in srgb, var(--glass-bg) 50%, transparent);
  backdrop-filter: blur(10px);
  border: 1px solid var(--border);
}
.tutorial-header {
  display: flex; align-items: center; gap: 20px; padding: 16px 24px;
  border-bottom: 1px solid var(--border); position: sticky; top: 0;
  z-index: 100; border-radius: 0;
}
.back-link {
  display: flex; align-items: center; gap: 6px; color: var(--text-secondary);
  font-weight: 600; font-size: 14px; transition: all .2s;
  white-space: nowrap; text-decoration: none;
}
.back-link:hover { color: var(--accent); transform: translateX(-2px); }
.header-center { display: flex; align-items: center; gap: 14px; flex: 1; justify-content: center; }
.header-icon { font-size: 28px; }
.header-info { text-align: center; }
.header-info h1 {
  margin: 0; font-size: 20px; font-weight: 800;
  background: linear-gradient(135deg, var(--accent), #a78bfa);
  -webkit-background-clip: text; -webkit-text-fill-color: transparent;
  background-clip: text;
}
.header-info p { margin: 2px 0 0; color: var(--text-secondary); font-size: 13px; }
.theme-btn {
  display: grid; place-items: center; width: 40px; height: 40px;
  border-radius: 12px; border: 1px solid var(--border);
  background: var(--glass-bg); color: var(--text-secondary);
  cursor: pointer; transition: all .3s; flex-shrink: 0;
}
.theme-btn:hover { border-color: var(--accent); color: var(--accent); }
.content { position: relative; z-index: 1; max-width: 1200px; margin: 0 auto; padding: 40px 20px 80px; }
.hero-section { text-align: center; margin-bottom: 36px; }
.section-label { font-size: 12px; font-weight: 700; letter-spacing: 3px; color: var(--text-muted); text-transform: uppercase; margin: 0 0 12px; }
.section-title { font-size: 28px; font-weight: 800; color: var(--text-primary); margin: 0 0 8px; letter-spacing: -.5px; }
.section-desc { color: var(--text-secondary); margin: 0 0 24px; font-size: 15px; }
.quick-stats { display: flex; justify-content: center; gap: 32px; flex-wrap: wrap; }
.quick-stats div { text-align: center; }
.quick-stats strong { display: block; font-size: 20px; font-weight: 800; color: var(--text-primary); }
.quick-stats span { font-size: 13px; color: var(--text-muted); }
.sections-list { display: grid; gap: 12px; }
.section-card { border-radius: 16px; overflow: hidden; }
.section-card-header {
  display: flex; align-items: center; gap: 12px; padding: 16px 20px;
  cursor: pointer; transition: background .2s; user-select: none;
}
.section-card-header:hover { background: color-mix(in srgb, var(--accent) 4%, transparent); }
.section-icon { font-size: 20px; flex-shrink: 0; }
.section-title-wrap { flex: 1; }
.section-title-text { display: block; font-size: 16px; color: var(--text-primary); }
.section-subtitle { display: block; font-size: 12px; color: var(--text-muted); margin-top: 2px; }
.section-chevron { color: var(--text-muted); transition: transform .3s; flex-shrink: 0; }
.section-chevron.open { transform: rotate(180deg); }
.section-card-body { padding: 0 20px 24px; }
.body-text { color: var(--text-secondary); line-height: 1.8; font-size: 15px; margin: 0 0 12px; }
.body-text strong { color: var(--text-primary); }
code {
  padding: 3px 8px; background: var(--accent-light); color: var(--accent);
  border-radius: 6px; font-size: 13px; font-family: 'Cascadia Code','Fira Code','Consolas',monospace;
  font-weight: 600;
}
.code-block {
  background: var(--code-bg); border: 1px solid var(--border); border-radius: 12px;
  padding: 16px 20px; overflow-x: auto; margin-bottom: 8px;
}
.code-block code {
  font-family: 'Cascadia Code','Fira Code','Consolas',monospace; font-size: 14px;
  color: var(--code-color); line-height: 1.8; white-space: pre; background: transparent; padding: 0;
}
.highlight-box {
  display: flex; align-items: flex-start; gap: 12px; padding: 16px 20px;
  border-radius: 12px; font-size: 14px; line-height: 1.6; color: var(--text-primary);
}
.highlight-box svg { flex-shrink: 0; margin-top: 2px; }
.glass-success {
  background: color-mix(in srgb, #2ecc71 8%, var(--glass-bg));
  border: 1px solid color-mix(in srgb, #2ecc71 20%, transparent);
}
.sub-section { margin-bottom: 20px; }
.sub-section h4 { font-size: 15px; font-weight: 700; color: var(--accent); margin: 0 0 8px; }
.sub-section p { color: var(--text-secondary); font-size: 14px; margin: 0 0 8px; line-height: 1.7; }
.steps-list { display: grid; gap: 8px; }
.step-item {
  padding: 10px 14px; background: var(--glass-bg); border: 1px solid var(--border);
  border-radius: 8px; font-size: 14px; color: var(--text-secondary); line-height: 1.6;
}
.step-item strong { color: var(--text-primary); }
.faq-item {
  padding: 14px 16px; border: 1px solid var(--border); border-radius: 10px;
  margin-bottom: 8px; background: var(--glass-bg);
}
.faq-item strong { color: var(--text-primary); font-size: 14px; }
.faq-item p { color: var(--text-secondary); margin: 6px 0 0; font-size: 14px; line-height: 1.7; }
.page-footer { text-align: center; padding: 32px 0 0; color: var(--text-muted); font-size: 13px; border-top: 1px solid var(--border); margin-top: 32px; }
.page-footer a { color: var(--accent); }
.cross-links { margin-top: 10px; display: flex; justify-content: center; gap: 16px; flex-wrap: wrap; font-size: 13px; }
.cross-links a { color: var(--accent); text-decoration: none; }
.cross-links a:hover { text-decoration: underline; }

@keyframes orbFloat {
  0%, 100% { transform: translate(0, 0) scale(1); }
  25% { transform: translate(30px, -40px) scale(1.1); }
  50% { transform: translate(-20px, 20px) scale(0.9); }
  75% { transform: translate(40px, 30px) scale(1.05); }
}

@media (max-width: 640px) {
  .tutorial-header { gap: 10px; padding: 12px 16px; }
  .header-info h1 { font-size: 16px; }
  .header-info p { font-size: 12px; }
  .section-title { font-size: 22px; }
  .quick-stats { gap: 16px; }
}
</style>
