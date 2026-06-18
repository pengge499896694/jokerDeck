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
        <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M19 12H5M12 19l-7-7 7-7"/></svg>
        返回导航
      </RouterLink>
      <div class="header-center">
        <div class="header-icon">🤖</div>
        <div class="header-info">
          <h1>OpenCode 完全教程</h1>
          <p>从安装到精通 — AI 编程代理完整指南</p>
        </div>
      </div>
      <button class="theme-btn" @click="toggleTheme" :title="themeLabel">
        <svg v-if="themeIcon === 'sun'" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="5"/><path d="M12 1v2M12 21v2M4.22 4.22l1.42 1.42M18.36 18.36l1.42 1.42M1 12h2M21 12h2M4.22 19.78l1.42-1.42M18.36 5.64l1.42-1.42"/></svg>
        <svg v-else width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z"/></svg>
      </button>
    </header>

    <section class="content">
      <div class="hero-section">
        <p class="section-label">OPENCODE TUTORIAL</p>
        <h2 class="section-title">OpenCode 完全教程</h2>
        <p class="section-desc">AI 编程代理 — 理解项目、执行任务、自动 coding</p>
        <div class="quick-stats">
          <div><strong>开源</strong><span>MIT 协议</span></div>
          <div><strong>跨平台</strong><span>macOS / Linux / Windows</span></div>
          <div><strong>多模型</strong><span>Claude / GPT / Gemini 等</span></div>
        </div>
      </div>

      <div class="sections-list">
        <div v-for="(sec, idx) in sections" :key="sec.id" class="section-card glass glow-card">
          <div class="section-card-header" @click="toggleSection(sec.id)">
            <span class="section-icon">{{ sec.icon }}</span>
            <div class="section-title-wrap">
              <strong class="section-title-text">{{ sec.title }}</strong>
              <span class="section-subtitle">{{ sec.subtitle }}</span>
            </div>
            <svg class="section-chevron" :class="{ open: openSections.includes(sec.id) }" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M6 9l6 6 6-6"/></svg>
          </div>
          <div class="section-card-body" v-show="openSections.includes(sec.id)">

            <!-- 1. 简介 -->
            <div v-if="sec.id === 'intro'">
              <p class="body-text">OpenCode 是一个<strong>开源的 AI 编程代理（Agent）</strong>，运行在终端中。它不是简单的代码补全工具，而是能<strong>理解整个项目上下文</strong>并<strong>自动执行开发任务</strong>的智能体。</p>
              <div class="compare-table">
                <div class="compare-row header"><span>特性</span><span>聊天式 AI</span><span>Copilot</span><span>OpenCode</span></div>
                <div class="compare-row"><span>交互方式</span><span>对话窗口</span><span>IDE 插件</span><span>终端 CLI</span></div>
                <div class="compare-row"><span>文件访问</span><span>手动上传</span><span>当前文件</span><span>自动读取项目</span></div>
                <div class="compare-row"><span>执行能力</span><span>仅文本</span><span>仅代码</span><span>执行命令/改文件</span></div>
                <div class="compare-row"><span>上下文</span><span>有限对话</span><span>局部代码</span><span>项目级理解</span></div>
              </div>
              <p class="body-text" style="margin-top:16px">运行在终端中，提供 TUI（终端界面）、CLI 命令和 Web 三种使用方式。</p>
              <p class="source-link">参考：<a href="https://opencode.ai/docs/zh-cn" target="_blank">OpenCode 官方文档</a> (MIT 开源)</p>
            </div>

            <!-- 2. 安装 -->
            <div v-if="sec.id === 'install'">
              <p class="body-text">OpenCode 提供多种安装方式：</p>
              <div class="tabs-bar">
                <button v-for="t in ['macOS/Linux','Windows','npm','Docker']" :key="t" :class="['tab-btn',{active:installTab===t}]" @click="installTab=t">{{ t }}</button>
              </div>
              <div class="code-block" v-if="installTab==='macOS/Linux'"><code># 一键安装脚本（推荐）<br>curl -fsSL https://opencode.ai/install | bash<br><br># 或使用 Homebrew<br>brew install anomalyco/tap/opencode<br><br># Arch Linux<br>sudo pacman -S opencode</code></div>
              <div class="code-block" v-if="installTab==='Windows'"><code># 推荐：使用 WSL<br># 详见 https://opencode.ai/docs/windows-wsl<br><br># 使用 Chocolatey<br>choco install opencode<br><br># 使用 Scoop<br>scoop install opencode<br><br># 或通过 npm 安装<br>npm install -g opencode-ai</code></div>
              <div class="code-block" v-if="installTab==='npm'"><code># 使用 npm<br>npm install -g opencode-ai<br><br># 使用 pnpm<br>pnpm install -g opencode-ai<br><br># 使用 yarn<br>yarn global add opencode-ai<br><br># 使用 bun<br>bun install -g opencode-ai</code></div>
              <div class="code-block" v-if="installTab==='Docker'"><code>docker run -it --rm ghcr.io/anomalyco/opencode</code></div>
              <p class="section-note">安装完成后运行 <code>opencode --version</code> 确认成功。</p>
              <p class="section-note" style="margin-top:4px">💡 管理 Node.js 版本推荐使用 <strong>nvm</strong>（<a href="https://github.com/nvm-sh/nvm" target="_blank" style="color:var(--accent)">macOS/Linux</a> / <a href="https://github.com/coreybutler/nvm-windows" target="_blank" style="color:var(--accent)">Windows</a>）：<code>nvm install 20 &amp;&amp; nvm use 20</code></p>
            </div>

            <!-- 3. 配置提供商 -->
            <div v-if="sec.id === 'config'">
              <p class="body-text">配置 LLM 提供商 API 密钥。在 TUI 中运行 <code>/connect</code> 命令或直接编辑配置文件。</p>
              <div class="tabs-bar">
                <button v-for="t in provs" :key="t.key" :class="['tab-btn',{active:provTab===t.key}]" @click="provTab=t.key">{{ t.label }}</button>
              </div>
              <div class="code-block"><code>{{ provCodes[provTab] }}</code></div>
              <p class="section-note">配置文件位置：<code>~/.config/opencode/config.json</code>（macOS/Linux）或 <code>%APPDATA%/opencode/config.json</code>（Windows）</p>
            </div>

            <!-- 4. 初始化 -->
            <div v-if="sec.id === 'init'">
              <p class="body-text">进入项目目录，运行 OpenCode 并初始化：</p>
              <div class="code-block"><code>cd /path/to/your-project<br>opencode<br><br># 在 TUI 中运行<br>/init</code></div>
              <p class="section-note">这会生成 <code>AGENTS.md</code> 文件，记录项目结构、技术栈和编码规范。<strong>建议提交到 Git</strong>，以便团队成员共享项目上下文。</p>
            </div>

            <!-- 5. 基本使用 -->
            <div v-if="sec.id === 'usage'">
              <div class="sub-section">
                <h4>提问代码</h4>
                <p>用自然语言询问代码逻辑：</p>
                <div class="code-block"><code>opencode "这个函数是怎么处理认证的？"<br><br># 在 TUI 中用 @ 搜索文件<br>"@src/api/index.ts 里的认证逻辑是什么？"</code></div>
              </div>
              <div class="sub-section">
                <h4>要求修改</h4>
                <p>直接描述你想要的变更：</p>
                <div class="code-block"><code>opencode "把这段改成 async/await 写法"<br><br>opencode "给 /settings 路由添加认证，参考 @src/auth.ts 的实现"</code></div>
              </div>
              <div class="sub-section">
                <h4>Plan / Build 模式</h4>
                <p>按 Tab 键在计划模式和构建模式之间切换：</p>
                <div class="code-block"><code># 计划模式 — AI 只出方案不修改代码<br>opencode plan "添加用户注册功能"<br><br># 构建模式 — AI 执行实现<br>opencode build plan.md</code></div>
              </div>
              <div class="sub-section">
                <h4>撤销 / 重做</h4>
                <div class="code-block"><code>opencode /undo   # 撤销上一步修改<br>opencode /redo   # 重做被撤销的修改</code></div>
              </div>
            </div>

            <!-- 6. 分享 -->
            <div v-if="sec.id === 'share'">
              <p class="body-text">与团队成员分享当前对话：</p>
              <div class="code-block"><code>opencode /share</code></div>
              <p class="section-note">这会生成一个链接并复制到剪贴板。接收者打开链接即可查看完整对话。对话默认<strong>不会</strong>被自动分享。</p>
            </div>

            <!-- 7. TUI 终端界面 -->
            <div v-if="sec.id === 'tui'">
              <p class="body-text">OpenCode 的 TUI（终端用户界面）提供了丰富的交互功能：</p>
              <ul class="text-list">
                <li><strong>多标签对话</strong> — 同时管理多个独立对话</li>
                <li><strong>文件搜索</strong> — 使用 <code>@</code> 快速搜索项目文件</li>
                <li><strong>图片拖放</strong> — 将截图拖入终端作为上下文</li>
                <li><strong>斜杠命令</strong> — <code>/init</code>、<code>/undo</code>、<code>/share</code> 等快捷操作</li>
                <li><strong>模式切换</strong> — Tab 键切换 Plan/Build 模式</li>
                <li><strong>提供商切换</strong> — <code>/connect</code> 命令切换不同模型</li>
              </ul>
            </div>

            <!-- 8. 个性化 -->
            <div v-if="sec.id === 'customize'">
              <div class="two-col">
                <div class="col">
                  <h4>主题</h4>
                  <p>切换终端配色方案：</p>
                  <div class="code-block"><code>opencode theme</code></div>
                </div>
                <div class="col">
                  <h4>快捷键</h4>
                  <p>自定义键盘快捷键：</p>
                  <div class="code-block"><code># 编辑 keybindings.json<br>~/.config/opencode/keybindings.json</code></div>
                </div>
              </div>
              <div class="two-col">
                <div class="col">
                  <h4>自定义命令</h4>
                  <p>创建快捷命令：</p>
                  <div class="code-block"><code># opencode.json<br>{ "commands": { "test": "npm run test" } }<br><br># 使用<br>opencode /test</code></div>
                </div>
                <div class="col">
                  <h4>格式化工具</h4>
                  <p>配置自动格式化：</p>
                  <div class="code-block"><code># opencode.json<br>{ "formatters": { "*.ts": "prettier" } }</code></div>
                </div>
              </div>
            </div>

            <!-- 9. 进阶配置 -->
            <div v-if="sec.id === 'advanced'">
              <div class="two-col">
                <div class="col">
                  <h4>MCP 服务器</h4>
                  <p>通过 MCP 协议集成外部工具和 API：</p>
                  <div class="code-block"><code>{ "mcpServers": { "my-api": { "command": "node", "args": ["server.js"] } } }</code></div>
                </div>
                <div class="col">
                  <h4>LSP 服务器</h4>
                  <p>集成语言服务器获取实时诊断：</p>
                  <div class="code-block"><code>{ "lsp": { "typescript": { "command": "typescript-language-server" } } }</code></div>
                </div>
              </div>
              <div class="two-col">
                <div class="col">
                  <h4>规则 (Rules)</h4>
                  <p>在 AGENTS.md 中定义编码规则：</p>
                  <div class="code-block"><code>## Rules<br>- 使用 TypeScript 严格模式<br>- 所有函数必须写 JSDoc<br>- 优先使用函数式组件</code></div>
                </div>
                <div class="col">
                  <h4>Skills</h4>
                  <p>安装社区技能扩展功能：</p>
                  <div class="code-block"><code># 在 TUI 中运行<br>/skills<br><br># 或从 opencode.json 引用<br>{ "skills": ["skill-name"] }</code></div>
                </div>
              </div>
            </div>

            <!-- 10. 使用场景 -->
            <div v-if="sec.id === 'scenarios'">
              <div class="scenario-card" v-for="sc in scenarios" :key="sc.title">
                <h4>{{ sc.title }}</h4>
                <p>{{ sc.desc }}</p>
                <div class="code-block"><code>{{ sc.code }}</code></div>
              </div>
            </div>

            <!-- 11. FAQ -->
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
        <p>基于 <a href="https://opencode.ai/docs/zh-cn" target="_blank">OpenCode 官方文档</a> 编写 (MIT 开源协议) &mdash; 教程内容为原创</p>
        <div class="cross-links">
          <span>相关工具：</span>
          <RouterLink to="/tool/ccswitch">CC Switch</RouterLink>
          <RouterLink to="/tool/codexpp">Codex++</RouterLink>
          <RouterLink to="/tool/claude-setup">Claude 配置</RouterLink>
          <RouterLink to="/tool/ai-short-drama">AI 短剧制作</RouterLink>
        </div>
      </footer>
    </section>
  </main>
</template>

<script setup lang="ts">
import { computed, reactive, ref } from 'vue'
import { useTheme } from '../../composables/useTheme'
import { useCodeCopy } from '../../composables/useCodeCopy'
import { useScrollReveal } from '../../composables/useScrollReveal'

const theme = useTheme()
useCodeCopy()
useScrollReveal('.section-card, .sub-section, .scenario-card, .faq-item, .code-block')
const toggleTheme = theme.toggle
const themeIcon = computed(() => theme.current.value === 'dark' ? 'sun' : 'moon')
const themeLabel = computed(() => theme.current.value === 'dark' ? '切换日间模式' : '切换暗黑模式')

const openSections = ref(['intro'])
const installTab = ref('macOS/Linux')
const provTab = ref('zen')

function toggleSection(id: string) {
  const i = openSections.value.indexOf(id)
  if (i >= 0) openSections.value.splice(i, 1)
  else openSections.value.push(id)
}

const sections = [
  { id: 'intro', icon: '🤖', title: 'OpenCode 简介', subtitle: '了解 AI 编程代理的概念与优势' },
  { id: 'install', icon: '📥', title: '安装 OpenCode', subtitle: '多种安装方式，覆盖所有平台' },
  { id: 'config', icon: '🔑', title: '配置 AI 提供商', subtitle: '设置 API 密钥与模型' },
  { id: 'init', icon: '🚀', title: '初始化项目', subtitle: '生成 AGENTS.md，建立项目上下文' },
  { id: 'usage', icon: '💡', title: '基本使用', subtitle: '提问、修改、Plan/Build、撤销/重做' },
  { id: 'share', icon: '📤', title: '分享对话', subtitle: '与团队共享 AI 对话记录' },
  { id: 'tui', icon: '🖥️', title: 'TUI 终端界面', subtitle: '标签对话、文件搜索、拖放图片' },
  { id: 'customize', icon: '🎨', title: '个性化设置', subtitle: '主题、快捷键、自定义命令、格式化' },
  { id: 'advanced', icon: '⚙️', title: '进阶配置', subtitle: 'MCP、LSP、Rules、Skills' },
  { id: 'scenarios', icon: '📋', title: '实战场景', subtitle: '常见开发场景的最佳实践' },
  { id: 'faq', icon: '❓', title: '常见问题', subtitle: '安装、配置、使用中的问题汇总' },
]

const provs = [
  { key: 'zen', label: 'OpenCode Zen（推荐）' },
  { key: 'anthropic', label: 'Anthropic Claude' },
  { key: 'openai', label: 'OpenAI' },
  { key: 'gemini', label: 'Google Gemini' },
  { key: 'deepseek', label: 'DeepSeek' },
]

const provCodes: Record<string, string> = {
  zen: JSON.stringify({ provider: 'opencode-zen' }, null, 2),
  anthropic: JSON.stringify({ provider: 'anthropic', apiKey: 'sk-ant-xxxxxxxx' }, null, 2),
  openai: JSON.stringify({ provider: 'openai', apiKey: 'sk-xxxxxxxx' }, null, 2),
  gemini: JSON.stringify({ provider: 'gemini', apiKey: 'AIzaxxxxxxxx' }, null, 2),
  deepseek: JSON.stringify({ provider: 'deepseek', apiKey: 'sk-xxxxxxxx' }, null, 2),
}

const scenarios = [
  { title: '理解遗留代码', desc: '接手旧项目时，让 OpenCode 帮你分析代码结构', code: 'opencode "分析 @src/legacy 目录下的代码结构，找出主要模块和依赖关系"' },
  { title: '添加新功能', desc: '先在 Plan 模式下设计，再切换到 Build 模式执行', code: 'opencode plan "为博客添加标签分类功能"\n# 审核计划后\nopencode build plan.md' },
  { title: '重构优化', desc: '让 AI 帮你进行代码重构，提升代码质量', code: 'opencode "重构 @utils/helpers.ts，拆分成更小的函数，添加 TypeScript 类型"' },
  { title: '编写测试', desc: '自动生成单元测试和集成测试', code: 'opencode "为 @services/user.ts 编写单元测试，使用 vitest，覆盖所有公共方法"' },
  { title: '调试修复', desc: '描述 bug 现象，让 AI 定位问题', code: 'opencode "用户登录后跳转到 404 页面，检查 @pages/login 和 @router 的代码"' },
  { title: '代码审查', desc: '让 OpenCode 审查你的代码变更', code: 'opencode "审查本次 git diff 的代码变更，指出潜在问题和改进建议"' },
]

const faqs = [
  { q: 'OpenCode 与 Copilot 有什么区别？', a: 'Copilot 是 IDE 中的代码补全工具，在写代码时提供建议。OpenCode 是 AI 代理（Agent），能理解整个项目、自动执行命令、修改文件、完成任务，两者定位不同。' },
  { q: 'OpenCode 支持哪些模型？', a: '支持 Claude（Anthropic）、GPT-4（OpenAI）、Gemini（Google）、DeepSeek 等多种模型，也支持 Ollama 本地模型和 OpenCode Zen 托管服务。' },
  { q: '安装后提示 command not found？', a: '检查全局安装路径是否在 PATH 中。npm 全局安装默认路径可能不在 PATH 中，运行 npm bin -g 查看路径。' },
  { q: '配置文件在哪里？', a: 'macOS/Linux: ~/.config/opencode/config.json；Windows: %APPDATA%/opencode/config.json。也可以在项目根目录创建 opencode.json。' },
  { q: '如何更新 OpenCode？', a: '重新运行安装命令即可：npm install -g opencode-ai@latest 或重新运行安装脚本。' },
  { q: '可以在 Windows 上使用吗？', a: '可以。推荐通过 WSL 使用以获得最佳体验。也支持 Chocolatey、Scoop、npm 等方式直接安装。' },
  { q: '如何处理敏感信息？', a: 'OpenCode 不会自动分享对话内容。/share 命令需要手动触发。API 密钥存储在本地配置文件中。' },
]
</script>

<style scoped>
.tutorial-page { position: relative; min-height: 100vh; background: var(--bg-primary); overflow-x: hidden; }
.bg-grid { position: fixed; inset: 0; z-index: 0; pointer-events: none; background-image: linear-gradient(var(--grid-color) 1px, transparent 1px), linear-gradient(90deg, var(--grid-color) 1px, transparent 1px); background-size: 60px 60px; }
.bg-orbs { position: fixed; inset: 0; z-index: 0; pointer-events: none; overflow: hidden; }
.orb { position: absolute; border-radius: 50%; filter: blur(80px); opacity: 0.8; animation: orbFloat 20s ease-in-out infinite; }
.orb-1 { width: 500px; height: 500px; top: -10%; left: -5%; background: radial-gradient(circle, var(--orb-1) 0%, transparent 70%); }
.orb-2 { width: 400px; height: 400px; bottom: -5%; right: -5%; background: radial-gradient(circle, var(--orb-2) 0%, transparent 70%); animation-delay: -8s; }
.orb-3 { width: 350px; height: 350px; top: 40%; right: 15%; background: radial-gradient(circle, color-mix(in srgb, var(--accent) 6%, transparent) 0%, transparent 70%); animation-delay: -14s; display: block; }
@keyframes orbFloat { 0%,100%{transform:translate(0,0)scale(1)} 25%{transform:translate(30px,-40px)scale(1.05)} 50%{transform:translate(-20px,20px)scale(0.95)} 75%{transform:translate(40px,30px)scale(1.02)} }
.glass { background: var(--glass-bg); backdrop-filter: blur(20px); -webkit-backdrop-filter: blur(20px); border: 1px solid var(--glass-border); }

.tutorial-header { display: flex; align-items: center; gap: 20px; padding: 16px 24px; border-bottom: 1px solid var(--border); position: sticky; top: 0; z-index: 100; border-radius: 0; }
.back-link { display: flex; align-items: center; gap: 6px; color: var(--text-secondary); font-weight: 600; font-size: 14px; transition: all 0.2s; white-space: nowrap; }
.back-link:hover { color: var(--accent); transform: translateX(-2px); }
.header-center { display: flex; align-items: center; gap: 14px; flex: 1; justify-content: center; }
.header-icon { font-size: 28px; animation: bounce 2s ease-in-out infinite; }
@keyframes bounce { 0%,100%{transform:translateY(0)} 50%{transform:translateY(-4px)} }
.header-info { text-align: center; }
.header-info h1 { margin: 0; font-size: 20px; font-weight: 800; background: linear-gradient(135deg, var(--accent), #a78bfa); -webkit-background-clip: text; -webkit-text-fill-color: transparent; background-clip: text; }
.header-info p { margin: 2px 0 0; color: var(--text-secondary); font-size: 13px; }
.theme-btn { display: grid; place-items: center; width: 40px; height: 40px; border-radius: 12px; border: 1px solid var(--border); background: var(--glass-bg); color: var(--text-secondary); cursor: pointer; transition: all 0.3s; flex-shrink: 0; }
.theme-btn:hover { border-color: var(--accent); color: var(--accent); transform: rotate(15deg); }

.content { position: relative; z-index: 1; max-width: 1200px; margin: 0 auto; padding: 40px 20px 80px; }
.hero-section { text-align: center; margin-bottom: 36px; }
.section-label { font-size: 12px; font-weight: 700; letter-spacing: 3px; color: var(--text-muted); text-transform: uppercase; margin: 0 0 12px; }
.section-title { font-size: 28px; font-weight: 800; color: var(--text-primary); margin: 0 0 8px; letter-spacing: -0.5px; }
.section-desc { color: var(--text-secondary); margin: 0 0 24px; font-size: 15px; }

.quick-stats { display: flex; justify-content: center; gap: 32px; flex-wrap: wrap; }
.quick-stats div { text-align: center; }
.quick-stats strong { display: block; font-size: 20px; font-weight: 800; color: var(--text-primary); }
.quick-stats span { font-size: 13px; color: var(--text-muted); }

.sections-list { display: grid; gap: 12px; }
.section-card { border-radius: 16px; overflow: hidden; }
.section-card-header { display: flex; align-items: center; gap: 12px; padding: 16px 20px; cursor: pointer; transition: background 0.2s; user-select: none; }
.section-card-header:hover { background: color-mix(in srgb, var(--accent) 4%, transparent); }
.section-icon { font-size: 20px; flex-shrink: 0; }
.section-title-wrap { flex: 1; }
.section-title-text { display: block; font-size: 16px; color: var(--text-primary); }
.section-subtitle { display: block; font-size: 12px; color: var(--text-muted); margin-top: 2px; }
.section-chevron { color: var(--text-muted); transition: transform 0.3s; flex-shrink: 0; }
.section-chevron.open { transform: rotate(180deg); }
.section-card-body { padding: 0 20px 24px; }

.body-text { color: var(--text-secondary); line-height: 1.8; font-size: 15px; margin: 0 0 12px; }
.body-text strong { color: var(--text-primary); }
.section-note { color: var(--text-muted); font-size: 14px; margin: 12px 0 0; line-height: 1.6; }
.section-note code, .body-text code { background: color-mix(in srgb, var(--accent) 12%, transparent); padding: 2px 6px; border-radius: 4px; font-size: 13px; color: var(--accent); font-family: 'Cascadia Code','Fira Code',monospace; }

.code-block { background: var(--code-bg); border: 1px solid var(--border); border-radius: 12px; padding: 16px 20px; overflow-x: auto; margin-bottom: 8px; }
.code-block code { font-family: 'Cascadia Code','Fira Code','Consolas',monospace; font-size: 14px; color: var(--code-color); line-height: 1.8; white-space: pre; }

.tabs-bar { display: flex; gap: 4px; margin-bottom: 8px; flex-wrap: wrap; }
.tab-btn { padding: 6px 16px; border: 1px solid var(--border); border-radius: 8px; background: var(--glass-bg); color: var(--text-secondary); font-size: 13px; font-weight: 600; cursor: pointer; transition: all 0.2s; }
.tab-btn.active { background: var(--accent-light); border-color: var(--accent); color: var(--accent); }
.tab-btn:hover:not(.active) { border-color: color-mix(in srgb, var(--accent) 30%, transparent); }

.text-list { padding-left: 20px; line-height: 2.2; color: var(--text-secondary); margin: 0; font-size: 15px; }
.text-list strong { color: var(--text-primary); }

.compare-table { border: 1px solid var(--border); border-radius: 12px; overflow: hidden; margin: 12px 0; }
.compare-row { display: grid; grid-template-columns: 100px 1fr 1fr 1fr; gap: 0; }
.compare-row span { padding: 10px 14px; border-bottom: 1px solid var(--border); font-size: 13px; color: var(--text-secondary); border-right: 1px solid var(--border); }
.compare-row span:last-child { border-right: 0; }
.compare-row.header span { font-weight: 700; color: var(--text-primary); background: var(--glass-bg); font-size: 12px; }
.compare-row:last-child span { border-bottom: 0; }

.sub-section { margin-bottom: 20px; }
.sub-section h4 { font-size: 15px; font-weight: 700; color: var(--accent); margin: 0 0 6px; }
.sub-section p { color: var(--text-secondary); font-size: 14px; margin: 0 0 8px; line-height: 1.7; }

.two-col { display: grid; grid-template-columns: 1fr 1fr; gap: 16px; margin-bottom: 16px; }
.col h4 { font-size: 15px; font-weight: 700; color: var(--accent); margin: 0 0 4px; }
.col p { color: var(--text-secondary); font-size: 13px; margin: 0 0 8px; }

.scenario-card { padding: 16px; border: 1px solid var(--border); border-radius: 12px; margin-bottom: 12px; background: var(--glass-bg); }
.scenario-card h4 { font-size: 15px; font-weight: 700; color: var(--text-primary); margin: 0 0 4px; }
.scenario-card p { color: var(--text-secondary); font-size: 14px; margin: 0 0 8px; }

.faq-item { padding: 14px 16px; border: 1px solid var(--border); border-radius: 10px; margin-bottom: 8px; background: var(--glass-bg); }
.faq-item strong { color: var(--text-primary); font-size: 14px; }
.faq-item p { color: var(--text-secondary); margin: 6px 0 0; font-size: 14px; line-height: 1.7; }

.page-footer { text-align: center; padding: 32px 0 0; color: var(--text-muted); font-size: 13px; border-top: 1px solid var(--border); margin-top: 32px; }
.page-footer a { color: var(--accent); }

.source-link { font-size: 13px; color: var(--text-muted); margin-top: 16px; }
.source-link a { color: var(--accent); }

@media (max-width: 640px) {
  .compare-row { grid-template-columns: 70px 1fr 1fr 1fr; }
  .compare-row span { font-size: 11px; padding: 8px 6px; }
  .two-col { grid-template-columns: 1fr; }
  .quick-stats { gap: 20px; }
}
</style>
