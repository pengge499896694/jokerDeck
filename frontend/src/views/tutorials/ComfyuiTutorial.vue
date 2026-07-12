<template>
  <main class="tutorial-page">
    <div class="bg-grid" /><div class="bg-orbs"><div class="orb orb-1" /><div class="orb orb-2" /><div class="orb orb-3" /></div>
    <header class="tutorial-header glass">
      <RouterLink to="/" class="back-link"><svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M19 12H5M12 19l-7-7 7-7"/></svg>返回导航</RouterLink>
      <div class="header-center"><div class="header-icon">🎨</div><div class="header-info"><h1>ComfyUI 入门教程</h1><p>节点式 AI 绘画工作流 — 免费本地运行，专业级图像生成</p></div></div>
      <button class="theme-btn" @click="toggleTheme" :title="themeLabel"><svg v-if="themeIcon==='sun'" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="5"/><path d="M12 1v2M12 21v2M4.22 4.22l1.42 1.42M18.36 18.36l1.42 1.42M1 12h2M21 12h2M4.22 19.78l1.42-1.42M18.36 5.64l1.42-1.42"/></svg><svg v-else width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z"/></svg></button>
    </header>
    <section class="content">
      <div class="hero-section"><p class="section-label">COMFYUI TUTORIAL</p><h2 class="section-title">ComfyUI 入门完全指南</h2><p class="section-desc">节点式 AI 绘画工作流 — 免费、开源、可视化，专业创作者的首选</p><div class="quick-stats"><div><strong>🆓</strong><span>免费开源</span></div><div><strong>🔗</strong><span>节点可视</span></div><div><strong>🎨</strong><span>无限扩展</span></div></div></div>
      <div class="sections-list">
        <div v-for="sec in sections" :key="sec.id" class="section-card glass glow-card">
          <div class="section-card-header" @click="toggleSection(sec.id)"><span class="section-icon">{{ sec.icon }}</span><div class="section-title-wrap"><strong class="section-title-text">{{ sec.title }}</strong><span class="section-subtitle">{{ sec.subtitle }}</span></div><svg class="section-chevron" :class="{open:openSections.includes(sec.id)}" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M6 9l6 6 6-6"/></svg></div>
          <div class="section-card-body" v-show="openSections.includes(sec.id)">
            <div v-if="sec.id==='intro'">
              <p class="body-text"><strong>ComfyUI</strong> 是一个基于节点的 AI 图像生成工具，用<strong>可视化节点连线</strong>的方式来构建 Stable Diffusion 工作流。相比 WebUI（传统的 SD 界面），ComfyUI 更<strong>灵活、高效、可控</strong>，是 2026 年专业创作者的首选。<strong>提示</strong>：它的学习曲线偏陡，零基础可以先用 WebUI 快速上手，熟悉 Stable Diffusion 概念后再来体验 ComfyUI 的灵活。</p>
              <div class="compare-table"><div class="compare-row header"><span>对比</span><span>SD WebUI</span><span>ComfyUI</span></div><div class="compare-row"><span>操作方式</span><span>表单填写</span><span>节点连线</span></div><div class="compare-row"><span>内存占用</span><span>高</span><span>低（仅加载需要）</span></div><div class="compare-row"><span>工作流复用</span><span>难</span><span>拖入图片自动加载</span></div><div class="compare-row"><span>扩展性</span><span>插件</span><span>自定义节点生态</span></div><div class="compare-row"><span>适合人群</span><span>新手</span><span>进阶/专业</span></div></div>
            </div>
            <div v-if="sec.id==='install'">
              <div class="sub-section"><h4>📥 安装 ComfyUI</h4>
              <div class="steps-list"><div class="step-item"><strong>方法一：一键包（推荐新手）</strong> — 访问 <a href="https://github.com/comfyanonymous/ComfyUI/releases" target="_blank" style="color:var(--accent)">GitHub Releases</a> 下载 Windows 一键包（约几 GB，国内下载较慢可挂代理），解压后双击 <code>run_nvidia_gpu.bat</code> 启动，已内置 Python 与 PyTorch，无需额外配置</div><div class="step-item"><strong>方法二：手动安装（进阶）</strong> — ① <code>git clone https://github.com/comfyanonymous/ComfyUI.git</code> ② 建虚拟环境 <code>python -m venv venv</code> 并激活 ③ <strong>先按 <a href="https://pytorch.org/get-started/locally/" target="_blank" style="color:var(--accent)">PyTorch 官方说明</a>安装对应 CUDA 版本的 PyTorch</strong>（requirements.txt 不会自动装好带 CUDA 的 torch，漏了这步必然报错） ④ 最后 <code>pip install -r requirements.txt</code></div><div class="step-item"><strong>启动</strong> — NVIDIA 显卡双击 <code>run_nvidia_gpu.bat</code>；无显卡在命令行运行 <code>python main.py --cpu</code>（CPU 模式，较慢，注意 <code>.py</code> 不能靠双击启动）。启动后浏览器打开 <code>http://127.0.0.1:8188</code></div></div>
              <div class="terminal-preview" style="margin-top:12px"><div class="tp-header">终端 - ComfyUI 启动验证</div><div class="tp-body"><div class="tp-line"><span class="tp-prompt">$</span> python main.py</div><div class="tp-line dim">Total VRAM 8192 MB, total RAM 32768 MB</div><div class="tp-line dim">Set vram state to: NORMAL_VRAM</div><div class="tp-line dim">Using pytorch cross attention</div><div class="tp-line answer">✓ Starting server</div><div class="tp-line answer">✓ To see the GUI go to: http://127.0.0.1:8188</div></div></div>
              <div class="error-box" style="margin-top:12px"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><line x1="15" y1="9" x2="9" y2="15"/><line x1="9" y1="9" x2="15" y2="15"/></svg><span><strong>常见问题</strong>：如果启动后浏览器无法访问 8188 端口，检查防火墙设置或尝试更换端口。NVIDIA 显卡需要安装最新驱动。</span></div>
              <div class="solution-box"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M22 11.08V12a10 10 0 1 1-5.93-9.14"/><polyline points="22 4 12 14.01 9 11.01"/></svg><span><strong>解决方案</strong>：在命令行中添加 <code>--port 8189</code> 参数更换端口，或关闭防火墙测试。确保 CUDA 驱动版本与 PyTorch 版本匹配。</span></div>
              <div class="highlight-box glass-info" style="margin-top:12px"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><path d="M12 16v-4M12 8h.01"/></svg><span><strong>配置要求</strong>：推荐 NVIDIA 显卡 6GB+ 显存。AMD/Intel 显卡也可用（需额外配置）。没有独显也能用 CPU 模式，但速度较慢。内存建议 16GB+。</span></div></div>
              <div class="sub-section"><h4>🎨 下载模型</h4><p>ComfyUI 不带模型，需要自行下载。主要渠道：<a href="https://huggingface.co" target="_blank" style="color:var(--accent)">Hugging Face</a>（官方原版模型）、<a href="https://civitai.com" target="_blank" style="color:var(--accent)">Civitai</a>（社区微调模型 / LoRA，需科学上网），国内可用 <a href="https://www.liblib.art" target="_blank" style="color:var(--accent)">LiblibAI</a>。按类型放入不同子目录：底模放 <code>ComfyUI/models/checkpoints/</code>、LoRA 放 <code>models/loras/</code>、VAE 放 <code>models/vae/</code>：</p>
              <div class="tool-compare"><div class="tool-item"><strong>SDXL</strong><span>推荐新手，质量高，对提示词理解好（约 7GB）</span></div><div class="tool-item"><strong>SD 3.5 Medium</strong><span>最新 Stable Diffusion 3.5，文本渲染能力强（约 6GB）</span></div><div class="tool-item"><strong>FLUX.1</strong><span>黑森林实验室出品，质量极强，需 12GB+ 显存（约 12GB）</span></div><div class="tool-item"><strong>RealVisXL</strong><span>写实风格微调模型，人像效果极佳</span></div></div></div>
            </div>
            <div v-if="sec.id==='basics'">
              <p class="body-text">ComfyUI 的核心概念就是<strong>节点 (Node)</strong>——每个节点是一个功能模块，用连线串联起来就是工作流。</p>
              <div class="sub-section"><h4>🔧 最简工作流（Text-to-Image）</h4>
              <div class="steps-list"><div class="step-item"><strong>Node 1: Checkpoint Loader</strong> — 加载底模</div><div class="step-item"><strong>Node 2: CLIP Text Encoder</strong> — 编码提示词（正面+负面）</div><div class="step-item"><strong>Node 3: Empty Latent Image</strong> — 设置图片尺寸</div><div class="step-item"><strong>Node 4: KSampler</strong> — 采样器，核心生成节点</div><div class="step-item"><strong>Node 5: VAE Decode</strong> — 将潜空间解码为图片</div><div class="step-item"><strong>Node 6: Save Image</strong> — 保存结果</div></div>
              <p class="body-text" style="margin-top:8px">双击空白处搜索节点名称，拖拽连线即可。新手推荐从 <strong>ComfyUI Manager</strong> 中安装后，直接拖入别人分享的工作流图片自动加载。</p>
              <div class="ui-mockup"><div class="mockup-browser"><div class="mockup-browser-bar"><div class="mockup-dots"><div class="mockup-dot red"></div><div class="mockup-dot yellow"></div><div class="mockup-dot green"></div></div><div class="mockup-url">127.0.0.1:8188</div></div><div class="mockup-content" style="background:#1a1a2e;padding:20px;min-height:240px"><div style="display:flex;gap:12px;flex-wrap:wrap"><div style="background:#2a2a4a;border:1px solid #4a4a6a;border-radius:8px;padding:10px;min-width:140px"><div style="color:#a78bfa;font-size:11px;font-weight:700;margin-bottom:6px">Load Checkpoint</div><div style="color:#888;font-size:10px">sd_xl_base_1.0.safetensors</div></div><div style="color:#4a4a6a;font-size:20px;display:flex;align-items:center">→</div><div style="background:#2a2a4a;border:1px solid #4a4a6a;border-radius:8px;padding:10px;min-width:140px"><div style="color:#10b981;font-size:11px;font-weight:700;margin-bottom:6px">CLIP Text (Positive)</div><div style="color:#888;font-size:10px">a beautiful girl...</div></div><div style="color:#4a4a6a;font-size:20px;display:flex;align-items:center">→</div><div style="background:#2a2a4a;border:1px solid #4a4a6a;border-radius:8px;padding:10px;min-width:140px"><div style="color:#f59e0b;font-size:11px;font-weight:700;margin-bottom:6px">KSampler</div><div style="color:#888;font-size:10px">steps: 20, cfg: 7.5</div></div><div style="color:#4a4a6a;font-size:20px;display:flex;align-items:center">→</div><div style="background:#2a2a4a;border:1px solid #4a4a6a;border-radius:8px;padding:10px;min-width:140px"><div style="color:#3b82f6;font-size:11px;font-weight:700;margin-bottom:6px">VAE Decode</div><div style="color:#888;font-size:10px">latent → image</div></div><div style="color:#4a4a6a;font-size:20px;display:flex;align-items:center">→</div><div style="background:#2a2a4a;border:1px solid #4a4a6a;border-radius:8px;padding:10px;min-width:140px"><div style="color:#ec4899;font-size:11px;font-weight:700;margin-bottom:6px">Save Image</div><div style="color:#888;font-size:10px">output_001.png</div></div></div></div></div></div>
              <p class="mockup-caption">ComfyUI 节点工作流界面 — 可视化连线</p></div>
              <div class="sub-section"><h4>📥 加载他人工作流</h4><p>ComfyUI 最大的优势：<strong>工作流嵌入在生成的图片中</strong>。把别人分享的图片直接拖入 ComfyUI 窗口，自动载入完整工作流——<strong>一键复现</strong>。</p></div>
            </div>
            <div v-if="sec.id==='advanced'">
              <div class="sub-section"><h4>🔄 LoRA — 角色/风格一致性</h4><p>LoRA 是小模型文件（~100MB），可以微调特定角色或风格：</p>
              <div class="code-block"><code>1. 下载 LoRA 文件放到 ComfyUI/models/loras/ 目录
2. 添加 Load LoRA 节点，连接到 Checkpoint 和 CLIP 之间
3. 设置 LoRA 权重（一般 0.6-1.0）</code></div></div>
              <div class="sub-section"><h4>🦴 ControlNet — 精准控制</h4><p>ControlNet 让 AI 按照你的<strong>姿势、深度、边缘</strong>来生成图片：</p>
              <div class="tool-compare"><div class="tool-item"><strong>Canny</strong><span>边缘检测 — 画出线稿，AI 上色填充</span></div><div class="tool-item"><strong>OpenPose</strong><span>骨骼检测 — 指定人物姿势</span></div><div class="tool-item"><strong>Depth</strong><span>深度图 — 控制画面层次和空间</span></div><div class="tool-item"><strong>IP-Adapter</strong><span>图像提示 — 参考另一张图的风格/内容</span></div></div></div>
              <div class="sub-section"><h4>🎞️ AnimateDiff — 视频生成</h4><p>安装 AnimateDiff 节点后，可以在 ComfyUI 中生成<strong>动态视频</strong>。配合 ControlNet + LoRA，实现角色一致的短片段生成——<strong>AI 短剧制作的本地利器</strong>。</p>
              <div class="highlight-box glass-success" style="margin-top:12px"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M22 11.08V12a10 10 0 1 1-5.93-9.14"/><polyline points="22 4 12 14.01 9 11.01"/></svg><span><strong>推荐安装</strong>：ComfyUI Manager（管理节点）、ComfyUI-AnimateDiff-Evolved（视频动画）、ComfyUI-VideoHelperSuite（视频帧处理 / 导出）、ComfyUI-Impact-Pack（细节修复 / 分割）</span></div></div>
            </div>
            <div v-if="sec.id==='faq'">
              <div v-for="faq in faqs" :key="faq.q" class="faq-item"><strong>{{ faq.q }}</strong><p>{{ faq.a }}</p></div>
            </div>
          </div>
        </div>
      </div>
      <footer class="page-footer"><p>基于 ComfyUI 官方文档与社区实践整理 · 2026-06</p><div class="cross-links"><span>相关工具：</span><RouterLink to="/tool/ai-short-drama">AI 短剧</RouterLink><RouterLink to="/tool/ollama">Ollama</RouterLink><RouterLink to="/tool/cursor">Cursor</RouterLink></div></footer>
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
  { id: 'intro', icon: '🎨', title: 'ComfyUI 是什么', subtitle: '节点式 AI 绘画 vs WebUI' },
  { id: 'install', icon: '📥', title: '安装与配置', subtitle: '一键包/手动安装/模型下载' },
  { id: 'basics', icon: '🔧', title: '基础工作流', subtitle: 'Text-to-Image 最简流程' },
  { id: 'advanced', icon: '⚡', title: '进阶技巧', subtitle: 'LoRA / ControlNet / AnimateDiff' },
  { id: 'faq', icon: '❓', title: '常见问题', subtitle: '配置、性能、模型问题' },
]
const faqs = [
  { q: '❓ ComfyUI 和 SD WebUI 哪个好？', a: 'ComfyUI 更灵活高效，内存占用低，工作流可复用，适合进阶用户。SD WebUI 操作简单，适合新手入门。建议新手先用 WebUI，熟悉后再转 ComfyUI。' },
  { q: '❓ 需要什么显卡？', a: '推荐 NVIDIA 6GB+ 显存。SDXL 需要 6GB，FLUX 需要 12GB+。AMD 显卡可通过 DirectML/ROCm 运行。无独显可用 CPU 模式（很慢）。' },
  { q: '❓ 如何安装自定义节点？', a: '安装 ComfyUI Manager 后，在浏览器中点 Manager → Install Custom Nodes 搜索安装。或手动 git clone 到 ComfyUI/custom_nodes/ 目录。' },
  { q: '❓ 工作流从哪里找？', a: '访问 OpenArt、Civitai、ComfyUI Workflows 等社区。下载的图片直接拖入 ComfyUI 即可加载工作流。' },
  { q: '❓ ComfyUI 可以用来做 AI 短剧吗？', a: '可以。配合 AnimateDiff + ControlNet + LoRA 可以生成角色一致的视频片段。推荐安装 ComfyUI-AnimateDiff-Evolved、ComfyUI-VideoHelperSuite 等节点；社区也有大量现成的短剧工作流，直接把示例图片拖入即可加载。' },
]
</script>
<style scoped>
/* 使用共享样式，仅保留页面特有样式 */
</style>
