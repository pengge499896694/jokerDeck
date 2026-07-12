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
              <p class="source-link">参考：<a href="https://opencode.ai/docs" target="_blank">OpenCode 官方文档</a> (MIT 开源)</p>
            </div>

            <!-- 2. 安装 -->
            <div v-if="sec.id === 'install'">
              <p class="body-text">OpenCode 提供多种安装方式：</p>
              <div class="tabs-bar">
                <button v-for="t in ['macOS/Linux','Windows','npm','Docker']" :key="t" :class="['tab-btn',{active:installTab===t}]" @click="installTab=t">{{ t }}</button>
              </div>
              <div class="code-block" v-if="installTab==='macOS/Linux'"><code># 在系统终端执行<br># 一键安装脚本（推荐）<br>curl -fsSL https://opencode.ai/install | bash<br><br># 或使用 Homebrew<br>brew install sst/tap/opencode<br><br># Arch Linux（AUR）<br>yay -S opencode-bin</code></div>
              <div class="code-block" v-if="installTab==='Windows'"><code># 在系统终端执行<br># 推荐：使用 WSL<br># 详见 https://opencode.ai/docs/windows-wsl<br><br># 使用 Chocolatey（如包管理器源中已收录）<br>choco install opencode<br><br># 使用 Scoop（如包管理器源中已收录）<br>scoop install opencode<br><br># 或通过 npm 安装<br>npm install -g opencode-ai</code></div>
              <div class="code-block" v-if="installTab==='npm'"><code># 使用 npm<br>npm install -g opencode-ai<br><br># 使用 pnpm<br>pnpm install -g opencode-ai<br><br># 使用 yarn<br>yarn global add opencode-ai<br><br># 使用 bun<br>bun install -g opencode-ai</code></div>
              <div class="code-block" v-if="installTab==='Docker'"><code># 在系统终端执行<br>docker run -it --rm ghcr.io/sst/opencode</code></div>
              <p class="section-note">安装完成后运行 <code>opencode --version</code> 确认成功。</p>
              <p class="section-note" style="margin-top:4px">💡 管理 Node.js 版本推荐使用 <strong>nvm</strong>（<a href="https://github.com/nvm-sh/nvm" target="_blank" style="color:var(--accent)">macOS/Linux</a> / <a href="https://github.com/coreybutler/nvm-windows" target="_blank" style="color:var(--accent)">Windows</a>）：<code>nvm install 20 &amp;&amp; nvm use 20</code></p>
            </div>

            <!-- 3. 配置提供商 -->
            <div v-if="sec.id === 'config'">
              <p class="body-text">配置 LLM 提供商 API 密钥。在系统终端运行 <code>opencode auth login</code> 登录，或直接编辑配置文件。</p>
              <div class="tabs-bar">
                <button v-for="t in provs" :key="t.key" :class="['tab-btn',{active:provTab===t.key}]" @click="provTab=t.key">{{ t.label }}</button>
              </div>
              <div class="code-block"><code>{{ provCodes[provTab] }}</code></div>
              <p class="section-note">配置文件位置：<code>~/.config/opencode/opencode.json</code>（macOS/Linux）或 <code>%APPDATA%/opencode/opencode.json</code>（Windows）。上述配置字段仅供参考，具体字段以官方文档为准。</p>
            </div>

            <!-- 4. 初始化 -->
            <div v-if="sec.id === 'init'">
              <p class="body-text">进入项目目录，运行 OpenCode 并初始化：</p>
              <div class="code-block"><code># 在系统终端执行<br>cd /path/to/your-project<br>opencode<br><br># 进入 opencode 后在界面内输入<br>/init</code></div>
              <div class="ui-mockup"><div class="mockup-browser"><div class="mockup-browser-bar"><div class="mockup-dots"><div class="mockup-dot red"></div><div class="mockup-dot yellow"></div><div class="mockup-dot green"></div></div><div class="mockup-url">Terminal — opencode</div></div><div class="mockup-content" style="background:#0d1117;padding:16px;min-height:180px;font-family:'Cascadia Code',monospace;font-size:13px;line-height:1.8"><div style="color:#58a6ff">$ opencode</div><div style="color:#8b949e;margin-top:8px">┌─ OpenCode TUI ──────────────────────┐</div><div style="color:#cdd6f4">│ <span style="color:#7ee787">▸</span> /init                          │</div><div style="color:#8b949e">│                                    │</div><div style="color:#8b949e">│ <span style="color:#f0883e">⚡</span> Analyzing project structure...   │</div><div style="color:#8b949e">│ <span style="color:#3fb950">✓</span> Detected: Vue 3 + TypeScript      │</div><div style="color:#8b949e">│ <span style="color:#3fb950">✓</span> Created AGENTS.md                │</div><div style="color:#8b949e">│                                    │</div><div style="color:#8b949e">│ <span style="color:#a5d6ff">Type a message or /command...</span>     │</div><div style="color:#8b949e">└────────────────────────────────────┘</div></div></div></div>
              <p class="mockup-caption">OpenCode TUI 界面 — 终端 AI 编程助手</p>
              <p class="section-note">这会生成 <code>AGENTS.md</code> 文件，记录项目结构、技术栈和编码规范。<strong>建议提交到 Git</strong>，以便团队成员共享项目上下文。</p>
            </div>

            <!-- 5. 基本使用 -->
            <div v-if="sec.id === 'usage'">
              <div class="sub-section">
                <h4>提问代码</h4>
                <p>用自然语言询问代码逻辑：</p>
                <div class="code-block"><code># 进入 opencode 后在界面内输入<br>这个函数是怎么处理认证的？<br><br># 用 @ 搜索并引用项目文件<br>@src/api/index.ts 里的认证逻辑是什么？</code></div>
              </div>
              <div class="sub-section">
                <h4>要求修改</h4>
                <p>直接描述你想要的变更：</p>
                <div class="code-block"><code># 进入 opencode 后在界面内输入<br>把这段改成 async/await 写法<br><br>给 /settings 路由添加认证，参考 @src/auth.ts 的实现</code></div>
              </div>
              <div class="sub-section">
                <h4>Plan / Build 模式</h4>
                <p>按 Tab 键在计划模式和构建模式之间切换：</p>
                <div class="code-block"><code># 进入 opencode 后按 Tab 键切换 Plan / Build 模式<br><br># Plan 模式：AI 只出方案，不修改代码<br>添加用户注册功能<br><br># 按 Tab 切到 Build 模式：AI 执行实现</code></div>
              </div>
              <div class="sub-section">
                <h4>撤销 / 重做</h4>
                <div class="code-block"><code># 进入 opencode 后在界面内输入<br>/undo   # 撤销上一步修改<br>/redo   # 重做被撤销的修改</code></div>
              </div>
            </div>

            <!-- 6. 分享 -->
            <div v-if="sec.id === 'share'">
              <p class="body-text">与团队成员分享当前对话：</p>
              <div class="code-block"><code># 进入 opencode 后在界面内输入<br>/share</code></div>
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
                <li><strong>提供商切换</strong> — 在终端用 <code>opencode auth login</code> 登录并切换模型</li>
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
                  <div class="code-block"><code># opencode.json<br>{ "commands": { "test": "npm run test" } }<br><br># 进入 opencode 后在界面内输入<br>/test</code></div>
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
                  <div class="code-block"><code># 进入 opencode 后在界面内输入<br>/skills<br><br># 或从 opencode.json 引用<br>{ "skills": ["skill-name"] }</code></div>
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
        <p>基于 <a href="https://opencode.ai/docs" target="_blank">OpenCode 官方文档</a> 编写 (MIT 开源协议) &mdash; 教程内容为原创</p>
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
  { title: '理解遗留代码', desc: '接手旧项目时，让 OpenCode 帮你分析代码结构', code: '# 进入 opencode 后在界面内输入\n分析 @src/legacy 目录下的代码结构，找出主要模块和依赖关系' },
  { title: '添加新功能', desc: '先在 Plan 模式下设计，再按 Tab 切到 Build 模式执行', code: '# 进入 opencode 后按 Tab 键切换 Plan / Build 模式\n为博客添加标签分类功能\n# 审核 Plan 模式给出的方案后，按 Tab 切到 Build 模式执行' },
  { title: '重构优化', desc: '让 AI 帮你进行代码重构，提升代码质量', code: '# 进入 opencode 后在界面内输入\n重构 @utils/helpers.ts，拆分成更小的函数，添加 TypeScript 类型' },
  { title: '编写测试', desc: '自动生成单元测试和集成测试', code: '# 进入 opencode 后在界面内输入\n为 @services/user.ts 编写单元测试，使用 vitest，覆盖所有公共方法' },
  { title: '调试修复', desc: '描述 bug 现象，让 AI 定位问题', code: '# 进入 opencode 后在界面内输入\n用户登录后跳转到 404 页面，检查 @pages/login 和 @router 的代码' },
  { title: '代码审查', desc: '让 OpenCode 审查你的代码变更', code: '# 进入 opencode 后在界面内输入\n审查本次 git diff 的代码变更，指出潜在问题和改进建议' },
]

const faqs = [
  { q: 'OpenCode 与 Copilot 有什么区别？', a: 'Copilot 是 IDE 中的代码补全工具，在写代码时提供建议。OpenCode 是 AI 代理（Agent），能理解整个项目、自动执行命令、修改文件、完成任务，两者定位不同。' },
  { q: 'OpenCode 支持哪些模型？', a: '支持 Claude（Anthropic）、GPT-4（OpenAI）、Gemini（Google）、DeepSeek 等多种模型，也支持 Ollama 本地模型和 OpenCode Zen 托管服务。' },
  { q: '安装后提示 command not found？', a: '检查全局安装路径是否在 PATH 中。npm 全局安装默认路径可能不在 PATH 中，运行 npm config get prefix 查看安装前缀路径。' },
  { q: '配置文件在哪里？', a: 'macOS/Linux: ~/.config/opencode/opencode.json；Windows: %APPDATA%/opencode/opencode.json。也可以在项目根目录创建 opencode.json。' },
  { q: '如何更新 OpenCode？', a: '重新运行安装命令即可：npm install -g opencode-ai@latest 或重新运行安装脚本。' },
  { q: '可以在 Windows 上使用吗？', a: '可以。推荐通过 WSL 使用以获得最佳体验。也可通过 npm 直接安装；Chocolatey、Scoop 如包管理器源中已收录也可使用。' },
  { q: '如何处理敏感信息？', a: 'OpenCode 不会自动分享对话内容。/share 命令需要手动触发。API 密钥存储在本地配置文件中。' },
]
</script>

<style scoped>
/* 使用共享样式，仅保留页面特有样式 */
</style>
