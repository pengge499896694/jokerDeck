<template>
  <main class="tutorial-page">
    <div class="bg-grid" /><div class="bg-orbs"><div class="orb orb-1" /><div class="orb orb-2" /><div class="orb orb-3" /></div>
    <header class="tutorial-header glass">
      <RouterLink to="/" class="back-link"><svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M19 12H5M12 19l-7-7 7-7"/></svg>返回导航</RouterLink>
      <div class="header-center"><div class="header-icon">👤</div><div class="header-info"><h1>数字人制作教程</h1><p>AI 数字人 / 虚拟主播 / 口播视频 — 免费低成本制作全流程</p></div></div>
      <button class="theme-btn" @click="toggleTheme" :title="themeLabel"><svg v-if="themeIcon==='sun'" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="5"/><path d="M12 1v2M12 21v2M4.22 4.22l1.42 1.42M18.36 18.36l1.42 1.42M1 12h2M21 12h2M4.22 19.78l1.42-1.42M18.36 5.64l1.42-1.42"/></svg><svg v-else width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z"/></svg></button>
    </header>
    <section class="content">
      <div class="hero-section"><p class="section-label">DIGITAL HUMAN TUTORIAL</p><h2 class="section-title">AI 数字人制作完全指南</h2><p class="section-desc">AI 数字人 / 虚拟主播 / AI 口播 — 免费工具制作逼真数字人视频</p><div class="quick-stats"><div><strong>🆓</strong><span>免费工具</span></div><div><strong>🎭</strong><span>照片驱动</span></div><div><strong>📹</strong><span>口播视频</span></div></div></div>
      <div class="sections-list">
        <div v-for="sec in sections" :key="sec.id" class="section-card glass glow-card">
          <div class="section-card-header" @click="toggleSection(sec.id)"><span class="section-icon">{{ sec.icon }}</span><div class="section-title-wrap"><strong class="section-title-text">{{ sec.title }}</strong><span class="section-subtitle">{{ sec.subtitle }}</span></div><svg class="section-chevron" :class="{open:openSections.includes(sec.id)}" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M6 9l6 6 6-6"/></svg></div>
          <div class="section-card-body" v-show="openSections.includes(sec.id)">
            <div v-if="sec.id==='intro'">
              <p class="body-text"><strong>AI 数字人</strong>是利用 AI 技术生成的<strong>逼真虚拟人物</strong>，可以像真人一样说话、做动作。广泛应用于<strong>直播带货、口播视频、品牌代言、在线教育</strong>等场景。2026 年数字人制作成本已大幅降低，<strong>免费工具也能做出高质量效果</strong>。</p>
              <div class="flow-diagram"><div class="flow-step"><span>📸 准备照片</span><span>真人/虚拟形象</span></div><div class="flow-arrow">→</div><div class="flow-step"><span>🎙️ 输入台词</span><span>文字或录音</span></div><div class="flow-arrow">→</div><div class="flow-step"><span>🤖 AI 生成</span><span>口型+表情+动作</span></div><div class="flow-arrow">→</div><div class="flow-step"><span>📹 导出视频</span><span>数字人成品</span></div></div>
            </div>
            <div v-if="sec.id==='tools'">
              <p class="body-text">以下是 2026 年最推荐的数字人制作工具，从免费到进阶排列：</p>
              <div class="tool-compare">
                <div class="tool-item"><strong>剪映数字人</strong><span>完全免费，内置数字人功能，上传照片+输入文字即可生成口播视频，中文效果好，推荐小白首选</span></div>
                <div class="tool-item"><strong>即梦数字人</strong><span>字节出品，免费额度，照片驱动+文字驱动，支持自定义形象</span></div>
                <div class="tool-item"><strong>HeyGen</strong><span>国际主流数字人工具，免费试用额度，形象逼真，支持多语言</span></div>
                <div class="tool-item"><strong>D-ID</strong><span>最早的数字人平台之一，提供免费试用，支持照片动画化</span></div>
                <div class="tool-item"><strong>MuseTalk (开源)</strong><span>开源免费，本地运行，高精度口型同步，需 NVIDIA 显卡 6GB+</span></div>
                <div class="tool-item"><strong>Wav2Lip (开源)</strong><span>开源免费，对口型模型，配合 ComfyUI 或单独使用</span></div>
              </div>
            </div>
            <div v-if="sec.id==='workflow'">
              <div class="sub-section"><h4>📝 方案一：剪映数字人（免费，推荐新手）</h4>
              <div class="steps-list"><div class="step-item"><strong>Step 1</strong> — 打开剪映 → 点击「数字人」功能</div><div class="step-item"><strong>Step 2</strong> — 选择预设数字人形象，或上传本人照片生成数字分身</div><div class="step-item"><strong>Step 3</strong> — 输入台词文本，选择声音（支持多种中文音色）</div><div class="step-item"><strong>Step 4</strong> — AI 自动生成口播视频，口型与文字同步</div><div class="step-item"><strong>Step 5</strong> — 可添加背景、字幕、音乐，导出成品</div></div>
              <div class="terminal-preview" style="margin-top:12px"><div class="tp-header">剪映数字人操作流程</div><div class="tp-body"><div class="tp-line"><span class="tp-prompt">Step 1:</span> 打开剪映 → 新建项目</div><div class="tp-line"><span class="tp-prompt">Step 2:</span> 点击「文本」→「数字人」</div><div class="tp-line"><span class="tp-prompt">Step 3:</span> 选择数字人形象（或上传照片）</div><div class="tp-line dim" style="margin-top:4px">输入台词：</div><div class="tp-line dim">"大家好，欢迎来到我的直播间..."</div><div class="tp-line"><span class="tp-prompt">Step 4:</span> 选择音色 → 点击「生成」</div><div class="tp-line dim" style="margin-top:4px">⏳ AI 生成中... (1-3分钟)</div><div class="tp-line answer">✓ 数字人视频生成完成</div></div></div>
              <div class="error-box" style="margin-top:12px"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><line x1="15" y1="9" x2="9" y2="15"/><line x1="9" y1="9" x2="15" y2="15"/></svg><span><strong>常见问题</strong>：如果数字人效果不自然，检查照片是否正面清晰。口型不同步可能是台词过长或录音质量差。</span></div>
              <div class="solution-box"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M22 11.08V12a10 10 0 1 1-5.93-9.14"/><polyline points="22 4 12 14.01 9 11.01"/></svg><span><strong>解决方案</strong>：使用高清正面照片，避免侧脸/遮挡。台词分段生成，每段不超过 30 秒。先录音再驱动，口型更自然。</span></div>
              <div class="highlight-box glass-success" style="margin-top:12px"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M22 11.08V12a10 10 0 1 1-5.93-9.14"/><polyline points="22 4 12 14.01 9 11.01"/></svg><span><strong>优点</strong>：完全免费、操作简单、中文效果行业最佳、自带剪辑功能，一部手机/电脑就能做数字人视频。</span></div></div>
              <div class="sub-section"><h4>🎭 方案二：照片驱动数字人（免费额度）</h4>
              <p class="body-text" style="margin-bottom:8px">「即梦」是字节的 AI 创作平台，「即创」是字节面向营销/电商的一站式内容创作平台（内置数字人口播模板），两者都能做照片驱动数字人。</p>
              <div class="steps-list"><div class="step-item"><strong>Step 1</strong> — 准备一张正面照片（或 AI 生成的角色图），建议 1080p 以上、五官清晰</div><div class="step-item"><strong>Step 2</strong> — 打开即梦（jimeng.jianying.com）或即创，在「数字人 / 对口型」类功能中选择「照片驱动」</div><div class="step-item"><strong>Step 3</strong> — 上传照片，输入台词文字或上传录音（单条通常有时长限制，约 30 秒～1 分钟，免费额度每日有限，具体以平台为准）</div><div class="step-item"><strong>Step 4</strong> — AI 自动让照片开口说话，预览满意后导出数字人视频</div></div></div>
              <div class="sub-section"><h4>💻 方案三：开源本地方案（免费，需显卡）</h4>
              <div class="tool-compare"><div class="tool-item"><strong>MuseTalk</strong><span>开源，高精度口型同步，支持实时，需 6GB+ 显存</span></div><div class="tool-item"><strong>Wav2Lip</strong><span>开源经典口型同步方案，可单独使用或接入 ComfyUI 工作流</span></div><div class="tool-item"><strong>SadTalker</strong><span>开源，输入一张照片 + 一段音频即可生成口播视频，社区活跃</span></div><div class="tool-item"><strong>EchoMimic (阿里开源)</strong><span>音频驱动照片生成会说话的人像，口型与表情自然</span></div></div></div>
            </div>
            <div v-if="sec.id==='tips'">
              <div class="tip-list">
                <div class="tip-item"><span class="tip-num">1</span><div><strong>照片要正面清晰</strong> — 数字人质量取决于输入照片，建议用高清正面照，避免侧脸/遮挡</div></div>
                <div class="tip-item"><span class="tip-num">2</span><div><strong>AI 生成角色</strong> — 用即梦/Stable Diffusion 生成数字人形象，再用照片驱动，完全虚拟不出镜</div></div>
                <div class="tip-item"><span class="tip-num">3</span><div><strong>背景替换</strong> — 数字人生成后，在剪映中一键替换背景，绿幕/图片/视频都可以</div></div>
                <div class="tip-item"><span class="tip-num">4</span><div><strong>多角色对话</strong> — 生成多个数字人视频片段，剪辑成对话效果，适合剧情和访谈类内容</div></div>
                <div class="tip-item"><span class="tip-num">5</span><div><strong>直播数字人</strong> — 使用即梦/剪映的直播数字人功能，输入文字实时驱动，此类功能通常需付费，价格因平台和套餐而异（以官方为准）</div></div>
                <div class="tip-item"><span class="tip-num">6</span><div><strong>口型同步优化</strong> — 先录音再驱动，比直接文字驱动口型更自然。录音质量越好，效果越佳</div></div>
              </div>
            </div>
            <div v-if="sec.id==='faq'">
              <div v-for="faq in faqs" :key="faq.q" class="faq-item"><strong>{{ faq.q }}</strong><p>{{ faq.a }}</p></div>
            </div>
          </div>
        </div>
      </div>
      <footer class="page-footer"><p>基于社区实践与各平台文档整理 · 2026-06</p><div class="cross-links"><span>相关工具：</span><RouterLink to="/tool/ai-short-drama">AI 短剧</RouterLink><RouterLink to="/tool/suno-ai">Suno AI</RouterLink><RouterLink to="/tool/comfyui">ComfyUI</RouterLink></div></footer>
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
  { id: 'intro', icon: '👤', title: 'AI 数字人是什么', subtitle: '数字人应用场景与制作流程' },
  { id: 'tools', icon: '🛠️', title: '推荐工具', subtitle: '剪映/即梦/HeyGen/开源方案对比' },
  { id: 'workflow', icon: '📝', title: '制作工作流', subtitle: '三种方案从入门到进阶' },
  { id: 'tips', icon: '💡', title: '实用技巧', subtitle: '照片/口型/直播/多角色' },
  { id: 'faq', icon: '❓', title: '常见问题', subtitle: '免费、商用、效果等问题' },
]
const faqs = [
  { q: '❓ 做数字人视频要钱吗？', a: '剪映数字人完全免费。即梦/即创有免费额度。HeyGen/D-ID 提供试用。开源方案（MuseTalk）完全免费但需要显卡。新手强烈推荐剪映数字人。' },
  { q: '❓ 数字人能商用吗？', a: '剪映生成的数字人可商用。使用 AI 生成的非真人形象没有肖像权问题。如果使用真实人物照片需获得授权。各平台商用政策不同，建议阅读用户协议。' },
  { q: '❓ 数字人逼真吗？', a: '2026 年的数字人技术已相当成熟，正面口播场景已经很自然；但免费/照片驱动方案在复杂动作、大幅侧脸或长时间说话时仍可能露出 AI 感。HeyGen、剪映质量较高，开源方案次之。关键是输入照片质量和台词录音。' },
  { q: '❓ 需要什么设备？', a: '剪映和在线工具只需要一台普通电脑或手机。开源本地方案需要 NVIDIA 6GB+ 显存显卡。推荐先试在线工具，效果够用就不必折腾本地。' },
  { q: '❓ 数字人能直播吗？', a: '可以。即梦/剪映提供直播数字人功能（付费），输入文字实时驱动数字人说话。也有一些开源方案可以实现简单的直播数字人。' },
]
</script>
<style scoped>
/* 使用共享样式，仅保留页面特有样式 */
</style>
