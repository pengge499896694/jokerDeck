<template>
  <main class="tutorial-page">
    <div class="bg-grid" /><div class="bg-orbs"><div class="orb orb-1" /><div class="orb orb-2" /><div class="orb orb-3" /></div>
    <header class="tutorial-header glass">
      <RouterLink to="/" class="back-link"><svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M19 12H5M12 19l-7-7 7-7"/></svg>返回导航</RouterLink>
      <div class="header-center"><div class="header-icon">🖥️</div><div class="header-info"><h1>Cursor AI 编程教程</h1><p>AI 编码智能体 — 从安装到云端代理</p></div></div>
      <button class="theme-btn" @click="toggleTheme" :title="themeLabel"><svg v-if="themeIcon==='sun'" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="5"/><path d="M12 1v2M12 21v2M4.22 4.22l1.42 1.42M18.36 18.36l1.42 1.42M1 12h2M21 12h2M4.22 19.78l1.42-1.42M18.36 5.64l1.42-1.42"/></svg><svg v-else width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z"/></svg></button>
    </header>
    <section class="content">
      <div class="hero-section"><p class="section-label">CURSOR TUTORIAL</p><h2 class="section-title">Cursor AI 编程完全指南</h2><p class="section-desc">AI 编码智能体 — 全代码库感知、Agent 自主开发、Cloud Agents 云端并行、Plan Mode 规划</p><div class="quick-stats"><div><strong>🤖</strong><span>Agent 自主编码</span></div><div><strong>☁️</strong><span>Cloud Agents</span></div><div><strong>📋</strong><span>Plan Mode</span></div></div></div>
      <div class="sections-list">
        <div v-for="sec in sections" :key="sec.id" class="section-card glass glow-card">
          <div class="section-card-header" @click="toggleSection(sec.id)"><span class="section-icon">{{ sec.icon }}</span><div class="section-title-wrap"><strong class="section-title-text">{{ sec.title }}</strong><span class="section-subtitle">{{ sec.subtitle }}</span></div><svg class="section-chevron" :class="{open:openSections.includes(sec.id)}" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M6 9l6 6 6-6"/></svg></div>
          <div class="section-card-body" v-show="openSections.includes(sec.id)">

            <!-- 1. intro -->
            <div v-if="sec.id==='intro'">
              <p class="body-text"><strong>Cursor</strong> 是一款用于构建大型软件的 <strong>AI 编码智能体</strong>。它不只是一个带 AI 插件的编辑器——Agent 可以自主理解代码库、规划功能、编写代码、运行测试，甚至审查变更。与 GitHub Copilot 作为插件不同，Cursor 把 AI 深度集成到开发工作流的每一步。</p>
              <div class="compare-table"><div class="compare-row header"><span>对比</span><span>VS Code + Copilot</span><span>Cursor</span></div><div class="compare-row"><span>定位</span><span>AI 插件</span><span>AI 编码智能体</span></div><div class="compare-row"><span>上下文</span><span>当前文件</span><span>全代码库语义搜索</span></div><div class="compare-row"><span>自主开发</span><span>不支持</span><span>Agent 端到端构建</span></div><div class="compare-row"><span>云端运行</span><span>不支持</span><span>Cloud Agents 并行</span></div><div class="compare-row"><span>价格</span><span>$10/月</span><span>Pro $20/月起</span></div></div>
              <div class="tip-block" style="margin-top:12px;">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                <span><strong>核心能力</strong>：理解代码库 · 规划并构建功能 · 查找并修复 Bug · 审查变更 · 连接 GitHub/Slack/Linear 等工具</span>
              </div>
            </div>

            <!-- 2. install -->
            <div v-if="sec.id==='install'">
              <p class="body-text">Cursor 支持 Windows/macOS/Linux，安装非常简单：</p>
              <div class="steps-list"><div class="step-item"><strong>Step 1</strong> — 访问 <a href="https://cursor.com" target="_blank" style="color:var(--accent)">cursor.com</a>，点击 Download 下载对应系统版本</div><div class="step-item"><strong>Step 2</strong> — 安装后打开，可选择「从 VS Code 导入设置」，自动迁移插件/主题/快捷键</div><div class="step-item"><strong>Step 3</strong> — 登录账号（支持 GitHub/Google），选择一个文件夹开始</div><div class="step-item"><strong>Step 4</strong> — 按 <kbd>Ctrl+I</kbd>（Mac: <kbd>Cmd+I</kbd>）打开 Agent，让 Cursor 讲解你的代码库</div></div>
              <h4 class="sub-h4" style="margin-top:16px;">安装 CLI 命令行工具</h4>
              <div class="terminal-preview"><div class="tp-header">终端 - 安装 Cursor CLI</div><div class="tp-body"><div class="tp-line"><span class="tp-prompt">$</span> curl https://cursor.com/install -fsS | bash</div><div class="tp-line dim">Downloading Cursor CLI...</div><div class="tp-line answer">✓ Cursor CLI installed successfully</div><div class="tp-line" style="margin-top:8px"><span class="tp-prompt">$</span> cursor --version</div><div class="tp-line dim">Cursor 3.7.0</div></div></div>
              <div class="ui-mockup" style="margin-top:16px;"><div class="mockup-ide"><div class="mockup-ide-sidebar"><div class="mockup-ide-sidebar-title">资源管理器</div><div class="mockup-ide-file active">main.ts</div><div class="mockup-ide-file">utils.ts</div><div class="mockup-ide-file">api.ts</div><div class="mockup-ide-file">package.json</div></div><div class="mockup-ide-main"><div class="mockup-ide-tabs"><div class="mockup-ide-tab active">main.ts</div><div class="mockup-ide-tab">utils.ts</div></div><div class="mockup-ide-editor"><div class="mockup-ide-line"><span class="mockup-ide-line-num">1</span><span class="mockup-ide-code"><span class="keyword">import</span> { createApp } <span class="keyword">from</span> <span class="string">'vue'</span></span></div><div class="mockup-ide-line"><span class="mockup-ide-line-num">2</span><span class="mockup-ide-code"><span class="keyword">import</span> App <span class="keyword">from</span> <span class="string">'./App.vue'</span></span></div><div class="mockup-ide-line"><span class="mockup-ide-line-num">3</span><span class="mockup-ide-code"></span></div><div class="mockup-ide-line"><span class="mockup-ide-line-num">4</span><span class="mockup-ide-code"><span class="comment">// Agent 正在分析代码库...</span></span></div><div class="mockup-ide-line"><span class="mockup-ide-line-num">5</span><span class="mockup-ide-code"><span class="keyword">const</span> app = <span class="function">createApp</span>(App)</span></div><div class="mockup-ide-line"><span class="mockup-ide-line-num">6</span><span class="mockup-ide-code">app.<span class="function">mount</span>(<span class="string">'#app'</span>)</span></div></div></div></div></div>
              <p class="mockup-caption">Cursor IDE 界面 — Agent 模式</p>
              <div class="highlight-box glass-success" style="margin-top:12px"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M22 11.08V12a10 10 0 1 1-5.93-9.14"/><polyline points="22 4 12 14.01 9 11.01"/></svg><span><strong>免费提示</strong>：所有方案都包含<strong>无限 Tab 补全</strong>、扩展 Agent 使用限额、Bugbot 访问和 Cloud Agents 访问。Pro $20/月起，含 $20 API 用量。</span></div>
            </div>

            <!-- 3. features -->
            <div v-if="sec.id==='features'">
              <div class="sub-section"><h4>🤖 Agent — 自主编码智能体</h4><p>按 <kbd>Ctrl+I</kbd>（Mac: <kbd>Cmd+I</kbd>）打开 Agent。Agent 可以搜索代码库、阅读文件、编写代码、运行测试，端到端完成任务。这是 Cursor 的核心功能（原 Composer 的进化版）。</p>
              <div class="code-block"><code># 让 Agent 自主完成任务
"给项目添加用户登录功能，包括前端页面、后端 API 和数据库模型"
"分析 Tab 和 Agent 的使用模式差异"
"重构这个模块，拆分成更小的文件并添加测试"</code></div>
              <div class="ui-mockup"><div class="mockup-chat"><div class="mockup-chat-header">Cursor Agent — 自主编码</div><div class="mockup-chat-body"><div class="mockup-chat-msg user">给项目添加用户登录功能</div><div class="mockup-chat-msg ai">我来分析项目结构...<br>✓ 搜索到 12 个相关文件<br>✓ 读取了 auth 相关配置<br>正在规划实现方案：<br>1. 创建 Login.vue 组件<br>2. 添加 /api/auth 路由<br>3. 设置 JWT 中间件<br>4. 创建 User 模型<br><br>开始编码...</div></div><div class="mockup-chat-input"><div class="mockup-chat-input-field">描述你的需求... (Ctrl+I) · / 命令 · @ 文件</div><div class="mockup-chat-send">发送</div></div></div></div>
              <p class="mockup-caption">Cursor Agent — 端到端自主开发</p></div>

              <div class="sub-section"><h4>📋 Plan Mode — 规划模式</h4><p>对于跨多文件的大改动，在 Agent 输入框按 <kbd>Shift+Tab</kbd> 切换 <strong>Plan Mode</strong>。Cursor 不会立即写代码，而是：研究代码库 → 提出澄清问题 → 创建详细实现计划 → 等你批准后再构建。</p>
              <div class="tip-block" style="margin-top:8px;">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                <span><strong>适用场景</strong>：任务跨多个文件、需要调研、编码前需要审批时使用 Plan Mode</span>
              </div></div>

              <div class="sub-section"><h4>💬 Ctrl+L — AI Chat</h4><p>按 <kbd>Ctrl+L</kbd>（Mac: <kbd>Cmd+L</kbd>）打开 AI 对话窗口。选中代码后可直接针对选中代码提问。</p>
              <div class="code-block"><code># 选中一段代码后按 Ctrl+L
"解释这段代码的作用"
"这段代码有潜在的性能问题吗？"
"帮我给这段代码添加注释"</code></div>
              <div class="ui-mockup"><div class="mockup-chat"><div class="mockup-chat-header">Cursor Chat — AI 助手</div><div class="mockup-chat-body"><div class="mockup-chat-msg user">解释这段代码的作用</div><div class="mockup-chat-msg ai">这段代码创建了一个 Vue 应用实例，并将其挂载到 DOM 中 id 为 #app 的元素上。使用了 Vue 3 的 createApp API...</div></div><div class="mockup-chat-input"><div class="mockup-chat-input-field">输入你的问题... (Ctrl+L)</div><div class="mockup-chat-send">发送</div></div></div></div>
              <p class="mockup-caption">Cursor Chat — 按 Ctrl+L 呼出</p></div>

              <div class="sub-section"><h4>✏️ Ctrl+K — 内联编辑</h4><p>选中代码后按 <kbd>Ctrl+K</kbd>（Mac: <kbd>Cmd+K</kbd>），直接在编辑器中用自然语言修改选中代码，AI 会生成 diff 供你确认。</p></div>

              <div class="sub-section"><h4>⚡ Tab — 智能补全</h4><p>Tab 是 Cursor 专用的 AI 补全模型，根据你的编辑、周围代码和 linter 错误实时建议。比传统补全更强大：</p>
              <div class="feature-list" style="margin:8px 0 0;">
                <div class="feature-item"><strong>多行编辑</strong> — 可以修改多行、添加缺失的 import、联动编辑相关代码</div>
                <div class="feature-item"><strong>文件内跳转</strong> — 接受建议后再按 Tab，自动跳转到下一个需要编辑的位置</div>
                <div class="feature-item"><strong>跨文件编辑</strong> — 一个文件的改动需要同步另一个文件时，Tab 会预测并提示跳转</div>
                <div class="feature-item"><strong>无限使用</strong> — 所有方案（含免费）都包含无限 Tab 补全</div>
              </div>
              <div class="tip-block" style="margin-top:8px;">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                <span><strong>操作</strong>：Tab 接受整条 · Esc 拒绝 · Ctrl+→ 逐词接受 · 右下角 Tab 状态可 Snooze 或禁用</span>
              </div></div>

              <div class="sub-section"><h4>🔍 @ 引用 — 精确上下文</h4><p>在 Agent 或 Chat 中用 <code>@</code> 引用文件、文件夹、函数、文档：<code>@src/api/users.ts</code>、<code>@docs/api.md</code>。用 <code>/</code> 执行命令如 <code>/create-rule</code>。</p></div>
            </div>

            <!-- 4. models -->
            <div v-if="sec.id==='models'">
              <p class="body-text">Cursor 支持来自 OpenAI、Anthropic、Google、xAI 的所有最新一代模型，以及自研的 Composer 系列。个人方案有两个独立的<strong>用量池</strong>：</p>
              <div class="mode-grid" style="margin-top:12px;">
                <div class="mode-card"><div class="mode-badge">Auto + Composer</div><p>选择 Auto 或 Composer 2.5 时使用，专为日常 Agent 编码设计，成本更低。Pro 含充足用量。</p></div>
                <div class="mode-card"><div class="mode-badge">API 用量池</div><p>选择特定模型时按 API 费率扣减。Pro 含 $20/月，Pro Plus $70，Ultra $400。</p></div>
              </div>

              <h4 class="sub-h4" style="margin-top:16px;">支持的模型</h4>
              <div class="preset-table">
                <div class="preset-row preset-3col header"><span>模型</span><span>默认上下文</span><span>Max 模式</span></div>
                <div class="preset-row preset-3col"><span>Claude Sonnet 4.6</span><span>200k</span><span>1M</span></div>
                <div class="preset-row preset-3col"><span>Claude Opus 4.8</span><span>300k</span><span>1M</span></div>
                <div class="preset-row preset-3col"><span>Composer 2.5（自研）</span><span>200k</span><span>—</span></div>
                <div class="preset-row preset-3col"><span>GPT-5.5</span><span>272k</span><span>1M</span></div>
                <div class="preset-row preset-3col"><span>GPT-5.3 Codex</span><span>272k</span><span>—</span></div>
                <div class="preset-row preset-3col"><span>Gemini 3.1 Pro</span><span>200k</span><span>1M</span></div>
                <div class="preset-row preset-3col"><span>Gemini 3.5 Flash</span><span>200k</span><span>1M</span></div>
                <div class="preset-row preset-3col"><span>Grok Build 0.1</span><span>256k</span><span>—</span></div>
              </div>

              <h4 class="sub-h4" style="margin-top:16px;">价格方案</h4>
              <div class="preset-table">
                <div class="preset-row preset-3col header"><span>方案</span><span>价格</span><span>API 含量</span></div>
                <div class="preset-row preset-3col"><span>Pro</span><span>$20/月</span><span>$20</span></div>
                <div class="preset-row preset-3col"><span>Pro Plus</span><span>$60/月</span><span>$70</span></div>
                <div class="preset-row preset-3col"><span>Ultra</span><span>$200/月</span><span>$400</span></div>
              </div>
              <div class="tip-block" style="margin-top:12px;">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                <span><strong>所有方案均包含</strong>：无限 Tab 补全 · 扩展 Agent 使用限额 · Bugbot 代码审查 · Cloud Agents 访问</span>
              </div>

              <h4 class="sub-h4" style="margin-top:16px;">Max 模式</h4>
              <p class="body-text">Max 模式将上下文窗口扩展到模型支持的最大值（最高 1M token），让模型更深入理解代码库。按模型 API 费率计费，消耗更快但复杂任务效果更好。</p>

              <h4 class="sub-h4" style="margin-top:16px;">达到用量上限怎么办？</h4>
              <div class="steps-list">
                <div class="step-item"><strong>按需用量</strong> — 以相同 API 费率按量计费继续使用，质量和速度不降</div>
                <div class="step-item"><strong>升级方案</strong> — 升级到更高档位获取更多包含用量</div>
              </div>
            </div>

            <!-- 5. rules -->
            <div v-if="sec.id==='rules'">
              <p class="body-text">规则为 Agent 提供<strong>系统级指令</strong>，将提示词、脚本等打包在一起，便于团队管理和共享工作流。大语言模型在不同对话间不保留记忆，规则提供持久、可复用的上下文。</p>

              <h4 class="sub-h4">四种规则类型</h4>
              <div class="preset-table">
                <div class="preset-row preset-2col header"><span>类型</span><span>触发方式</span></div>
                <div class="preset-row preset-2col"><span>Always Apply</span><span>每个聊天会话都应用</span></div>
                <div class="preset-row preset-2col"><span>Apply Intelligently</span><span>Agent 根据描述判断相关性</span></div>
                <div class="preset-row preset-2col"><span>Apply to Specific Files</span><span>文件匹配 glob 模式时应用</span></div>
                <div class="preset-row preset-2col"><span>Apply Manually</span><span>聊天中 @ 提及时应用</span></div>
              </div>

              <h4 class="sub-h4" style="margin-top:16px;">项目规则（.mdc 文件）</h4>
              <p class="body-text">项目规则以 <code>.mdc</code> 文件存放在 <code>.cursor/rules</code> 目录，纳入版本控制。每条规则是带 frontmatter 的 markdown 文件：</p>
              <div class="code-block"><code>---
description: "Vue 组件编码规范"
globs: "src/**/*.vue"
alwaysApply: false
---

# Vue 组件规范
- 使用 &lt;script setup lang="ts"&gt;
- Props 使用 defineProps&lt;&gt;() 
- 组件名使用 PascalCase</code></div>

              <h4 class="sub-h4" style="margin-top:16px;">创建规则</h4>
              <div class="steps-list">
                <div class="step-item"><strong>方式一</strong> — 在 Agent 中输入 <code>/create-rule</code> 并描述需求，自动生成规则文件</div>
                <div class="step-item"><strong>方式二</strong> — 打开 Cursor Settings → Rules, Commands → + Add Rule</div>
              </div>

              <h4 class="sub-h4" style="margin-top:16px;">AGENTS.md — 轻量替代</h4>
              <p class="body-text">在项目根目录放一个 <code>AGENTS.md</code> 纯 markdown 文件，作为 <code>.cursor/rules</code> 的简单替代方案。不带元数据，适合简单直接的用例。支持项目根目录和子目录。</p>

              <h4 class="sub-h4" style="margin-top:16px;">团队规则</h4>
              <p class="body-text">Teams/Enterprise 方案可通过 Cursor 仪表盘创建组织级规则。管理员可设置规则为<strong>强制执行</strong>（成员无法关闭）。规则优先级：团队规则 → 项目规则 → 用户规则。</p>

              <div class="tip-block" style="margin-top:12px;">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                <span><strong>最佳实践</strong>：规则控制在 500 行以内 · 拆分大规则 · 引用文件而非复制 · 提交到 git 让团队共享</span>
              </div>
            </div>

            <!-- 6. cloud -->
            <div v-if="sec.id==='cloud'">
              <p class="body-text"><strong>Cloud Agents</strong> 在云端隔离的 VM 中运行，配有完整的开发环境（克隆的仓库、依赖、机密信息、启动命令）。你可以并行运行任意数量的 Agent，无需让本地机器保持联网。</p>

              <h4 class="sub-h4">为什么使用 Cloud Agents？</h4>
              <div class="feature-list">
                <div class="feature-item"><strong>并行执行</strong> — 同时运行多个 Agent，互不干扰</div>
                <div class="feature-item"><strong>完整环境</strong> — 能构建、测试软件并与之交互，使用计算机控制桌面和浏览器</div>
                <div class="feature-item"><strong>多仓库支持</strong> — 前端、后端、基础设施仓库协同工作</div>
                <div class="feature-item"><strong>MCP 支持</strong> — 访问数据库、API 和第三方服务</div>
                <div class="feature-item"><strong>产出物</strong> — 生成截图、视频和日志，可远程桌面控制验证</div>
              </div>

              <h4 class="sub-h4" style="margin-top:16px;">如何启动 Cloud Agent</h4>
              <div class="steps-list">
                <div class="step-item"><strong>Cursor Web</strong> — 在任意设备的 cursor.com/agents 启动和管理</div>
                <div class="step-item"><strong>Cursor Desktop</strong> — Agent 输入框下方下拉菜单选择 Cloud</div>
                <div class="step-item"><strong>Slack</strong> — 使用 @cursor 命令启动</div>
                <div class="step-item"><strong>GitHub/Bitbucket</strong> — 在 PR 或 issue 中评论 @cursor</div>
                <div class="step-item"><strong>Linear</strong> — 使用 @cursor 命令启动</div>
              </div>

              <div class="ui-mockup" style="margin-top:16px;">
                <div class="mockup-app">
                  <div class="mockup-app-toolbar">
                    <div class="mockup-app-btn">←</div>
                    <div class="mockup-app-btn">→</div>
                    <div style="flex:1"></div>
                    <div class="mockup-app-btn" style="background:#10b981;color:#fff;">☁️ Cloud Agent 运行中</div>
                  </div>
                  <div class="mockup-app-content" style="display:flex;flex-direction:column;gap:12px;padding:16px;">
                    <div style="display:grid;grid-template-columns:repeat(auto-fit,minmax(140px,1fr));gap:10px;">
                      <div style="background:var(--glass-bg);border:1px solid var(--border);border-radius:10px;padding:12px;text-align:center;">
                        <div style="font-size:11px;color:var(--text-muted);">运行时间</div>
                        <div style="font-size:18px;font-weight:800;color:var(--text-primary);margin-top:4px;">14m 22s</div>
                      </div>
                      <div style="background:var(--glass-bg);border:1px solid var(--border);border-radius:10px;padding:12px;text-align:center;">
                        <div style="font-size:11px;color:var(--text-muted);">探索文件</div>
                        <div style="font-size:18px;font-weight:800;color:var(--text-primary);margin-top:4px;">12</div>
                      </div>
                      <div style="background:var(--glass-bg);border:1px solid var(--border);border-radius:10px;padding:12px;text-align:center;">
                        <div style="font-size:11px;color:var(--text-muted);">搜索次数</div>
                        <div style="font-size:18px;font-weight:800;color:var(--text-primary);margin-top:4px;">4</div>
                      </div>
                      <div style="background:var(--glass-bg);border:1px solid var(--border);border-radius:10px;padding:12px;text-align:center;">
                        <div style="font-size:11px;color:var(--text-muted);">状态</div>
                        <div style="font-size:14px;font-weight:700;color:#10b981;margin-top:4px;">✓ 完成</div>
                      </div>
                    </div>
                    <div style="background:var(--glass-bg);border:1px solid var(--border);border-radius:10px;padding:14px;">
                      <div style="font-size:12px;font-weight:700;color:var(--text-muted);margin-bottom:8px;">Agent 工作摘要</div>
                      <div style="font-size:13px;color:var(--text-secondary);line-height:1.8;">
                        ✓ 构建了交互式仪表板，使用实时图表<br>
                        ✓ 从 Snowflake 接入研究数据<br>
                        ✓ 使用 shadcn 组件库<br>
                        ✓ 通过 Vercel 部署到 staging 环境<br>
                        ✓ 生成截图和录屏验证
                      </div>
                    </div>
                  </div>
                </div>
                <p class="mockup-caption">Cloud Agent — 云端自主开发并验证</p>
              </div>

              <div class="tip-block" style="margin-top:12px;">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                <span><strong>计费</strong>：Cloud Agents 按所选模型的 API 定价收费，首次使用需设置支出上限。默认使用较强模型，会消耗更多用量与费用，注意控制成本。</span>
              </div>
            </div>

            <!-- 7. integrations -->
            <div v-if="sec.id==='integrations'">
              <p class="body-text">Cursor 不只在编辑器里工作——它运行在你的终端、Slack 中、GitHub PR 里，全方位融入你的工作流。</p>

              <div class="app-grid" style="margin-top:12px;">
                <div class="app-card"><div class="app-icon">💻</div><strong>Cursor CLI</strong><p>终端中的 AI Agent，<code>/</code> 命令、<code>@</code> 文件、<code>!</code> shell</p></div>
                <div class="app-card"><div class="app-icon">🐙</div><strong>GitHub</strong><p>PR/issue 中 @cursor 启动 Agent，自动审查代码</p></div>
                <div class="app-card"><div class="app-icon">💬</div><strong>Slack</strong><p>频道中 @cursor 启动 Agent，团队协作编码</p></div>
                <div class="app-card"><div class="app-icon">📋</div><strong>Linear</strong><p>任务中 @cursor 直接启动 Cloud Agent</p></div>
                <div class="app-card"><div class="app-icon">🔧</div><strong>GitLab</strong><p>MR 中 @cursor 审查和修改代码</p></div>
                <div class="app-card"><div class="app-icon">🧩</div><strong>JetBrains</strong><p>在 IntelliJ/WebStorm 中使用 Cursor</p></div>
              </div>

              <h4 class="sub-h4" style="margin-top:16px;">Bugbot — AI 代码审查</h4>
              <p class="body-text"><strong>Bugbot</strong> 是 Cursor 的智能体驱动代码审查工具，自动在 PR 中发现 Bug。所有方案均包含访问权限。</p>
              <div class="terminal-preview" style="margin-top:8px;"><div class="tp-header">Bugbot 审查结果</div><div class="tp-body"><div class="tp-line dim">PR #142 — feat: add user authentication</div><div class="tp-line" style="color:#ef4444;">⚠ Bugbot: 未处理的 Promise rejection (auth.ts:23)</div><div class="tp-line" style="color:#f59e0b;">⚠ Bugbot: 建议添加输入验证 (login.vue:45)</div><div class="tp-line answer">✓ Bugbot: 3 个问题已发现，2 个已自动修复</div></div></div>

              <h4 class="sub-h4" style="margin-top:16px;">Cursor CLI</h4>
              <div class="terminal-preview"><div class="tp-header">终端 - Cursor CLI</div><div class="tp-body"><div class="tp-line"><span class="tp-prompt">$</span> curl https://cursor.com/install -fsS | bash</div><div class="tp-line answer">✓ Cursor CLI installed</div><div class="tp-line" style="margin-top:8px"><span class="tp-prompt">$</span> cursor agent</div><div class="tp-line dim">Cursor Agent</div><div class="tp-line dim">~/project · main</div><div class="tp-line dim">→ Plan, search, build anything</div><div class="tp-line dim">/ commands · @ files · ! shell</div></div></div>
            </div>

            <!-- 8. workflow -->
            <div v-if="sec.id==='workflow'">
              <div class="case-card glass-subtle"><h4>🚀 推荐工作流（官方快速上手）</h4>
                <div class="tip-list">
                  <div class="tip-item"><span class="tip-num">1</span><div><strong>让 Cursor 讲解代码库</strong> — 打开项目后按 <kbd>Ctrl+I</kbd>，让 Agent 搜索仓库、阅读文件并总结项目结构</div></div>
                  <div class="tip-item"><span class="tip-num">2</span><div><strong>做一个小改动</strong> — 询问安全的小改进建议，选一个让 Agent 实现，审查 diff</div></div>
                  <div class="tip-item"><span class="tip-num">3</span><div><strong>审查并验证</strong> — 观察 Agent 工作，审查 diff，让 Cursor 运行测试/lint/类型检查</div></div>
                  <div class="tip-item"><span class="tip-num">4</span><div><strong>大改动用 Plan Mode</strong> — 按 <kbd>Shift+Tab</kbd> 切换 Plan Mode，Cursor 先研究再规划，批准后构建</div></div>
                  <div class="tip-item"><span class="tip-num">5</span><div><strong>并行用 Cloud Agent</strong> — 多任务同时进行，无需本地保持联网</div></div>
                </div>
              </div>
              <div class="highlight-box glass-accent" style="margin-top:12px"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><path d="M12 16v-4M12 8h.01"/></svg><span><strong>从 VS Code 迁移</strong>：Cursor 兼容 VS Code 插件，设置/主题/快捷键一键导入。你不需要离开编辑器去问 ChatGPT。</span></div>
              <div class="error-box" style="margin-top:12px"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><line x1="15" y1="9" x2="9" y2="15"/><line x1="9" y1="9" x2="15" y2="15"/></svg><span><strong>常见问题</strong>：如果 AI 功能无法使用，检查网络连接或尝试切换代理。部分企业网络可能限制 AI 服务访问。</span></div>
              <div class="solution-box"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M22 11.08V12a10 10 0 1 1-5.93-9.14"/><polyline points="22 4 12 14.01 9 11.01"/></svg><span><strong>解决方案</strong>：在 Cursor 设置中配置代理（Settings → Proxy），或切换到手机热点测试。国内用户推荐使用稳定的网络环境。</span></div>
            </div>

            <!-- 9. faq -->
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
  { id: 'intro', icon: '🖥️', title: 'Cursor 是什么', subtitle: 'AI 编码智能体 · 核心能力 · 与 Copilot 对比' },
  { id: 'install', icon: '📥', title: '安装与初始设置', subtitle: '下载 · VS Code 迁移 · CLI 安装' },
  { id: 'features', icon: '⚡', title: '核心功能详解', subtitle: 'Agent · Plan Mode · Chat · Tab · @ 引用' },
  { id: 'models', icon: '🤖', title: '模型与定价', subtitle: '用量池 · 模型列表 · Max 模式 · 价格方案' },
  { id: 'rules', icon: '📋', title: 'Rules 规则系统', subtitle: '项目规则 · AGENTS.md · 团队规则' },
  { id: 'cloud', icon: '☁️', title: 'Cloud Agents', subtitle: '云端并行 · 多仓库 · 远程桌面' },
  { id: 'integrations', icon: '🔗', title: '集成与工具链', subtitle: 'CLI · GitHub · Slack · Bugbot' },
  { id: 'workflow', icon: '🚀', title: '推荐工作流', subtitle: '从理解代码到云端并行的 5 步法' },
  { id: 'faq', icon: '❓', title: '常见问题', subtitle: '价格 · 迁移 · 模型 · 功能' },
]
const faqs = [
  { q: '❓ Cursor 免费吗？', a: '所有方案都包含无限 Tab 补全、扩展 Agent 使用限额、Bugbot 和 Cloud Agents 访问。Pro $20/月（含 $20 API 用量），Pro Plus $60/月（含 $70），Ultra $200/月（含 $400）。超出后可按需用量计费。' },
  { q: '❓ 和 VS Code + Copilot 比哪个好？', a: 'Cursor 是 AI 编码智能体，Agent 可以端到端自主开发、Cloud Agents 云端并行、Plan Mode 规划。Copilot 是 AI 插件，优势是 GitHub 生态整合。建议都试试。' },
  { q: '❓ VS Code 的插件还能用吗？', a: '大部分 VS Code 插件兼容，设置/主题/快捷键可以一键从 VS Code 导入。Cursor 有独立的插件市场。' },
  { q: '❓ 支持哪些 AI 模型？', a: 'Claude Sonnet 4.6、Claude Opus 4.8、Composer 2.5（自研）、GPT-5.5、GPT-5.3 Codex、Gemini 3.1 Pro、Gemini 3.5 Flash、Grok Build 0.1。选择 Auto 让 Cursor 自动选择最佳模型。' },
  { q: '❓ 什么是 Max 模式？', a: 'Max 模式将上下文窗口扩展到模型支持的最大值（最高 1M token），让模型更深入理解代码库。按 API 费率计费，消耗更快但复杂任务效果更好。' },
  { q: '❓ Cloud Agents 是什么？', a: '在云端 VM 中运行的 Agent，配有完整开发环境。可并行运行多个、构建测试软件、使用远程桌面控制。按模型 API 定价收费。' },
  { q: '❓ 对电脑配置有要求吗？', a: '与 VS Code 基本一致，4GB 内存即可流畅运行。AI 功能在云端运行，不消耗本地算力，但需要稳定的网络连接。Cloud Agents 完全不需要本地资源。' },
]
</script>
<style scoped>
/* 使用共享样式 */
</style>
