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
              <p class="body-text"><strong>Suno AI</strong> 是 2026 年最流行的 AI 音乐生成工具，输入文字描述即可生成完整歌曲（含人声、伴奏、歌词）。<strong>Udio</strong> 是另一个高质量选择，两者都有<strong>免费额度</strong>。</p>
              <div class="compare-table"><div class="compare-row header"><span>对比</span><span>Suno AI</span><span>Udio</span></div><div class="compare-row"><span>免费额度</span><span>每天 10 次</span><span>每天 10 次</span></div><div class="compare-row"><span>中文支持</span><span>优秀</span><span>良好</span></div><div class="compare-row"><span>风格丰富度</span><span>极丰富</span><span>丰富</span></div><div class="compare-row"><span>音频质量</span><span>优秀</span><span>出色</span></div><div class="compare-row"><span>适合场景</span><span>短视频/BGM</span><span>高质量制作</span></div></div>
              <p class="body-text" style="margin-top:8px"><strong>推荐</strong>：新手首选 Suno，中文支持好，免费额度足够。追求音质选 Udio。</p>
            </div>
            <div v-if="sec.id==='start'">
              <div class="sub-section"><h4>📝 第一步：注册</h4><p>访问 <a href="https://suno.com" target="_blank" style="color:var(--accent)">suno.com</a>，用 Google/Apple/Discord 账号登录，注册即送免费额度。</p></div>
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
              <div class="sub-section"><h4>✅ 第四步：生成与下载</h4><p>点击 Create，选择「Custom Mode」，粘贴歌词 + 风格描述 → 点击 Generate。等待 30-60 秒即可生成。不满意可以再次生成或修改提示词。</p>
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
  { q: '❓ Suno 免费能用多少次？', a: '免费用户每天约 10 次生成，每次生成 2 个版本。Pro 版 $10/月 500 次。免费额度足够日常创作和测试。' },
  { q: '❓ 生成的音乐能商用吗？', a: 'Suno Pro 版生成的内容可商用（付费会员）。免费版生成的内容需署名或不可商用，具体看平台政策。建议商用购买 Pro。' },
  { q: '❓ 支持中文歌词吗？', a: 'Suno 对中文歌词支持很好，中英文混合也 OK。Udio 的中文歌词效果略逊一筹。中文创作首选 Suno。' },
  { q: '❓ 可以生成纯音乐（没人声）吗？', a: '可以。在风格描述中加入 "instrumental, no vocals"，或者在歌词中不写歌词部分即可生成纯音乐。' },
  { q: '❓ 生成的歌曲音质怎么样？', a: 'Suno 默认音质 44.1kHz，接近 CD 品质。Udio 音质略好。两者都适合短视频和在线发布。' },
]
</script>
<style scoped>
.tutorial-page{position:relative;min-height:100vh;background:var(--bg-primary);overflow-x:hidden}.bg-grid{position:fixed;inset:0;z-index:0;pointer-events:none;background-image:linear-gradient(var(--grid-color) 1px,transparent 1px),linear-gradient(90deg,var(--grid-color) 1px,transparent 1px);background-size:60px 60px}.bg-orbs{position:fixed;inset:0;z-index:0;pointer-events:none;overflow:hidden}.orb{position:absolute;border-radius:50%;filter:blur(80px);opacity:.8;animation:orbFloat 20s ease-in-out infinite}.orb-1{width:500px;height:500px;top:-10%;left:-5%;background:radial-gradient(circle,var(--orb-1) 0%,transparent 70%)}.orb-2{width:400px;height:400px;bottom:-5%;right:-5%;background:radial-gradient(circle,var(--orb-2) 0%,transparent 70%);animation-delay:-8s}.orb-3{width:350px;height:350px;top:40%;right:15%;background:radial-gradient(circle,color-mix(in srgb,var(--accent) 6%,transparent) 0%,transparent 70%);animation-delay:-14s;display:block}@keyframes orbFloat{0%,100%{transform:translate(0,0)scale(1)}25%{transform:translate(30px,-40px)scale(1.05)}50%{transform:translate(-20px,20px)scale(.95)}75%{transform:translate(40px,30px)scale(1.02)}}.glass{background:var(--glass-bg);backdrop-filter:blur(20px);-webkit-backdrop-filter:blur(20px);border:1px solid var(--glass-border)}.glass-subtle{background:color-mix(in srgb,var(--glass-bg) 50%,transparent);backdrop-filter:blur(10px);border:1px solid var(--border)}.tutorial-header{display:flex;align-items:center;gap:20px;padding:16px 24px;border-bottom:1px solid var(--border);position:sticky;top:0;z-index:100;border-radius:0}.back-link{display:flex;align-items:center;gap:6px;color:var(--text-secondary);font-weight:600;font-size:14px;transition:all .2s;white-space:nowrap;text-decoration:none}.back-link:hover{color:var(--accent);transform:translateX(-2px)}.header-center{display:flex;align-items:center;gap:14px;flex:1;justify-content:center}.header-icon{font-size:28px;animation:bounce 2s ease-in-out infinite}@keyframes bounce{0%,100%{transform:translateY(0)}50%{transform:translateY(-4px)}}.header-info{text-align:center}.header-info h1{margin:0;font-size:20px;font-weight:800;background:linear-gradient(135deg,var(--accent),#a78bfa);-webkit-background-clip:text;-webkit-text-fill-color:transparent;background-clip:text}.header-info p{margin:2px 0 0;color:var(--text-secondary);font-size:13px}.theme-btn{display:grid;place-items:center;width:40px;height:40px;border-radius:12px;border:1px solid var(--border);background:var(--glass-bg);color:var(--text-secondary);cursor:pointer;transition:all .3s;flex-shrink:0}.theme-btn:hover{border-color:var(--accent);color:var(--accent);transform:rotate(15deg)}.content{position:relative;z-index:1;max-width:1200px;margin:0 auto;padding:40px 20px 80px}.hero-section{text-align:center;margin-bottom:36px}.section-label{font-size:12px;font-weight:700;letter-spacing:3px;color:var(--text-muted);text-transform:uppercase;margin:0 0 12px}.section-title{font-size:28px;font-weight:800;color:var(--text-primary);margin:0 0 8px;letter-spacing:-.5px}.section-desc{color:var(--text-secondary);margin:0 0 24px;font-size:15px}.quick-stats{display:flex;justify-content:center;gap:32px;flex-wrap:wrap}.quick-stats div{text-align:center}.quick-stats strong{display:block;font-size:20px;font-weight:800;color:var(--text-primary)}.quick-stats span{font-size:13px;color:var(--text-muted)}.sections-list{display:grid;gap:12px}.section-card{border-radius:16px;overflow:hidden}.section-card-header{display:flex;align-items:center;gap:12px;padding:16px 20px;cursor:pointer;transition:background .2s;user-select:none}.section-card-header:hover{background:color-mix(in srgb,var(--accent) 4%,transparent)}.section-icon{font-size:20px;flex-shrink:0}.section-title-wrap{flex:1}.section-title-text{display:block;font-size:16px;color:var(--text-primary)}.section-subtitle{display:block;font-size:12px;color:var(--text-muted);margin-top:2px}.section-chevron{color:var(--text-muted);transition:transform .3s;flex-shrink:0}.section-chevron.open{transform:rotate(180deg)}.section-card-body{padding:0 20px 24px}.body-text{color:var(--text-secondary);line-height:1.8;font-size:15px;margin:0 0 12px}.body-text strong{color:var(--text-primary)}.code-block{background:var(--code-bg);border:1px solid var(--border);border-radius:12px;padding:16px 20px;overflow-x:auto;margin-bottom:8px}.code-block code{font-family:'Cascadia Code','Fira Code','Consolas',monospace;font-size:14px;color:var(--code-color);line-height:1.8;white-space:pre;background:transparent;padding:0}.compare-table{border:1px solid var(--border);border-radius:12px;overflow:hidden;margin:12px 0}.compare-row{display:grid;grid-template-columns:120px 1fr 1fr;gap:0}.compare-row span{padding:10px 14px;border-bottom:1px solid var(--border);font-size:13px;color:var(--text-secondary);border-right:1px solid var(--border)}.compare-row span:last-child{border-right:0}.compare-row.header span{font-weight:700;color:var(--text-primary);background:var(--glass-bg);font-size:12px}.compare-row:last-child span{border-bottom:0}.highlight-box{display:flex;align-items:flex-start;gap:12px;padding:16px 20px;border-radius:12px;font-size:14px;line-height:1.6;color:var(--text-primary)}.highlight-box svg{flex-shrink:0;margin-top:2px}.glass-success{background:color-mix(in srgb,#2ecc71 8%,var(--glass-bg));border:1px solid color-mix(in srgb,#2ecc71 20%,transparent)}.sub-section{margin-bottom:20px}.sub-section h4{font-size:15px;font-weight:700;color:var(--accent);margin:0 0 8px}.sub-section p{color:var(--text-secondary);font-size:14px;margin:0 0 8px;line-height:1.7}.tool-compare{display:grid;gap:8px}.tool-item{display:flex;flex-direction:column;gap:4px;padding:12px 16px;background:var(--glass-bg);border:1px solid var(--border);border-radius:10px}.tool-item strong{color:var(--text-primary);font-size:14px}.tool-item span{color:var(--text-secondary);font-size:13px;line-height:1.5}.tip-list{display:grid;gap:10px}.tip-item{display:flex;gap:12px;align-items:flex-start;padding:12px 16px;background:var(--glass-bg);border:1px solid var(--border);border-radius:10px}.tip-num{width:28px;height:28px;border-radius:8px;background:var(--accent-gradient);color:#fff;display:grid;place-items:center;font-size:14px;font-weight:700;flex-shrink:0}.tip-item div{font-size:14px;color:var(--text-secondary);line-height:1.6}.tip-item div strong{color:var(--text-primary)}.case-card{padding:24px;border-radius:16px;margin-top:16px}.case-card h4{font-size:18px;font-weight:700;color:var(--text-primary);margin:0 0 16px}.faq-item{padding:14px 16px;border:1px solid var(--border);border-radius:10px;margin-bottom:8px;background:var(--glass-bg)}.faq-item strong{color:var(--text-primary);font-size:14px}.faq-item p{color:var(--text-secondary);margin:6px 0 0;font-size:14px;line-height:1.7}.page-footer{text-align:center;padding:32px 0 0;color:var(--text-muted);font-size:13px;border-top:1px solid var(--border);margin-top:32px}.page-footer a{color:var(--accent)}.cross-links{margin-top:10px;display:flex;justify-content:center;gap:16px;flex-wrap:wrap;font-size:13px}.cross-links a{color:var(--accent);text-decoration:none}.cross-links a:hover{text-decoration:underline}@media(max-width:640px){.compare-row{grid-template-columns:80px 1fr 1fr}.compare-row span{font-size:11px;padding:8px 6px}}
</style>
