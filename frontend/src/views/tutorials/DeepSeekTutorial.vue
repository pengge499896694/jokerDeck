<template>
  <main class="tutorial-page">
    <div class="bg-grid" /><div class="bg-orbs"><div class="orb orb-1" /><div class="orb orb-2" /><div class="orb orb-3" /></div>
    <header class="tutorial-header glass">
      <RouterLink to="/" class="back-link"><svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M19 12H5M12 19l-7-7 7-7"/></svg>返回导航</RouterLink>
      <div class="header-center"><div class="header-icon">🐋</div><div class="header-info"><h1>DeepSeek 小白教程</h1><p>国产最强 AI 模型 — 便宜、好用、支持思考模式</p></div></div>
      <button class="theme-btn" @click="toggleTheme" :title="themeLabel"><svg v-if="themeIcon==='sun'" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="5"/><path d="M12 1v2M12 21v2M4.22 4.22l1.42 1.42M18.36 18.36l1.42 1.42M1 12h2M21 12h2M4.22 19.78l1.42-1.42M18.36 5.64l1.42-1.42"/></svg><svg v-else width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z"/></svg></button>
    </header>
    <section class="content">
      <div class="hero-section"><p class="section-label">DEEPSEEK 小白教程</p><h2 class="section-title">5 分钟用上 DeepSeek AI</h2><p class="section-desc">注册账号 → 获取 API Key → 接入 Claude Code / Copilot / OpenCode — 无需编程</p><div class="quick-stats"><div><strong>💰</strong><span>价格极低</span></div><div><strong>🧠</strong><span>思考模式</span></div><div><strong>🔧</strong><span>兼容 OpenAI/Anthropic</span></div></div></div>
      <div class="sections-list">
        <div v-for="sec in sections" :key="sec.id" class="section-card glass glow-card">
          <div class="section-card-header" @click="toggleSection(sec.id)"><span class="section-icon">{{ sec.icon }}</span><div class="section-title-wrap"><strong class="section-title-text">{{ sec.title }}</strong><span class="section-subtitle">{{ sec.subtitle }}</span></div><svg class="section-chevron" :class="{open:openSections.includes(sec.id)}" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M6 9l6 6 6-6"/></svg></div>
          <div class="section-card-body" v-show="openSections.includes(sec.id)">

            <!-- 1. intro -->
            <div v-if="sec.id==='intro'">
              <p class="body-text"><strong>DeepSeek</strong> 是一款国产 AI 大模型，以<strong>极高的性价比</strong>和<strong>强大的推理能力</strong>著称。它的 API 兼容 OpenAI 和 Anthropic 格式，可以直接接入 Claude Code、GitHub Copilot、OpenCode 等主流编程工具——花更少的钱，用上顶级 AI 编码能力。</p>
              <div class="compare-table"><div class="compare-row header"><span>对比</span><span>Claude/GPT 官方</span><span>DeepSeek</span></div><div class="compare-row"><span>输入价格</span><span>$3/百万token</span><span>$0.14 起</span></div><div class="compare-row"><span>输出价格</span><span>$15/百万token</span><span>$0.28 起</span></div><div class="compare-row"><span>思考模式</span><span>部分支持</span><span>原生支持</span></div><div class="compare-row"><span>上下文长度</span><span>200k</span><span>1M</span></div><div class="compare-row"><span>兼容格式</span><span>各自格式</span><span>OpenAI + Anthropic</span></div></div>
              <div class="tip-block" style="margin-top:12px;">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                <span><strong>核心优势</strong>：价格只有 Claude/GPT 的 <strong>1/20</strong> · 1M 超长上下文 · 原生思考模式 · 兼容主流工具</span>
              </div>
            </div>

            <!-- 2. account -->
            <div v-if="sec.id==='account'">
              <p class="body-text">使用 DeepSeek API 需要先注册账号并获取 API Key，整个过程免费：</p>
              <div class="steps-list">
                <div class="step-item"><strong>Step 1</strong> — 访问 <a href="https://platform.deepseek.com/api_keys" target="_blank" style="color:var(--accent)">platform.deepseek.com/api_keys</a>，注册账号（支持手机/邮箱）</div>
                <div class="step-item"><strong>Step 2</strong> — 登录后进入 API Keys 页面，点击「创建 API Key」</div>
                <div class="step-item"><strong>Step 3</strong> — 复制生成的 API Key（以 <code>sk-</code> 开头），<strong>妥善保存，只显示一次</strong></div>
                <div class="step-item"><strong>Step 4</strong> — 充值余额（可选）：在「费用」页面充值，最低 ¥1 起充</div>
              </div>
              <div class="ui-mockup" style="margin-top:16px;">
                <div class="mockup-app">
                  <div class="mockup-app-toolbar">
                    <div class="mockup-app-btn">←</div>
                    <div class="mockup-app-btn">→</div>
                    <div style="flex:1"></div>
                    <div class="mockup-app-btn">🐋 DeepSeek 平台</div>
                  </div>
                  <div class="mockup-app-content" style="display:flex;flex-direction:column;gap:12px;padding:16px;">
                    <div style="background:var(--glass-bg);border:1px solid var(--border);border-radius:10px;padding:14px;">
                      <div style="font-size:12px;font-weight:700;color:var(--text-muted);margin-bottom:8px;">API Keys</div>
                      <div style="display:flex;align-items:center;justify-content:space-between;padding:10px;background:var(--code-bg);border-radius:8px;border:1px solid var(--border);">
                        <div style="font-family:'Cascadia Code',monospace;font-size:13px;color:var(--text-secondary);">sk-••••••••••••••••••3f8a</div>
                        <div style="display:flex;gap:8px;">
                          <span style="font-size:11px;padding:2px 8px;border-radius:100px;background:color-mix(in srgb,#10b981 12%,transparent);color:#10b981;">● 活跃</span>
                          <span style="font-size:11px;color:var(--text-muted);cursor:pointer;">复制</span>
                        </div>
                      </div>
                    </div>
                    <div style="display:grid;grid-template-columns:repeat(auto-fit,minmax(120px,1fr));gap:10px;">
                      <div style="background:var(--glass-bg);border:1px solid var(--border);border-radius:10px;padding:12px;text-align:center;">
                        <div style="font-size:11px;color:var(--text-muted);">账户余额</div>
                        <div style="font-size:18px;font-weight:800;color:var(--accent);margin-top:4px;">¥10.00</div>
                      </div>
                      <div style="background:var(--glass-bg);border:1px solid var(--border);border-radius:10px;padding:12px;text-align:center;">
                        <div style="font-size:11px;color:var(--text-muted);">已用额度</div>
                        <div style="font-size:18px;font-weight:800;color:var(--text-primary);margin-top:4px;">¥2.35</div>
                      </div>
                      <div style="background:var(--glass-bg);border:1px solid var(--border);border-radius:10px;padding:12px;text-align:center;">
                        <div style="font-size:11px;color:var(--text-muted);">请求次数</div>
                        <div style="font-size:18px;font-weight:800;color:var(--text-primary);margin-top:4px;">1,284</div>
                      </div>
                    </div>
                  </div>
                </div>
                <p class="mockup-caption">DeepSeek 平台 — API Key 管理与余额</p>
              </div>
              <div class="error-box" style="margin-top:12px"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><line x1="15" y1="9" x2="9" y2="15"/><line x1="9" y1="9" x2="15" y2="15"/></svg><span><strong>重要提示</strong>：API Key 只在创建时显示一次，请立即复制保存。丢失后只能重新创建新的 Key。</span></div>
            </div>

            <!-- 3. models -->
            <div v-if="sec.id==='models'">
              <p class="body-text">DeepSeek 目前提供两个主力模型，都支持思考模式：</p>
              <div class="mode-grid" style="margin-top:12px;">
                <div class="mode-card">
                  <div class="mode-badge">deepseek-v4-flash</div>
                  <p>轻量快速版，适合日常对话和简单编码。并发限制 2500。</p>
                  <div style="margin-top:8px;font-size:12px;color:var(--text-muted);">
                    输入: $0.14/百万 · 输出: $0.28/百万<br>
                    缓存命中: $0.0028/百万
                  </div>
                </div>
                <div class="mode-card">
                  <div class="mode-badge">deepseek-v4-pro</div>
                  <p>旗舰版，最强推理能力，适合复杂编码和 Agent。并发限制 500。</p>
                  <div style="margin-top:8px;font-size:12px;color:var(--text-muted);">
                    输入: $0.435/百万 · 输出: $0.87/百万<br>
                    缓存命中: $0.003625/百万
                  </div>
                </div>
              </div>

              <h4 class="sub-h4" style="margin-top:16px;">模型参数</h4>
              <div class="preset-table">
                <div class="preset-row preset-3col header"><span>参数</span><span>v4-flash</span><span>v4-pro</span></div>
                <div class="preset-row preset-3col"><span>上下文长度</span><span>1M</span><span>1M</span></div>
                <div class="preset-row preset-3col"><span>最大输出</span><span>384K</span><span>384K</span></div>
                <div class="preset-row preset-3col"><span>思考模式</span><span>✓</span><span>✓</span></div>
                <div class="preset-row preset-3col"><span>工具调用</span><span>✓</span><span>✓</span></div>
                <div class="preset-row preset-3col"><span>JSON 输出</span><span>✓</span><span>✓</span></div>
                <div class="preset-row preset-3col"><span>并发限制</span><span>2500</span><span>500</span></div>
              </div>

              <h4 class="sub-h4" style="margin-top:16px;">API 端点</h4>
              <div class="preset-table">
                <div class="preset-row preset-2col header"><span>格式</span><span>Base URL</span></div>
                <div class="preset-row preset-2col"><span>OpenAI 格式</span><span>https://api.deepseek.com</span></div>
                <div class="preset-row preset-2col"><span>Anthropic 格式</span><span>https://api.deepseek.com/anthropic</span></div>
              </div>

              <div class="tip-block" style="margin-top:12px;">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                <span><strong>模型映射</strong>：使用 Anthropic 格式时，claude-opus → deepseek-v4-pro，claude-sonnet/haiku → deepseek-v4-flash</span>
              </div>
            </div>

            <!-- 4. thinking -->
            <div v-if="sec.id==='thinking'">
              <p class="body-text"><strong>思考模式</strong>是 DeepSeek 的核心特性：在输出最终答案前，模型会先输出一段思维链推理，提高回答准确性。思考模式默认开启。</p>

              <h4 class="sub-h4">开关与控制</h4>
              <div class="preset-table">
                <div class="preset-row preset-2col header"><span>功能</span><span>参数</span></div>
                <div class="preset-row preset-2col"><span>思考开关</span><span>{"thinking": {"type": "enabled/disabled"}}</span></div>
                <div class="preset-row preset-2col"><span>思考强度</span><span>{"reasoning_effort": "high/max"}</span></div>
              </div>

              <div class="tip-block" style="margin-top:12px;">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                <span><strong>强度说明</strong>：默认 high · 复杂 Agent 请求（如 Claude Code）自动设为 max · low/medium 映射为 high · xhigh 映射为 max</span>
              </div>

              <h4 class="sub-h4" style="margin-top:16px;">代码示例</h4>
              <div class="code-block"><code>curl https://api.deepseek.com/chat/completions \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer ${DEEPSEEK_API_KEY}" \
  -d '{
    "model": "deepseek-v4-pro",
    "messages": [
      {"role": "system", "content": "You are a helpful assistant."},
      {"role": "user", "content": "Hello!"}
    ],
    "thinking": {"type": "enabled"},
    "reasoning_effort": "high",
    "stream": false
  }'</code></div>

              <div class="ui-mockup" style="margin-top:16px;">
                <div class="mockup-chat">
                  <div class="mockup-chat-header">DeepSeek 思考模式</div>
                  <div class="mockup-chat-body">
                    <div class="mockup-chat-msg user">分析这段递归函数的时间复杂度</div>
                    <div class="mockup-chat-msg ai">
                      <span style="color:var(--text-muted);font-size:12px;">💭 思考过程：</span><br>
                      让我分析这个递归函数...<br>
                      1. 基础情况：n ≤ 1 时返回，O(1)<br>
                      2. 递归情况：两次调用 n-1<br>
                      3. 递推关系：T(n) = 2T(n-1) + O(1)<br>
                      4. 展开后：T(n) = O(2ⁿ)<br><br>
                      <span style="color:var(--accent);">✨ 最终答案：</span><br>
                      时间复杂度为 O(2ⁿ)，属于指数级复杂度...
                    </div>
                  </div>
                  <div class="mockup-chat-input">
                    <div class="mockup-chat-input-field">输入你的问题...</div>
                    <div class="mockup-chat-send">发送</div>
                  </div>
                </div>
              </div>
              <p class="mockup-caption">思考模式 — 先推理再回答</p>

              <div class="error-box" style="margin-top:12px"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><line x1="15" y1="9" x2="9" y2="15"/><line x1="9" y1="9" x2="15" y2="15"/></svg><span><strong>注意</strong>：思考模式不支持 temperature、top_p、presence_penalty、frequency_penalty 参数。设置这些参数不会报错但也不生效。</span></div>
            </div>

            <!-- 5. claude-code -->
            <div v-if="sec.id==='claude-code'">
              <p class="body-text">DeepSeek 原生支持 Claude Code，通过 Anthropic API 格式接入。配置环境变量后即可使用：</p>

              <div class="tip-block" style="margin-top:12px;">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                <span><strong>前置条件</strong>：需先安装 Claude Code（如 <code>npm i -g @anthropic-ai/claude-code</code>）。</span>
              </div>

              <h4 class="sub-h4">Windows 用户（PowerShell）</h4>
              <div class="code-block"><code>$env:ANTHROPIC_BASE_URL="https://api.deepseek.com/anthropic"
$env:ANTHROPIC_AUTH_TOKEN="你的 DeepSeek API Key"
$env:ANTHROPIC_MODEL="deepseek-v4-pro"
$env:ANTHROPIC_DEFAULT_OPUS_MODEL="deepseek-v4-pro"
$env:ANTHROPIC_DEFAULT_SONNET_MODEL="deepseek-v4-pro"
$env:ANTHROPIC_DEFAULT_HAIKU_MODEL="deepseek-v4-flash"
$env:CLAUDE_CODE_SUBAGENT_MODEL="deepseek-v4-flash"
$env:CLAUDE_CODE_EFFORT_LEVEL="max"  # 具体环境变量名以 Claude Code 官方文档为准</code></div>

              <p class="body-text" style="font-size:13px;color:var(--text-muted);margin-top:8px;">上述 <code>$env:</code> 仅对当前终端会话有效，关闭终端即失效；永久生效需用 <code>setx</code> 或写入 PowerShell 配置文件（<code>$PROFILE</code>）。</p>

              <h4 class="sub-h4" style="margin-top:12px;">Linux / Mac 用户</h4>
              <div class="code-block"><code>export ANTHROPIC_BASE_URL=https://api.deepseek.com/anthropic
export ANTHROPIC_AUTH_TOKEN=你的 DeepSeek API Key
export ANTHROPIC_MODEL=deepseek-v4-pro
export ANTHROPIC_DEFAULT_OPUS_MODEL=deepseek-v4-pro
export ANTHROPIC_DEFAULT_SONNET_MODEL=deepseek-v4-pro
export ANTHROPIC_DEFAULT_HAIKU_MODEL=deepseek-v4-flash
export CLAUDE_CODE_SUBAGENT_MODEL=deepseek-v4-flash
export CLAUDE_CODE_EFFORT_LEVEL=max</code></div>

              <h4 class="sub-h4" style="margin-top:12px;">启动 Claude Code</h4>
              <div class="terminal-preview"><div class="tp-header">终端 - Claude Code + DeepSeek</div><div class="tp-body"><div class="tp-line"><span class="tp-prompt">$</span> cd /path/to/my-project</div><div class="tp-line"><span class="tp-prompt">$</span> claude</div><div class="tp-line dim">✓ Connected to DeepSeek API</div><div class="tp-line dim">Model: deepseek-v4-pro</div><div class="tp-line dim">Thinking: enabled (max effort)</div><div class="tp-line answer">✓ Claude Code 已就绪 — 输入你的需求</div></div></div>

              <div class="ui-mockup" style="margin-top:16px;">
                <div class="mockup-ide">
                  <div class="mockup-ide-sidebar">
                    <div class="mockup-ide-sidebar-title">资源管理器</div>
                    <div class="mockup-ide-file active">auth.ts</div>
                    <div class="mockup-ide-file">login.vue</div>
                    <div class="mockup-ide-file">user.ts</div>
                  </div>
                  <div class="mockup-ide-main">
                    <div class="mockup-ide-tabs"><div class="mockup-ide-tab active">auth.ts</div></div>
                    <div class="mockup-ide-editor">
                      <div class="mockup-ide-line"><span class="mockup-ide-line-num">1</span><span class="mockup-ide-code"><span class="comment">// DeepSeek 正在分析代码...</span></span></div>
                      <div class="mockup-ide-line"><span class="mockup-ide-line-num">2</span><span class="mockup-ide-code"><span class="keyword">import</span> jwt <span class="keyword">from</span> <span class="string">'jsonwebtoken'</span></span></div>
                      <div class="mockup-ide-line"><span class="mockup-ide-line-num">3</span><span class="mockup-ide-code"></span></div>
                      <div class="mockup-ide-line"><span class="mockup-ide-line-num">4</span><span class="mockup-ide-code"><span class="keyword">export function</span> <span class="function">verifyToken</span>(token: <span class="keyword">string</span>) {</span></div>
                      <div class="mockup-ide-line"><span class="mockup-ide-line-num">5</span><span class="mockup-ide-code">  <span class="keyword">return</span> jwt.<span class="function">verify</span>(token, SECRET)</span></div>
                      <div class="mockup-ide-line"><span class="mockup-ide-line-num">6</span><span class="mockup-ide-code">}</span></div>
                    </div>
                  </div>
                </div>
              </div>
              <p class="mockup-caption">Claude Code + DeepSeek — 端到端编码</p>

              <div class="tip-block" style="margin-top:12px;">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                <span><strong>Web 搜索</strong>：DeepSeek API 原生支持 Claude Code 的 Web Search 功能，模型可自动联网搜索</span>
              </div>
            </div>

            <!-- 6. copilot -->
            <div v-if="sec.id==='copilot'">
              <p class="body-text">DeepSeek 可以接入 GitHub Copilot Chat 和 Copilot CLI，让你用 DeepSeek 模型驱动 Copilot 的全部功能。</p>

              <h4 class="sub-h4">Copilot Chat（VS Code 扩展）</h4>
              <div class="steps-list">
                <div class="step-item"><strong>Step 1</strong> — 安装 VS Code 1.116+ 和 GitHub Copilot 订阅（免费版即可）</div>
                <div class="step-item"><strong>Step 2</strong> — 在 VS Code 扩展市场搜索并安装 <strong>DeepSeek V4 for Copilot Chat</strong> 扩展<span style="color:var(--text-muted)">（以实际可用的仓库/市场为准）</span></div>
                <div class="step-item"><strong>Step 3</strong> — 按 <kbd>Ctrl+Shift+P</kbd>，运行 <code>DeepSeek: Set API Key</code>，粘贴你的 DeepSeek API Key</div>
                <div class="step-item"><strong>Step 4</strong> — 打开 Copilot Chat（<kbd>Ctrl+Shift+I</kbd>），点击右上角模型选择器，选择 <strong>DeepSeek V4 Pro</strong> 或 <strong>Flash</strong></div>
              </div>

              <div class="ui-mockup" style="margin-top:16px;">
                <div class="mockup-ide">
                  <div class="mockup-ide-main">
                    <div class="mockup-ide-tabs"><div class="mockup-ide-tab active">Copilot Chat</div></div>
                    <div class="mockup-ide-editor" style="padding:12px;">
                      <div style="display:flex;align-items:center;gap:8px;margin-bottom:12px;padding:8px;background:var(--code-bg);border-radius:8px;">
                        <span style="font-size:12px;color:var(--text-muted);">模型:</span>
                        <span style="font-size:12px;font-weight:700;color:var(--accent);padding:2px 8px;border-radius:100px;background:color-mix(in srgb,var(--accent) 12%,transparent);">🐋 DeepSeek V4 Pro</span>
                        <span style="font-size:11px;color:var(--text-muted);margin-left:auto;">思考: High ⚙️</span>
                      </div>
                      <div style="font-size:13px;color:var(--text-secondary);line-height:1.8;">
                        <strong style="color:var(--text-primary);">你：</strong>帮我优化这个函数的性能<br><br>
                        <strong style="color:var(--accent);">DeepSeek：</strong>我来分析这段代码...<br>
                        ✓ 使用缓存减少重复计算<br>
                        ✓ 改用 Map 替代对象查找<br>
                        ✓ 时间复杂度从 O(n²) 降到 O(n)
                      </div>
                    </div>
                  </div>
                </div>
              </div>
              <p class="mockup-caption">Copilot Chat + DeepSeek — 模型选择器</p>

              <h4 class="sub-h4" style="margin-top:16px;">Copilot CLI</h4>
              <p class="body-text">配置环境变量后直接使用：</p>
              <div class="code-block"><code># Windows (PowerShell)
$env:COPILOT_PROVIDER_TYPE="anthropic"
$env:COPILOT_PROVIDER_BASE_URL="https://api.deepseek.com/anthropic"
$env:COPILOT_PROVIDER_API_KEY="sk-your-deepseek-api-key"  # 替换成你自己的 Key
$env:COPILOT_MODEL="deepseek-v4-pro"

# Linux / Mac
export COPILOT_PROVIDER_TYPE=anthropic
export COPILOT_PROVIDER_BASE_URL=https://api.deepseek.com/anthropic
export COPILOT_PROVIDER_API_KEY=sk-your-deepseek-api-key  # 替换成你自己的 Key
export COPILOT_MODEL=deepseek-v4-pro</code></div>

              <div class="terminal-preview" style="margin-top:12px;"><div class="tp-header">终端 - Copilot CLI + DeepSeek</div><div class="tp-body"><div class="tp-line"><span class="tp-prompt">$</span> npm install -g @github/copilot</div><div class="tp-line answer">✓ installed</div><div class="tp-line" style="margin-top:8px"><span class="tp-prompt">$</span> copilot</div><div class="tp-line dim">→ DeepSeek V4 Pro ready</div><div class="tp-line dim">Full agent mode · tool calling · MCP</div></div></div>

              <div class="error-box" style="margin-top:12px"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><line x1="15" y1="9" x2="9" y2="15"/><line x1="9" y1="9" x2="15" y2="15"/></svg><span><strong>重要</strong>：必须使用 <code>anthropic</code> 作为 provider 类型。使用 <code>openai</code> 会触发 400 错误，因为 Copilot CLI 的 OpenAI 集成不支持回传 reasoning_content。</span></div>
            </div>

            <!-- 7. api -->
            <div v-if="sec.id==='api'">
              <p class="body-text">如果你是开发者，可以直接调用 DeepSeek API。支持 OpenAI 和 Anthropic 两种格式。</p>

              <h4 class="sub-h4">Python（OpenAI SDK）</h4>
              <div class="code-block"><code>pip install openai</code></div>
              <div class="code-block" style="margin-top:8px;"><code>from openai import OpenAI

client = OpenAI(
    api_key="你的 DeepSeek API Key",
    base_url="https://api.deepseek.com"
)

response = client.chat.completions.create(
    model="deepseek-v4-pro",
    messages=[
        {"role": "system", "content": "You are a helpful assistant"},
        {"role": "user", "content": "Hello"}
    ],
    stream=False,
    reasoning_effort="high",
    extra_body={"thinking": {"type": "enabled"}}
)

print(response.choices[0].message.content)</code></div>

              <h4 class="sub-h4" style="margin-top:12px;">Node.js（OpenAI SDK）</h4>
              <div class="code-block"><code>npm install openai</code></div>
              <div class="code-block" style="margin-top:8px;"><code>import OpenAI from "openai";

const openai = new OpenAI({
    baseURL: "https://api.deepseek.com",
    apiKey: process.env.DEEPSEEK_API_KEY,
});

const completion = await openai.chat.completions.create({
    messages: [{ role: "system", content: "You are a helpful assistant." }],
    model: "deepseek-v4-pro",
    thinking: {"type": "enabled"},
    reasoning_effort: "high",
    stream: false,
});

console.log(completion.choices[0].message.content);</code></div>

              <h4 class="sub-h4" style="margin-top:12px;">Anthropic SDK</h4>
              <div class="code-block"><code>pip install anthropic</code></div>
              <div class="code-block" style="margin-top:8px;"><code>import anthropic

client = anthropic.Anthropic(
    base_url="https://api.deepseek.com/anthropic",
    api_key="你的 DeepSeek API Key"
)

message = client.messages.create(
    model="deepseek-v4-pro",
    max_tokens=1000,
    system="You are a helpful assistant.",
    messages=[{"role": "user", "content": "Hi, how are you?"}]
)

print(message.content)</code></div>
            </div>

            <!-- 8. faq -->
            <div v-if="sec.id==='faq'">
              <div v-for="faq in faqs" :key="faq.q" class="faq-item"><strong>{{ faq.q }}</strong><p>{{ faq.a }}</p></div>
            </div>

          </div>
        </div>
      </div>
      <footer class="page-footer"><p>基于 DeepSeek 官方文档整理 · 2026-06</p><div class="cross-links"><span>相关工具：</span><RouterLink to="/tool/cursor">Cursor</RouterLink><RouterLink to="/tool/ccswitch">CC Switch</RouterLink><RouterLink to="/tool/claude-setup">Claude Code</RouterLink></div></footer>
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
  { id: 'intro', icon: '🐋', title: 'DeepSeek 是什么', subtitle: '国产最强 AI · 极低价格 · 兼容主流工具' },
  { id: 'account', icon: '🔑', title: '注册与获取 API Key', subtitle: '注册账号 · 创建 Key · 充值余额' },
  { id: 'models', icon: '🤖', title: '模型与定价', subtitle: 'V4 Flash/Pro · 价格 · 参数对比' },
  { id: 'thinking', icon: '🧠', title: '思考模式', subtitle: '思维链推理 · 强度控制 · 代码示例' },
  { id: 'claude-code', icon: '💻', title: '接入 Claude Code', subtitle: '环境变量配置 · 一键启动' },
  { id: 'copilot', icon: '🐙', title: '接入 GitHub Copilot', subtitle: 'Copilot Chat · Copilot CLI' },
  { id: 'api', icon: '⚡', title: '直接调用 API', subtitle: 'Python · Node.js · Anthropic SDK' },
  { id: 'faq', icon: '❓', title: '常见问题', subtitle: '价格 · 模型 · 兼容性 · 限制' },
]
const faqs = [
  { q: '❓ DeepSeek 免费吗？', a: '注册免费，API 按量付费。价格极低：V4-Flash 输入 $0.14/百万 token，输出 $0.28/百万。V4-Pro 输入 $0.435，输出 $0.87。最低充值 ¥1 起充。' },
  { q: '❓ 和 Claude/GPT 比哪个好？', a: 'DeepSeek 价格只有 Claude/GPT 的 1/20，性能接近。1M 超长上下文，原生思考模式。适合预算有限但需要强 AI 能力的用户。' },
  { q: '❓ 支持哪些工具接入？', a: 'Claude Code、GitHub Copilot Chat、GitHub Copilot CLI、OpenCode、Cursor 等所有兼容 OpenAI 或 Anthropic API 的工具。' },
  { q: '❓ V4-Flash 和 V4-Pro 有什么区别？', a: 'Flash 是轻量快速版，并发限制 2500，适合日常使用。Pro 是旗舰版，最强推理能力，并发限制 500，适合复杂 Agent 任务。' },
  { q: '❓ 什么是思考模式？', a: '模型在输出最终答案前，先输出思维链推理，提高准确性。默认开启，可通过 thinking 参数开关，reasoning_effort 控制强度（high/max）。' },
  { q: '❓ 旧模型名还能用吗？', a: 'deepseek-chat 和 deepseek-reasoner 将于 2026/07/24 废弃，分别对应 V4-Flash 的非思考和思考模式。建议直接使用新模型名。' },
  { q: '❓ 并发限制是多少？', a: 'V4-Pro 每账号 500 并发，V4-Flash 每账号 2500 并发。超出会返回 HTTP 429 错误。如需更高并发可提交扩容申请，免费。' },
  { q: '❓ 支持图片输入吗？', a: 'DeepSeek V4 是纯文本模型，不支持图片。但通过 Copilot Chat 扩展可以代理其他模型（如 GPT-4o）处理图片描述。' },
]
</script>
<style scoped>
/* 使用共享样式 */
</style>
