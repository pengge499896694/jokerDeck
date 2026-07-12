<template>
  <main class="tutorial-page">
    <div class="bg-grid" /><div class="bg-orbs"><div class="orb orb-1" /><div class="orb orb-2" /><div class="orb orb-3" /></div>
    <header class="tutorial-header glass">
      <RouterLink to="/" class="back-link"><svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M19 12H5M12 19l-7-7 7-7"/></svg>返回导航</RouterLink>
      <div class="header-center"><div class="header-icon">💬</div><div class="header-info"><h1>ChatGPT 使用教程</h1><p>GPT-5.5 模型使用指南 — Agent 模式 · Sora 视频 · Deep Research</p></div></div>
      <button class="theme-btn" @click="toggleTheme" :title="themeLabel"><svg v-if="themeIcon==='sun'" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="5"/><path d="M12 1v2M12 21v2M4.22 4.22l1.42 1.42M18.36 18.36l1.42 1.42M1 12h2M21 12h2M4.22 19.78l1.42-1.42M18.36 5.64l1.42-1.42"/></svg><svg v-else width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z"/></svg></button>
    </header>
    <section class="content">
      <div class="hero-section"><p class="section-label">CHATGPT 教程</p><h2 class="section-title">GPT-5.5 时代使用指南</h2><p class="section-desc">免费开始 → Plus 解锁全部 → Agent 模式自主完成任务</p><div class="quick-stats"><div><strong>🧠</strong><span>GPT-5.5</span></div><div><strong>🎬</strong><span>Sora 视频</span></div><div><strong>🔍</strong><span>Deep Research</span></div></div></div>
      <div class="sections-list">
        <div v-for="sec in sections" :key="sec.id" class="section-card glass glow-card">
          <div class="section-card-header" @click="toggleSection(sec.id)"><span class="section-icon">{{ sec.icon }}</span><div class="section-title-wrap"><strong class="section-title-text">{{ sec.title }}</strong><span class="section-subtitle">{{ sec.subtitle }}</span></div><svg class="section-chevron" :class="{open:openSections.includes(sec.id)}" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M6 9l6 6 6-6"/></svg></div>
          <div class="section-card-body" v-show="openSections.includes(sec.id)">

            <!-- 1. intro -->
            <div v-if="sec.id==='intro'">
              <p class="body-text"><strong>ChatGPT</strong> 是 OpenAI 推出的 AI 对话助手，也是全球最知名的 AI 产品。2026 年 4 月 23 日，最新旗舰模型 <strong>GPT-5.5</strong> 正式上线，成为 Plus 及以上套餐的默认模型。ChatGPT 已从单纯对话进化为集成了 Agent、Sora 视频、Deep Research、Codex（OpenAI 的 AI 编程工具）的完整 AI 平台。</p>
              <div class="compare-table"><div class="compare-row header"><span>对比</span><span>Claude</span><span>ChatGPT</span></div><div class="compare-row"><span>默认模型</span><span>Claude 4.6 Sonnet</span><span>GPT-5.5</span></div><div class="compare-row"><span>视频生成</span><span>无</span><span>Sora</span></div><div class="compare-row"><span>Agent 模式</span><span>✓</span><span>✓</span></div><div class="compare-row"><span>Deep Research</span><span>✓</span><span>✓（10次/月）</span></div><div class="compare-row"><span>图片生成</span><span>无原生</span><span>Images 2.0</span></div><div class="compare-row"><span>免费版</span><span>有限</span><span>有（部分地区测试广告）</span></div></div>
              <div class="tip-block" style="margin-top:12px;">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                <span><strong>核心优势</strong>：GPT-5.5 旗舰模型 · Sora 视频生成 · Agent 自主任务 · Deep Research 深度研究 · Images 2.0 图片生成</span>
              </div>
            </div>

            <!-- 2. plans -->
            <div v-if="sec.id==='plans'">
              <p class="body-text">ChatGPT 2026 年共有 7 个套餐，从免费到企业级：</p>
              <div class="preset-table" style="margin-top:12px;">
                <div class="preset-row preset-4col header"><span>套餐</span><span>价格</span><span>默认模型</span><span>用量</span></div>
                <div class="preset-row preset-4col"><span>Free</span><span>$0</span><span>GPT-5.3 Instant</span><span>10条/5小时</span></div>
                <div class="preset-row preset-4col"><span>Go</span><span>$8/月</span><span>GPT-5.3 Instant</span><span>~50条/3小时</span></div>
                <div class="preset-row preset-4col"><span>Plus</span><span>$20/月</span><span>GPT-5.5 Thinking</span><span>160条/3小时</span></div>
                <div class="preset-row preset-4col"><span>Pro $100</span><span>$100/月</span><span>GPT-5.5 Pro</span><span>5x Plus</span></div>
                <div class="preset-row preset-4col"><span>Pro $200</span><span>$200/月</span><span>GPT-5.5 Pro</span><span>20x Plus</span></div>
                <div class="preset-row preset-4col"><span>Business</span><span>$20/座/月</span><span>GPT-5.5 Thinking</span><span>Plus + 团队</span></div>
                <div class="preset-row preset-4col"><span>Enterprise</span><span>定制</span><span>GPT-5.5 Pro</span><span>无限</span></div>
              </div>

              <h4 class="sub-h4" style="margin-top:16px;">Plus 套餐功能（$20/月 · 最受欢迎）</h4>
              <div class="feature-list">
                <div class="feature-item"><strong>GPT-5.5 Thinking</strong> — 旗舰模型，带推理能力</div>
                <div class="feature-item"><strong>Sora 视频</strong> — 720p / 5 秒视频生成</div>
                <div class="feature-item"><strong>Codex</strong> — AI 编程 Agent</div>
                <div class="feature-item"><strong>Agent 模式</strong> — 自主完成多步骤任务</div>
                <div class="feature-item"><strong>Deep Research</strong> — 10 次/月深度研究</div>
                <div class="feature-item"><strong>Images 2.0 Thinking</strong> — 带推理的图片生成</div>
                <div class="feature-item"><strong>Custom GPTs</strong> — 用户自定义的专用 GPT 助手</div>
                <div class="feature-item"><strong>Voice Mode</strong> — 高级语音对话</div>
              </div>

              <div class="tip-block" style="margin-top:12px;">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                <span><strong>推荐</strong>：Plus（$20/月）是 sweet spot，包含 GPT-5.5 + Sora + Agent + Deep Research。Pro $100 适合重度用户（5x 用量）。Pro $200 适合需要 GPT-5.5 Pro 和 1M 上下文的用户。</span>
              </div>
            </div>

            <!-- 3. models -->
            <div v-if="sec.id==='models'">
              <p class="body-text">2026 年 OpenAI 模型系列已大幅精简，GPT-4o 于 2 月 13 日废弃，GPT-5.1 于 3 月 11 日下线：</p>

              <div class="preset-table" style="margin-top:12px;">
                <div class="preset-row preset-3col header"><span>模型</span><span>类型</span><span>适用套餐</span></div>
                <div class="preset-row preset-3col"><span>GPT-5.5</span><span>旗舰（默认）</span><span>Plus+</span></div>
                <div class="preset-row preset-3col"><span>GPT-5.5 Pro</span><span>增强推理</span><span>Pro/Business+</span></div>
                <div class="preset-row preset-3col"><span>GPT-5.3 Instant</span><span>快速响应</span><span>Free/Go</span></div>
                <div class="preset-row preset-3col"><span>GPT-5.3 Mini</span><span>轻量</span><span>免费降级</span></div>
              </div>

              <h4 class="sub-h4" style="margin-top:16px;">GPT-5.5 核心能力</h4>
              <div class="feature-list">
                <div class="feature-item"><strong>推理思考</strong> — Thinking 模式，先推理再回答</div>
                <div class="feature-item"><strong>多模态</strong> — 文本、图片、音频、视频统一理解</div>
                <div class="feature-item"><strong>工具调用</strong> — 原生支持函数调用和 MCP（让 AI 调用外部工具/数据源的开放协议）</div>
                <div class="feature-item"><strong>长上下文</strong> — Plus 128K，Pro $200 支持 1M token</div>
                <div class="feature-item"><strong>代码生成</strong> — Codex 集成，端到端编程</div>
              </div>

              <div class="error-box" style="margin-top:12px"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><line x1="15" y1="9" x2="9" y2="15"/><line x1="9" y1="9" x2="15" y2="15"/></svg><span><strong>注意</strong>：GPT-4o 和 GPT-5.1 已于 2026 年废弃。网上大量旧教程仍引用这些模型名，请以官方最新文档为准。</span></div>
            </div>

            <!-- 4. features -->
            <div v-if="sec.id==='features'">
              <p class="body-text">ChatGPT 已从对话工具进化为完整 AI 平台：</p>

              <h4 class="sub-h4">Agent 模式</h4>
              <div class="feature-list">
                <div class="feature-item"><strong>自主任务</strong> — 描述目标，Agent 自主浏览网页、操作工具、完成多步骤任务</div>
                <div class="feature-item"><strong>浏览器操作</strong> — Agent 可打开浏览器、点击、输入、导航</div>
                <div class="feature-item"><strong>文件处理</strong> — 读取、创建、编辑本地文件</div>
              </div>

              <h4 class="sub-h4" style="margin-top:14px;">Sora 视频生成</h4>
              <div class="mode-grid" style="margin-top:8px;">
                <div class="mode-card">
                  <div class="mode-badge">Plus</div>
                  <p>720p / 5 秒视频生成。文生视频、图生视频。</p>
                </div>
                <div class="mode-card">
                  <div class="mode-badge">Pro $100+</div>
                  <p>1080p / 25 秒视频。Pro $200 无水印。</p>
                </div>
              </div>

              <h4 class="sub-h4" style="margin-top:14px;">Deep Research</h4>
              <div class="feature-list">
                <div class="feature-item"><strong>深度研究</strong> — Agent 自主搜索数十个网页，整理成研究报告</div>
                <div class="feature-item"><strong>Plus 限额</strong> — 10 次/月，Pro $100 为 25 次/月</div>
              </div>

              <h4 class="sub-h4" style="margin-top:14px;">Images 2.0</h4>
              <div class="feature-list">
                <div class="feature-item"><strong>Instant Mode</strong> — 所有人可用（含免费版），快速生成</div>
                <div class="feature-item"><strong>Thinking Mode</strong> — Plus+ 专属，带推理、网页搜索、8 图角色一致性</div>
              </div>

              <h4 class="sub-h4" style="margin-top:14px;">其他功能</h4>
              <div class="feature-list">
                <div class="feature-item"><strong>Custom GPTs</strong> — 创建自定义 GPT，可分享和变现</div>
                <div class="feature-item"><strong>Codex</strong> — AI 编程 Agent，支持移动端</div>
                <div class="feature-item"><strong>Tasks</strong> — 定时任务，到点自动执行</div>
                <div class="feature-item"><strong>Voice Mode</strong> — 实时语音对话</div>
                <div class="feature-item"><strong>Personal Finance</strong> — 个人理财（Pro 专属预览）</div>
              </div>
            </div>

            <!-- 5. start -->
            <div v-if="sec.id==='start'">
              <p class="body-text">ChatGPT 使用非常简单，免费版即可开始：</p>
              <div class="steps-list">
                <div class="step-item"><strong>Step 1</strong> — 访问 <a href="https://chatgpt.com" target="_blank" style="color:var(--accent)">chatgpt.com</a>，注册账号（Google/Apple/邮箱）</div>
                <div class="step-item"><strong>Step 2</strong> — 免费版直接开始对话（GPT-5.3 Instant，10 条/5 小时）</div>
                <div class="step-item"><strong>Step 3</strong> — 升级 Plus（$20/月）解锁 GPT-5.5、Sora、Agent</div>
                <div class="step-item"><strong>Step 4</strong> — 在对话框输入问题，或选择 Agent / Deep Research 模式（点击输入框上方/旁边的模式或工具选择器切换）</div>
              </div>

              <div class="error-box" style="margin-top:12px"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><line x1="15" y1="9" x2="9" y2="15"/><line x1="9" y1="9" x2="15" y2="15"/></svg><span><strong>国内访问</strong>：中国大陆无法直接访问 chatgpt.com，需自备合规的网络环境；注册通常需要海外手机号/邮箱，国内手机号无法直接注册。</span></div>

              <div class="ui-mockup" style="margin-top:16px;">
                <div class="mockup-chat">
                  <div class="mockup-chat-header">ChatGPT — GPT-5.5</div>
                  <div class="mockup-chat-body">
                    <div class="mockup-chat-msg user">帮我研究一下 2026 年主流 AI 编程工具的对比</div>
                    <div class="mockup-chat-msg ai">
                      <span style="color:var(--accent);font-size:12px;">🔍 使用 Deep Research 模式</span><br>
                      正在搜索 30+ 个网页...<br>
                      ✓ 收集 Cursor、Copilot、Claude Code 资料<br>
                      ✓ 对比定价、模型、功能<br>
                      ✓ 生成对比报告...<br><br>
                      <span style="color:var(--accent);">📊 报告已生成：</span><br>
                      1. Cursor — AI 原生 IDE，$20/月<br>
                      2. Copilot — 免费 2000 次，全 IDE<br>
                      3. Claude Code — 终端 Agent，$20/月
                    </div>
                  </div>
                  <div class="mockup-chat-input">
                    <div class="mockup-chat-input-field">输入你的问题...</div>
                    <div class="mockup-chat-send">发送</div>
                  </div>
                </div>
              </div>
              <p class="mockup-caption">ChatGPT — Deep Research 深度研究模式</p>

              <h4 class="sub-h4" style="margin-top:16px;">模式切换</h4>
              <div class="preset-table">
                <div class="preset-row preset-2col header"><span>模式</span><span>说明</span></div>
                <div class="preset-row preset-2col"><span>对话</span><span>默认模式，一问一答</span></div>
                <div class="preset-row preset-2col"><span>Agent</span><span>自主完成多步骤任务（Plus+）</span></div>
                <div class="preset-row preset-2col"><span>Deep Research</span><span>深度研究，搜索数十网页（10次/月）</span></div>
                <div class="preset-row preset-2col"><span>Sora</span><span>视频生成（Plus 720p）</span></div>
                <div class="preset-row preset-2col"><span>Codex</span><span>AI 编程 Agent</span></div>
              </div>
              <div class="tip-block" style="margin-top:12px;"><svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg><span><strong>怎么切换</strong>：以上模式都在对话框的模式/工具选择器中选择——点击输入框上方或旁边的选择器即可切换。</span></div>
            </div>

            <!-- 6. faq -->
            <div v-if="sec.id==='faq'">
              <div v-for="faq in faqs" :key="faq.q" class="faq-item"><strong>{{ faq.q }}</strong><p>{{ faq.a }}</p></div>
            </div>

          </div>
        </div>
      </div>
      <footer class="page-footer"><p>基于 OpenAI 官方文档整理 · 2026-06 · <a href="https://help.openai.com" target="_blank" style="color:var(--accent)">官方文档</a></p><div class="cross-links"><span>相关工具：</span><RouterLink to="/tool/copilot">Copilot</RouterLink><RouterLink to="/tool/deepseek">DeepSeek</RouterLink><RouterLink to="/tool/cursor">Cursor</RouterLink></div></footer>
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
  { id: 'intro', icon: '💬', title: 'ChatGPT 是什么', subtitle: 'GPT-5.5 · Agent · Sora · Deep Research' },
  { id: 'plans', icon: '💰', title: '套餐与定价', subtitle: 'Free / Go / Plus / Pro / Business' },
  { id: 'models', icon: '🤖', title: '模型说明', subtitle: 'GPT-5.5 / 5.5 Pro / 5.3 Instant' },
  { id: 'features', icon: '⚡', title: '核心功能', subtitle: 'Agent · Sora · Deep Research · Images' },
  { id: 'start', icon: '🚀', title: '快速开始', subtitle: '注册 · 对话 · 模式切换' },
  { id: 'faq', icon: '❓', title: '常见问题', subtitle: '价格 · 模型 · 免费 · 功能' },
]
const faqs = [
  { q: '❓ ChatGPT 免费版够用吗？', a: '免费版使用 GPT-5.3 Instant，10 条/5 小时。适合轻度使用。美国部分地区正在测试广告。升级 Plus（$20/月）解锁 GPT-5.5、Sora、Agent 等全部功能。' },
  { q: '❓ Plus 和 Pro $100 怎么选？', a: 'Plus（$20/月）满足 90% 用户：GPT-5.5 + Sora + Agent + Deep Research。Pro $100（5x Plus 用量）适合重度用户。Pro $200 适合需要 GPT-5.5 Pro 和 1M 上下文的专业用户。' },
  { q: '❓ GPT-5.5 和 GPT-4o 有什么区别？', a: 'GPT-4o 已于 2026 年 2 月废弃。GPT-5.5 是 4 月 23 日上线的最新旗舰，推理能力、多模态、代码生成都显著更强。旧教程引用 GPT-4o 的信息已过时。' },
  { q: '❓ Agent 模式是什么？', a: 'Agent 模式让 ChatGPT 自主完成多步骤任务：浏览网页、操作工具、处理文件。描述目标即可，Agent 自主规划并执行。Plus 及以上可用。' },
  { q: '❓ Sora 视频生成怎么用？', a: 'Plus 套餐可生成 720p / 5 秒视频，Pro $100+ 支持 1080p / 25 秒。在 ChatGPT 中选择 Sora 模式，输入描述即可生成视频。' },
  { q: '❓ Deep Research 每月几次？', a: 'Plus 每月 10 次，Pro $100 每月 25 次，Pro $200 每月 50 次。Deep Research 会自主搜索数十个网页，整理成详细研究报告。' },
  { q: '❓ 支持中文吗？', a: '完全支持。ChatGPT 原生支持中文对话、中文提示词。GPT-5.5 的中文理解和生成质量都很高。' },
  { q: '❓ 代码会被用于训练吗？', a: 'Business 和 Enterprise 默认排除数据不用于训练。个人版可在设置中关闭数据共享。ChatGPT 遵循 Responsible AI 准则。' },
]
</script>
<style scoped>
/* 使用共享样式 */
</style>
