<template>
  <main class="tutorial-page">
    <div class="bg-grid" /><div class="bg-orbs"><div class="orb orb-1" /><div class="orb orb-2" /><div class="orb orb-3" /></div>
    <header class="tutorial-header glass">
      <RouterLink to="/" class="back-link"><svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M19 12H5M12 19l-7-7 7-7"/></svg>返回导航</RouterLink>
      <div class="header-center"><div class="header-icon">🎵</div><div class="header-info"><h1>Suno AI 音乐生成教程</h1><p>零基础用 AI 创作音乐 — 免费额度，无需乐理知识</p></div></div>
      <button class="theme-btn" @click="toggleTheme" :title="themeLabel"><svg v-if="themeIcon==='sun'" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="5"/><path d="M12 1v2M12 21v2M4.22 4.22l1.42 1.42M18.36 18.36l1.42 1.42M1 12h2M21 12h2M4.22 19.78l1.42-1.42M18.36 5.64l1.42-1.42"/></svg><svg v-else width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z"/></svg></button>
    </header>
    <section class="content">
      <div class="hero-section"><p class="section-label">SUNO AI TUTORIAL</p><h2 class="section-title">AI 音乐生成完全指南</h2><p class="section-desc">用 Suno AI / Udio 创作音乐 — 免费额度充足，无需乐理，人人都是音乐人</p><div class="quick-stats"><div><strong>🆓</strong><span>每天免费</span></div><div><strong>🎤</strong><span>中文歌词</span></div><div><strong>🎸</strong><span>多种风格</span></div></div></div>
      <div class="sections-list">
        <div v-for="sec in sections" :key="sec.id" class="section-card glass glow-card">
          <div class="section-card-header" @click="toggleSection(sec.id)"><span class="section-icon">{{ sec.icon }}</span><div class="section-title-wrap"><strong class="section-title-text">{{ sec.title }}</strong><span class="section-subtitle">{{ sec.subtitle }}</span></div><svg class="section-chevron" :class="{open:openSections.includes(sec.id)}" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M6 9l6 6 6-6"/></svg></div>
          <div class="section-card-body" v-show="openSections.includes(sec.id)">
            <div v-if="sec.id==='intro'">
              <p class="body-text"><strong>Suno AI</strong> 是 2026 年最流行的 AI 音乐生成工具，输入文字描述即可生成完整歌曲（含人声、伴奏、歌词），当前主力模型为 <strong>v5</strong>。<strong>Udio</strong> 是另一个高质量选择，两者都有<strong>免费额度</strong>。</p>
              <div class="compare-table"><div class="compare-row header"><span>对比</span><span>Suno AI</span><span>Udio</span></div><div class="compare-row"><span>免费额度</span><span>每天约 50 点数（≈10 首）</span><span>按月发放点数</span></div><div class="compare-row"><span>中文支持</span><span>优秀</span><span>良好</span></div><div class="compare-row"><span>风格丰富度</span><span>极丰富</span><span>丰富</span></div><div class="compare-row"><span>音频质量</span><span>优秀</span><span>出色</span></div><div class="compare-row"><span>适合场景</span><span>短视频/BGM</span><span>高质量制作</span></div></div>
              <p class="body-text" style="margin-top:8px"><strong>推荐</strong>：新手首选 Suno，中文支持好，免费额度足够。追求音质选 Udio。</p>
            </div>
            <div v-if="sec.id==='start'">
              <div class="sub-section"><h4>📝 第一步：注册</h4><p>访问 <a href="https://suno.com" target="_blank" style="color:var(--accent)">suno.com</a>，用 Google/Apple/Discord 账号登录，注册即送免费额度。Suno 需自备合规网络环境访问，注册建议用邮箱/海外账号（国内手机号可能无法直接注册）。</p></div>
              <div class="sub-section"><h4>🎤 第二步：写歌词</h4><p>你可以让 AI 自动生成歌词，也可以自己写。推荐先用 AI（如 DeepSeek）生成歌词模板：</p>
              <div class="code-block"><code>你是一个专业作词人。请为以下主题创作歌词：

主题：{你的主题，如"夏天回忆"/"奋斗青春"}
风格：{流行/民谣/Rap/古风}
情感：{温馨/热血/伤感}
结构：主歌1 → 副歌 → 主歌2 → 副歌 → 桥段 → 副歌

要求：押韵、朗朗上口、适合中文演唱</code></div></div>
              <div class="sub-section"><h4>🎛️ 第三步：选择风格</h4><p>写风格描述词时越具体越好：</p>
              <div class="code-block"><code>风格示例：
"流行摇滚，欢快，电吉他，鼓点强劲"  
"古风，笛子，古筝，悠扬，中国风"
"Lo-fi hip hop，下雨声采样，爵士钢琴，慵懒"
"电子舞曲，合成器，重低音，适合夜店"</code></div></div>
              <div class="sub-section"><h4>✅ 第四步：生成与下载</h4><p>点击 Create，选择「Custom Mode」，粘贴歌词 + 风格描述 → 点击 Generate。等待 30-60 秒即可生成。不满意可以再次生成或修改提示词。Custom Mode 可自定义歌词/风格/结构（进阶）；默认的简单模式只需输入一句描述（新手推荐先用简单模式）。</p>
              <div class="terminal-preview" style="margin-top:12px"><div class="tp-header">Suno AI 操作界面模拟</div><div class="tp-body"><div class="tp-line"><span class="tp-prompt">1.</span> 打开 suno.com → 登录</div><div class="tp-line"><span class="tp-prompt">2.</span> 点击「Create」按钮</div><div class="tp-line"><span class="tp-prompt">3.</span> 开启「Custom Mode」开关</div><div class="tp-line dim" style="margin-top:4px">Lyrics: [粘贴你的歌词]</div><div class="tp-line dim">Style: 流行摇滚，欢快，电吉他</div><div class="tp-line dim">Title: 夏日回忆</div><div class="tp-line"><span class="tp-prompt">4.</span> 点击「Generate」</div><div class="tp-line dim" style="margin-top:4px">⏳ 生成中... (30-60秒)</div><div class="tp-line answer">✓ 生成完成！2 个版本可供下载</div></div></div>
              <div class="error-box" style="margin-top:12px"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><line x1="15" y1="9" x2="9" y2="15"/><line x1="9" y1="9" x2="15" y2="15"/></svg><span><strong>常见问题</strong>：如果生成失败或一直等待，可能是免费额度用完或网络问题。Suno 每天免费额度约 50 点数（约可生成 5 次 × 2 版本 = 10 首）。</span></div>
              <div class="solution-box"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M22 11.08V12a10 10 0 1 1-5.93-9.14"/><polyline points="22 4 12 14.01 9 11.01"/></svg><span><strong>解决方案</strong>：等待次日额度重置，或使用 Udio 作为备选。确保网络连接稳定，刷新页面重试。</span></div>
              <div class="highlight-box glass-success" style="margin-top:12px"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M22 11.08V12a10 10 0 1 1-5.93-9.14"/><polyline points="22 4 12 14.01 9 11.01"/></svg><span><strong>技巧</strong>：Suno 的「Persona」功能可以固定音乐风格，生成的多首歌风格统一，适合做专辑或系列配乐。</span></div></div>
            </div>
            <div v-if="sec.id==='advanced'">
              <div class="sub-section"><h4>📋 元标签（Meta Tags）</h4><p>在歌词中使用元标签可以精细控制音乐结构：</p>
              <div class="code-block"><code>[Intro]          前奏
[Verse 1]        主歌 1
[Chorus]         副歌
[Verse 2]        主歌 2
[Bridge]         桥段
[Outro]          尾奏
[Guitar Solo]    吉他独奏
[Build Up]       情绪铺垫
[Drop]           高潮爆发</code></div></div>
              <div class="sub-section"><h4>🎯 提取风格（Style Prompts）</h4><p>看到喜欢的歌曲？把风格描述词提取出来复用：</p>
              <div class="tool-compare"><div class="tool-item"><strong>短视频配乐</strong><span>"Upbeat pop, catchy melody, female vocal, 30 seconds intro, energetic"</span></div><div class="tool-item"><strong>背景纯音乐</strong><span>"Ambient piano, soft strings, no vocals, cinematic, emotional, slow tempo"</span></div><div class="tool-item"><strong>游戏配乐</strong><span>"Epic orchestral, choir, brass, adventure theme, fantasy"</span></div><div class="tool-item"><strong>广告音乐</strong><span>"Corporate upbeat, modern, electronic, positive, inspiring, short intro"</span></div></div></div>
              <div class="sub-section"><h4>🔄 扩展创作（Covers）</h4><p>Suno 的 Cover 功能可以把你生成的歌曲重新混音成不同风格。比如把流行歌变成爵士版、摇滚版、古风版——<strong>一次生成，多种风格</strong>。</p></div>
            </div>
            <div v-if="sec.id==='use-cases'">
              <div class="case-card glass-subtle"><h4>🎬 应用场景</h4>
                <div class="tip-list"><div class="tip-item"><span class="tip-num">1</span><div><strong>短视频 BGM</strong> — 为抖音/快手/视频号制作原创配乐，避免版权问题</div></div><div class="tip-item"><span class="tip-num">2</span><div><strong>AI 短剧配乐</strong> — 配合 AI 短剧制作，生成符合剧情的背景音乐</div></div><div class="tip-item"><span class="tip-num">3</span><div><strong>播客片头曲</strong> — 制作专属播客开场音乐，建立品牌辨识度</div></div><div class="tip-item"><span class="tip-num">4</span><div><strong>个人作品</strong> — 把心情写成歌，分享给朋友，完全原创</div></div><div class="tip-item"><span class="tip-num">5</span><div><strong>广告配乐</strong> — 低成本制作高质量广告音乐，商用需注意版权条款</div></div></div></div>
            </div>
            <div v-if="sec.id==='faq'">
              <div v-for="faq in faqs" :key="faq.q" class="faq-item"><strong>{{ faq.q }}</strong><p>{{ faq.a }}</p></div>
            </div>
          </div>
        </div>
      </div>
      <footer class="page-footer"><p>基于 Suno AI / Udio 官方文档整理 · 2026-06</p><div class="cross-links"><span>相关工具：</span><RouterLink to="/tool/ai-short-drama">AI 短剧</RouterLink><RouterLink to="/tool/cursor">Cursor</RouterLink><RouterLink to="/tool/opencode">OpenCode</RouterLink></div></footer>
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
  { id: 'intro', icon: '🎵', title: 'AI 音乐生成入门', subtitle: 'Suno vs Udio，免费额度与选择' },
  { id: 'start', icon: '🚀', title: '快速上手', subtitle: '注册 → 写歌词 → 选风格 → 生成' },
  { id: 'advanced', icon: '⚡', title: '进阶技巧', subtitle: '元标签、风格提取、Cover 混音' },
  { id: 'use-cases', icon: '🎬', title: '应用场景', subtitle: '短视频/短剧/播客/广告配乐' },
  { id: 'faq', icon: '❓', title: '常见问题', subtitle: '版权、免费额度、音质等问题' },
]
const faqs = [
  { q: '❓ Suno 免费能用多少次？', a: '免费用户每天约 50 点数（credits），每次生成消耗 10 点数并产出 2 个版本，约可生成 5 次 = 10 首。Pro 版 $10/月，约 2500 点数/月（可生成数百首）。免费额度足够日常创作和测试。' },
  { q: '❓ 生成的音乐能商用吗？', a: 'Suno Pro 版生成的内容可商用（付费会员）。免费版生成的内容需署名或不可商用，具体看平台政策。建议商用购买 Pro。' },
  { q: '❓ 支持中文歌词吗？', a: 'Suno 对中文歌词支持很好，中英文混合也 OK。Udio 的中文歌词效果略逊一筹。中文创作首选 Suno。' },
  { q: '❓ 可以生成纯音乐（没人声）吗？', a: '可以。在风格描述中加入 "instrumental, no vocals"，或者在歌词中不写歌词部分即可生成纯音乐。' },
  { q: '❓ 生成的歌曲音质怎么样？', a: 'Suno 默认音质 44.1kHz，接近 CD 品质。Udio 音质略好。两者都适合短视频和在线发布。' },
]
</script>
<style scoped>
/* 使用共享样式，仅保留页面特有样式 */
</style>
