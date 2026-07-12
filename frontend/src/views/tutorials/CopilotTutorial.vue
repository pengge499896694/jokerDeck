<template>
  <main class="tutorial-page">
    <div class="bg-grid" /><div class="bg-orbs"><div class="orb orb-1" /><div class="orb orb-2" /><div class="orb orb-3" /></div>
    <header class="tutorial-header glass">
      <RouterLink to="/" class="back-link"><svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M19 12H5M12 19l-7-7 7-7"/></svg>返回导航</RouterLink>
      <div class="header-center"><div class="header-icon">🐙</div><div class="header-info"><h1>GitHub Copilot 小白教程</h1><p>最主流 AI 编程助手 — 免费 2000 次补全 / Agent 模式 / Issue 转 PR</p></div></div>
      <button class="theme-btn" @click="toggleTheme" :title="themeLabel"><svg v-if="themeIcon==='sun'" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="5"/><path d="M12 1v2M12 21v2M4.22 4.22l1.42 1.42M18.36 18.36l1.42 1.42M1 12h2M21 12h2M4.22 19.78l1.42-1.42M18.36 5.64l1.42-1.42"/></svg><svg v-else width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z"/></svg></button>
    </header>
    <section class="content">
      <div class="hero-section"><p class="section-label">GITHUB COPILOT 教程</p><h2 class="section-title">5 分钟用上 GitHub Copilot</h2><p class="section-desc">注册 GitHub → 安装扩展 → 代码补全 / Chat / Agent — 全平台支持</p><div class="quick-stats"><div><strong>🆓</strong><span>免费版可用</span></div><div><strong>🤖</strong><span>Agent 模式</span></div><div><strong>🔌</strong><span>全 IDE 支持</span></div></div></div>
      <div class="sections-list">
        <div v-for="sec in sections" :key="sec.id" class="section-card glass glow-card">
          <div class="section-card-header" @click="toggleSection(sec.id)"><span class="section-icon">{{ sec.icon }}</span><div class="section-title-wrap"><strong class="section-title-text">{{ sec.title }}</strong><span class="section-subtitle">{{ sec.subtitle }}</span></div><svg class="section-chevron" :class="{open:openSections.includes(sec.id)}" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M6 9l6 6 6-6"/></svg></div>
          <div class="section-card-body" v-show="openSections.includes(sec.id)">

            <!-- 1. intro -->
            <div v-if="sec.id==='intro'">
              <p class="body-text"><strong>GitHub Copilot</strong> 是 GitHub（微软旗下）推出的 AI 编程助手，也是全球最早、使用最广泛的 AI 编码工具。它能在你写代码时实时补全，还能通过对话解答编程问题、自主完成多文件编辑，甚至把 GitHub Issue 自动变成 Pull Request。</p>
              <div class="compare-table"><div class="compare-row header"><span>对比</span><span>Cursor</span><span>Copilot</span></div><div class="compare-row"><span>免费版</span><span>有限</span><span>2000 次补全/月</span></div><div class="compare-row"><span>支持 IDE</span><span>仅 VS Code fork</span><span>VS Code/JetBrains/Xcode</span></div><div class="compare-row"><span>Agent 模式</span><span>✓</span><span>✓ (GA)</span></div><div class="compare-row"><span>Issue 转 PR</span><span>✗</span><span>✓ Coding Agent</span></div><div class="compare-row"><span>多模型</span><span>✓</span><span>✓ Claude/GPT/Gemini</span></div></div>
              <div class="tip-block" style="margin-top:12px;">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                <span><strong>核心优势</strong>：免费版即可使用 · 支持 VS Code / JetBrains / Xcode 全平台 · Coding Agent 自动 Issue→PR · 多模型切换</span>
              </div>
            </div>

            <!-- 2. plans -->
            <div v-if="sec.id==='plans'">
              <p class="body-text">GitHub Copilot 提供 5 个套餐，从免费到企业级全覆盖：</p>
              <div class="preset-table" style="margin-top:12px;">
                <div class="preset-row preset-4col header"><span>套餐</span><span>价格</span><span>补全</span><span>Premium 请求</span></div>
                <div class="preset-row preset-4col"><span>Free</span><span>$0</span><span>2000/月</span><span>50/月</span></div>
                <div class="preset-row preset-4col"><span>Pro</span><span>$10/月</span><span>无限</span><span>300/月</span></div>
                <div class="preset-row preset-4col"><span>Pro+</span><span>$39/月</span><span>无限</span><span>1500/月</span></div>
                <div class="preset-row preset-4col"><span>Business</span><span>$19/座/月</span><span>无限</span><span>300/座/月</span></div>
                <div class="preset-row preset-4col"><span>Enterprise</span><span>$39/座/月</span><span>无限</span><span>1000/座/月</span></div>
              </div>

              <h4 class="sub-h4" style="margin-top:16px;">Premium 请求模型倍率</h4>
              <div class="preset-table">
                <div class="preset-row preset-2col header"><span>模型</span><span>倍率</span></div>
                <div class="preset-row preset-2col"><span>GPT-5 mini / GPT-4.1 / GPT-4o（included）</span><span>0x（免费）</span></div>
                <div class="preset-row preset-2col"><span>Claude Sonnet 4.6 / GPT-5.5</span><span>1x</span></div>
                <div class="preset-row preset-2col"><span>Claude Opus 4.8</span><span>3x</span></div>
                <div class="preset-row preset-2col"><span>Fast Mode</span><span>30x</span></div>
                <div class="preset-row preset-2col"><span>Auto Model Selection（Chat）</span><span>0.9x（9折）</span></div>
              </div>

              <div class="tip-block" style="margin-top:12px;">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                <span><strong>省钱技巧</strong>：日常使用 included 模型（GPT-5 mini / GPT-4.1）倍率为 0，不消耗 Premium 请求。Chat 中使用 Auto Model Selection 享 9 折。</span>
              </div>
            </div>

            <!-- 3. install -->
            <div v-if="sec.id==='install'">
              <p class="body-text">Copilot 支持 VS Code、JetBrains、Xcode、Eclipse 等主流 IDE，安装过程非常简单：</p>
              <div class="steps-list">
                <div class="step-item"><strong>Step 1</strong> — 访问 <a href="https://github.com/features/copilot" target="_blank" style="color:var(--accent)">github.com/features/copilot</a>，登录 GitHub 账号</div>
                <div class="step-item"><strong>Step 2</strong> — 选择套餐（免费版直接可用，无需付费）；免费用户在网页选择套餐时选 <strong>Copilot Free</strong> 即可</div>
                <div class="step-item"><strong>Step 3</strong> — 在 VS Code 中安装 <strong>GitHub Copilot</strong> 和 <strong>GitHub Copilot Chat</strong> 扩展</div>
                <div class="step-item"><strong>Step 4</strong> — 点击扩展图标登录 GitHub 账号授权</div>
                <div class="step-item"><strong>Step 5</strong> — 开始写代码，Copilot 会自动补全</div>
              </div>

              <div class="ui-mockup" style="margin-top:16px;">
                <div class="mockup-ide">
                  <div class="mockup-ide-sidebar">
                    <div class="mockup-ide-sidebar-title">资源管理器</div>
                    <div class="mockup-ide-file">app.ts</div>
                    <div class="mockup-ide-file active">auth.ts</div>
                    <div class="mockup-ide-file">user.ts</div>
                  </div>
                  <div class="mockup-ide-main">
                    <div class="mockup-ide-tabs"><div class="mockup-ide-tab active">auth.ts</div></div>
                    <div class="mockup-ide-editor">
                      <div class="mockup-ide-line"><span class="mockup-ide-line-num">1</span><span class="mockup-ide-code"><span class="keyword">import</span> jwt <span class="keyword">from</span> <span class="string">'jsonwebtoken'</span></span></div>
                      <div class="mockup-ide-line"><span class="mockup-ide-line-num">2</span><span class="mockup-ide-code"></span></div>
                      <div class="mockup-ide-line"><span class="mockup-ide-line-num">3</span><span class="mockup-ide-code"><span class="keyword">export function</span> <span class="function">generateToken</span>(userId: <span class="keyword">string</span>) {</span></div>
                      <div class="mockup-ide-line"><span class="mockup-ide-line-num">4</span><span class="mockup-ide-code">  <span class="keyword">return</span> jwt.<span class="function">sign</span>({ userId }, SECRET, {</span></div>
                      <div class="mockup-ide-line"><span class="mockup-ide-line-num">5</span><span class="mockup-ide-code">    expiresIn: <span class="string">'7d'</span><span style="color:var(--accent);font-size:11px;margin-left:8px;">← Copilot 补全</span></span></div>
                      <div class="mockup-ide-line"><span class="mockup-ide-line-num">6</span><span class="mockup-ide-code">  })</span></div>
                      <div class="mockup-ide-line"><span class="mockup-ide-line-num">7</span><span class="mockup-ide-code">}</span></div>
                    </div>
                  </div>
                </div>
              </div>
              <p class="mockup-caption">VS Code — Copilot 实时代码补全</p>

              <h4 class="sub-h4" style="margin-top:16px;">JetBrains 安装</h4>
              <div class="steps-list">
                <div class="step-item"><strong>Step 1</strong> — 打开 Settings → Plugins → Marketplace</div>
                <div class="step-item"><strong>Step 2</strong> — 搜索 <strong>GitHub Copilot</strong>，点击 Install</div>
                <div class="step-item"><strong>Step 3</strong> — 重启 IDE，登录 GitHub 账号</div>
              </div>
            </div>

            <!-- 4. features -->
            <div v-if="sec.id==='features'">
              <p class="body-text">Copilot 已从代码补全工具进化为完整的 AI 编程平台：</p>

              <h4 class="sub-h4">代码补全</h4>
              <div class="feature-list">
                <div class="feature-item"><strong>行内补全</strong> — 输入时实时推荐单行、多行甚至整个函数</div>
                <div class="feature-item"><strong>Copilot Edits</strong> — 自然语言描述需求，跨多文件同时修改</div>
                <div class="feature-item"><strong>终端协助</strong> — 在终端中通过 Copilot 建议用自然语言描述需求生成命令</div>
              </div>

              <h4 class="sub-h4" style="margin-top:14px;">Copilot Chat</h4>
              <div class="feature-list">
                <div class="feature-item"><strong>对话编程</strong> — 按 <kbd>Ctrl+Alt+I</kbd>（Mac 为 <kbd>Ctrl+Cmd+I</kbd>）打开聊天，提问编程问题</div>
                <div class="feature-item"><strong>@workspace</strong> — 理解整个项目代码库，提供全局建议</div>
                <div class="feature-item"><strong>自定义指令</strong> — 创建 <code>.github/copilot-instructions.md</code> 设定编码规范</div>
              </div>

              <h4 class="sub-h4" style="margin-top:14px;">Agent 模式（GA）</h4>
              <div class="mode-grid" style="margin-top:8px;">
                <div class="mode-card">
                  <div class="mode-badge">Agent Mode</div>
                  <p>自主多步骤编码 Agent，自动决定修改哪些文件、运行终端命令、迭代修复错误。VS Code 和 JetBrains 均已 GA。</p>
                </div>
                <div class="mode-card">
                  <div class="mode-badge">Coding Agent</div>
                  <p>把 GitHub Issue 分配给 Copilot，它会在后台自主编写代码、运行测试、创建 PR 供审查。最先进的自动化。</p>
                </div>
              </div>

              <h4 class="sub-h4" style="margin-top:14px;">其他功能</h4>
              <div class="feature-list">
                <div class="feature-item"><strong>Agentic Code Review</strong> — AI 代码审查，收集项目上下文后提出修改建议</div>
                <div class="feature-item"><strong>GitHub Spark</strong> — 用自然语言描述应用，生成代码和实时预览（Pro+ / Enterprise）</div>
                <div class="feature-item"><strong>Knowledge Base</strong> — 团队文档让 Copilot 参照（Enterprise）</div>
                <div class="feature-item"><strong>Copilot CLI</strong> — 终端内 AI 补全 Shell 命令</div>
              </div>

              <div class="code-block" style="margin-top:12px;"><code># .github/copilot-instructions.md 示例
## 项目规范
- 使用 TypeScript strict 模式
- 组件使用函数式写法
- 使用 ESLint + Prettier
- 提交信息遵循 Conventional Commits</code></div>
            </div>

            <!-- 5. models -->
            <div v-if="sec.id==='models'">
              <p class="body-text">Copilot 支持多家公司的前沿模型，可在 Chat 中切换：</p>
              <div class="preset-table" style="margin-top:12px;">
                <div class="preset-row preset-3col header"><span>模型</span><span>供应商</span><span>倍率</span></div>
                <div class="preset-row preset-3col"><span>GPT-5 mini / GPT-4.1</span><span>OpenAI</span><span>0x（included）</span></div>
                <div class="preset-row preset-3col"><span>GPT-5.5</span><span>OpenAI</span><span>1x</span></div>
                <div class="preset-row preset-3col"><span>Claude Sonnet 4.6</span><span>Anthropic</span><span>1x</span></div>
                <div class="preset-row preset-3col"><span>Claude Opus 4.8</span><span>Anthropic</span><span>3x</span></div>
                <div class="preset-row preset-3col"><span>Gemini 3.1 Pro</span><span>Google</span><span>1x</span></div>
                <div class="preset-row preset-3col"><span>o3</span><span>OpenAI</span><span>1x</span></div>
              </div>

              <div class="tip-block" style="margin-top:12px;">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                <span><strong>模型选择建议</strong>：日常补全用 included 模型（免费）· 复杂 Agent 用 Claude Sonnet 4.6（1x）· 极致推理用 Claude Opus 4.8（3x）</span>
              </div>

              <h4 class="sub-h4" style="margin-top:16px;">支持平台</h4>
              <div class="app-grid">
                <div class="app-card"><div class="app-icon">💻</div><strong>VS Code</strong></div>
                <div class="app-card"><div class="app-icon">🧩</div><strong>JetBrains</strong></div>
                <div class="app-card"><div class="app-icon">🍎</div><strong>Xcode</strong></div>
                <div class="app-card"><div class="app-icon">🌐</div><strong>GitHub.com</strong></div>
                <div class="app-card"><div class="app-icon">📱</div><strong>GitHub Mobile</strong></div>
                <div class="app-card"><div class="app-icon">⌨️</div><strong>Windows Terminal</strong></div>
              </div>
            </div>

            <!-- 6. agent -->
            <div v-if="sec.id==='agent'">
              <p class="body-text"><strong>Coding Agent</strong> 是 Copilot 最强大的功能：把 GitHub Issue 分配给 Copilot，它会自主完成编码、测试、创建 PR。</p>

              <div class="steps-list">
                <div class="step-item"><strong>Step 1</strong> — 在 GitHub 创建 Issue，描述需求</div>
                <div class="step-item"><strong>Step 2</strong> — 在 Issue 页面点击 <strong>Assign to Copilot</strong></div>
                <div class="step-item"><strong>Step 3</strong> — Copilot 在后台自主工作：分析代码库 → 编写代码 → 运行测试</div>
                <div class="step-item"><strong>Step 4</strong> — 自动创建 Pull Request 供审查</div>
                <div class="step-item"><strong>Step 5</strong> — 你审查 PR，可要求 Copilot 修改</div>
              </div>

              <div class="ui-mockup" style="margin-top:16px;">
                <div class="mockup-app">
                  <div class="mockup-app-toolbar">
                    <div class="mockup-app-btn">←</div>
                    <div class="mockup-app-btn">→</div>
                    <div style="flex:1"></div>
                    <div class="mockup-app-btn">🐙 GitHub Issue #42</div>
                  </div>
                  <div class="mockup-app-content" style="padding:16px;">
                    <div style="background:var(--glass-bg);border:1px solid var(--border);border-radius:10px;padding:14px;margin-bottom:12px;">
                      <div style="display:flex;align-items:center;gap:8px;margin-bottom:8px;">
                        <span style="font-size:12px;padding:2px 8px;border-radius:100px;background:color-mix(in srgb,#3b82f6 12%,transparent);color:#3b82f6;">● Open</span>
                        <span style="font-size:12px;color:var(--text-muted);">#42 Add user login API</span>
                      </div>
                      <div style="font-size:13px;color:var(--text-secondary);">实现用户登录 API，包括 JWT 生成和密码验证</div>
                    </div>
                    <div style="background:color-mix(in srgb,var(--accent) 8%,transparent);border:1px solid var(--accent);border-radius:10px;padding:14px;">
                      <div style="display:flex;align-items:center;gap:8px;margin-bottom:8px;">
                        <span style="font-size:16px;">🤖</span>
                        <strong style="font-size:13px;color:var(--accent);">Copilot Coding Agent</strong>
                        <span style="font-size:11px;color:var(--text-muted);margin-left:auto;">工作中...</span>
                      </div>
                      <div style="font-size:12px;color:var(--text-secondary);line-height:1.8;">
                        ✓ 分析代码库结构<br>
                        ✓ 创建 auth.ts — JWT 生成与验证<br>
                        ✓ 创建 login.ts — 登录路由<br>
                        ✓ 编写单元测试 — 4 passed<br>
                        → 正在创建 Pull Request...
                      </div>
                    </div>
                  </div>
                </div>
              </div>
              <p class="mockup-caption">Coding Agent — Issue 自动转 PR</p>

              <div class="error-box" style="margin-top:12px"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><line x1="15" y1="9" x2="9" y2="15"/><line x1="9" y1="9" x2="15" y2="15"/></svg><span><strong>注意</strong>：Coding Agent 消耗 Premium 请求，1 个 session = 1 请求 × 模型倍率。建议用 Claude Sonnet（1x）而非 Opus（3x）控制成本。</span></div>
            </div>

            <!-- 7. faq -->
            <div v-if="sec.id==='faq'">
              <div v-for="faq in faqs" :key="faq.q" class="faq-item"><strong>{{ faq.q }}</strong><p>{{ faq.a }}</p></div>
            </div>

          </div>
        </div>
      </div>
      <footer class="page-footer"><p>基于 GitHub Copilot 官方文档整理 · 2026-06 · <a href="https://docs.github.com/en/copilot" target="_blank" style="color:var(--accent)">官方文档</a></p><div class="cross-links"><span>相关工具：</span><RouterLink to="/tool/cursor">Cursor</RouterLink><RouterLink to="/tool/deepseek">DeepSeek</RouterLink><RouterLink to="/tool/codex">Codex</RouterLink></div></footer>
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
  { id: 'intro', icon: '🐙', title: 'Copilot 是什么', subtitle: '最主流 AI 编程助手 · 全平台支持' },
  { id: 'plans', icon: '💰', title: '套餐与定价', subtitle: 'Free / Pro / Pro+ / Business / Enterprise' },
  { id: 'install', icon: '📦', title: '安装与配置', subtitle: 'VS Code · JetBrains · Xcode' },
  { id: 'features', icon: '⚡', title: '核心功能', subtitle: '补全 · Chat · Agent · Edits · CLI' },
  { id: 'models', icon: '🤖', title: '模型与平台', subtitle: 'GPT / Claude / Gemini · 倍率说明' },
  { id: 'agent', icon: '🤖', title: 'Coding Agent', subtitle: 'Issue 自动转 PR · 全流程' },
  { id: 'faq', icon: '❓', title: '常见问题', subtitle: '免费版 · 模型 · Agent · 成本' },
]
const faqs = [
  { q: '❓ Copilot 免费版够用吗？', a: '免费版每月 2000 次代码补全 + 50 次 Premium 请求（Chat/Agent）。日常轻度使用足够，included 模型（GPT-5 mini/GPT-4.1）不消耗 Premium 请求。' },
  { q: '❓ 和 Cursor 比哪个好？', a: 'Copilot 优势：免费版可用、支持全 IDE、Coding Agent 自动 Issue→PR。Cursor 优势：原生 Agent 体验更好、Max 模式 1M 上下文。两者可配合使用。' },
  { q: '❓ Premium 请求怎么消耗？', a: 'Chat 和 Agent 使用非 included 模型时消耗 Premium 请求。included 模型（GPT-5 mini/GPT-4.1/GPT-4o）倍率为 0，不消耗。Chat 中 Auto Model Selection 享 9 折。' },
  { q: '❓ Coding Agent 是什么？', a: '把 GitHub Issue 分配给 Copilot，它会在后台自主编码、测试、创建 PR。1 个 session = 1 Premium 请求 × 模型倍率。Pro 每月 300 次，Pro+ 每月 1500 次。' },
  { q: '❓ 支持哪些 IDE？', a: 'VS Code、JetBrains（IntelliJ/PyCharm/WebStorm 等）、Xcode、Eclipse，以及 GitHub.com 网页版、GitHub Mobile、Windows Terminal。' },
  { q: '❓ 学生能免费吗？', a: '通过 GitHub Education 认证的学生、教师和热门 OSS 维护者可免费使用 Pro 相当的功能。Premium 请求上限与 Pro 相同（300/月）。' },
  { q: '❓ 超过 Premium 上限怎么办？', a: '付费套餐超出后按 $0.04/次继续使用，不会中断。免费版用完后等待下月重置。可在设置中查看用量。' },
  { q: '❓ 代码会被用于训练吗？', a: 'Business 和 Enterprise 版本默认排除代码不用于训练。个人版可在设置中关闭数据共享。Copilot 遵循 Responsible AI 准则。' },
]
</script>
<style scoped>
/* 使用共享样式 */
</style>
