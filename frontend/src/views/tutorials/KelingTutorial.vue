<template>
  <main class="tutorial-page">
    <div class="bg-grid" /><div class="bg-orbs"><div class="orb orb-1" /><div class="orb orb-2" /><div class="orb orb-3" /></div>
    <header class="tutorial-header glass">
      <RouterLink to="/" class="back-link"><svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M19 12H5M12 19l-7-7 7-7"/></svg>返回导航</RouterLink>
      <div class="header-center"><div class="header-icon">🎬</div><div class="header-info"><h1>可灵 AI 视频生成教程</h1><p>快手 AI 视频工具 — 3.0 模型 · 最长 3 分钟 · 智能分镜</p></div></div>
      <button class="theme-btn" @click="toggleTheme" :title="themeLabel"><svg v-if="themeIcon==='sun'" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="5"/><path d="M12 1v2M12 21v2M4.22 4.22l1.42 1.42M18.36 18.36l1.42 1.42M1 12h2M21 12h2M4.22 19.78l1.42-1.42M18.36 5.64l1.42-1.42"/></svg><svg v-else width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z"/></svg></button>
    </header>
    <section class="content">
      <div class="hero-section"><p class="section-label">可灵 AI 教程</p><h2 class="section-title">5 分钟用上可灵 AI</h2><p class="section-desc">注册账号 → 文生视频 / 图生视频 — 最长 3 分钟 · 1080p</p><div class="quick-stats"><div><strong>🎬</strong><span>3.0 模型</span></div><div><strong>📐</strong><span>智能分镜</span></div><div><strong>🆓</strong><span>每日免费额度</span></div></div></div>
      <div class="sections-list">
        <div v-for="sec in sections" :key="sec.id" class="section-card glass glow-card">
          <div class="section-card-header" @click="toggleSection(sec.id)"><span class="section-icon">{{ sec.icon }}</span><div class="section-title-wrap"><strong class="section-title-text">{{ sec.title }}</strong><span class="section-subtitle">{{ sec.subtitle }}</span></div><svg class="section-chevron" :class="{open:openSections.includes(sec.id)}" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M6 9l6 6 6-6"/></svg></div>
          <div class="section-card-body" v-show="openSections.includes(sec.id)">

            <!-- 1. intro -->
            <div v-if="sec.id==='intro'">
              <p class="body-text"><strong>可灵 AI</strong> 是快手自研的 AI 视频生成工具，基于自研的扩散变压器架构与 3D 时空联合注意力机制。2026 年 2 月正式上线 <strong>3.0 系列模型</strong>，支持最长 3 分钟视频生成、1080p 分辨率，覆盖文生视频、图生视频、视频编辑全流程。全球用户已突破 6000 万。</p>
              <div class="compare-table"><div class="compare-row header"><span>对比</span><span>即梦 AI</span><span>可灵 3.0</span></div><div class="compare-row"><span>最长时长</span><span>1 分钟</span><span>3 分钟</span></div><div class="compare-row"><span>分辨率</span><span>1080p</span><span>1080p / 4K</span></div><div class="compare-row"><span>智能分镜</span><span>✗</span><span>✓</span></div><div class="compare-row"><span>主体参考</span><span>基础</span><span>✓ 精准锁定</span></div><div class="compare-row"><span>价格（5秒/1080p）</span><span>30 灵感值</span><span>25 灵感值</span></div></div>
              <div class="tip-block" style="margin-top:12px;">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                <span><strong>核心优势</strong>：3 分钟长视频 · 智能分镜系统 · 主体参考防崩坏 · 3D 时空注意力 · 中文原生支持 · 每日免费额度</span>
              </div>
            </div>

            <!-- 2. plans -->
            <div v-if="sec.id==='plans'">
              <p class="body-text">可灵 AI 提供免费版和三档会员套餐。「灵感值」是可灵的点数，生成视频会消耗灵感值，每日登录可领取免费额度：</p>
              <div class="preset-table" style="margin-top:12px;">
                <div class="preset-row preset-3col header"><span>套餐</span><span>价格</span><span>每日生成</span></div>
                <div class="preset-row preset-3col"><span>免费版</span><span>¥0</span><span>66 灵感值/天</span></div>
                <div class="preset-row preset-3col"><span>黄金会员</span><span>¥19/月</span><span>约 660 灵感值/天</span></div>
                <div class="preset-row preset-3col"><span>铂金会员</span><span>¥58/月</span><span>约 2000 灵感值/天</span></div>
                <div class="preset-row preset-3col"><span>钻石会员</span><span>¥198/月</span><span>约 6000 灵感值/天</span></div>
              </div>

              <h4 class="sub-h4" style="margin-top:16px;">会员权益</h4>
              <div class="feature-list">
                <div class="feature-item"><strong>生成额度</strong> — 会员灵感值大幅提升；免费版每日 66 灵感值（约 2-3 段 5 秒视频）</div>
                <div class="feature-item"><strong>4K 超清</strong> — 会员独享 4K 分辨率渲染</div>
                <div class="feature-item"><strong>高级工具</strong> — 运动笔刷、首尾帧控制</div>
                <div class="feature-item"><strong>加速生成</strong> — 会员优先队列，5 秒视频约 1-2 分钟/段</div>
                <div class="feature-item"><strong>无水印</strong> — 会员无水印下载 + 商用授权</div>
                <div class="feature-item"><strong>Beta 功能</strong> — 优先体验 AI 视频剪辑等</div>
              </div>

              <div class="tip-block" style="margin-top:12px;">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                <span><strong>灵感值</strong>：1080p / 5 秒视频消耗 25 灵感值（3.0 较前代降价 30%）。免费版每日 66 灵感值，约可生成 2-3 段 5 秒视频。</span>
              </div>
            </div>

            <!-- 3. start -->
            <div v-if="sec.id==='start'">
              <p class="body-text">可灵 AI 支持网页版和快影 APP，注册即可使用：</p>

              <h4 class="sub-h4">网页版</h4>
              <div class="steps-list">
                <div class="step-item"><strong>Step 1</strong> — 国内用户访问 <a href="https://klingai.kuaishou.com" target="_blank" style="color:var(--accent)">klingai.kuaishou.com</a>（国际站为 klingai.com），用手机号/邮箱注册；也可直接用快影 APP</div>
                <div class="step-item"><strong>Step 2</strong> — 登录后进入主界面，选择生成模式</div>
                <div class="step-item"><strong>Step 3</strong> — 选择 <strong>Text to Video</strong>（文生视频）或 <strong>Image to Video</strong>（图生视频）</div>
                <div class="step-item"><strong>Step 4</strong> — 填写提示词，设置参数（时长、分辨率、比例）</div>
                <div class="step-item"><strong>Step 5</strong> — 点击生成，等待 1-3 分钟</div>
              </div>

              <div class="ui-mockup" style="margin-top:16px;">
                <div class="mockup-app">
                  <div class="mockup-app-toolbar">
                    <div class="mockup-app-btn">←</div>
                    <div class="mockup-app-btn">→</div>
                    <div style="flex:1"></div>
                    <div class="mockup-app-btn">🎬 可灵 AI</div>
                  </div>
                  <div class="mockup-app-content" style="display:flex;gap:12px;padding:16px;">
                    <div style="width:180px;display:flex;flex-direction:column;gap:8px;">
                      <div style="font-size:12px;font-weight:700;color:var(--text-muted);">生成模式</div>
                      <div style="background:color-mix(in srgb,var(--accent) 12%,transparent);border:1px solid var(--accent);border-radius:8px;padding:8px;font-size:12px;color:var(--accent);text-align:center;">📝 文生视频</div>
                      <div style="background:var(--glass-bg);border:1px solid var(--border);border-radius:8px;padding:8px;font-size:12px;color:var(--text-secondary);text-align:center;">🖼️ 图生视频</div>
                      <div style="font-size:12px;font-weight:700;color:var(--text-muted);margin-top:4px;">提示词</div>
                      <div style="background:var(--code-bg);border:1px solid var(--border);border-radius:8px;padding:10px;font-size:12px;color:var(--text-secondary);min-height:60px;">电影级特写，戴眼镜男孩在快餐店闭眼享受汉堡，芝士缓慢融化，暖色调</div>
                      <div style="display:flex;gap:6px;flex-wrap:wrap;">
                        <span style="font-size:11px;padding:3px 8px;border-radius:6px;background:var(--glass-bg);color:var(--text-muted);">5秒</span>
                        <span style="font-size:11px;padding:3px 8px;border-radius:6px;background:var(--glass-bg);color:var(--text-muted);">1080p</span>
                        <span style="font-size:11px;padding:3px 8px;border-radius:6px;background:var(--glass-bg);color:var(--text-muted);">16:9</span>
                      </div>
                    </div>
                    <div style="flex:1;background:#000;border-radius:10px;display:flex;align-items:center;justify-content:center;position:relative;min-height:200px;">
                      <div style="font-size:40px;">🍔</div>
                      <div style="position:absolute;bottom:8px;left:8px;font-size:11px;color:#fff;background:rgba(0,0,0,0.6);padding:2px 8px;border-radius:4px;">生成中... 45%</div>
                    </div>
                  </div>
                </div>
                <p class="mockup-caption">可灵 AI — 文生视频界面</p>
              </div>

              <h4 class="sub-h4" style="margin-top:16px;">快影 APP</h4>
              <div class="steps-list">
                <div class="step-item"><strong>Step 1</strong> — 下载快影 APP（KwaiCut）</div>
                <div class="step-item"><strong>Step 2</strong> — 进入 AI 创作模块</div>
                <div class="step-item"><strong>Step 3</strong> — 选择视频生成功能</div>
              </div>
            </div>

            <!-- 4. modes -->
            <div v-if="sec.id==='modes'">
              <p class="body-text">可灵 AI 提供多种视频生成模式：</p>

              <div class="mode-grid" style="margin-top:12px;">
                <div class="mode-card">
                  <div class="mode-badge">文生视频</div>
                  <p>输入文本描述生成视频。支持最长 3 分钟，适配短剧、宣传片、短视频。</p>
                </div>
                <div class="mode-card">
                  <div class="mode-badge">图生视频</div>
                  <p>上传图片生成动态视频。支持主体锁定与风格自定义。建议主体占比 >60%。</p>
                </div>
                <div class="mode-card">
                  <div class="mode-badge">视频续写</div>
                  <p>基于已有视频，让 AI 继续生成后续画面，分段导出并合成。</p>
                </div>
                <div class="mode-card">
                  <div class="mode-badge">AI 特效</div>
                  <p>预设特效模板（爆炸、溶解、缩放等），一键应用。</p>
                </div>
              </div>

              <h4 class="sub-h4" style="margin-top:16px;">3.0 模型核心技术</h4>
              <div class="feature-list">
                <div class="feature-item"><strong>3D 时空联合注意力</strong> — 理解时空关系，动作自然度提升 40%</div>
                <div class="feature-item"><strong>智能分镜系统</strong> — 深度解读剧本，自动调度机位景别，一键生成正反打、跨分镜转场</div>
                <div class="feature-item"><strong>图生视频 + 主体参考</strong> — 精准锚定画面元素，解决主体崩坏问题</div>
                <div class="feature-item"><strong>物理规律模拟</strong> — 光影反射、重力作用等，还原度达 92%</div>
              </div>

              <h4 class="sub-h4" style="margin-top:16px;">提示词技巧</h4>
              <div class="code-block"><code># 推荐提示词结构
主体描述 + 运动轨迹 + 环境参数

# 示例
"戴眼镜男孩在快餐店闭眼享受汉堡，芝士缓慢融化，暖色调，电影级特写"

# 进阶技巧
- 明确镜头语言：「电影级特写」「慢动作运镜」「航拍」
- 限定人物数量：单段视频人物不超过 3 个
- 避免复杂物理交互场景
- 使用 3.0 版本模型获得最佳效果</code></div>
            </div>

            <!-- 5. tips -->
            <div v-if="sec.id==='tips'">
              <p class="body-text">专业创作者的进阶技巧和常见问题处理：</p>

              <h4 class="sub-h4">图生视频专业工作流</h4>
              <div class="steps-list">
                <div class="step-item"><strong>Step 1</strong> — 上传图片确保主体占比 >60%，分辨率不低于 1024×768</div>
                <div class="step-item"><strong>Step 2</strong> — 提示词组合「主体描述 + 运动轨迹 + 环境参数」</div>
                <div class="step-item"><strong>Step 3</strong> — 勾选「画质增强」选项优化细节</div>
                <div class="step-item"><strong>Step 4</strong> — 使用运镜控制选择镜头运动（推/拉/摇/移/环绕）</div>
                <div class="step-item"><strong>Step 5</strong> — 通过视频续写功能分段导出并合成</div>
              </div>

              <h4 class="sub-h4" style="margin-top:16px;">常见问题处理</h4>
              <div class="preset-table">
                <div class="preset-row preset-2col header"><span>问题</span><span>解决方案</span></div>
                <div class="preset-row preset-2col"><span>肢体异常</span><span>添加「解剖学正确」「自然关节运动」</span></div>
                <div class="preset-row preset-2col"><span>场景撕裂</span><span>降低运动幅度参数至 0.7 以下</span></div>
                <div class="preset-row preset-2col"><span>色彩失真</span><span>提示词中明确色调（暖色调/冷色调），降低运动幅度</span></div>
                <div class="preset-row preset-2col"><span>时间线混乱</span><span>用首尾帧固定起止画面，或拆分为多段分别生成</span></div>
              </div>

              <div class="tip-block" style="margin-top:12px;">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                <span><strong>音频</strong>：当前版本暂不支持原生音频生成。可使用快影 APP 智能配乐，或第三方工具（ACE Studio）进行口型同步配音。</span>
              </div>

              <h4 class="sub-h4" style="margin-top:16px;">支持的尺寸比例</h4>
              <div class="app-grid">
                <div class="app-card"><div class="app-icon">📺</div><strong>16:9 横屏</strong></div>
                <div class="app-card"><div class="app-icon">📱</div><strong>9:16 竖屏</strong></div>
                <div class="app-card"><div class="app-icon">⬜</div><strong>1:1 方形</strong></div>
              </div>
            </div>

            <!-- 6. faq -->
            <div v-if="sec.id==='faq'">
              <div v-for="faq in faqs" :key="faq.q" class="faq-item"><strong>{{ faq.q }}</strong><p>{{ faq.a }}</p></div>
            </div>

          </div>
        </div>
      </div>
      <footer class="page-footer"><p>基于可灵 AI 官方文档整理 · 2026-06 · <a href="https://klingai.com" target="_blank" style="color:var(--accent)">官方网站</a></p><div class="cross-links"><span>相关工具：</span><RouterLink to="/tool/ai-short-drama">AI 短剧</RouterLink><RouterLink to="/tool/digital-human">数字人</RouterLink><RouterLink to="/tool/suno-ai">Suno AI</RouterLink></div></footer>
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
  { id: 'intro', icon: '🎬', title: '可灵 AI 是什么', subtitle: '快手 AI 视频 · 3.0 模型 · 最长 3 分钟' },
  { id: 'plans', icon: '💰', title: '套餐与定价', subtitle: '免费版 / 黄金 / 铂金 / 钻石' },
  { id: 'start', icon: '🚀', title: '快速开始', subtitle: '网页版 · 快影 APP · 文生视频' },
  { id: 'modes', icon: '⚡', title: '生成模式与技术', subtitle: '文生 · 图生 · 续写 · 智能分镜' },
  { id: 'tips', icon: '🎯', title: '进阶技巧', subtitle: '专业工作流 · 问题处理 · 尺寸' },
  { id: 'faq', icon: '❓', title: '常见问题', subtitle: '免费 · 时长 · 音频 · 商用' },
]
const faqs = [
  { q: '❓ 可灵 AI 免费吗？', a: '免费版每日 66 灵感值，约可生成 2-3 段 5 秒 1080p 视频。适合体验和轻度使用。会员套餐从 ¥19/月起，提升生成次数和解锁 4K。' },
  { q: '❓ 最长能生成多长的视频？', a: '3.0 模型支持最长 3 分钟视频生成（付费会员）。免费版受每日灵感值限制，适合生成 5-10 秒短片段，可用视频续写拼接更长内容。适合短剧、宣传片等。' },
  { q: '❓ 生成一段视频要多久？', a: '5 秒 1080p 视频通常 1-3 分钟生成，会员享优先队列约 1-2 分钟/段。3.0 较前代速度提升 25%，性价比提升 30%。高峰期可能需要排队。' },
  { q: '❓ 支持原生音频吗？', a: '当前版本暂不支持原生音频。可使用快影 APP 智能配乐自动匹配 BGM，或第三方工具（ACE Studio）进行口型同步配音。' },
  { q: '❓ 生成视频可以商用吗？', a: '会员享有无水印下载和商用授权。免费版生成内容带有水印。商业用途建议升级会员获取完整授权。' },
  { q: '❓ 和 Sora 比哪个好？', a: '可灵优势：中文原生支持、每日免费额度、3 分钟长视频、价格更低。Sora 优势：OpenAI 生态集成、ChatGPT 内直接使用。两者各有侧重。' },
  { q: '❓ 智能分镜是什么？', a: '3.0 核心功能：深度解读剧本意图，自动调度机位与景别，一键生成正反打对话、跨分镜转场等专业镜头，大幅降低后期修正成本。' },
  { q: '❓ 支持哪些尺寸比例？', a: '支持 16:9（横屏）、9:16（竖屏）、1:1（方形）等多种格式，适配不同平台需求。' },
]
</script>
<style scoped>
/* 使用共享样式 */
</style>
