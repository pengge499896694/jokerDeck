<template>
  <main class="tutorial-page">
    <div class="bg-grid" /><div class="bg-orbs"><div class="orb orb-1" /><div class="orb orb-2" /><div class="orb orb-3" /></div>
    <header class="tutorial-header glass">
      <RouterLink to="/" class="back-link"><svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M19 12H5M12 19l-7-7 7-7"/></svg>返回导航</RouterLink>
      <div class="header-center"><div class="header-icon">🔍</div><div class="header-info"><h1>AI 搜索工具教程</h1><p>Perplexity / 秘塔 AI / 纳米 AI 从入门到精通</p></div></div>
      <button class="theme-btn" @click="toggleTheme" :title="themeLabel"><svg v-if="themeIcon==='sun'" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="5"/><path d="M12 1v2M12 21v2M4.22 4.22l1.42 1.42M18.36 18.36l1.42 1.42M1 12h2M21 12h2M4.22 19.78l1.42-1.42M18.36 5.64l1.42-1.42"/></svg><svg v-else width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z"/></svg></button>
    </header>
    <section class="content">
      <div class="hero-section"><p class="section-label">AI SEARCH TUTORIAL</p><h2 class="section-title">AI 搜索工具完全指南</h2><p class="section-desc">告别传统搜索 — 用 Perplexity、秘塔 AI、纳米 AI 获取带来源的精准答案</p><div class="quick-stats"><div><strong>🆓</strong><span>全部免费</span></div><div><strong>🎯</strong><span>带来源引用</span></div><div><strong>⚡</strong><span>实时联网</span></div></div></div>
      <div class="sections-list">
        <div v-for="sec in sections" :key="sec.id" class="section-card glass glow-card">
          <div class="section-card-header" @click="toggleSection(sec.id)"><span class="section-icon">{{ sec.icon }}</span><div class="section-title-wrap"><strong class="section-title-text">{{ sec.title }}</strong><span class="section-subtitle">{{ sec.subtitle }}</span></div><svg class="section-chevron" :class="{open:openSections.includes(sec.id)}" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M6 9l6 6 6-6"/></svg></div>
          <div class="section-card-body" v-show="openSections.includes(sec.id)">
            <div v-if="sec.id==='intro'">
              <p class="body-text"><strong>AI 搜索</strong> 正在彻底改变我们获取信息的方式。与传统搜索引擎（百度/Google）返回链接列表不同，AI 搜索<strong>直接给出答案</strong>，并附上来源引用。2026 年 AI 搜索月活已突破数亿，成为仅次于对话助手的第二大 AI 应用场景。</p>
              <div class="compare-table"><div class="compare-row header"><span>对比</span><span>传统搜索</span><span>AI 搜索</span></div><div class="compare-row"><span>返回结果</span><span>链接列表</span><span>直接答案+来源</span></div><div class="compare-row"><span>多轮对话</span><span>不支持</span><span>支持追问</span></div><div class="compare-row"><span>理解能力</span><span>关键词匹配</span><span>语义理解</span></div><div class="compare-row"><span>广告</span><span>大量</span><span>无广告</span></div></div>
              <p class="body-text" style="margin-top:12px">以下三款是目前最值得使用的免费 AI 搜索工具：</p>
            </div>
            <div v-if="sec.id==='perplexity'">
              <p class="body-text"><strong>Perplexity</strong> 是全球最早出圈、最知名的 AI 搜索引擎之一，2026 年月活超 2 亿。核心优势是<strong>答案质量高、来源引用清晰</strong>。</p>
              <div class="sub-section"><h4>🌐 使用方式</h4><p>访问 <a href="https://perplexity.ai" target="_blank" style="color:var(--accent)">perplexity.ai</a> 或在手机安装 Perplexity App（iOS/Android）。无需注册即可搜索，注册后可获得 Pro 免费试用。</p><div class="steps-list" style="margin-top:8px"><div class="step-item"><strong>怎么搜（3 步）</strong> — ① 打开网页 → ② 在中间搜索框输入你的问题 → ③ 按回车，即可查看带来源引用的答案，还能继续追问</div></div></div>
              <div class="sub-section"><h4>📋 核心功能</h4><div class="tool-compare"><div class="tool-item"><strong>焦点模式</strong><span>All 全网综合 / Academic 只搜论文 / Writing 纯写作不联网 / Video 搜视频 / Math 数学计算 等不同搜索模式</span></div><div class="tool-item"><strong>文件上传</strong><span>上传 PDF/图片进行分析，AI 读取内容后回答相关问题</span></div><div class="tool-item"><strong>Collections</strong><span>把搜索记录整理成集合，适合做调研项目</span></div><div class="tool-item"><strong>Pro Search</strong><span>深度搜索模式，AI 会主动追问以明确需求（免费版每天有限次数）</span></div></div></div>
              <div class="sub-section"><h4>💡 常用场景</h4><div class="steps-list"><div class="step-item"><strong>调研学习</strong> — "解释 Transformer 架构的原理，附上论文引用"</div><div class="step-item"><strong>编程问题</strong> — "React useEffect 的 clean up 函数什么时候会被调用？"</div><div class="step-item"><strong>写作辅助</strong> — "帮我列出 2026 年 AI 行业十大趋势，附来源"</div><div class="step-item"><strong>实时信息</strong> — "今天 OpenAI 发布了什么新产品？"</div></div></div>
            </div>
            <div v-if="sec.id==='mieta'">
              <p class="body-text"><strong>秘塔 AI 搜索</strong> (metaso.cn) 是国内最受欢迎的 AI 搜索工具，完全免费无限制，中文搜索效果优秀。2026 年月访问量超过 3000 万。</p>
              <div class="sub-section"><h4>🌐 使用方式</h4><p>访问 <a href="https://metaso.cn" target="_blank" style="color:var(--accent)">metaso.cn</a>，无需注册即可使用。支持网页端和微信小程序。</p></div>
              <div class="sub-section"><h4>📋 核心功能</h4><div class="tool-compare"><div class="tool-item"><strong>深度搜索</strong><span>自动拆解问题为多个子问题，逐个搜索后整合答案</span></div><div class="tool-item"><strong>大纲模式</strong><span>搜索结果以大纲形式展示，适合快速浏览和知识梳理</span></div><div class="tool-item"><strong>长文生成</strong><span>根据搜索结构生成数千字的详细报告</span></div><div class="tool-item"><strong>信息来源</strong><span>每条回答都标注来源链接，点击可验证</span></div></div></div>
              <div class="highlight-box glass-success" style="margin-top:12px"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M22 11.08V12a10 10 0 1 1-5.93-9.14"/><polyline points="22 4 12 14.01 9 11.01"/></svg><span><strong>推荐理由</strong>：秘塔是中文场景下最推荐免费 AI 搜索，不限次数、无广告、中文理解精准，写报告/做调研/查资料都非常好用。</span></div>
            </div>
            <div v-if="sec.id==='nano'">
              <p class="body-text"><strong>纳米 AI 搜索</strong> (n.cn) 是 2026 年增长最快的 AI 搜索产品，首创<strong>多智能体蜂群</strong>模式，支持<strong>视频/报告/PPT 一键生成</strong>。</p>
              <div class="sub-section"><h4>🌐 使用方式</h4><p>访问 <a href="https://n.cn" target="_blank" style="color:var(--accent)">n.cn</a> 或下载 App。集成 DeepSeek、智脑、通义千问等 16 家大模型。</p></div>
              <div class="sub-section"><h4>📋 特色功能</h4><div class="tool-compare"><div class="tool-item"><strong>一句话生成视频</strong><span>输入主题，AI 自动搜索资料并生成专家级视频</span></div><div class="tool-item"><strong>一句话生成报告</strong><span>自动搜索+整理，生成结构化的研究报告</span></div><div class="tool-item"><strong>一句话生成 PPT</strong><span>根据搜索内容自动生成 PPT，可在线编辑</span></div><div class="tool-item"><strong>MCP 万能工具箱</strong><span>MCP 让 AI 搜索能调用外部工具和数据源（如地图、股票、网盘等），集成各种工具，打破信息围墙，搜索更深更全</span></div></div></div>
            </div>
            <div v-if="sec.id==='workflow'">
              <div class="case-card glass-subtle"><h4>🚀 场景化推荐</h4>
                <div class="tool-compare"><div class="tool-item"><strong>日常快速问答</strong><span>用 Perplexity — 答案最精准，英文内容表现最佳</span></div><div class="tool-item"><strong>中文调研/写报告</strong><span>用秘塔 AI — 中文理解最好，免费不限量，一键生成大纲和长文</span></div><div class="tool-item"><strong>制作视频/PPT</strong><span>用纳米 AI — 搜索结果直接生成可交付的媒体内容</span></div><div class="tool-item"><strong>学术研究</strong><span>用 Perplexity Academic 模式 — 只搜索论文，引用格式标准</span></div></div></div>
            </div>
            <div v-if="sec.id==='faq'">
              <div v-for="faq in faqs" :key="faq.q" class="faq-item"><strong>{{ faq.q }}</strong><p>{{ faq.a }}</p></div>
            </div>
          </div>
        </div>
      </div>
      <footer class="page-footer"><p>基于 Perplexity / 秘塔 / 纳米 AI 官方文档整理 · 2026-06</p><div class="cross-links"><span>相关工具：</span><RouterLink to="/tool/opencode">OpenCode</RouterLink><RouterLink to="/tool/cursor">Cursor</RouterLink><RouterLink to="/tool/ai-short-drama">AI 短剧</RouterLink></div></footer>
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
  { id: 'intro', icon: '🔍', title: 'AI 搜索是什么', subtitle: 'AI 搜索 vs 传统搜索，核心优势' },
  { id: 'perplexity', icon: '🌐', title: 'Perplexity AI', subtitle: '全球最知名的 AI 搜索引擎' },
  { id: 'mieta', icon: '📖', title: '秘塔 AI 搜索', subtitle: '中文场景最佳免费 AI 搜索' },
  { id: 'nano', icon: '🧠', title: '纳米 AI 搜索', subtitle: '多智能体蜂群，一键生成视频/PPT' },
  { id: 'workflow', icon: '🚀', title: '场景推荐', subtitle: '不同需求选不同工具' },
  { id: 'faq', icon: '❓', title: '常见问题', subtitle: '免费、功能、适用场景' },
]
const faqs = [
  { q: '❓ 这些 AI 搜索免费吗？', a: '全部免费。Perplexity 免费版每天可用有限次数的 Pro Search；秘塔 AI 完全免费无限制；纳米 AI 基础功能免费。' },
  { q: '❓ AI 搜索会取代百度/Google 吗？', a: '短期内不会完全取代，但正在改变搜索习惯。AI 搜索适合获取答案，传统搜索适合浏览和发现。推荐组合使用。' },
  { q: '❓ 回答准确吗？会不会编造？', a: 'AI 搜索会标注来源，你可以点击验证。但偶尔仍可能出错，关键信息建议交叉验证。秘塔和 Perplexity 的准确率较高。' },
  { q: '❓ 支持中文搜索吗？', a: '秘塔和纳米 AI 中文最好。Perplexity 也支持中文，但英文搜索效果更佳。建议中文问题用秘塔，英文用 Perplexity。' },
]
</script>
<style scoped>
/* 使用共享样式，仅保留页面特有样式 */
</style>
