<template>
  <main class="tutorial-page">
    <div class="bg-grid" /><div class="bg-orbs"><div class="orb orb-1" /><div class="orb orb-2" /><div class="orb orb-3" /></div>
    <header class="tutorial-header glass">
      <RouterLink to="/" class="back-link"><svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M19 12H5M12 19l-7-7 7-7"/></svg>返回导航</RouterLink>
      <div class="header-center"><div class="header-icon">📄</div><div class="header-info"><h1>WPS AI 办公教程</h1><p>4 亿用户的选择 — AI 写作、PPT、PDF 全场景指南</p></div></div>
      <button class="theme-btn" @click="toggleTheme" :title="themeLabel"><svg v-if="themeIcon==='sun'" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="5"/><path d="M12 1v2M12 21v2M4.22 4.22l1.42 1.42M18.36 18.36l1.42 1.42M1 12h2M21 12h2M4.22 19.78l1.42-1.42M18.36 5.64l1.42-1.42"/></svg><svg v-else width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z"/></svg></button>
    </header>
    <section class="content">
      <div class="hero-section"><p class="section-label">WPS AI TUTORIAL</p><h2 class="section-title">WPS AI 办公完全指南</h2><p class="section-desc">4 亿用户的选择 — AI 写作、AI PPT、AI PDF，让办公效率翻倍</p><div class="quick-stats"><div><strong>🆓</strong><span>免费使用</span></div><div><strong>📄</strong><span>AI 写作</span></div><div><strong>📊</strong><span>AI PPT</span></div><div><strong>📚</strong><span>AI PDF</span></div></div></div>
      <div class="sections-list">
        <div v-for="sec in sections" :key="sec.id" class="section-card glass glow-card">
          <div class="section-card-header" @click="toggleSection(sec.id)"><span class="section-icon">{{ sec.icon }}</span><div class="section-title-wrap"><strong class="section-title-text">{{ sec.title }}</strong><span class="section-subtitle">{{ sec.subtitle }}</span></div><svg class="section-chevron" :class="{open:openSections.includes(sec.id)}" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M6 9l6 6 6-6"/></svg></div>
          <div class="section-card-body" v-show="openSections.includes(sec.id)">
            <div v-if="sec.id==='intro'">
              <p class="body-text"><strong>WPS AI</strong> 是金山办公推出的 AI 办公套件，集成在 WPS Office 中。覆盖<strong>文字、表格、演示、PDF</strong> 全办公场景。2026 年月活用户超 4 亿，是国内 AI 办公渗透率最高的产品。</p>
              <div class="highlight-box glass-accent" style="margin-top:12px"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M22 11.08V12a10 10 0 1 1-5.93-9.14"/><polyline points="22 4 12 14.01 9 11.01"/></svg><span><strong>免费可用</strong>：WPS AI 基础功能对个人用户免费，每天有免费额度。会员版 ¥15/月起，解锁更多 AI 次数和高级功能。</span></div>
              <div class="sub-section" style="margin-top:16px"><h4>🚀 三步开始使用</h4><div class="steps-list"><div class="step-item"><strong>Step 1 · 下载安装</strong> — 前往 WPS 官网（wps.cn）或应用商店下载 <strong>WPS Office</strong>，建议更新到最新版本</div><div class="step-item"><strong>Step 2 · 登录账号</strong> — 打开 WPS，登录 <strong>WPS 账号</strong>（AI 功能需登录后才能使用）</div><div class="step-item"><strong>Step 3 · 找到入口</strong> — 在顶部菜单/工具栏找到「<strong>WPS AI</strong>」入口，点击即可开始体验</div></div></div>
            </div>
            <div v-if="sec.id==='write'">
              <div class="sub-section"><h4>✍️ AI 写作 — 文档生成与润色</h4><p>在 WPS 文字中打开 AI 侧边栏，即可使用 AI 写作功能：</p>
              <div class="steps-list"><div class="step-item"><strong>一键生成文章</strong> — 输入主题，AI 自动生成文章大纲和正文，支持工作总结、方案计划、论文等 20+ 场景模板</div><div class="step-item"><strong>续写/扩写</strong> — 写了一半卡住了？选中内容让 AI 帮你续写，保持风格一致</div><div class="step-item"><strong>智能润色</strong> — 选中段落，AI 帮你优化措辞、调整语气、修正语病</div><div class="step-item"><strong>全文总结</strong> — 长文档一键总结，提取核心观点，生成摘要</div><div class="step-item"><strong>翻译</strong> — 中英互译，保留原文格式</div></div>
              <div class="terminal-preview" style="margin-top:12px"><div class="tp-header">WPS AI 对话框示例</div><div class="tp-body"><div class="tp-line"><span class="tp-prompt">呼出方式：</span>点击工具栏/右上角的「WPS AI」按钮或图标呼出（部分版本支持快捷键，以软件内提示为准）</div><div class="tp-line dim" style="margin-top:4px">输入提示词：</div><div class="tp-line dim">"帮我写一篇 2026 年 Q2 工作总结，包含项目进展、遇到的问题、下季度计划"</div><div class="tp-line dim" style="margin-top:4px">AI 生成：</div><div class="tp-line dim">一、项目进展情况...</div><div class="tp-line dim">二、遇到的主要问题...</div><div class="tp-line dim">三、下季度工作计划...</div><div class="tp-line answer">✓ 文档已生成，可继续修改</div></div></div>
              <p class="mockup-caption">以上为 WPS AI 对话框操作示意，非命令行终端</p>
              <div class="error-box" style="margin-top:12px"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><line x1="15" y1="9" x2="9" y2="15"/><line x1="9" y1="9" x2="15" y2="15"/></svg><span><strong>常见问题</strong>：如果 AI 功能无法使用，检查是否已登录 WPS 账号，或今日免费额度已用完。部分企业版可能需要管理员开通。</span></div>
              <div class="solution-box"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M22 11.08V12a10 10 0 1 1-5.93-9.14"/><polyline points="22 4 12 14.01 9 11.01"/></svg><span><strong>解决方案</strong>：确保 WPS 已更新到最新版本，登录个人账号。免费额度用完后可以等待次日重置，或考虑开通会员。</span></div>
              <div class="code-block" style="margin-top:12px"><code>使用技巧：先让 AI 生成大纲，确认结构后再生成内容。
这样比直接生成全文更可控，避免大量修改。</code></div></div>
            </div>
            <div v-if="sec.id==='ppt'">
              <div class="sub-section"><h4>📊 AI PPT — 一句话生成演示文稿</h4><p>WPS AI 的 PPT 生成是最大的亮点——输入主题，自动生成完整 PPT。</p>
              <div class="steps-list"><div class="step-item"><strong>Step 1</strong> — 在 WPS 演示中点击「AI 生成 PPT」</div><div class="step-item"><strong>Step 2</strong> — 输入主题（如 "2026 年 Q2 工作总结"），选择风格模板</div><div class="step-item"><strong>Step 3</strong> — AI 自动生成大纲，可手动调整章节顺序</div><div class="step-item"><strong>Step 4</strong> — 确认后生成完整 PPT，包含文字、配图、排版</div><div class="step-item"><strong>Step 5</strong> — 微调内容，更换模板风格，导出</div></div>
              <div class="highlight-box glass-success" style="margin-top:12px"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M22 11.08V12a10 10 0 1 1-5.93-9.14"/><polyline points="22 4 12 14.01 9 11.01"/></svg><span><strong>小白建议</strong>：先用纳米 AI 或秘塔搜索收集资料，把大纲粘贴到 WPS AI 中生成 PPT，质量和效率都更高。</span></div></div>
            </div>
            <div v-if="sec.id==='pdf'">
              <div class="sub-section"><h4>📚 AI PDF — 阅读与信息提取</h4><p>WPS PDF 的 AI 功能可以帮你快速处理文档：</p>
              <div class="tool-compare"><div class="tool-item"><strong>PDF 问答</strong><span>上传 PDF 后直接提问，AI 读取内容并回答，支持英文 PDF</span></div><div class="tool-item"><strong>智能摘要</strong><span>一键生成 PDF 摘要，适合快速了解长文档内容</span></div><div class="tool-item"><strong>PDF 转其他格式</strong><span>AI 辅助将 PDF 转为 Word/Excel/PPT，保留格式</span></div><div class="tool-item"><strong>合同审查</strong><span>AI 自动标记合同中的关键条款和潜在风险</span></div></div></div>
            </div>
            <div v-if="sec.id==='tips'">
              <div class="case-card glass-subtle"><h4>💡 高效使用技巧</h4>
                <div class="tip-list"><div class="tip-item"><span class="tip-num">1</span><div><strong>快速呼出</strong> — 点击工具栏/右上角的「WPS AI」按钮或图标呼出 AI 侧边栏（部分版本支持 <kbd>Ctrl+J</kbd> 等快捷键，以软件内提示为准）</div></div><div class="tip-item"><span class="tip-num">2</span><div><strong>模板先行</strong> — 使用 AI 前先选好模板风格，生成的结果更符合预期，减少后期修改</div></div><div class="tip-item"><span class="tip-num">3</span><div><strong>分段生成</strong> — 长文档分章节逐段生成，比一次生成全文更容易控制质量</div></div><div class="tip-item"><span class="tip-num">4</span><div><strong>配合 AI 搜索</strong> — 先用秘塔 AI 搜索收集资料，再粘贴到 WPS AI 中生成，效果远超纯 AI 生成</div></div><div class="tip-item"><span class="tip-num">5</span><div><strong>多轮对话</strong> — 生成不满意不要重开，直接在 AI 对话框中提修改意见，如 "语气更正式一点"</div></div></div></div>
            </div>
            <div v-if="sec.id==='faq'">
              <div v-for="faq in faqs" :key="faq.q" class="faq-item"><strong>{{ faq.q }}</strong><p>{{ faq.a }}</p></div>
            </div>
          </div>
        </div>
      </div>
      <footer class="page-footer"><p>基于 WPS Office 官方文档整理 · 2026-06</p><div class="cross-links"><span>相关工具：</span><RouterLink to="/tool/ai-search">AI 搜索</RouterLink><RouterLink to="/tool/ai-short-drama">AI 短剧</RouterLink><RouterLink to="/tool/opencode">OpenCode</RouterLink></div></footer>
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
  { id: 'intro', icon: '📄', title: 'WPS AI 是什么', subtitle: '4 亿用户的 AI 办公套件' },
  { id: 'write', icon: '✍️', title: 'AI 写作', subtitle: '文档生成、润色、翻译、总结' },
  { id: 'ppt', icon: '📊', title: 'AI PPT', subtitle: '一句话生成完整演示文稿' },
  { id: 'pdf', icon: '📚', title: 'AI PDF', subtitle: '问答、摘要、格式转换' },
  { id: 'tips', icon: '💡', title: '使用技巧', subtitle: '让 AI 办公效率翻倍的方法' },
  { id: 'faq', icon: '❓', title: '常见问题', subtitle: '价格、功能、使用技巧' },
]
const faqs = [
  { q: '❓ WPS AI 免费吗？', a: '基础功能免费，每天有免费 AI 次数。开通「WPS AI 会员」¥15/月起，即可享受无限次 AI 和更多高级功能。' },
  { q: '❓ AI 生成的内容能商用吗？', a: 'WPS AI 生成内容的版权归用户所有，可以商用。但建议对关键信息进行人工审核和修改。' },
  { q: '❓ 需要联网吗？', a: 'AI 功能需要联网使用。WPS 的基础编辑功能离线可用，AI 推理在云端完成。' },
  { q: '❓ 支持手机端吗？', a: '支持，WPS 手机 App 同样内置 AI 功能，可以在手机上用 AI 写文档、生成 PPT。' },
]
</script>
<style scoped>
/* 使用共享样式，仅保留页面特有样式 */
</style>
