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
          <h1>Claude Desktop + Code CLI</h1>
          <p>零基础安装使用教程</p>
        </div>
      </div>
      <button class="theme-btn" @click="toggleTheme" :title="themeLabel">
        <svg v-if="themeIcon === 'sun'" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="5"/><path d="M12 1v2M12 21v2M4.22 4.22l1.42 1.42M18.36 18.36l1.42 1.42M1 12h2M21 12h2M4.22 19.78l1.42-1.42M18.36 5.64l1.42-1.42"/></svg>
        <svg v-else width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z"/></svg>
      </button>
    </header>

    <section class="content">
      <div class="hero-section">
        <p class="section-label">CLAUDE TUTORIAL</p>
        <h2 class="section-title">Claude Desktop + Code CLI</h2>
        <p class="section-desc">零基础安装使用教程 — 适用于 Windows 10/11 · macOS · Linux</p>
        <div class="quick-stats">
          <div><strong>🤖</strong><span>Claude Desktop</span></div>
          <div><strong>⚡</strong><span>Code CLI</span></div>
          <div><strong>🔧</strong><span>CC Switch</span></div>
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

            <!-- 1. 准备 -->
            <div v-if="sec.id === 'prep'">
              <div class="prep-grid">
                <div class="prep-item glass-subtle">
                  <div class="prep-icon">🔑</div>
                  <h3>Anthropic 账号</h3>
                  <p>Claude Pro / Max 订阅或 API Key</p>
                  <a href="https://claude.ai" target="_blank" class="prep-link">前往注册 →</a>
                </div>
                <div class="prep-item glass-subtle">
                  <div class="prep-icon">⚙️</div>
                  <h3>Node.js 18+</h3>
                  <p>推荐用 nvm 管理版本，方便切换</p>
                  <div class="inline-code-group" style="margin-top:8px">
                    <code>nvm install 20</code>
                    <code>nvm use 20</code>
                  </div>
                  <a href="https://github.com/nvm-sh/nvm" target="_blank" class="prep-link" style="margin-top:6px">下载 nvm →</a>
                  <span style="display:block;font-size:12px;color:var(--text-muted);margin-top:4px">Windows 用户使用 <a href="https://github.com/coreybutler/nvm-windows" target="_blank" style="color:var(--accent)">nvm-windows</a></span>
                </div>
                <div class="prep-item glass-subtle">
                  <div class="prep-icon">📦</div>
                  <h3>或直接安装 Node.js</h3>
                  <p>官方安装包，全程默认下一步</p>
                  <a href="https://nodejs.org/" target="_blank" class="prep-link">前往下载 →</a>
                </div>
                <div class="prep-item glass-subtle">
                  <div class="prep-icon">✅</div>
                  <h3>验证安装</h3>
                  <p>打开终端，输入以下命令</p>
                  <div class="inline-code-group">
                    <code>node -v</code>
                    <code>npm -v</code>
                  </div>
                </div>
                <div class="prep-item glass-subtle highlight-prep">
                  <div class="prep-icon">🌐</div>
                  <h3>网络要求</h3>
                  <p>CLI 运行时需要访问境外网络</p>
                  <span class="prep-badge">重要</span>
                </div>
              </div>
            </div>

            <!-- 2. Desktop 安装 -->
            <div v-if="sec.id === 'desktop'">
              <div class="install-steps-list">
                <div class="install-step-item">
                  <div class="step-marker blue">1</div>
                  <div class="step-body">
                    <h3>下载安装包</h3>
                    <p>访问官方下载页，按系统选择版本</p>
                    <div class="download-box glass-subtle">
                      <a href="https://claude.com/download" target="_blank" class="download-btn">
                        <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4M7 10l5 5 5-5M12 15V3"/></svg>
                        claude.com/download
                      </a>
                    </div>
                    <div class="platform-guide">
                      <div class="platform-item"><span class="platform-tag">macOS</span><span>下载 .dmg，拖入「应用程序」</span></div>
                      <div class="platform-item"><span class="platform-tag">Windows</span><span>下载 .exe，双击安装</span></div>
                    </div>
                    <details class="alt-install-details">
                      <summary>其他安装方式（GitHub Release / 包管理器）</summary>
                      <div class="alt-install-content">
                        <p><strong>GitHub Releases</strong>：访问 <a href="https://github.com/anthropics/claude-desktop-releases" target="_blank">claude-desktop-releases</a>，下载对应系统的安装包。</p>
                        <p><strong>Homebrew (macOS)</strong>：<code>brew install --cask claude</code></p>
                        <p><strong>Winget (Windows)</strong>：<code>winget install Anthropic.Claude</code></p>
                      </div>
                    </details>
                  </div>
                </div>
                <div class="install-step-item">
                  <div class="step-marker blue">2</div>
                  <div class="step-body">
                    <h3>登录账号</h3>
                    <p>启动 Claude，用邮箱或 Google/Apple 登录即可开始使用</p>
                  </div>
                </div>
              </div>
            </div>

            <!-- 3. CLI 安装 -->
            <div v-if="sec.id === 'cli-install'">
              <div class="feature-badges">
                <span class="feature-badge success">不用管理员</span>
                <span class="feature-badge success">不容易失败</span>
                <span class="feature-badge success">国内可加速</span>
              </div>

              <div class="tip-banner glass-success">
                <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M22 11.08V12a10 10 0 1 1-5.93-9.14"/><polyline points="22 4 12 14.01 9 11.01"/></svg>
                <span>只用普通 CMD / PowerShell，不要用管理员，也不要用 irm 官方脚本（很慢）</span>
              </div>

              <div class="tabs-bar">
                <button :class="['tab-btn', { active: osTab === 'windows' }]" @click="osTab = 'windows'">🪟 Windows</button>
                <button :class="['tab-btn', { active: osTab === 'mac' }]" @click="osTab = 'mac'">🍎 macOS / Linux</button>
              </div>

              <div v-if="osTab === 'windows'" class="os-guide">
                <div class="guide-step">
                  <div class="guide-num">1</div>
                  <div class="guide-content">
                    <h3>打开普通 CMD（不是管理员）</h3>
                    <p>按 <kbd>Win</kbd> + <kbd>R</kbd> → 输入 <code>cmd</code> → 回车</p>
                    <div class="warning-box glass-warning">
                      <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M10.29 3.86L1.82 18a2 2 0 0 0 1.71 3h16.94a2 2 0 0 0 1.71-3L13.71 3.86a2 2 0 0 0-3.42 0z"/><line x1="12" y1="9" x2="12" y2="13"/><line x1="12" y1="17" x2="12.01" y2="17"/></svg>
                      <span>不要右键「以管理员身份运行」</span>
                    </div>
                  </div>
                </div>
                <div class="guide-step">
                  <div class="guide-num">2</div>
                  <div class="guide-content">
                    <h3>切换到国内 npm 镜像</h3>
                    <div class="code-block glass-code"><code>npm config set registry https://registry.npmmirror.com</code></div>
                  </div>
                </div>
                <div class="guide-step">
                  <div class="guide-num">3</div>
                  <div class="guide-content">
                    <h3>安装 Claude Code CLI</h3>
                    <div class="code-block glass-code"><code>npm install -g @anthropic-ai/claude-code</code></div>
                    <p class="help-text">看到进度条跑完，没有红色报错就是成功</p>
                  </div>
                </div>
                <div class="guide-step">
                  <div class="guide-num">4</div>
                  <div class="guide-content">
                    <h3>验证安装</h3>
                    <div class="code-block glass-code"><code>claude --version</code></div>
                    <p class="help-text">能看到版本号（如 1.x.x）说明安装成功</p>
                  </div>
                </div>
              </div>

              <div v-if="osTab === 'mac'" class="os-guide">
                <div class="guide-step">
                  <div class="guide-num">1</div>
                  <div class="guide-content">
                    <h3>打开终端</h3>
                    <p>启动 Terminal.app，执行以下命令</p>
                  </div>
                </div>
                <div class="guide-step">
                  <div class="guide-num">2</div>
                  <div class="guide-content">
                    <h3>安装 Claude Code CLI</h3>
                    <div class="code-block glass-code"><code><span class="comment"># 可选：国内用户加速</span>
npm config set registry https://registry.npmmirror.com

npm install -g @anthropic-ai/claude-code
claude --version</code></div>
                  </div>
                </div>
              </div>

              <div class="login-section">
                <h3>🔑 首次登录</h3>
                <p>在命令行中输入 <code>claude</code>，会自动打开浏览器进行授权</p>
                <div class="code-block glass-code"><code>claude</code></div>
              </div>
            </div>

            <!-- 4. 基础使用 -->
            <div v-if="sec.id === 'usage'">
              <div class="usage-grid">
                <div class="usage-item glass-subtle">
                  <div class="usage-icon">📁</div>
                  <h3>进入项目目录</h3>
                  <div class="code-block glass-code"><code>cd C:\Users\你的名字\Documents\my-project
claude</code></div>
                  <p class="usage-tip">Claude 会读取当前目录下的代码</p>
                </div>
                <div class="usage-item glass-subtle">
                  <div class="usage-icon">💬</div>
                  <h3>常用对话示例</h3>
                  <div class="example-list">
                    <div class="example-item"><span class="example-prompt">> 这个项目是做什么的？</span></div>
                    <div class="example-item"><span class="example-prompt">> 帮我在 src/utils/ 下新增日期格式化函数</span></div>
                    <div class="example-item"><span class="example-prompt">> 运行测试，失败的帮我修复</span></div>
                    <div class="example-item"><span class="example-cmd">/clear</span><span class="example-desc">清空上下文</span></div>
                    <div class="example-item"><span class="example-cmd">/exit</span><span class="example-desc">退出（或 Ctrl+C）</span></div>
                  </div>
                </div>
                <div class="usage-item glass-subtle">
                  <div class="usage-icon">⚡</div>
                  <h3>非交互模式</h3>
                  <div class="code-block glass-code"><code>claude -p "列出所有超过200行的 .js 文件"</code></div>
                  <p class="usage-tip">一次性提问，不进入交互模式</p>
                </div>
                <div class="usage-item glass-subtle highlight-usage">
                  <div class="usage-icon">🛡️</div>
                  <h3>安全提示</h3>
                  <p>修改文件或执行命令前都会询问你是否允许</p>
                  <p class="usage-tip">新手建议看清 diff 后再按 Y / N</p>
                </div>
              </div>
            </div>

            <!-- 5. FAQ -->
            <div v-if="sec.id === 'faq'">
              <div v-for="faq in faqs" :key="faq.q" class="faq-item">
                <strong>{{ faq.q }}</strong>
                <p>{{ faq.a }}</p>
              </div>

              <div class="tool-links-section">
                <h3>📚 详细教程</h3>
                <div class="tool-links-grid">
                  <RouterLink to="/tool/ccswitch" class="tool-link-card">
                    <span class="tool-link-icon">🔄</span>
                    <div>
                      <strong>CC Switch 小白教程</strong>
                      <p>可视化切换 API 提供商，管理多个供应商配置</p>
                    </div>
                    <span class="tool-link-arrow">→</span>
                  </RouterLink>
                  <RouterLink to="/tool/codexpp" class="tool-link-card">
                    <span class="tool-link-icon">⚡</span>
                    <div>
                      <strong>Codex++ 小白教程</strong>
                      <p>增强启动器：解锁插件、会话删除、中转注入</p>
                    </div>
                    <span class="tool-link-arrow">→</span>
                  </RouterLink>
                </div>
              </div>
            </div>

            <!-- 6. 配置工具 -->
            <div v-if="sec.id === 'tools'">
              <div class="tool-grid">
                <div class="tool-card glass-subtle">
                  <div class="tool-card-header">
                    <span class="tool-badge">推荐</span>
                    <h3>🔄 CC Switch</h3>
                  </div>
                  <p class="tool-desc">跨平台桌面工具，可视化管理和切换 Claude Code、Codex、Gemini CLI 等工具的 API 提供商。</p>
                  <div class="tool-features">
                    <div class="tool-feature">✅ 50+ 预设供应商（Anthropic、DeepSeek、GLM、Kimi 等）</div>
                    <div class="tool-feature">✅ Claude Code 热切换，无需重启终端</div>
                    <div class="tool-feature">✅ 统一管理 MCP 服务器和 Skills</div>
                    <div class="tool-feature">✅ 系统托盘快速切换、多设备云同步</div>
                  </div>
                  <div class="tool-install">
                    <strong>安装方式：</strong>
                    <div class="code-block glass-code"><code># macOS (Homebrew)
brew install cc-switch

# Windows / Linux
前往 GitHub Releases 下载安装包
https://github.com/farion1231/cc-switch</code></div>
                  </div>
                  <RouterLink to="/tool/ccswitch" class="tool-link-btn">查看 CC Switch 详细教程 →</RouterLink>
                </div>
                <div class="tool-card glass-subtle">
                  <div class="tool-card-header">
                    <h3>⚡ Codex++</h3>
                  </div>
                  <p class="tool-desc">Codex 桌面版的外部增强启动器，解锁原生缺失的功能，支持代码审查、质量门禁。</p>
                  <div class="tool-features">
                    <div class="tool-feature">✅ 插件入口解锁（API Key 模式下也可安装插件）</div>
                    <div class="tool-feature">✅ 会话删除 + Markdown 导出</div>
                    <div class="tool-feature">✅ 中转注入模式，一键切换 API 提供商</div>
                    <div class="tool-feature">✅ Provider Sync：切换供应商后旧会话仍可见</div>
                  </div>
                  <div class="tool-install">
                    <strong>安装方式：</strong>
                    <div class="code-block glass-code"><code>前往 GitHub Releases 下载安装包
https://github.com/BigPizzaV3/CodexPlusPlus

Windows 双击 .msi / .exe
macOS 双击 .dmg</code></div>
                  </div>
                  <RouterLink to="/tool/codexpp" class="tool-link-btn">查看 Codex++ 详细教程 →</RouterLink>
                </div>
              </div>
            </div>

          </div>
        </div>
      </div>

      <footer class="page-footer">
        <p>教程整理自 Anthropic 官方文档 · 2026-06</p>
        <div class="cross-links">
          <span>相关资源：</span>
          <a href="https://claude.com/download" target="_blank">Desktop 下载</a>
          <a href="https://docs.anthropic.com/claude-code" target="_blank">CLI 文档</a>
          <RouterLink to="/tool/opencode">OpenCode 教程</RouterLink>
          <RouterLink to="/tool/ai-short-drama">AI 短剧制作</RouterLink>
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

const theme = useTheme()
useCodeCopy()
useScrollReveal('.section-card, .guide-step, .prep-item, .usage-item, .faq-item, .tool-card, .code-block')
const toggleTheme = theme.toggle
const themeIcon = computed(() => theme.current.value === 'dark' ? 'sun' : 'moon')
const themeLabel = computed(() => theme.current.value === 'dark' ? '切换日间模式' : '切换暗黑模式')

const openSections = ref(['prep'])
const osTab = ref('windows')

function toggleSection(id: string) {
  const i = openSections.value.indexOf(id)
  if (i >= 0) openSections.value.splice(i, 1)
  else openSections.value.push(id)
}

const sections = [
  { id: 'prep', icon: '🔑', title: '开始前准备', subtitle: '确保环境满足要求' },
  { id: 'desktop', icon: '🖥️', title: '安装 Claude Desktop', subtitle: '桌面聊天版，适合不想用命令行的用户' },
  { id: 'cli-install', icon: '⚡', title: '安装 Claude Code CLI', subtitle: '命令行版，强烈推荐 npm 方式' },
  { id: 'usage', icon: '💡', title: 'Claude Code CLI 基础使用', subtitle: '学会基本命令和交互方式' },
  { id: 'faq', icon: '❓', title: '常见问题', subtitle: '小白必看的疑难解答' },
  { id: 'tools', icon: '🔧', title: '配置管理工具', subtitle: 'CC Switch 和 Codex++ 的安装与使用' },
]

const faqs = [
  { q: '❓ 一定要管理员 CMD 吗？', a: '❌ 不需要，普通 CMD 就够了' },
  { q: '❓ irm 安装很慢怎么办？', a: '✅ 改用本教程的 npm 方法 + 国内镜像' },
  { q: '❓ claude 命令找不到？', a: '重开 CMD；确认 npm config get prefix 对应的目录在 PATH 里' },
  { q: '❓ 能卸载吗？', a: 'npm uninstall -g @anthropic-ai/claude-code' },
  { q: '❓ 如何升级？', a: '重复执行安装命令即可' },
  { q: '❓ 安装快，运行慢？', a: '这是网络问题，确保运行时能访问 Anthropic API' },
  { q: '❓ 如何切换 API 提供商（如 DeepSeek / 中转）？', a: '推荐使用 CC Switch 桌面工具可视化切换，无需手改配置文件。详见本教程「配置管理工具」章节。' },
  { q: '❓ Codex 桌面版插件入口灰色不可用？', a: '使用 Codex++ 增强启动器解锁插件、会话删除、Markdown 导出等功能。详见本教程「配置管理工具」章节。' },
  { q: '❓ macOS 提示「无法验证开发者」？', a: '打开「系统设置 → 隐私与安全性」，点击「仍要打开」即可。' },
  { q: '❓ Windows 提示 Windows Defender 拦截？', a: '点击「更多信息 → 仍要运行」即可。也可在终端用 winget install Anthropic.Claude 安装。' },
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
.glass-subtle { background: color-mix(in srgb, var(--glass-bg) 50%, transparent); backdrop-filter: blur(10px); border: 1px solid var(--border); }
.glass-code { background: var(--code-bg); border: 1px solid var(--border); }
.glass-success { background: color-mix(in srgb, #2ecc71 10%, var(--glass-bg)); border: 1px solid color-mix(in srgb, #2ecc71 30%, transparent); }
.glass-warning { background: color-mix(in srgb, #f39c12 10%, var(--glass-bg)); border: 1px solid color-mix(in srgb, #f39c12 30%, transparent); }

.tutorial-header { display: flex; align-items: center; gap: 20px; padding: 16px 24px; border-bottom: 1px solid var(--border); position: sticky; top: 0; z-index: 100; border-radius: 0; }
.back-link { display: flex; align-items: center; gap: 6px; color: var(--text-secondary); font-weight: 600; font-size: 14px; transition: all 0.2s; white-space: nowrap; text-decoration: none; }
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
code { padding: 3px 8px; background: var(--accent-light); color: var(--accent); border-radius: 6px; font-size: 13px; font-family: 'Cascadia Code','Fira Code','Consolas',monospace; font-weight: 600; }
kbd { padding: 4px 8px; background: var(--glass-bg); border: 1px solid var(--border); border-radius: 6px; font-size: 12px; font-family: 'Cascadia Code', monospace; box-shadow: 0 2px 4px rgba(0,0,0,0.1); font-weight: 600; }
.code-block { background: var(--code-bg); border: 1px solid var(--border); border-radius: 12px; padding: 16px 20px; overflow-x: auto; margin-bottom: 8px; }
.code-block code { font-family: 'Cascadia Code','Fira Code','Consolas',monospace; font-size: 14px; color: var(--code-color); line-height: 1.8; white-space: pre; background: transparent; padding: 0; }
.comment { color: var(--text-muted); font-style: italic; }

.tabs-bar { display: flex; gap: 4px; margin-bottom: 8px; flex-wrap: wrap; }
.tab-btn { padding: 6px 16px; border: 1px solid var(--border); border-radius: 8px; background: var(--glass-bg); color: var(--text-secondary); font-size: 13px; font-weight: 600; cursor: pointer; transition: all 0.2s; font-family: inherit; }
.tab-btn.active { background: var(--accent-light); border-color: var(--accent); color: var(--accent); }
.tab-btn:hover:not(.active) { border-color: color-mix(in srgb, var(--accent) 30%, transparent); }

.prep-grid { display: grid; grid-template-columns: repeat(2, 1fr); gap: 16px; }
.prep-item { padding: 24px; border-radius: 16px; transition: all 0.3s; }
.prep-item:hover { transform: translateY(-4px); box-shadow: 0 12px 32px rgba(0, 0, 0, 0.1); border-color: var(--accent); }
.prep-icon { font-size: 40px; margin-bottom: 12px; }
.prep-item h3 { margin: 0 0 8px; font-size: 18px; font-weight: 700; color: var(--text-primary); }
.prep-item p { margin: 0 0 12px; color: var(--text-secondary); font-size: 14px; line-height: 1.6; }
.prep-link { display: inline-flex; align-items: center; gap: 4px; color: var(--accent); font-size: 14px; font-weight: 600; transition: all 0.2s; text-decoration: none; }
.prep-link:hover { gap: 8px; }
.inline-code-group { display: flex; gap: 8px; flex-wrap: wrap; }
.inline-code-group code { background: color-mix(in srgb, var(--accent) 12%, transparent); padding: 6px 12px; border-radius: 8px; font-size: 13px; }
.prep-badge { display: inline-block; padding: 4px 12px; background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%); color: white; border-radius: 100px; font-size: 12px; font-weight: 700; margin-top: 8px; }
.highlight-prep { border: 2px solid color-mix(in srgb, #f5576c 30%, transparent); background: color-mix(in srgb, #f093fb 5%, var(--glass-bg)); }

.install-steps-list { display: flex; flex-direction: column; gap: 24px; }
.install-step-item { display: flex; gap: 20px; align-items: flex-start; }
.step-marker { width: 40px; height: 40px; border-radius: 12px; background: var(--accent-gradient); color: white; display: grid; place-items: center; font-size: 18px; font-weight: 700; flex-shrink: 0; box-shadow: 0 4px 16px color-mix(in srgb, var(--accent) 30%, transparent); }
.step-marker.blue { background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%); box-shadow: 0 4px 16px color-mix(in srgb, #4facfe 30%, transparent); }
.step-body { flex: 1; }
.step-body h3 { margin: 0 0 8px; font-size: 18px; font-weight: 700; color: var(--text-primary); }
.step-body p { margin: 0 0 16px; color: var(--text-secondary); font-size: 14px; line-height: 1.6; }
.download-box { padding: 16px; border-radius: 12px; margin-bottom: 16px; }
.download-btn { display: inline-flex; align-items: center; gap: 10px; padding: 12px 24px; background: var(--accent-gradient); color: white; border-radius: 12px; font-weight: 600; font-size: 15px; transition: all 0.3s; text-decoration: none; box-shadow: 0 4px 16px color-mix(in srgb, var(--accent) 30%, transparent); }
.download-btn:hover { transform: translateY(-2px); box-shadow: 0 8px 24px color-mix(in srgb, var(--accent) 40%, transparent); }
.platform-guide { display: flex; flex-direction: column; gap: 8px; }
.platform-item { display: flex; align-items: center; gap: 12px; font-size: 14px; color: var(--text-secondary); }
.platform-tag { padding: 4px 10px; background: var(--accent-light); color: var(--accent); border-radius: 6px; font-size: 12px; font-weight: 700; }
.alt-install-details { margin-top: 12px; }
.alt-install-details summary { cursor: pointer; font-size: 13px; color: var(--accent); font-weight: 600; }
.alt-install-details summary:hover { text-decoration: underline; }
.alt-install-content { margin-top: 10px; padding: 12px; border-radius: 10px; background: var(--glass-bg); border: 1px solid var(--border); }
.alt-install-content p { margin: 0 0 6px; font-size: 13px; color: var(--text-secondary); }
.alt-install-content p:last-child { margin-bottom: 0; }
.alt-install-content code { font-size: 13px; padding: 2px 6px; border-radius: 4px; background: var(--code-bg); color: var(--accent); }
.alt-install-content a { color: var(--accent); }

.feature-badges { display: flex; gap: 10px; margin-bottom: 20px; flex-wrap: wrap; }
.feature-badge { padding: 8px 16px; border-radius: 100px; font-size: 13px; font-weight: 600; }
.feature-badge.success { background: color-mix(in srgb, #2ecc71 15%, transparent); color: #2ecc71; border: 1px solid color-mix(in srgb, #2ecc71 30%, transparent); }
.tip-banner { display: flex; align-items: center; gap: 12px; padding: 16px 20px; border-radius: 12px; margin-bottom: 24px; font-size: 14px; line-height: 1.6; color: var(--text-primary); }

.os-guide { display: flex; flex-direction: column; gap: 28px; }
.guide-step { display: flex; gap: 20px; align-items: flex-start; }
.guide-num { width: 44px; height: 44px; border-radius: 12px; background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%); color: white; display: grid; place-items: center; font-size: 20px; font-weight: 700; flex-shrink: 0; box-shadow: 0 4px 16px color-mix(in srgb, #4facfe 30%, transparent); }
.guide-content { flex: 1; }
.guide-content h3 { margin: 0 0 8px; font-size: 18px; font-weight: 700; color: var(--text-primary); }
.guide-content p { margin: 0 0 12px; color: var(--text-secondary); font-size: 14px; line-height: 1.6; }
.warning-box { display: flex; align-items: center; gap: 10px; padding: 12px 16px; border-radius: 10px; margin-top: 12px; font-size: 13px; color: var(--text-primary); }
.help-text { margin-top: 8px; font-size: 13px; color: var(--text-muted); font-style: italic; }
.login-section { margin-top: 32px; padding-top: 28px; border-top: 2px dashed var(--border); }
.login-section h3 { margin: 0 0 12px; font-size: 18px; font-weight: 700; color: var(--text-primary); }
.login-section p { margin: 0 0 12px; color: var(--text-secondary); font-size: 14px; line-height: 1.6; }
.login-section h3 { margin: 0 0 12px; font-size: 18px; font-weight: 700; color: var(--text-primary); }
.login-section p { margin: 0 0 12px; color: var(--text-secondary); font-size: 14px; line-height: 1.6; }

.usage-grid { display: grid; grid-template-columns: repeat(2, 1fr); gap: 16px; }
.usage-item { padding: 24px; border-radius: 16px; transition: all 0.3s; }
.usage-item:hover { transform: translateY(-4px); box-shadow: 0 12px 32px rgba(0, 0, 0, 0.1); border-color: var(--accent); }
.usage-icon { font-size: 36px; margin-bottom: 12px; }
.usage-item h3 { margin: 0 0 12px; font-size: 17px; font-weight: 700; color: var(--text-primary); }
.usage-tip { margin: 8px 0 0; font-size: 13px; color: var(--text-muted); font-style: italic; }
.example-list { display: flex; flex-direction: column; gap: 10px; }
.example-item { display: flex; align-items: center; gap: 8px; padding: 10px 12px; background: var(--glass-bg); border-radius: 8px; font-size: 13px; border: 1px solid var(--border); }
.example-prompt { color: var(--text-secondary); flex: 1; }
.example-cmd { padding: 4px 10px; background: var(--accent-light); color: var(--accent); border-radius: 6px; font-family: 'Cascadia Code', monospace; font-weight: 700; font-size: 12px; }
.example-desc { color: var(--text-muted); font-size: 12px; }
.highlight-usage { border: 2px solid color-mix(in srgb, #2ecc71 30%, transparent); background: color-mix(in srgb, #2ecc71 5%, var(--glass-bg)); }

.faq-item { padding: 14px 16px; border: 1px solid var(--border); border-radius: 10px; margin-bottom: 8px; background: var(--glass-bg); }
.faq-item strong { color: var(--text-primary); font-size: 14px; }
.faq-item p { color: var(--text-secondary); margin: 6px 0 0; font-size: 14px; line-height: 1.7; }
.faq-item p code { font-size: 13px; background: var(--code-bg); padding: 2px 6px; border-radius: 4px; color: var(--accent); }

.tool-links-section { margin-top: 20px; padding: 20px; border-radius: 16px; background: var(--glass-bg); border: 1px solid var(--border); }
.tool-links-section h3 { margin: 0 0 16px; font-size: 16px; color: var(--text-primary); }
.tool-links-grid { display: grid; gap: 12px; }
.tool-link-card { display: flex; align-items: center; gap: 14px; padding: 16px; border-radius: 12px; border: 1px solid var(--border); background: color-mix(in srgb, var(--glass-bg) 50%, transparent); text-decoration: none; transition: all 0.2s; }
.tool-link-card:hover { border-color: var(--accent); transform: translateY(-2px); }
.tool-link-icon { font-size: 24px; }
.tool-link-card strong { color: var(--text-primary); font-size: 14px; }
.tool-link-card p { color: var(--text-secondary); font-size: 13px; margin: 2px 0 0; }
.tool-link-arrow { color: var(--accent); font-weight: 700; margin-left: auto; }

.tool-grid { display: grid; gap: 24px; }
.tool-card { padding: 24px; border-radius: 16px; }
.tool-card-header { display: flex; align-items: center; gap: 10px; margin-bottom: 8px; }
.tool-card-header h3 { margin: 0; font-size: 18px; color: var(--text-primary); }
.tool-badge { font-size: 11px; font-weight: 700; padding: 2px 8px; border-radius: 100px; background: var(--accent); color: #fff; }
.tool-desc { color: var(--text-secondary); font-size: 14px; line-height: 1.7; margin: 0 0 14px; }
.tool-features { display: grid; gap: 6px; margin-bottom: 16px; }
.tool-feature { font-size: 14px; color: var(--text-primary); line-height: 1.6; }
.tool-install { margin-bottom: 16px; }
.tool-install strong { font-size: 14px; color: var(--text-primary); }
.tool-link-btn { display: inline-flex; align-items: center; gap: 4px; color: var(--accent); font-weight: 700; font-size: 14px; text-decoration: none; transition: gap 0.2s; }
.tool-link-btn:hover { gap: 8px; }

.page-footer { text-align: center; padding: 32px 0 0; color: var(--text-muted); font-size: 13px; border-top: 1px solid var(--border); margin-top: 32px; }
.page-footer a { color: var(--accent); }
.cross-links { margin-top: 10px; display: flex; justify-content: center; gap: 16px; flex-wrap: wrap; font-size: 13px; }
.cross-links a { color: var(--accent); text-decoration: none; }
.cross-links a:hover { text-decoration: underline; }

@media (max-width: 640px) {
  .prep-grid { grid-template-columns: 1fr; }
  .usage-grid { grid-template-columns: 1fr; }
  .quick-stats { gap: 20px; }
  .hero-section { margin-bottom: 24px; }
  .section-title { font-size: 22px; }
}
</style>
