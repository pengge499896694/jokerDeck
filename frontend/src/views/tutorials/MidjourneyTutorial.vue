<template>
  <main class="tutorial-page">
    <div class="bg-grid" /><div class="bg-orbs"><div class="orb orb-1" /><div class="orb orb-2" /><div class="orb orb-3" /></div>
    <header class="tutorial-header glass">
      <RouterLink to="/" class="back-link"><svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M19 12H5M12 19l-7-7 7-7"/></svg>返回导航</RouterLink>
      <div class="header-center"><div class="header-icon">🎨</div><div class="header-info"><h1>Midjourney 小白教程</h1><p>AI 绘画标杆 — V7 模型 · 审美天花板 · 风格/角色参考</p></div></div>
      <button class="theme-btn" @click="toggleTheme" :title="themeLabel"><svg v-if="themeIcon==='sun'" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="5"/><path d="M12 1v2M12 21v2M4.22 4.22l1.42 1.42M18.36 18.36l1.42 1.42M1 12h2M21 12h2M4.22 19.78l1.42-1.42M18.36 5.64l1.42-1.42"/></svg><svg v-else width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z"/></svg></button>
    </header>
    <section class="content">
      <div class="hero-section"><p class="section-label">MIDJOURNEY 教程</p><h2 class="section-title">5 分钟用上 Midjourney</h2><p class="section-desc">注册账号 → 选择套餐 → /imagine 文生图 — 审美默认值极高</p><div class="quick-stats"><div><strong>🎨</strong><span>V7 模型</span></div><div><strong>⚡</strong><span>Draft 10x 加速</span></div><div><strong>🔗</strong><span>风格/角色参考</span></div></div></div>
      <div class="sections-list">
        <div v-for="sec in sections" :key="sec.id" class="section-card glass glow-card">
          <div class="section-card-header" @click="toggleSection(sec.id)"><span class="section-icon">{{ sec.icon }}</span><div class="section-title-wrap"><strong class="section-title-text">{{ sec.title }}</strong><span class="section-subtitle">{{ sec.subtitle }}</span></div><svg class="section-chevron" :class="{open:openSections.includes(sec.id)}" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M6 9l6 6 6-6"/></svg></div>
          <div class="section-card-body" v-show="openSections.includes(sec.id)">

            <!-- 1. intro -->
            <div v-if="sec.id==='intro'">
              <p class="body-text"><strong>Midjourney</strong> 是美国独立研究实验室 Midjourney Inc 开发的 AI 绘画工具，2022 年 7 月上线，以业界顶级的出图质量、丰富的艺术风格和强大的参考参数闻名。截至 2026 年已迭代到 <strong>V7</strong> 版本，V8 alpha 也已发布。</p>
              <div class="compare-table"><div class="compare-row header"><span>对比</span><span>DALL-E 3</span><span>Midjourney V7</span></div><div class="compare-row"><span>艺术质量</span><span>4/5</span><span>5/5（最佳）</span></div><div class="compare-row"><span>提示词遵循</span><span>5/5（最佳）</span><span>4/5</span></div><div class="compare-row"><span>图片文字</span><span>5/5（最佳）</span><span>3/5</span></div><div class="compare-row"><span>风格参考</span><span>无</span><span>--sref / --cref</span></div><div class="compare-row"><span>视频生成</span><span>无</span><span>5-21 秒</span></div><div class="compare-row"><span>免费版</span><span>有限（ChatGPT 内）</span><span>无</span></div></div>
              <div class="tip-block" style="margin-top:12px;">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                <span><strong>核心优势</strong>：审美默认值极高 · V7 架构全新 · Omni Reference 多元素参考 · Draft Mode 10x 加速 · 21M+ 社区</span>
              </div>
            </div>

            <!-- 2. plans -->
            <div v-if="sec.id==='plans'">
              <p class="body-text">Midjourney 自 2023 年取消免费试用后，所有用户都需订阅付费。年付有 20% 折扣：</p>
              <div class="preset-table" style="margin-top:12px;">
                <div class="preset-row preset-4col header"><span>套餐</span><span>月付</span><span>年付（8折）</span><span>Fast GPU</span></div>
                <div class="preset-row preset-4col"><span>Basic</span><span>$10/月</span><span>$8/月</span><span>3.3 小时</span></div>
                <div class="preset-row preset-4col"><span>Standard</span><span>$30/月</span><span>$24/月</span><span>15 小时</span></div>
                <div class="preset-row preset-4col"><span>Pro</span><span>$60/月</span><span>$48/月</span><span>30 小时</span></div>
                <div class="preset-row preset-4col"><span>Mega</span><span>$120/月</span><span>$96/月</span><span>60 小时</span></div>
              </div>

              <h4 class="sub-h4" style="margin-top:16px;">套餐功能对比</h4>
              <div class="preset-table">
                <div class="preset-row preset-3col header"><span>功能</span><span>Basic</span><span>Standard+</span></div>
                <div class="preset-row preset-3col"><span>Relax 慢速无限</span><span>✗</span><span>✓</span></div>
                <div class="preset-row preset-3col"><span>Stealth 隐身模式</span><span>✗</span><span>Pro+ 专属</span></div>
                <div class="preset-row preset-3col"><span>视频生成</span><span>SD</span><span>SD + HD</span></div>
                <div class="preset-row preset-3col"><span>并发任务</span><span>3 Fast</span><span>3-12 Fast</span></div>
                <div class="preset-row preset-3col"><span>额外 GPU</span><span>$4/小时</span><span>$4/小时</span></div>
              </div>

              <div class="tip-block" style="margin-top:12px;">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                <span><strong>推荐</strong>：Standard（$30/月）性价比最高 — 15 小时 Fast + 无限 Relax。Pro（$60/月）增加 Stealth 隐身模式，适合商业用途。</span>
              </div>
            </div>

            <!-- 3. start -->
            <div v-if="sec.id==='start'">
              <p class="body-text">Midjourney 支持网页版、Discord 和 iOS 三种入口，账号三端同步：</p>

              <h4 class="sub-h4">网页版（推荐新手）</h4>
              <div class="steps-list">
                <div class="step-item"><strong>Step 1</strong> — 访问 <a href="https://www.midjourney.com" target="_blank" style="color:var(--accent)">midjourney.com</a>，注册账号</div>
                <div class="step-item"><strong>Step 2</strong> — 选择订阅套餐并付款（最低 $10/月 Basic，需绑定信用卡，无免费试用）</div>
                <div class="step-item"><strong>Step 3</strong> — 进入 <strong>Create</strong> 面板，左侧填写提示词</div>
                <div class="step-item"><strong>Step 4</strong> — 右侧实时查看生成的 4 张候选图</div>
                <div class="step-item"><strong>Step 5</strong> — 选择 Upscale（放大，把选中的图放大出高清版本）或 Variation（变体，基于选中图生成相似的变体）</div>
              </div>

              <h4 class="sub-h4" style="margin-top:14px;">Discord 版（老玩法）</h4>
              <p class="body-text" style="margin-top:8px;">Midjourney 已全面转向网页版，以下 Discord newbies 频道流程属老玩法，对新注册用户不一定可用，建议直接用网页版（<a href="https://www.midjourney.com" target="_blank" style="color:var(--accent)">midjourney.com</a>）操作。</p>
              <div class="steps-list">
                <div class="step-item"><strong>Step 1</strong> — 加入 Midjourney 官方 Discord 服务器</div>
                <div class="step-item"><strong>Step 2</strong> — 在 newbies 频道发送 <code>/imagine prompt: 你的提示词</code></div>
                <div class="step-item"><strong>Step 3</strong> — 机器人返回 4 张候选图，点击 U1-U4 放大或 V1-V4 变体</div>
              </div>

              <div class="ui-mockup" style="margin-top:16px;">
                <div class="mockup-app">
                  <div class="mockup-app-toolbar">
                    <div class="mockup-app-btn">←</div>
                    <div class="mockup-app-btn">→</div>
                    <div style="flex:1"></div>
                    <div class="mockup-app-btn">🎨 Midjourney Create</div>
                  </div>
                  <div class="mockup-app-content" style="display:flex;gap:12px;padding:16px;">
                    <div style="width:200px;display:flex;flex-direction:column;gap:8px;">
                      <div style="font-size:12px;font-weight:700;color:var(--text-muted);">提示词</div>
                      <div style="background:var(--code-bg);border:1px solid var(--border);border-radius:8px;padding:10px;font-size:12px;color:var(--text-secondary);min-height:80px;">a cyberpunk city at night, neon lights, rain, cinematic --ar 16:9 --v 7 --stylize 250</div>
                      <div style="display:flex;gap:6px;">
                        <span style="font-size:11px;padding:3px 8px;border-radius:6px;background:color-mix(in srgb,var(--accent) 12%,transparent);color:var(--accent);">V7</span>
                        <span style="font-size:11px;padding:3px 8px;border-radius:6px;background:var(--glass-bg);color:var(--text-muted);">16:9</span>
                        <span style="font-size:11px;padding:3px 8px;border-radius:6px;background:var(--glass-bg);color:var(--text-muted);">s250</span>
                      </div>
                    </div>
                    <div style="flex:1;display:grid;grid-template-columns:1fr 1fr;gap:8px;">
                      <div style="aspect-ratio:1;background:linear-gradient(135deg,#1a1a2e,#16213e);border-radius:8px;display:flex;align-items:center;justify-content:center;font-size:24px;">🌃</div>
                      <div style="aspect-ratio:1;background:linear-gradient(135deg,#0f3460,#533483);border-radius:8px;display:flex;align-items:center;justify-content:center;font-size:24px;">🌆</div>
                      <div style="aspect-ratio:1;background:linear-gradient(135deg,#533483,#e94560);border-radius:8px;display:flex;align-items:center;justify-content:center;font-size:24px;">🌃</div>
                      <div style="aspect-ratio:1;background:linear-gradient(135deg,#16213e,#e94560);border-radius:8px;display:flex;align-items:center;justify-content:center;font-size:24px;">🌆</div>
                    </div>
                  </div>
                </div>
                <p class="mockup-caption">Midjourney 网页版 — Create 面板</p>
              </div>
            </div>

            <!-- 4. params -->
            <div v-if="sec.id==='params'">
              <p class="body-text">Midjourney 的参数系统是控制出图效果的关键：</p>

              <h4 class="sub-h4">基础参数</h4>
              <div class="preset-table">
                <div class="preset-row preset-2col header"><span>参数</span><span>说明</span></div>
                <div class="preset-row preset-2col"><span>--ar 16:9</span><span>宽高比（1:1 / 16:9 / 9:16 / 4:3 等）</span></div>
                <div class="preset-row preset-2col"><span>--v 7</span><span>使用 V7 模型（默认）</span></div>
                <div class="preset-row preset-2col"><span>--stylize 250</span><span>风格化程度（0-1000，默认 100）</span></div>
                <div class="preset-row preset-2col"><span>--chaos 50</span><span>随机性（0-100，越高越多样）</span></div>
                <div class="preset-row preset-2col"><span>--quality 1</span><span>质量（0.25 / 0.5 / 1，越高越精细）</span></div>
                <div class="preset-row preset-2col"><span>--style raw</span><span>减少 Midjourney 默认审美，更遵循提示词</span></div>
              </div>

              <h4 class="sub-h4" style="margin-top:16px;">参考参数（核心功能）</h4>
              <div class="mode-grid">
                <div class="mode-card">
                  <div class="mode-badge">--sref（风格参考）</div>
                  <p>上传参考图，把色彩、笔触、构图氛围迁移到你的提示词。0-1000 控制 fidelity。</p>
                </div>
                <div class="mode-card">
                  <div class="mode-badge">--cref（角色参考）</div>
                  <p>用参考图锁定主角面部、发型、服装，让同一角色在不同场景保持一致。适合绘本、漫画。</p>
                </div>
                <div class="mode-card">
                  <div class="mode-badge">Omni Reference</div>
                  <p>V7 新功能，同时设置角色、风格、场景参考，实现复杂多元素组合。</p>
                </div>
                <div class="mode-card">
                  <div class="mode-badge">--p（个性化 Personalization）</div>
                  <p>启用个性化：基于你的偏好/排名或指定的 Moodboard 情绪板来影响出图。Moodboard（情绪板）只是个性化的来源之一 — 可把多张参考图打包成命名情绪板复用。</p>
                </div>
              </div>

              <h4 class="sub-h4" style="margin-top:16px;">提示词示例</h4>
              <div class="code-block"><code>/imagine prompt: a cyberpunk samurai standing in neon-lit Tokyo street,
rain falling, cinematic lighting, ultra detailed, 
--ar 16:9 --v 7 --stylize 300 --chaos 20</code></div>

              <div class="tip-block" style="margin-top:12px;">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                <span><strong>提示</strong>：Midjourney 审美默认值高，简短提示词也能出好图。加 <code>--style raw</code> 可减少默认审美，更遵循你的描述。</span>
              </div>
            </div>

            <!-- 5. v7 -->
            <div v-if="sec.id==='v7'">
              <p class="body-text"><strong>Midjourney V7</strong> 于 2025 年 4 月发布，6 月成为默认模型，是全新架构而非迭代更新：</p>

              <div class="feature-list">
                <div class="feature-item"><strong>Draft Mode</strong> — 10 倍速度生成，GPU 消耗减半，适合快速迭代提示词</div>
                <div class="feature-item"><strong>Personalization</strong> — 评分约 200 张图后解锁个人审美档案，影响后续所有生成</div>
                <div class="feature-item"><strong>Omni Reference</strong> — 同时设置角色、风格、场景参考，复杂多元素组合</div>
                <div class="feature-item"><strong>Improved Anatomy</strong> — 手部和身体结构显著改善</div>
                <div class="feature-item"><strong>Enhanced Prompts</strong> — 复杂多元素提示词理解更准确</div>
                <div class="feature-item"><strong>Video Generation</strong> — 5-21 秒文生视频和图生视频</div>
              </div>

              <h4 class="sub-h4" style="margin-top:16px;">V8 Alpha（2026 年 3 月）</h4>
              <div class="feature-list">
                <div class="feature-item"><strong>5x 更快</strong> — 30-60 秒的图现在 10 秒内完成</div>
                <div class="feature-item"><strong>--hd 参数</strong> — 原生 2K 分辨率，无需放大</div>
                <div class="feature-item"><strong>文字渲染</strong> — 引号内文字可生成可读的标牌、标签</div>
              </div>

              <div class="ui-mockup" style="margin-top:16px;">
                <div class="mockup-app">
                  <div class="mockup-app-toolbar">
                    <div class="mockup-app-btn">←</div>
                    <div class="mockup-app-btn">→</div>
                    <div style="flex:1"></div>
                    <div class="mockup-app-btn">🎨 V7 vs V8 Alpha</div>
                  </div>
                  <div class="mockup-app-content" style="display:grid;grid-template-columns:1fr 1fr;gap:12px;padding:16px;">
                    <div style="text-align:center;">
                      <div style="aspect-ratio:1;background:linear-gradient(135deg,#1a1a2e,#e94560);border-radius:10px;display:flex;align-items:center;justify-content:center;font-size:32px;margin-bottom:8px;">🖼️</div>
                      <div style="font-size:12px;font-weight:700;color:var(--accent);">V7（默认）</div>
                      <div style="font-size:11px;color:var(--text-muted);">~40 秒 · 1024px</div>
                    </div>
                    <div style="text-align:center;">
                      <div style="aspect-ratio:1;background:linear-gradient(135deg,#0f3460,#e94560);border-radius:10px;display:flex;align-items:center;justify-content:center;font-size:32px;margin-bottom:8px;">✨</div>
                      <div style="font-size:12px;font-weight:700;color:var(--accent);">V8 Alpha</div>
                      <div style="font-size:11px;color:var(--text-muted);">~8 秒 · 2K 原生</div>
                    </div>
                  </div>
                </div>
                <p class="mockup-caption">V7 vs V8 Alpha — 速度与质量对比</p>
              </div>
            </div>

            <!-- 6. faq -->
            <div v-if="sec.id==='faq'">
              <div v-for="faq in faqs" :key="faq.q" class="faq-item"><strong>{{ faq.q }}</strong><p>{{ faq.a }}</p></div>
            </div>

          </div>
        </div>
      </div>
      <footer class="page-footer"><p>基于 Midjourney 官方文档整理 · 2026-06 · <a href="https://docs.midjourney.com/hc/en-us" target="_blank" style="color:var(--accent)">官方文档</a></p><div class="cross-links"><span>相关工具：</span><RouterLink to="/tool/comfyui">ComfyUI</RouterLink><RouterLink to="/tool/ai-short-drama">AI 短剧</RouterLink><RouterLink to="/tool/digital-human">数字人</RouterLink></div></footer>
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
  { id: 'intro', icon: '🎨', title: 'Midjourney 是什么', subtitle: 'AI 绘画标杆 · 审美天花板 · V7 模型' },
  { id: 'plans', icon: '💰', title: '套餐与定价', subtitle: 'Basic / Standard / Pro / Mega · 年付 8 折' },
  { id: 'start', icon: '🚀', title: '快速开始', subtitle: '网页版 · Discord · iOS' },
  { id: 'params', icon: '⚙️', title: '参数详解', subtitle: '--ar / --sref / --cref / Omni Reference' },
  { id: 'v7', icon: '✨', title: 'V7 与 V8 新功能', subtitle: 'Draft Mode · Personalization · Omni Ref' },
  { id: 'faq', icon: '❓', title: '常见问题', subtitle: '价格 · 免费 · 商用 · 模型' },
]
const faqs = [
  { q: '❓ Midjourney 有免费版吗？', a: '没有。Midjourney 自 2023 年取消免费试用后，所有用户都需订阅。最低 Basic $10/月（年付 $8/月），约 200 张 Fast 出图。' },
  { q: '❓ 哪个套餐性价比最高？', a: 'Standard（$30/月）是大多数创作者的推荐选择 — 15 小时 Fast + 无限 Relax 慢速。Relax 虽慢（30 秒-2 分钟），但量管够。' },
  { q: '❓ 图片可以商用吗？', a: '可以。所有套餐都包含 General Commercial Terms 商用授权。但年营收超 $1,000,000 的公司必须购买 Pro 或 Mega 套餐。' },
  { q: '❓ --sref 和 --cref 有什么区别？', a: '--sref（风格参考）迁移参考图的色彩、笔触、构图氛围。--cref（角色参考）锁定主角面部、发型、服装，让同一角色在不同场景保持一致。' },
  { q: '❓ V7 和 V6 比有什么提升？', a: 'V7 是全新架构：皮肤纹理、织物细节、阴影渲染显著改善，手部和身体结构更准确，复杂多元素提示词理解更准确，还新增 Draft Mode 和 Personalization。' },
  { q: '❓ Draft Mode 是什么？', a: 'Draft Mode 以 10 倍速度生成图片，GPU 消耗减半。适合快速迭代提示词，确定构图后再用正常模式出高质量图。' },
  { q: '❓ 支持视频生成吗？', a: '支持。V7 可生成 5-21 秒的文生视频和图生视频。Basic 套餐仅 SD 分辨率，Standard 及以上支持 SD + HD。' },
  { q: '❓ 网页版和 Discord 版有什么区别？', a: '功能基本一致，账号三端同步（网页/Discord/iOS）。网页版更适合新手，界面直观。Discord 版社区互动最活跃，功能最完整。' },
]
</script>
<style scoped>
/* 使用共享样式 */
</style>
