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
        <div class="header-icon">🔧</div>
        <div class="header-info">
          <h1>Dify AI 应用搭建教程</h1>
          <p>开源 LLM 应用开发平台 — 拖拽搭建 AI 工作流，无需编程</p>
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
        <p class="section-label">DIFY TUTORIAL</p>
        <h2 class="section-title">Dify AI 应用搭建完全指南</h2>
        <p class="section-desc">开源 LLM 应用开发平台 — 拖拽搭建聊天机器人、AI Agent、RAG 工作流</p>
        <div class="quick-stats">
          <div><strong>🆓</strong><span>开源免费</span></div>
          <div><strong>🧩</strong><span>可视化拖拽</span></div>
          <div><strong>🚀</strong><span>一键发布</span></div>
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
                <strong>Dify</strong> 是一个<strong>开源</strong>的 LLM 应用开发平台，让你通过<strong>可视化拖拽</strong>的方式搭建 AI 应用——
                聊天机器人、AI Agent、RAG 知识库问答、工作流自动化等。<strong>无需编程</strong>即可发布为 API 或网页应用。
              </p>
              <div class="highlight-box glass-success" style="margin-top: 12px;">
                <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                  <path d="M22 11.08V12a10 10 0 1 1-5.93-9.14" />
                  <polyline points="22 4 12 14.01 9 11.01" />
                </svg>
                <span><strong>两种方式</strong>：使用 <a href="https://cloud.dify.ai" target="_blank" style="color: var(--accent)">Dify Cloud</a>（免费额度，无需部署）或 Docker 自部署（完全免费、数据私有）</span>
              </div>
            </div>

            <!-- 部署方式 -->
            <div v-if="sec.id === 'install'">
              <div class="sub-section">
                <h4>☁️ 方式一：云端直接使用（推荐新手）</h4>
                <p>访问 <a href="https://cloud.dify.ai" target="_blank" style="color: var(--accent)">cloud.dify.ai</a> → 注册账号 → 免费额度即可开始搭建应用。支持 GitHub / Google 登录，无需部署。</p>
              </div>
              <div class="sub-section">
                <h4>🐳 方式二：Docker 自部署（进阶）</h4>
                <div class="code-block"><code>git clone https://github.com/langgenius/dify.git
cd dify/docker
cp .env.example .env
docker compose up -d</code></div>
                <p class="body-text">启动后访问 <code>http://localhost:3000</code>（Dify）+ <code>http://localhost:8001</code>（文档解析中间件），注册第一个管理员账号即可使用。</p>
              </div>
            </div>

            <!-- 搭建AI应用 -->
            <div v-if="sec.id === 'apps'">
              <div class="sub-section">
                <h4>💬 搭建聊天机器人</h4>
                <div class="steps-list">
                  <div class="step-item"><strong>Step 1</strong> — 点击「创建应用」→ 选择「聊天助手」</div>
                  <div class="step-item"><strong>Step 2</strong> — 选择模型（如 DeepSeek / GPT-4o / Claude），设置系统提示词</div>
                  <div class="step-item"><strong>Step 3</strong> — 添加上下文/知识库（可选），配置对话开场白</div>
                  <div class="step-item"><strong>Step 4</strong> — 点击「发布」，获得分享链接或 API</div>
                </div>
                <p class="body-text" style="margin-top: 8px;">应用场景：客服机器人、教育助手、写作助手、代码问答</p>
              </div>

              <div class="sub-section">
                <h4>🤖 搭建 AI Agent</h4>
                <p>Agent 可以<strong>调用工具</strong>来完成复杂任务——搜索网页、调用 API、运行代码：</p>
                <div class="tool-compare">
                  <div class="tool-item"><strong>工具</strong><span>内置谷歌搜索、计算器、代码执行等工具，也可自定义 API 工具</span></div>
                  <div class="tool-item"><strong>规划</strong><span>ReAct 模式——AI 自主规划步骤、调用工具、分析结果</span></div>
                  <div class="tool-item"><strong>发布</strong><span>支持网页嵌入、API 调用、微信/飞书/钉钉机器人</span></div>
                </div>
              </div>

              <div class="sub-section">
                <h4>📚 RAG 知识库问答</h4>
                <p>上传文档（PDF / Word / 网页），AI 基于你的知识库回答问题：</p>
                <div class="steps-list">
                  <div class="step-item"><strong>Step 1</strong> — 创建知识库 → 上传文档</div>
                  <div class="step-item"><strong>Step 2</strong> — Dify 自动切分 → 向量化 → 存储</div>
                  <div class="step-item"><strong>Step 3</strong> — 在聊天应用中关联知识库</div>
                  <div class="step-item"><strong>Step 4</strong> — 用户提问时自动检索相关文档内容作为上下文</div>
                </div>
              </div>
            </div>

            <!-- 工作流模式 -->
            <div v-if="sec.id === 'workflow'">
              <div class="case-card glass-subtle">
                <h4>⚙️ 工作流模式</h4>
                <p class="body-text">Dify 的工作流编辑器可以搭建多步骤自动化流程：</p>
                <div class="code-block"><code>示例：自动文章生成工作流
1. 输入主题
2. LLM 节点：生成文章大纲
3. 搜索节点：搜索相关资料
4. LLM 节点：基于大纲+资料生成正文
5. 图片节点：生成配图
6. 代码节点：格式化输出
7. 输出最终文章</code></div>
                <div class="tip-list" style="margin-top: 12px;">
                  <div class="tip-item"><span class="tip-num">1</span><div><strong>条件分支</strong> — 根据 LLM 的输出做不同处理（如判断内容情感决定是否过审）</div></div>
                  <div class="tip-item"><span class="tip-num">2</span><div><strong>循环迭代</strong> — 批量处理数据列表（如批量翻译多段文字）</div></div>
                  <div class="tip-item"><span class="tip-num">3</span><div><strong>变量传递</strong> — 节点之间通过变量传递数据，构建复杂的处理流水线</div></div>
                </div>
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
        <p>基于 Dify 官方文档整理 · 2026-06</p>
        <div class="cross-links">
          <span>相关工具：</span>
          <RouterLink to="/tool/ollama">Ollama</RouterLink>
          <RouterLink to="/tool/cursor">Cursor</RouterLink>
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
  { id: 'intro', icon: '🔧', title: 'Dify 是什么', subtitle: '开源 LLM 应用平台，可视化搭建 AI 应用' },
  { id: 'install', icon: '📥', title: '部署方式', subtitle: '云端免费使用 / Docker 自部署' },
  { id: 'apps', icon: '💬', title: '搭建 AI 应用', subtitle: '聊天机器人 / Agent / RAG 知识库' },
  { id: 'workflow', icon: '⚙️', title: '工作流模式', subtitle: '多步骤自动化流程编排' },
  { id: 'faq', icon: '❓', title: '常见问题', subtitle: '部署、使用、扩展等问题' },
]

const faqs = [
  { q: '❓ Dify 完全免费吗？', a: 'Dify 社区版完全开源免费，可 Docker 自部署。Dify Cloud 提供免费额度（月 200 次 LLM 调用），超出需付费。推荐先使用 Cloud 体验，再决定是否自部署。' },
  { q: '❓ 需要编程能力吗？', a: '搭建基础应用不需要编程。使用工作流和自定义代码节点时需要一些开发知识。零基础用户可以从模板市场开始。' },
  { q: '❓ 支持哪些模型？', a: '支持 OpenAI、Claude、DeepSeek、通义千问、Ollama 本地模型等数十种。可以在设置中配置多个模型提供商。' },
  { q: '❓ 可以和本地 Ollama 配合吗？', a: '可以。在 Dify 设置中添加 Ollama 作为模型提供商，即可使用本地运行的模型，完全免费且数据不出本机。' },
  { q: '❓ 适合搭建什么应用？', a: '智能客服、企业知识库问答、AI 写作助手、报告生成器、翻译工具、代码审查机器人、自动化工作流等。' },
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
