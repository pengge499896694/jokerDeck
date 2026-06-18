<template>
  <main class="tutorial-page">
    <div class="bg-grid" /><div class="bg-orbs"><div class="orb orb-1" /><div class="orb orb-2" /><div class="orb orb-3" /></div>
    <header class="tutorial-header glass">
      <RouterLink to="/" class="back-link"><svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M19 12H5M12 19l-7-7 7-7"/></svg>返回导航</RouterLink>
      <div class="header-center"><div class="header-icon">🖥️</div><div class="header-info"><h1>Cursor AI 编程教程</h1><p>2026 最火 AI 原生 IDE — 从安装到高效编码</p></div></div>
      <button class="theme-btn" @click="toggleTheme" :title="themeLabel"><svg v-if="themeIcon==='sun'" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="5"/><path d="M12 1v2M12 21v2M4.22 4.22l1.42 1.42M18.36 18.36l1.42 1.42M1 12h2M21 12h2M4.22 19.78l1.42-1.42M18.36 5.64l1.42-1.42"/></svg><svg v-else width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z"/></svg></button>
    </header>
    <section class="content">
      <div class="hero-section"><p class="section-label">CURSOR TUTORIAL</p><h2 class="section-title">Cursor AI 编程完全指南</h2><p class="section-desc">AI 原生 IDE — 全代码库感知、多文件编辑、自然语言重构，2026 年增长最快的编程工具</p><div class="quick-stats"><div><strong>🆓</strong><span>免费试用 Pro</span></div><div><strong>⚡</strong><span>AI 原生 IDE</span></div><div><strong>📦</strong><span>VS Code 迁移</span></div></div></div>
      <div class="sections-list">
        <div v-for="sec in sections" :key="sec.id" class="section-card glass glow-card">
          <div class="section-card-header" @click="toggleSection(sec.id)"><span class="section-icon">{{ sec.icon }}</span><div class="section-title-wrap"><strong class="section-title-text">{{ sec.title }}</strong><span class="section-subtitle">{{ sec.subtitle }}</span></div><svg class="section-chevron" :class="{open:openSections.includes(sec.id)}" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M6 9l6 6 6-6"/></svg></div>
          <div class="section-card-body" v-show="openSections.includes(sec.id)">
            <div v-if="sec.id==='intro'">
              <p class="body-text"><strong>Cursor</strong> 是 2026 年增长最快的 AI 编程工具，基于 VS Code 分支构建的 <strong>AI 原生 IDE</strong>。与 Copilot 作为插件不同，Cursor 把 AI 深度集成到编辑器的每一个角落——全代码库感知、多文件同时编辑、自然语言重构、一键应用 AI 建议。</p>
              <div class="compare-table"><div class="compare-row header"><span>对比</span><span>VS Code + Copilot</span><span>Cursor</span></div><div class="compare-row"><span>AI 集成</span><span>插件方式</span><span>原生内嵌</span></div><div class="compare-row"><span>上下文</span><span>当前文件</span><span>全代码库</span></div><div class="compare-row"><span>多文件编辑</span><span>不支持</span><span>Composer 一键</span></div><div class="compare-row"><span>价格</span><span>Copilot $10/月</span><span>Pro $20/月，免费试用</span></div></div>
            </div>
            <div v-if="sec.id==='install'">
              <p class="body-text">Cursor 支持 Windows/macOS/Linux，安装非常简单：</p>
              <div class="steps-list"><div class="step-item"><strong>Step 1</strong> — 访问 <a href="https://cursor.com" target="_blank" style="color:var(--accent)">cursor.com</a>，点击 Download 下载对应系统版本</div><div class="step-item"><strong>Step 2</strong> — 安装后打开，可选择「从 VS Code 导入设置」，自动迁移插件/主题/快捷键</div><div class="step-item"><strong>Step 3</strong> — 注册账号（支持 GitHub/Google），免费获得 Pro 试用额度</div><div class="step-item"><strong>Step 4</strong> — 打开你的项目文件夹，开始使用 AI 编程</div></div>
              <div class="terminal-preview"><div class="tp-header">终端 - Cursor 安装验证</div><div class="tp-body"><div class="tp-line"><span class="tp-prompt">$</span> cursor --version</div><div class="tp-line dim">Cursor 0.45.12</div><div class="tp-line" style="margin-top:8px"><span class="tp-prompt">$</span> cursor --help</div><div class="tp-line dim">Usage: cursor [options] [path...]</div><div class="tp-line answer">✓ Cursor 已成功安装</div></div></div>
              <div class="ui-mockup"><div class="mockup-ide"><div class="mockup-ide-sidebar"><div class="mockup-ide-sidebar-title">资源管理器</div><div class="mockup-ide-file active">main.ts</div><div class="mockup-ide-file">utils.ts</div><div class="mockup-ide-file">api.ts</div><div class="mockup-ide-file">package.json</div></div><div class="mockup-ide-main"><div class="mockup-ide-tabs"><div class="mockup-ide-tab active">main.ts</div><div class="mockup-ide-tab">utils.ts</div></div><div class="mockup-ide-editor"><div class="mockup-ide-line"><span class="mockup-ide-line-num">1</span><span class="mockup-ide-code"><span class="keyword">import</span> { createApp } <span class="keyword">from</span> <span class="string">'vue'</span></span></div><div class="mockup-ide-line"><span class="mockup-ide-line-num">2</span><span class="mockup-ide-code"><span class="keyword">import</span> App <span class="keyword">from</span> <span class="string">'./App.vue'</span></span></div><div class="mockup-ide-line"><span class="mockup-ide-line-num">3</span><span class="mockup-ide-code"></span></div><div class="mockup-ide-line"><span class="mockup-ide-line-num">4</span><span class="mockup-ide-code"><span class="comment">// 创建 Vue 应用</span></span></div><div class="mockup-ide-line"><span class="mockup-ide-line-num">5</span><span class="mockup-ide-code"><span class="keyword">const</span> app = <span class="function">createApp</span>(App)</span></div><div class="mockup-ide-line"><span class="mockup-ide-line-num">6</span><span class="mockup-ide-code">app.<span class="function">mount</span>(<span class="string">'#app'</span>)</span></div></div></div></div></div>
              <p class="mockup-caption">Cursor IDE 界面 — 与 VS Code 完全兼容</p>
              <div class="highlight-box glass-success" style="margin-top:12px"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M22 11.08V12a10 10 0 1 1-5.93-9.14"/><polyline points="22 4 12 14.01 9 11.01"/></svg><span><strong>免费提示</strong>：Cursor 的免费版提供每月 2000 次 AI 补全 + 50 次 Chat，足够日常学习使用。Pro 版 $20/月无限使用，支持 Claude / GPT-4o 等多模型。</span></div>
            </div>
            <div v-if="sec.id==='features'">
              <div class="sub-section"><h4>💬 Ctrl+L — AI Chat</h4><p>按 <kbd>Ctrl+L</kbd>（Mac: <kbd>Cmd+L</kbd>）打开 AI 对话窗口。选中代码后按 <kbd>Ctrl+L</kbd> 可直接针对选中代码提问。</p><div class="code-block"><code># 选中一段代码后按 Ctrl+L
"解释这段代码的作用"
"这段代码有潜在的性能问题吗？"
"帮我给这段代码添加注释"</code></div>
              <div class="ui-mockup"><div class="mockup-chat"><div class="mockup-chat-header">Cursor Chat — AI 助手</div><div class="mockup-chat-body"><div class="mockup-chat-msg user">解释这段代码的作用</div><div class="mockup-chat-msg ai">这段代码创建了一个 Vue 应用实例，并将其挂载到 DOM 中 id 为 #app 的元素上。使用了 Vue 3 的 createApp API...</div></div><div class="mockup-chat-input"><div class="mockup-chat-input-field">输入你的问题... (Ctrl+L)</div><div class="mockup-chat-send">发送</div></div></div></div>
              <p class="mockup-caption">Cursor AI Chat 界面 — 按 Ctrl+L 呼出</p></div>
              <div class="sub-section"><h4>✏️ Ctrl+K — AI 内联编辑</h4><p>选中代码后按 <kbd>Ctrl+K</kbd>（Mac: <kbd>Cmd+K</kbd>），直接在编辑器中用自然语言修改选中代码，AI 会生成 diff 供你确认。</p><div class="code-block"><code># 选中代码后按 Ctrl+K
"把这个函数改成 async/await 写法"
"给这段代码添加错误处理"
"用 TypeScript 重写这段"</code></div></div>
              <div class="sub-section"><h4>✏️ Tab — AI 自动补全</h4><p>Cursor 的 Tab 补全比 Copilot 更智能——它<strong>理解整个项目上下文</strong>，不仅补全当前行，还能预测你的下一步操作。按 <kbd>Tab</kbd> 接受建议，<kbd>Ctrl+→</kbd> 接受单词。</p></div>
              <div class="sub-section"><h4>🎼 Composer — 多文件编辑</h4><p>Cursor 的杀手锏——用自然语言描述需求，AI 同时修改多个文件。按 <kbd>Ctrl+I</kbd> 打开 Composer：</p><div class="code-block"><code>"给我项目添加用户登录功能，包括前端登录页面、后端 API 和数据库模型"
"把整个项目的 any 类型都换成具体类型"
"重构这个模块，拆分成更小的文件"</code></div></div>
              <div class="sub-section"><h4>🔍 @ 引用 — 精确上下文</h4><p>在 Chat 或 Composer 中用 <code>@</code> 引用文件、文件夹、函数、文档：<code>@src/api/users.ts</code>、<code>@docs/api.md</code>、<code>#settings</code>（项目设置）。AI 会自动读取这些引用作为上下文。</p></div>
            </div>
            <div v-if="sec.id==='workflow'">
              <div class="case-card glass-subtle"><h4>🚀 推荐工作流</h4>
                <div class="tip-list"><div class="tip-item"><span class="tip-num">1</span><div><strong>用 Chat 理解代码</strong> — 打开新项目先按 <kbd>Ctrl+K</kbd>：「这个项目是做什么的？目录结构怎样的？」</div></div><div class="tip-item"><span class="tip-num">2</span><div><strong>用 Composer 写代码</strong> — 按 <kbd>Ctrl+I</kbd>，用自然语言描述功能，AI 一次生成多个文件</div></div><div class="tip-item"><span class="tip-num">3</span><div><strong>用 Tab 加速开发</strong> — 写代码时 Tab 补全会自动根据上下文给出建议</div></div><div class="tip-item"><span class="tip-num">4</span><div><strong>用 @ 引用框架文档</strong> — 在 Cursor 设置中添加 Docs，@引用官方文档获取准确 API 用法</div></div></div></div>
              <div class="highlight-box glass-accent" style="margin-top:12px"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><path d="M12 16v-4M12 8h.01"/></svg><span><strong>从 VS Code 迁移</strong>：Cursor 兼容 VS Code 插件（部分需要重新安装），设置/主题/快捷键一键导入。唯一的区别是 AI 能力——你不需要离开编辑器去问 ChatGPT。</span></div>
              <div class="error-box" style="margin-top:12px"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><line x1="15" y1="9" x2="9" y2="15"/><line x1="9" y1="9" x2="15" y2="15"/></svg><span><strong>常见问题</strong>：如果 AI 功能无法使用，检查网络连接或尝试切换代理。部分企业网络可能限制 AI 服务访问。</span></div>
              <div class="solution-box"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M22 11.08V12a10 10 0 1 1-5.93-9.14"/><polyline points="22 4 12 14.01 9 11.01"/></svg><span><strong>解决方案</strong>：在 Cursor 设置中配置代理（Settings → Proxy），或切换到手机热点测试。国内用户推荐使用稳定的网络环境。</span></div>
            </div>
            <div v-if="sec.id==='faq'">
              <div v-for="faq in faqs" :key="faq.q" class="faq-item"><strong>{{ faq.q }}</strong><p>{{ faq.a }}</p></div>
            </div>
          </div>
        </div>
      </div>
      <footer class="page-footer"><p>基于 Cursor 官方文档与社区实践整理 · 2026-06</p><div class="cross-links"><span>相关工具：</span><RouterLink to="/tool/opencode">OpenCode</RouterLink><RouterLink to="/tool/codex">Codex</RouterLink><RouterLink to="/tool/ai-short-drama">AI 短剧</RouterLink></div></footer>
    </section>
  </main>
</template>
<script setup lang="ts">
import { computed, ref } from 'vue'
import { useTheme } from '../../composables/useTheme'
import { useCodeCopy } from '../../composables/useCodeCopy'
import { useScrollReveal } from '../../composables/useScrollReveal'
const theme = useTheme()
useCodeCopy()
useScrollReveal('.section-card, .sub-section, .faq-item, .code-block')
const toggleTheme = theme.toggle
const themeIcon = computed(() => theme.current.value === 'dark' ? 'sun' : 'moon')
const themeLabel = computed(() => theme.current.value === 'dark' ? '切换日间模式' : '切换暗黑模式')
const openSections = ref(['intro'])
function toggleSection(id: string) { const i = openSections.value.indexOf(id); if (i >= 0) openSections.value.splice(i, 1); else openSections.value.push(id) }
const sections = [
  { id: 'intro', icon: '🖥️', title: 'Cursor 是什么', subtitle: 'AI 原生 IDE 的优势与特点' },
  { id: 'install', icon: '📥', title: '安装与初始设置', subtitle: '从下载到导入 VS Code 设置' },
  { id: 'features', icon: '⚡', title: '核心功能详解', subtitle: 'Chat / Tab / Composer / @ 引用' },
  { id: 'workflow', icon: '🚀', title: '推荐工作流', subtitle: '从理解代码到高效开发的 4 步法' },
  { id: 'faq', icon: '❓', title: '常见问题', subtitle: '价格、迁移、功能相关问题' },
]
const faqs = [
  { q: '❓ Cursor 免费吗？', a: '免费版每月 2000 次 AI 补全 + 50 次 Chat + 20 次 Composer。Pro 版 $20/月无限使用，支持 Claude/GPT-4o。学生可申请 GitHub Education 折扣。' },
  { q: '❓ 和 VS Code + Copilot 比哪个好？', a: 'Cursor 的 AI 集成更深：全代码库感知（不只是当前文件）、Composer 多文件编辑、@ 引用精确上下文。Copilot 的优势是 GitHub 生态整合。建议都试试。' },
  { q: '❓ VS Code 的插件还能用吗？', a: '大部分 VS Code 插件兼容，但部分需要重新安装。Cursor 有独立的插件市场。设置/主题/快捷键可以一键从 VS Code 导入。' },
  { q: '❓ 支持中文吗？', a: '界面支持中文，AI 对话也支持中文。建议代码相关用英文提问（AI 对英文理解更好），但功能描述用中文完全没问题。' },
  { q: '❓ 对电脑配置有要求吗？', a: '与 VS Code 基本一致，4GB 内存即可流畅运行。AI 功能在云端运行，不消耗本地算力，但需要稳定的网络连接。' },
]
</script>
<style scoped>
/* 使用共享样式，仅保留页面特有样式 */
</style>
