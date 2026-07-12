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
          <h1>CC Switch 完全教程</h1>
          <p>跨平台 AI 编程工具配置管理 · 供应商切换 / 代理高可用 / MCP 管理</p>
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
        <h2 class="section-title">CC Switch 完全教程</h2>
        <p class="section-desc">统一管理 Claude Code / Codex / Gemini CLI / OpenCode 等 AI 编程工具的配置 — 供应商切换 · 代理高可用 · MCP 管理</p>
        <div class="quick-stats">
          <div><strong>🔄</strong><span>一键切换</span></div>
          <div><strong>🖥️</strong><span>跨平台桌面</span></div>
          <div><strong>🛡️</strong><span>故障转移</span></div>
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

            <!-- 1. 软件介绍 -->
            <div v-if="sec.id === 'intro'">
              <p class="body-text">
                <strong>CC Switch</strong> 是一款跨平台桌面应用，专为使用 AI 编程工具的开发者设计。它帮助你统一管理
                <strong>Claude Code</strong>、<strong>Claude Desktop</strong>、<strong>Codex</strong>、<strong>Gemini CLI</strong>、
                <strong>OpenCode</strong> 等受管应用的配置。
              </p>

              <h4 class="sub-h4">解决什么问题</h4>
              <p class="body-text">在日常开发中，你可能会遇到这些痛点：</p>
              <div class="pain-points">
                <div class="pain-point-item">
                  <span class="pain-icon">😕</span>
                  <div><strong>多供应商切换麻烦</strong><p>使用不同的 API 供应商（官方、中转服务商），需要手动修改配置文件</p></div>
                </div>
                <div class="pain-point-item">
                  <span class="pain-icon">📂</span>
                  <div><strong>配置分散难管理</strong><p>Claude Code、Codex、Gemini、OpenCode 等各有独立的配置文件，格式不同</p></div>
                </div>
                <div class="pain-point-item">
                  <span class="pain-icon">📊</span>
                  <div><strong>无法监控用量</strong><p>不知道 API 调用了多少次，花了多少钱</p></div>
                </div>
                <div class="pain-point-item">
                  <span class="pain-icon">⚠️</span>
                  <div><strong>服务不稳定</strong><p>单一供应商出问题时，整个工作流中断</p></div>
                </div>
              </div>

              <div class="highlight-box glass-success" style="margin-top: 16px;">
                <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                  <path d="M22 11.08V12a10 10 0 1 1-5.93-9.14" />
                  <polyline points="22 4 12 14.01 9 11.01" />
                </svg>
                <span><strong>完全开源免费</strong>：仅需准备各 API 提供商的密钥即可使用，支持 Windows / macOS / Linux</span>
              </div>
            </div>

            <!-- 2. 核心功能 -->
            <div v-if="sec.id === 'features'">
              <div class="feature-group">
                <h4 class="sub-h4">🔌 供应商管理</h4>
                <ul class="feature-list">
                  <li>一键切换多个 API 供应商配置</li>
                  <li>支持预设模板，快速添加常用供应商</li>
                  <li>统一供应商功能，跨应用共享配置</li>
                  <li>Claude Desktop 第三方供应商、直连模式与模型映射</li>
                  <li>用量查询与余额显示</li>
                  <li>端点速度测试</li>
                </ul>
              </div>

              <div class="feature-group">
                <h4 class="sub-h4">🧩 扩展功能</h4>
                <ul class="feature-list">
                  <li><strong>MCP 服务器</strong>：管理 Model Context Protocol 服务器，扩展 AI 能力</li>
                  <li><strong>Prompts</strong>：管理系统提示词预设，快速切换不同场景</li>
                  <li><strong>Skills</strong>：安装和管理技能扩展</li>
                </ul>
              </div>

              <div class="feature-group">
                <h4 class="sub-h4">🛡️ 代理与高可用</h4>
                <ul class="feature-list">
                  <li>本地代理服务，记录请求日志和用量统计</li>
                  <li>自动故障转移，主供应商失败时自动切换备用</li>
                  <li>熔断器机制，防止频繁重试失败的供应商</li>
                  <li>详细的 Token 用量追踪与成本估算</li>
                </ul>
              </div>

              <!-- 主界面截图模拟 -->
              <div class="ui-mockup" style="margin-top: 16px;">
                <div class="mockup-app">
                  <div class="mockup-app-toolbar">
                    <div class="mockup-app-btn">←</div>
                    <div class="mockup-app-btn">→</div>
                    <div class="mockup-app-btn primary">+ 添加供应商</div>
                    <div style="flex:1"></div>
                    <div class="mockup-app-btn">🟢 代理运行中</div>
                    <div class="mockup-app-btn">⚙️</div>
                  </div>
                  <div class="mockup-app-sidebar">
                    <div class="mockup-app-nav active">🔌 供应商</div>
                    <div class="mockup-app-nav">🛡️ 代理服务</div>
                    <div class="mockup-app-nav">🧩 MCP 服务器</div>
                    <div class="mockup-app-nav">📝 Prompts</div>
                    <div class="mockup-app-nav">⚡ Skills</div>
                    <div class="mockup-app-nav">📊 用量统计</div>
                    <div class="mockup-app-nav">⚙️ 设置</div>
                  </div>
                  <div class="mockup-app-content">
                    <div class="mockup-provider-card active">
                      <div class="mpc-header">
                        <span class="mpc-badge">Claude Code</span>
                        <span class="mpc-status active">● 当前使用</span>
                      </div>
                      <div class="mpc-name">PackyCode ⭐</div>
                      <div class="mpc-info">端点: https://api.packycode.com · 余额: ¥128.50</div>
                    </div>
                    <div class="mockup-provider-card">
                      <div class="mpc-header">
                        <span class="mpc-badge">Claude Code</span>
                        <span class="mpc-status">○ 备用</span>
                      </div>
                      <div class="mpc-name">DeepSeek</div>
                      <div class="mpc-info">端点: https://api.deepseek.com · 余额: ¥56.20</div>
                    </div>
                    <div class="mockup-provider-card">
                      <div class="mpc-header">
                        <span class="mpc-badge">Codex</span>
                        <span class="mpc-status">○ 备用</span>
                      </div>
                      <div class="mpc-name">AIGoCode</div>
                      <div class="mpc-info">端点: https://api.aigocode.com · 余额: --</div>
                    </div>
                  </div>
                </div>
                <p class="mockup-caption">CC Switch 主界面 — 供应商管理面板</p>
              </div>
            </div>

            <!-- 3. 支持的应用与平台 -->
            <div v-if="sec.id === 'apps'">
              <h4 class="sub-h4">支持的应用</h4>
              <div class="app-grid">
                <div class="app-card"><span class="app-icon">🤖</span><strong>Claude Code</strong><p>Anthropic 官方的 AI 编程助手</p></div>
                <div class="app-card"><span class="app-icon">💻</span><strong>Claude Desktop</strong><p>Claude 桌面应用，支持官方登录与第三方 3P profile</p></div>
                <div class="app-card"><span class="app-icon">📝</span><strong>Codex</strong><p>OpenAI 的代码生成工具</p></div>
                <div class="app-card"><span class="app-icon">✨</span><strong>Gemini CLI</strong><p>Google 的 AI 命令行工具</p></div>
                <div class="app-card"><span class="app-icon">🔓</span><strong>OpenCode</strong><p>开源 AI 编程终端工具</p></div>
              </div>

              <h4 class="sub-h4" style="margin-top: 20px;">支持的平台</h4>
              <div class="platform-grid">
                <div class="platform-card"><span class="platform-icon">🪟</span><strong>Windows</strong><p>10 及以上</p></div>
                <div class="platform-card"><span class="platform-icon">🍎</span><strong>macOS</strong><p>12 (Monterey) 及以上</p></div>
                <div class="platform-card"><span class="platform-icon">🐧</span><strong>Linux</strong><p>Ubuntu 22.04+ / Debian 11+ / Fedora 34+（x64 / ARM64）</p></div>
              </div>

              <h4 class="sub-h4" style="margin-top: 20px;">技术架构</h4>
              <div class="tech-stack">
                <div class="tech-item"><span class="tech-label">前端</span><span class="tech-value">React 18 + TypeScript + Tailwind CSS</span></div>
                <div class="tech-item"><span class="tech-label">后端</span><span class="tech-value">Tauri 2 + Rust</span></div>
                <div class="tech-item"><span class="tech-label">数据存储</span><span class="tech-value">SQLite（供应商、MCP、Prompts）+ JSON（设备设置）</span></div>
              </div>
              <p class="body-text" style="margin-top: 8px;">这种架构确保了跨平台一致的体验、原生级别的性能、安全的本地数据存储。</p>
            </div>

            <!-- 4. 安装方式 -->
            <div v-if="sec.id === 'install'">
              <div class="sub-section">
                <h4>🍎 macOS</h4>
                <p class="body-text">推荐前往 <a href="https://github.com/farion1231/cc-switch/releases" target="_blank" style="color: var(--accent)">GitHub Releases</a> 下载 .dmg 安装包。macOS 版本已通过 Apple 代码签名和公证，可直接下载安装。</p>
                <div class="code-block"><code>brew install --cask cc-switch</code></div>
                <p class="body-text" style="margin-top: 8px; font-size: 13px; color: var(--text-muted);">CC Switch 主要通过 GitHub Releases 分发；Homebrew cask 名称请以官方 README 为准，或直接从 Releases 下载。</p>
              </div>
              <div class="sub-section">
                <h4>🪟 Windows</h4>
                <p class="body-text">前往 <a href="https://github.com/farion1231/cc-switch/releases" target="_blank" style="color: var(--accent)">GitHub Releases</a> 下载 .msi 或 .exe 安装包。</p>
                <div class="tip-block">
                  <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                  如果安装后无法启动，请安装 <a href="https://developer.microsoft.com/en-us/microsoft-edge/webview2/" target="_blank" style="color: var(--accent)">Microsoft Edge WebView2</a> 运行时，并将 CC Switch 添加到杀毒软件白名单。
                </div>
              </div>
              <div class="sub-section">
                <h4>🐧 Linux</h4>
                <p class="body-text">前往 <a href="https://github.com/farion1231/cc-switch/releases" target="_blank" style="color: var(--accent)">GitHub Releases</a> 下载 .AppImage 文件，在文件所在目录打开终端执行以下命令：</p>
                <div class="code-block"><code>chmod +x CC-Switch-*.AppImage
./CC-Switch-*.AppImage

# 如果仍然失败，尝试
./CC-Switch-*.AppImage --no-sandbox</code></div>
              </div>
            </div>

            <!-- 5. 供应商管理 -->
            <div v-if="sec.id === 'providers'">
              <p class="body-text">点击主界面右上角的 <strong>+</strong> 按钮，打开添加供应商面板。面板分为两个 Tab：</p>
              <ul class="feature-list">
                <li><strong>应用专属供应商</strong>：仅用于当前选中的应用（Claude Code / Codex / Gemini 等）</li>
                <li><strong>统一供应商</strong>：跨应用共享的配置</li>
              </ul>

              <h4 class="sub-h4" style="margin-top: 16px;">使用预设添加</h4>
              <p class="body-text">预设是预先配置好的供应商模板，只需填写 API Key 即可使用。</p>
              <div class="steps-list">
                <div class="step-item"><strong>Step 1</strong> — 在「预设」下拉框中选择供应商</div>
                <div class="step-item"><strong>Step 2</strong> — 名称和端点会自动填充</div>
                <div class="step-item"><strong>Step 3</strong> — 填写你的 API Key（可选填写备注）</div>
                <div class="step-item"><strong>Step 4</strong> — 点击「添加」</div>
              </div>

              <!-- 供应商面板截图 -->
              <div class="ui-mockup" style="margin-top: 16px;">
                <div class="mockup-app">
                  <div class="mockup-app-toolbar">
                    <div class="mockup-app-btn">←</div>
                    <div class="mockup-app-btn">→</div>
                    <div style="flex:1"></div>
                    <div class="mockup-app-btn primary">添加供应商</div>
                  </div>
                  <div class="mockup-app-content" style="display: flex; flex-direction: column; gap: 12px; padding: 20px;">
                    <div style="display: flex; gap: 8px; margin-bottom: 16px;">
                      <div style="padding: 6px 14px; border-radius: 8px; background: var(--accent); color: #fff; font-size: 13px; font-weight: 600;">应用专属</div>
                      <div style="padding: 6px 14px; border-radius: 8px; background: var(--glass-bg); border: 1px solid var(--border); font-size: 13px; color: var(--text-muted);">统一供应商</div>
                    </div>
                    <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 12px;">
                      <div>
                        <div style="font-size: 12px; color: var(--text-muted); margin-bottom: 4px;">预设</div>
                        <div style="padding: 8px 12px; border: 1px solid var(--accent); border-radius: 8px; background: var(--accent-light); font-size: 13px; color: var(--accent);">PackyCode ⭐</div>
                      </div>
                      <div>
                        <div style="font-size: 12px; color: var(--text-muted); margin-bottom: 4px;">名称</div>
                        <div style="padding: 8px 12px; border: 1px solid var(--border); border-radius: 8px; font-size: 13px;">PackyCode</div>
                      </div>
                      <div style="grid-column: 1 / -1;">
                        <div style="font-size: 12px; color: var(--text-muted); margin-bottom: 4px;">端点</div>
                        <div style="padding: 8px 12px; border: 1px solid var(--border); border-radius: 8px; font-size: 13px; color: var(--text-muted);">https://api.packycode.com</div>
                      </div>
                      <div style="grid-column: 1 / -1;">
                        <div style="font-size: 12px; color: var(--text-muted); margin-bottom: 4px;">API Key</div>
                        <div style="padding: 8px 12px; border: 1px solid var(--border); border-radius: 8px; font-size: 13px; color: var(--text-muted);">sk-••••••••••••••••••••</div>
                      </div>
                    </div>
                    <div style="margin-top: 16px; display: flex; gap: 8px; justify-content: flex-end;">
                      <div style="padding: 8px 20px; border-radius: 8px; border: 1px solid var(--border); font-size: 13px; color: var(--text-muted);">取消</div>
                      <div style="padding: 8px 20px; border-radius: 8px; background: var(--accent); color: #fff; font-size: 13px; font-weight: 600;">添加</div>
                    </div>
                  </div>
                </div>
                <p class="mockup-caption">添加供应商面板 — 预设模板自动填充</p>
              </div>

              <h4 class="sub-h4" style="margin-top: 20px;">常用预设列表</h4>
              <div class="preset-tabs">
                <div class="preset-tab active">Claude</div>
                <div class="preset-tab">Codex</div>
                <div class="preset-tab">Gemini</div>
                <div class="preset-tab">OpenCode</div>
              </div>
              <div class="preset-table">
                <div class="preset-row preset-header">
                  <span>预设名称</span><span>说明</span>
                </div>
                <div class="preset-row"><span>Claude 官方</span><span>使用 Anthropic 官方账号登录</span></div>
                <div class="preset-row"><span>DeepSeek</span><span>DeepSeek 模型</span></div>
                <div class="preset-row"><span>智谱 GLM</span><span>智谱 AI 的 GLM 模型</span></div>
                <div class="preset-row"><span>百炼</span><span>阿里云百炼（通义千问）</span></div>
                <div class="preset-row"><span>Kimi</span><span>Moonshot Kimi 模型</span></div>
                <div class="preset-row"><span>Kimi For Coding</span><span>Kimi 编程专用模型</span></div>
                <div class="preset-row"><span>PackyCode ⭐</span><span>PackyCode 中转服务（官方合作伙伴）</span></div>
                <div class="preset-row"><span>AiHubMix</span><span>AiHubMix 聚合服务</span></div>
                <div class="preset-row"><span>SiliconFlow</span><span>硅基流动</span></div>
                <div class="preset-row"><span>OpenRouter</span><span>聚合路由服务</span></div>
                <div class="preset-row"><span>Nvidia</span><span>Nvidia AI 服务</span></div>
                <div class="preset-row"><span>Xiaomi MiMo</span><span>小米 MiMo 模型</span></div>
              </div>
              <p class="body-text" style="margin-top: 8px; font-size: 13px; color: var(--text-muted);">⭐ 标注为官方合作伙伴。预设列表可能随版本更新，以应用内实际显示为准。</p>

              <h4 class="sub-h4" style="margin-top: 20px;">Claude Desktop 特殊模式</h4>
              <p class="body-text">Claude Desktop 面板内置从 Claude Code 预设目录转换而来的供应商预设。添加时可选择：</p>
              <div class="mode-grid">
                <div class="mode-card"><span class="mode-icon">🔗</span><strong>直连模式</strong><p>供应商原生支持 Anthropic Messages API，Claude Desktop 可直接访问</p></div>
                <div class="mode-card"><span class="mode-icon">🗺️</span><strong>模型映射模式</strong><p>非 Claude 模型通过 CC Switch 本地网关映射为 Sonnet / Opus / Haiku 路由</p></div>
                <div class="mode-card"><span class="mode-icon">🏛️</span><strong>官方登录模式</strong><p>恢复 Claude Desktop 官方登录模式</p></div>
              </div>

              <h4 class="sub-h4" style="margin-top: 20px;">用量查询与余额显示</h4>
              <p class="body-text">CC Switch 支持两种用量查询方式：</p>
              <div class="tip-block" style="margin-top: 8px;">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                <span><strong>官方订阅类</strong>（Claude / Codex / Gemini 官方登录、GitHub Copilot、Codex OAuth 反向代理）会在启用供应商后<strong>自动显示配额</strong>。其他所有供应商需要手动到供应商卡片的「用量查询」面板中打开开关并选择内置模板。</span>
              </div>
            </div>

            <!-- 6. 代理与高可用 -->
            <div v-if="sec.id === 'proxy'">
              <p class="body-text">代理服务在本地启动一个 HTTP 代理，所有 API 请求都通过代理转发。</p>

              <h4 class="sub-h4">什么时候需要开启代理？</h4>
              <div class="scenario-grid">
                <div class="scenario-card need">
                  <div class="scenario-badge">✅ 需要开启</div>
                  <ul class="scenario-list">
                    <li><strong>多供应商故障转移</strong> — 主供应商挂了自动切到备用，不中断工作流</li>
                    <li><strong>统计 API 用量和成本</strong> — 想知道每次调用花了多少 Token、多少钱</li>
                    <li><strong>查看请求日志</strong> — 排查问题需要看完整的请求/响应记录</li>
                    <li><strong>使用 API 格式转换</strong> — 把 OpenAI 兼容的供应商用于 Claude Code</li>
                    <li><strong>集中管理多个应用</strong> — 同时用 Claude Code + Codex + Gemini，统一监控</li>
                  </ul>
                </div>
                <div class="scenario-card no-need">
                  <div class="scenario-badge gray">⚪ 可以不开</div>
                  <ul class="scenario-list">
                    <li><strong>单一供应商够用</strong> — 只用一个 API，不需要自动切换</li>
                    <li><strong>不需要用量统计</strong> — 供应商后台自己能看账单</li>
                    <li><strong>追求最低延迟</strong> — 代理会多一跳转发，虽然延迟极低但确实多一层</li>
                    <li><strong>临时使用</strong> — 只是快速切换一下供应商，用完就关</li>
                  </ul>
                </div>
              </div>

              <div class="tip-block" style="margin-top: 12px;">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                <span><strong>简单来说</strong>：如果你只是切换供应商，<strong>不需要开代理</strong>，直接在供应商卡片上点「启用」即可。代理是<strong>可选的高级功能</strong>，需要故障转移、用量监控、日志记录时才开启。</span>
              </div>

              <h4 class="sub-h4" style="margin-top: 20px;">主要用途</h4>
              <ul class="feature-list">
                <li>记录请求日志</li>
                <li>统计 API 用量</li>
                <li>支持故障转移</li>
                <li>集中管理多个应用的请求</li>
              </ul>

              <h4 class="sub-h4" style="margin-top: 16px;">启动代理</h4>
              <div class="steps-list">
                <div class="step-item"><strong>方式一</strong> — 点击主界面顶部的<strong>代理开关</strong>按钮（🔴 白色=未运行，🟢 绿色=运行中）</div>
                <div class="step-item"><strong>方式二</strong> — 打开「设置 → 高级 → 代理服务」，点击右上角的开关</div>
              </div>

              <!-- 代理面板截图 -->
              <div class="ui-mockup" style="margin-top: 16px;">
                <div class="mockup-app">
                  <div class="mockup-app-toolbar">
                    <div class="mockup-app-btn">←</div>
                    <div class="mockup-app-btn">→</div>
                    <div style="flex:1"></div>
                    <div class="mockup-app-btn" style="background: #10b981; color: #fff;">🟢 代理运行中</div>
                  </div>
                  <div class="mockup-app-content" style="display: flex; flex-direction: column; gap: 16px; padding: 20px;">
                    <div style="display: grid; grid-template-columns: repeat(auto-fit, minmax(120px, 1fr)); gap: 12px;">
                      <div style="background: var(--glass-bg); border: 1px solid var(--border); border-radius: 10px; padding: 12px; text-align: center;">
                        <div style="font-size: 11px; color: var(--text-muted);">服务地址</div>
                        <div style="font-size: 13px; font-weight: 700; color: var(--accent); margin-top: 4px;">127.0.0.1:15721</div>
                      </div>
                      <div style="background: var(--glass-bg); border: 1px solid var(--border); border-radius: 10px; padding: 12px; text-align: center;">
                        <div style="font-size: 11px; color: var(--text-muted);">活跃连接</div>
                        <div style="font-size: 20px; font-weight: 800; color: var(--text-primary); margin-top: 4px;">3</div>
                      </div>
                      <div style="background: var(--glass-bg); border: 1px solid var(--border); border-radius: 10px; padding: 12px; text-align: center;">
                        <div style="font-size: 11px; color: var(--text-muted);">总请求数</div>
                        <div style="font-size: 20px; font-weight: 800; color: var(--text-primary); margin-top: 4px;">1,284</div>
                      </div>
                      <div style="background: var(--glass-bg); border: 1px solid var(--border); border-radius: 10px; padding: 12px; text-align: center;">
                        <div style="font-size: 11px; color: var(--text-muted);">成功率</div>
                        <div style="font-size: 20px; font-weight: 800; color: #10b981; margin-top: 4px;">98.2%</div>
                      </div>
                    </div>
                    <div style="background: var(--glass-bg); border: 1px solid var(--border); border-radius: 10px; padding: 14px;">
                      <div style="font-size: 12px; font-weight: 700; color: var(--text-muted); margin-bottom: 10px;">故障转移队列</div>
                      <div style="font-family: 'Cascadia Code', monospace; font-size: 12px; line-height: 2;">
                        <div style="color: var(--accent);">Claude</div>
                        <div style="color: var(--text-secondary); padding-left: 16px;">├── 1. PackyCode <span style="color: #10b981;">[当前使用] ●</span></div>
                        <div style="color: var(--text-secondary); padding-left: 16px;">├── 2. AIGoCode <span style="color: #10b981;">●</span></div>
                        <div style="color: var(--text-secondary); padding-left: 16px;">└── 3. 备用供应商 <span style="color: var(--text-muted);">○</span></div>
                        <div style="color: var(--accent); margin-top: 4px;">Codex</div>
                        <div style="color: var(--text-secondary); padding-left: 16px;">├── 1. AIGoCode <span style="color: #10b981;">[当前使用] ●</span></div>
                        <div style="color: var(--text-secondary); padding-left: 16px;">└── 2. 备用供应商 <span style="color: #10b981;">●</span></div>
                      </div>
                    </div>
                  </div>
                </div>
                <p class="mockup-caption">代理服务面板 — 实时监控与故障转移队列</p>
              </div>

              <h4 class="sub-h4" style="margin-top: 20px;">代理配置</h4>
              <div class="preset-table">
                <div class="preset-row preset-header"><span>配置项</span><span>说明</span><span>默认值</span></div>
                <div class="preset-row preset-3col"><span>监听地址</span><span>代理绑定的 IP 地址</span><span>127.0.0.1</span></div>
                <div class="preset-row preset-3col"><span>监听端口</span><span>代理监听的端口</span><span>15721</span></div>
                <div class="preset-row preset-3col"><span>启用日志</span><span>是否记录请求日志</span><span>开启</span></div>
              </div>

              <h4 class="sub-h4" style="margin-top: 20px;">API 格式转换</h4>
              <p class="body-text">代理支持为配置了非 Anthropic 格式的供应商自动进行 API 格式转换。这使你可以将仅支持 OpenAI 兼容 API 的供应商用于 Claude Code。</p>
              <div class="preset-table">
                <div class="preset-row preset-header"><span>供应商 API 格式</span><span>代理行为</span></div>
                <div class="preset-row preset-2col"><span>Anthropic Messages</span><span>透传（不转换）</span></div>
                <div class="preset-row preset-2col"><span>OpenAI Chat Completions</span><span>将 Anthropic 请求转换为 OpenAI Chat 格式，响应反向转换</span></div>
                <div class="preset-row preset-2col"><span>OpenAI Responses API</span><span>将 Anthropic 请求转换为 OpenAI Responses 格式，响应反向转换</span></div>
              </div>

              <h4 class="sub-h4" style="margin-top: 20px;">熔断器机制</h4>
              <p class="body-text">熔断器防止频繁重试失败的供应商，保护系统稳定性：</p>
              <div class="circuit-grid">
                <div class="circuit-card healthy"><span class="circuit-dot green"></span><strong>🟢 健康</strong><p>连续失败 0 次</p></div>
                <div class="circuit-card degraded"><span class="circuit-dot yellow"></span><strong>🟡 降级</strong><p>连续失败 1-2 次</p></div>
                <div class="circuit-card unhealthy"><span class="circuit-dot red"></span><strong>🔴 不健康</strong><p>连续失败 ≥3 次，触发熔断</p></div>
              </div>
              <p class="body-text" style="margin-top: 8px;">熔断时长默认 60 秒，到期后自动恢复。可在代理面板中重启代理服务重置状态。</p>
            </div>

            <!-- 7. 快速上手 -->
            <div v-if="sec.id === 'usage'">
              <div class="steps-list">
                <div class="step-item"><strong>Step 1</strong> — 启动 CC Switch，应用出现在系统托盘中。首次启动会弹出配置向导。</div>
                <div class="step-item"><strong>Step 2</strong> — 选择目标 CLI 工具（Claude Code / Codex / Gemini 等），点击 <strong>+</strong> 添加供应商，选择预设并填入 API Key。</div>
                <div class="step-item"><strong>Step 3</strong> — 在供应商卡片上点击「启用」，切换为当前使用的供应商。</div>
                <div class="step-item"><strong>Step 4</strong> — 打开终端使用 claude、codex 等命令。<strong>切换供应商后需重启终端会话</strong>（即完全关闭终端窗口再重新打开，而不是新开一个 tab）即可生效（Gemini 可即时生效）。</div>
                <div class="step-item"><strong>Step 5（可选）</strong> — 开启代理服务，启用故障转移和用量统计。</div>
              </div>

              <h4 class="sub-h4" style="margin-top: 16px;">恢复官方登录</h4>
              <p class="body-text">如果你想恢复使用官方账号登录：</p>
              <div class="steps-list">
                <div class="step-item"><strong>1</strong> — 选择「官方登录」预设（Claude/Codex）或「Google 官方」预设（Gemini）</div>
                <div class="step-item"><strong>2</strong> — 点击「启用」</div>
                <div class="step-item"><strong>3</strong> — 重启对应的 CLI 工具</div>
                <div class="step-item"><strong>4</strong> — 按照 CLI 工具的登录流程操作</div>
              </div>

              <h4 class="sub-h4" style="margin-top: 16px;">轻量模式</h4>
              <p class="body-text">从系统托盘菜单切换"轻量模式"，主窗口关闭，CC Switch 仅作为托盘应用运行，显著减少内存占用，同时保留托盘菜单功能。再次切换或点击"打开主界面"即可退出。</p>
            </div>

            <!-- 8. 常见问题 -->
            <div v-if="sec.id === 'faq'">
              <div class="faq-group">
                <h4 class="sub-h4">📦 安装问题</h4>
                <div v-for="faq in installFaqs" :key="faq.q" class="faq-item">
                  <strong>{{ faq.q }}</strong>
                  <p>{{ faq.a }}</p>
                </div>
              </div>

              <div class="faq-group">
                <h4 class="sub-h4">🔌 供应商问题</h4>
                <div v-for="faq in providerFaqs" :key="faq.q" class="faq-item">
                  <strong>{{ faq.q }}</strong>
                  <p>{{ faq.a }}</p>
                </div>
              </div>

              <div class="faq-group">
                <h4 class="sub-h4">🛡️ 代理与故障转移</h4>
                <div v-for="faq in proxyFaqs" :key="faq.q" class="faq-item">
                  <strong>{{ faq.q }}</strong>
                  <p>{{ faq.a }}</p>
                </div>
              </div>

              <div class="faq-group">
                <h4 class="sub-h4">📊 配额与余额</h4>
                <div v-for="faq in quotaFaqs" :key="faq.q" class="faq-item">
                  <strong>{{ faq.q }}</strong>
                  <p>{{ faq.a }}</p>
                </div>
              </div>

              <div class="faq-group">
                <h4 class="sub-h4">💾 数据与日志</h4>
                <div v-for="faq in dataFaqs" :key="faq.q" class="faq-item">
                  <strong>{{ faq.q }}</strong>
                  <p>{{ faq.a }}</p>
                </div>
              </div>
            </div>

          </div>
        </div>
      </div>

      <footer class="page-footer">
        <p>基于 CC Switch 官方文档整理 · 最后更新 2026-06</p>
        <div class="cross-links">
          <span>相关工具：</span>
          <RouterLink to="/tool/claude-setup">Claude 配置</RouterLink>
          <RouterLink to="/tool/ollama">Ollama</RouterLink>
          <RouterLink to="/tool/codex">Codex 教程</RouterLink>
          <RouterLink to="/tool/opencode">OpenCode</RouterLink>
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
useScrollReveal('.section-card, .sub-section, .faq-item, .code-block, .ui-mockup')

const themeIcon = computed(() => current.value === 'dark' ? 'sun' : 'moon')
const themeLabel = computed(() => current.value === 'dark' ? '切换日间模式' : '切换暗黑模式')

const openSections = ref<string[]>(['intro'])

function toggleSection(id: string) {
  const idx = openSections.value.indexOf(id)
  if (idx >= 0) openSections.value.splice(idx, 1)
  else openSections.value.push(id)
}

const sections = [
  { id: 'intro', icon: '🔄', title: 'CC Switch 是什么', subtitle: '软件介绍 · 解决的痛点 · 核心价值' },
  { id: 'features', icon: '⚡', title: '核心功能', subtitle: '供应商管理 · 扩展功能 · 代理高可用' },
  { id: 'apps', icon: '📱', title: '支持的应用与平台', subtitle: '5 大应用 · 3 大平台 · 技术架构' },
  { id: 'install', icon: '📥', title: '安装方式', subtitle: 'macOS / Windows / Linux' },
  { id: 'providers', icon: '🔌', title: '供应商管理', subtitle: '预设模板 · Claude Desktop · 用量查询' },
  { id: 'proxy', icon: '🛡️', title: '代理与高可用', subtitle: '故障转移 · 熔断器 · API 格式转换' },
  { id: 'usage', icon: '🚀', title: '快速上手', subtitle: '5 步开始使用 CC Switch' },
  { id: 'faq', icon: '❓', title: '常见问题', subtitle: '安装 · 供应商 · 代理 · 配额 · 数据' },
]

const installFaqs = [
  { q: '❓ macOS 安装需要注意什么？', a: 'macOS 版本已通过 Apple 代码签名和公证，可直接下载安装。如遇问题，请从 GitHub Releases 页面下载最新版本。' },
  { q: '❓ Windows 安装后无法启动？', a: '可能原因：缺少 WebView2 运行时或杀毒软件拦截。解决方法：1. 安装 Microsoft Edge WebView2 运行时；2. 将 CC Switch 添加到杀毒软件白名单。' },
  { q: '❓ Linux AppImage 无法启动？', a: '添加执行权限：chmod +x CC-Switch-*.AppImage，然后运行。如果仍然失败，尝试：./CC-Switch-*.AppImage --no-sandbox' },
]

const providerFaqs = [
  { q: '❓ 切换供应商后不生效？', a: 'CLI 工具需要重新加载配置。Claude Code：关闭并重新打开终端，或重启 IDE；Codex：关闭并重新打开终端；Gemini：托盘切换可即时生效，无需重启。' },
  { q: '❓ API Key 无效？', a: '检查步骤：1. 确认 API Key 正确复制（无多余空格）；2. 确认 API Key 未过期；3. 确认端点地址正确；4. 使用速度测试验证连接。' },
  { q: '❓ 如何恢复官方登录？', a: '选择「官方登录」预设（Claude/Codex）或「Google 官方」预设（Gemini），点击「启用」，重启对应的 CLI 工具，按照 CLI 工具的登录流程操作。' },
]

const proxyFaqs = [
  { q: '❓ 代理服务启动失败（端口被占用）？', a: '检查端口占用：macOS/Linux 执行 lsof -i :15721，Windows 执行 netstat -ano | findstr :15721。关闭占用端口的程序，或在设置中修改端口。' },
  { q: '❓ 故障转移没有触发？', a: '检查清单：1. 代理服务是否运行；2. 应用接管是否开启；3. 自动故障转移是否开启；4. 队列中是否有备用供应商。' },
  { q: '❓ 所有供应商都熔断了？', a: '等待熔断时长到期（默认 60 秒），或重启代理服务重置状态。如果频繁触发，考虑调高失败阈值（如从 3 改为 5）或更换主供应商。' },
  { q: '❓ 代理模式下请求超时？', a: '可能原因：网络问题、供应商服务器问题、代理配置错误。解决方法：检查网络连接、尝试直接访问供应商 API（关闭代理）、检查供应商配置。' },
]

const quotaFaqs = [
  { q: '❓ 为什么有的供应商自动显示配额，有的需要手动启用？', a: '只有官方订阅类（Claude/Codex/Gemini 官方登录、GitHub Copilot、Codex OAuth 反向代理）会在启用后自动显示配额。其他所有供应商需要手动到「用量查询」面板中打开开关并选择内置模板。' },
  { q: '❓ 官方订阅供应商没有显示配额？', a: '检查：1. 确认供应商处于「当前启用」状态；2. 对于 Copilot/Codex OAuth，检查 OAuth Token 是否仍在有效期内；3. 检查网络连通性；4. 点击卡片上的刷新图标手动重新查询。' },
  { q: '❓ Codex 用量和直连时对不上？', a: 'v3.13.0 将 Codex 用量从估算切换为基于 JSONL 会话日志的精确解析。新数据会与官方账单对齐；若仍看到旧的估算数据，可以删除历史条目或等待新会话数据覆盖。' },
]

const dataFaqs = [
  { q: '❓ 配置丢失怎么办？', a: '检查 ~/.cc-switch/ 目录是否存在。可从备份恢复：~/.cc-switch/backups/，或从之前导出的配置文件导入。' },
  { q: '❓ 日志文件在哪里？', a: 'macOS/Linux：~/.cc-switch/logs/；Windows：%APPDATA%\\cc-switch\\logs\\。提交 Issue 时可附上日志文件。' },
  { q: '❓ 托盘图标不显示？', a: 'macOS：检查系统设置中的菜单栏图标设置；Windows：检查任务栏设置，确保图标未被隐藏；Linux：需要安装系统托盘支持（如 libappindicator）。' },
  { q: '❓ 界面显示异常？', a: '尝试切换主题（浅色/深色），重启应用，或删除 ~/.cc-switch/settings.json 重置设置。' },
]
</script>

<style scoped>
/* 痛点卡片 */
.pain-points { display: grid; gap: 10px; margin-top: 12px; }
.pain-point-item { display: flex; gap: 12px; align-items: flex-start; padding: 12px 14px; border-radius: 10px; background: var(--glass-bg); border: 1px solid var(--border); }
.pain-icon { font-size: 22px; flex-shrink: 0; }
.pain-point-item strong { display: block; font-size: 14px; color: var(--text-primary); margin-bottom: 2px; }
.pain-point-item p { margin: 0; font-size: 13px; color: var(--text-muted); line-height: 1.5; }

/* 功能列表 */
.feature-group { margin-bottom: 16px; }
.sub-h4 { font-size: 15px; font-weight: 700; color: var(--text-primary); margin: 0 0 8px; }
.feature-list { list-style: none; padding: 0; margin: 0; display: grid; gap: 6px; }
.feature-list li { font-size: 14px; color: var(--text-secondary); line-height: 1.7; padding-left: 18px; position: relative; }
.feature-list li::before { content: '▸'; position: absolute; left: 0; color: var(--accent); font-weight: 700; }

/* 应用网格 */
.app-grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(200px, 1fr)); gap: 12px; }
.app-card { padding: 16px; border-radius: 12px; background: var(--glass-bg); border: 1px solid var(--border); text-align: center; transition: all 0.2s; }
.app-card:hover { border-color: var(--accent); transform: translateY(-2px); }
.app-icon { font-size: 28px; display: block; margin-bottom: 8px; }
.app-card strong { display: block; font-size: 14px; color: var(--text-primary); }
.app-card p { margin: 4px 0 0; font-size: 12px; color: var(--text-muted); line-height: 1.5; }

/* 平台网格 */
.platform-grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(180px, 1fr)); gap: 12px; }
.platform-card { padding: 16px; border-radius: 12px; background: var(--glass-bg); border: 1px solid var(--border); text-align: center; }
.platform-icon { font-size: 28px; display: block; margin-bottom: 8px; }
.platform-card strong { display: block; font-size: 14px; color: var(--text-primary); }
.platform-card p { margin: 4px 0 0; font-size: 12px; color: var(--text-muted); }

/* 技术栈 */
.tech-stack { display: grid; gap: 8px; }
.tech-item { display: flex; align-items: center; gap: 12px; padding: 10px 14px; border-radius: 10px; background: var(--glass-bg); border: 1px solid var(--border); }
.tech-label { font-size: 12px; font-weight: 700; color: var(--accent); min-width: 70px; }
.tech-value { font-size: 13px; color: var(--text-secondary); font-family: 'Cascadia Code', monospace; }

/* 预设表格 */
.preset-tabs { display: flex; gap: 6px; margin-bottom: 10px; }
.preset-tab { padding: 6px 14px; border-radius: 8px; background: var(--glass-bg); border: 1px solid var(--border); font-size: 13px; color: var(--text-muted); cursor: default; }
.preset-tab.active { background: var(--accent); color: #fff; border-color: var(--accent); }
.preset-table { border: 1px solid var(--border); border-radius: 10px; overflow: hidden; }
.preset-row { display: grid; grid-template-columns: 1fr 1fr; padding: 8px 14px; font-size: 13px; border-bottom: 1px solid var(--border); }
.preset-row:last-child { border-bottom: 0; }
.preset-row.preset-3col { grid-template-columns: 1fr 1.5fr 1fr; }
.preset-row.preset-2col { grid-template-columns: 1fr 1.5fr; }
.preset-header { background: var(--glass-bg); font-weight: 700; color: var(--text-muted); font-size: 12px; }
.preset-row span:first-child { color: var(--text-primary); font-weight: 600; }
.preset-row span:not(:first-child) { color: var(--text-secondary); }

/* Claude Desktop 模式 */
.mode-grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(200px, 1fr)); gap: 12px; }
.mode-card { padding: 14px; border-radius: 12px; background: var(--glass-bg); border: 1px solid var(--border); }
.mode-icon { font-size: 24px; display: block; margin-bottom: 6px; }
.mode-card strong { display: block; font-size: 14px; color: var(--text-primary); }
.mode-card p { margin: 4px 0 0; font-size: 12px; color: var(--text-muted); line-height: 1.5; }

/* 熔断器状态 */
.circuit-grid { display: grid; grid-template-columns: repeat(3, 1fr); gap: 12px; }
.circuit-card { padding: 14px; border-radius: 12px; background: var(--glass-bg); border: 1px solid var(--border); text-align: center; }
.circuit-dot { display: inline-block; width: 10px; height: 10px; border-radius: 50%; margin-right: 6px; }
.circuit-dot.green { background: #10b981; }
.circuit-dot.yellow { background: #f59e0b; }
.circuit-dot.red { background: #ef4444; }
.circuit-card strong { display: block; font-size: 14px; color: var(--text-primary); margin-top: 4px; }
.circuit-card p { margin: 4px 0 0; font-size: 12px; color: var(--text-muted); }

/* FAQ 分组 */
.faq-group { margin-bottom: 20px; }

/* 代理场景对比 */
.scenario-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 12px; margin-top: 12px; }
.scenario-card { padding: 14px; border-radius: 12px; background: var(--glass-bg); border: 1px solid var(--border); }
.scenario-card.need { border-color: color-mix(in srgb, #10b981 30%, var(--border)); }
.scenario-card.no-need { border-color: var(--border); }
.scenario-badge { display: inline-block; font-size: 12px; font-weight: 700; padding: 3px 10px; border-radius: 100px; margin-bottom: 10px; }
.scenario-card.need .scenario-badge { background: color-mix(in srgb, #10b981 12%, transparent); color: #10b981; }
.scenario-badge.gray { background: var(--glass-bg); color: var(--text-muted); }
.scenario-list { list-style: none; padding: 0; margin: 0; display: grid; gap: 8px; }
.scenario-list li { font-size: 13px; color: var(--text-secondary); line-height: 1.6; padding-left: 16px; position: relative; }
.scenario-list li::before { content: '·'; position: absolute; left: 4px; color: var(--text-muted); font-weight: 700; }
.scenario-list li strong { color: var(--text-primary); }
.faq-item { padding: 12px 14px; border-radius: 10px; background: var(--glass-bg); border: 1px solid var(--border); margin-bottom: 8px; }
.faq-item strong { display: block; font-size: 14px; color: var(--text-primary); margin-bottom: 4px; }
.faq-item p { margin: 0; font-size: 13px; color: var(--text-secondary); line-height: 1.7; }

/* 响应式 */
@media (max-width: 700px) {
  .app-grid, .platform-grid, .mode-grid { grid-template-columns: 1fr; }
  .circuit-grid { grid-template-columns: 1fr; }
  .scenario-grid { grid-template-columns: 1fr; }
  .preset-row { grid-template-columns: 1fr; gap: 2px; }
  .preset-row.preset-3col, .preset-row.preset-2col { grid-template-columns: 1fr; }
}
</style>
