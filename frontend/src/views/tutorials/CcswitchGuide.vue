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
        <div class="header-icon">🔄</div>
        <div class="header-info">
          <h1>CC Switch 入门教程</h1>
          <p>跨平台 API 提供商切换工具 · 可视化配置 Claude / Codex / Gemini CLI</p>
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
        <p class="section-label">CC SWITCH GUIDE</p>
        <h2 class="section-title">CC Switch 入门教程</h2>
        <p class="section-desc">开源跨平台桌面工具 — 在 Claude Code / Codex CLI / Gemini CLI 之间无缝切换 API 提供商</p>
        <div class="quick-stats">
          <div><strong>🔄</strong><span>一键切换</span></div>
          <div><strong>🖥️</strong><span>跨平台桌面</span></div>
          <div><strong>🔌</strong><span>50+ 供应商</span></div>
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
                <strong>CC Switch</strong> 是一款<strong>开源跨平台</strong>桌面工具，让你在 Claude Code、OpenAI Codex CLI、Gemini CLI 等 AI 编程工具之间<strong>无缝切换 API 提供商</strong>，无需手动修改配置文件或重启终端。
              </p>
              <div class="highlight-box glass-success" style="margin-top: 12px;">
                <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                  <path d="M22 11.08V12a10 10 0 1 1-5.93-9.14" />
                  <polyline points="22 4 12 14.01 9 11.01" />
                </svg>
                <span><strong>完全开源免费</strong>：仅需准备各 API 提供商的密钥即可使用，支持 Windows / macOS / Linux</span>
              </div>
            </div>

            <!-- 核心功能 -->
            <div v-if="sec.id === 'features'">
              <div class="sub-section">
                <h4>⚡ 一键切换 API 提供商</h4>
                <p>内置 50+ 预设供应商（Anthropic、DeepSeek、GLM、Kimi、通义千问 等），点选即可切换，无需手动编辑配置文件。</p>
              </div>
              <div class="sub-section">
                <h4>🔄 Claude Code 切换</h4>
                <p>在 CC Switch 主界面中选择供应商后，需重启 Claude Code 终端才能生效。</p>
              </div>
              <div class="sub-section">
                <h4>🛠️ MCP 服务器 &amp; Skills 管理</h4>
                <p>统一可视化管理多个模型的 MCP 服务器配置和 Skills 文件，支持导入导出。</p>
              </div>
              <div class="sub-section">
                <h4>💻 系统托盘 &amp; 云同步</h4>
                <p>常驻系统托盘，一键切换；支持多设备配置云同步，团队协作更方便。</p>
              </div>
            </div>

            <!-- 安装方式 -->
            <div v-if="sec.id === 'install'">
              <div class="sub-section">
                <h4>🍎 macOS</h4>
                <div class="code-block"><code>brew install cc-switch</code></div>
                <p>也可从 GitHub Releases 下载 .dmg 安装包。</p>
              </div>
              <div class="sub-section">
                <h4>🪟 Windows</h4>
                <p>前往 <a href="https://github.com/farion1231/cc-switch/releases" target="_blank" style="color: var(--accent)">GitHub Releases</a> 下载 .msi 或 .exe 安装包。</p>
              </div>
              <div class="sub-section">
                <h4>🐧 Linux</h4>
                <div class="code-block"><code>chmod +x CC-Switch-*.AppImage
./CC-Switch-*.AppImage</code></div>
              </div>
            </div>

            <!-- 快速上手 -->
            <div v-if="sec.id === 'usage'">
              <div class="steps-list">
                <div class="step-item"><strong>Step 1</strong> — 启动 CC Switch，应用出现在系统托盘中。首次启动会弹出配置向导。</div>
                <div class="step-item"><strong>Step 2</strong> — 选择目标 CLI 工具与 API 提供商，在「密钥管理」中填入 API Key，支持多 Key 轮询。</div>
                <div class="step-item"><strong>Step 3</strong> — 打开终端使用 claude、codex 等命令。切换供应商后需重启终端会话即可生效。</div>
              </div>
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
        <p>基于 CC Switch 官方文档整理 · 2026-06</p>
        <div class="cross-links">
          <span>相关工具：</span>
          <RouterLink to="/tool/claude-setup">Claude 配置</RouterLink>
          <RouterLink to="/tool/ollama">Ollama</RouterLink>
          <RouterLink to="/tool/ai-search">AI 搜索</RouterLink>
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
  { id: 'intro', icon: '🔄', title: 'CC Switch 是什么', subtitle: '开源跨平台 API 切换工具' },
  { id: 'features', icon: '⚡', title: '核心功能', subtitle: '一键切换 / MCP 管理 / 系统托盘' },
  { id: 'install', icon: '📥', title: '安装方式', subtitle: 'macOS / Windows / Linux' },
  { id: 'usage', icon: '🚀', title: '快速上手', subtitle: '3 步开始使用 CC Switch' },
  { id: 'faq', icon: '❓', title: '常见问题', subtitle: '免费、重启、自定义等问题' },
]

const faqs = [
  { q: '❓ CC Switch 需要付费吗？', a: '完全开源免费。你只需要准备各 API 提供商的密钥即可。' },
  { q: '❓ 切换供应商后需要重启终端吗？', a: '需要。切换后在终端执行 Ctrl+C 重启 Claude Code 即可生效。' },
  { q: '❓ 支持自定义供应商吗？', a: '支持。你可以在设置中手动添加自定义 Base URL 和模型名称。' },
  { q: '❓ 是否支持命令行操作？', a: '支持。CC Switch 提供 CLI 模式，可在终端中直接执行 cc-switch set provider=deepseek 之类的命令。' },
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
.tool-compare { display: grid; gap: 8px; }
.tool-item {
  display: flex; flex-direction: column; gap: 4px; padding: 12px 16px;
  background: var(--glass-bg); border: 1px solid var(--border); border-radius: 10px;
}
.tool-item strong { color: var(--text-primary); font-size: 14px; }
.tool-item span { color: var(--text-secondary); font-size: 13px; line-height: 1.5; }
.tip-list { display: grid; gap: 10px; }
.tip-item {
  display: flex; gap: 12px; align-items: flex-start;
  padding: 12px 16px; background: var(--glass-bg); border: 1px solid var(--border); border-radius: 10px;
}
.tip-num {
  width: 28px; height: 28px; border-radius: 8px; background: var(--accent-gradient);
  color: #fff; display: grid; place-items: center; font-size: 14px; font-weight: 700; flex-shrink: 0;
}
.tip-item div { font-size: 14px; color: var(--text-secondary); line-height: 1.6; }
.tip-item div strong { color: var(--text-primary); }
.case-card { padding: 24px; border-radius: 16px; margin-top: 16px; }
.case-card h4 { font-size: 18px; font-weight: 700; color: var(--text-primary); margin: 0 0 16px; }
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
