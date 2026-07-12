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
                <p style="margin-bottom:8px">⚠️ 需先安装并启动 <strong>Docker Desktop</strong>，再执行以下命令：</p>
                <div class="code-block"><code>git clone https://github.com/langgenius/dify.git
cd dify/docker
cp .env.example .env
docker compose up -d</code></div>
                <div class="terminal-preview" style="margin-top:12px"><div class="tp-header">终端 - Docker 部署验证</div><div class="tp-body"><div class="tp-line"><span class="tp-prompt">$</span> docker compose up -d</div><div class="tp-line dim">Creating network "docker_default" with the default driver</div><div class="tp-line dim">Creating dify-redis     ... done</div><div class="tp-line dim">Creating dify-db        ... done</div><div class="tp-line dim">Creating dify-web       ... done</div><div class="tp-line dim">Creating dify-api       ... done</div><div class="tp-line dim">Creating dify-worker    ... done</div><div class="tp-line answer">✓ All containers started successfully</div></div></div>
                <div class="error-box" style="margin-top:12px"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><line x1="15" y1="9" x2="9" y2="15"/><line x1="9" y1="9" x2="15" y2="15"/></svg><span><strong>常见问题</strong>：如果容器启动失败，检查 Docker 版本是否 >= 20.10，内存是否 >= 4GB。端口 80 被占用也会导致启动失败（可在 .env 中修改 EXPOSE_NGINX_PORT）。</span></div>
                <div class="solution-box"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M22 11.08V12a10 10 0 1 1-5.93-9.14"/><polyline points="22 4 12 14.01 9 11.01"/></svg><span><strong>解决方案</strong>：运行 <code>docker compose logs</code> 查看错误日志。端口冲突可在 .env 文件中修改端口映射。确保 Docker Desktop 已启动。</span></div>
                <p class="body-text" style="margin-top:12px">启动后访问 <code>http://localhost</code>（首次进入 <code>http://localhost/install</code> 初始化），注册第一个管理员账号即可使用。</p>
              </div>
            </div>

            <!-- 搭建AI应用 -->
            <div v-if="sec.id === 'apps'">
              <div class="sub-section">
                <h4>🔑 前置步骤：配置模型供应商（必做）</h4>
                <p>创建任何应用前，<strong>必须先添加模型的 API Key</strong>。进入「设置 → 模型供应商」，填入某个模型（如 <strong>DeepSeek / GPT-5.5 / Claude</strong>）的 API Key，或接入本地 Ollama；否则创建应用时没有可选模型。</p>
              </div>
              <div class="sub-section">
                <h4>💬 搭建聊天机器人</h4>
                <div class="steps-list">
                  <div class="step-item"><strong>Step 1</strong> — 点击「创建应用」→ 选择「聊天助手」</div>
                  <div class="step-item"><strong>Step 2</strong> — 选择模型（如 DeepSeek / GPT-5.5 / Claude），设置系统提示词</div>
                  <div class="step-item"><strong>Step 3</strong> — 添加上下文/知识库（可选），配置对话开场白</div>
                  <div class="step-item"><strong>Step 4</strong> — 点击「发布」，获得分享链接或 API</div>
                </div>
                <div class="ui-mockup"><div class="mockup-app"><div class="mockup-app-toolbar"><div class="mockup-app-btn">←</div><div class="mockup-app-btn">→</div><div class="mockup-app-btn primary">发布</div><div style="flex:1"></div><div class="mockup-app-btn">预览</div></div><div class="mockup-app-content"><div class="mockup-app-card"><div class="mockup-app-card-icon">💬</div><div class="mockup-app-card-title">聊天助手</div><div class="mockup-app-card-desc">DeepSeek-V3</div></div><div class="mockup-app-card"><div class="mockup-app-card-icon">🤖</div><div class="mockup-app-card-title">AI Agent</div><div class="mockup-app-card-desc">工具调用</div></div><div class="mockup-app-card"><div class="mockup-app-card-icon">📚</div><div class="mockup-app-card-title">知识库</div><div class="mockup-app-card-desc">RAG 问答</div></div><div class="mockup-app-card"><div class="mockup-app-card-icon">⚙️</div><div class="mockup-app-card-title">工作流</div><div class="mockup-app-card-desc">流程编排</div></div></div></div></div>
                <p class="mockup-caption">Dify 应用创建界面 — 选择应用类型</p>
                <p class="body-text" style="margin-top: 8px;">应用场景：客服机器人、教育助手、写作助手、代码问答</p>
              </div>

              <div class="sub-section">
                <h4>🤖 搭建 AI Agent</h4>
                <p>Agent 可以<strong>调用工具</strong>来完成复杂任务——搜索网页、调用 API、运行代码：</p>
                <div class="tool-compare">
                  <div class="tool-item"><strong>工具</strong><span>内置谷歌搜索、计算器、代码执行等工具，也可自定义 API 工具</span></div>
                  <div class="tool-item"><strong>规划</strong><span>ReAct 模式（让 AI 边推理边调用工具的模式）——AI 自主规划步骤、调用工具、分析结果</span></div>
                  <div class="tool-item"><strong>发布</strong><span>支持网页嵌入、API 调用、微信/飞书/钉钉机器人</span></div>
                </div>
              </div>

              <div class="sub-section">
                <h4>📚 RAG 知识库问答</h4>
                <p><strong>RAG（检索增强生成）</strong>：让 AI 先检索你的知识库再回答。上传文档（PDF / Word / 网页），AI 基于你的知识库回答问题：</p>
                <div class="steps-list">
                  <div class="step-item"><strong>Step 1</strong> — 创建知识库 → 上传文档</div>
                  <div class="step-item"><strong>Step 2</strong> — Dify 自动切分 → 向量化（把文本转成向量便于语义检索）→ 存储</div>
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
/* 使用共享样式，仅保留页面特有样式 */
</style>
