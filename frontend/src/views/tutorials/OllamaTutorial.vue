<template>
  <main class="tutorial-page">
    <div class="bg-grid" /><div class="bg-orbs"><div class="orb orb-1" /><div class="orb orb-2" /><div class="orb orb-3" /></div>
    <header class="tutorial-header glass">
      <RouterLink to="/" class="back-link"><svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M19 12H5M12 19l-7-7 7-7"/></svg>返回导航</RouterLink>
      <div class="header-center"><div class="header-icon">🦙</div><div class="header-info"><h1>Ollama 本地大模型教程</h1><p>免费在电脑上运行 AI，数据不出本机，无需联网</p></div></div>
      <button class="theme-btn" @click="toggleTheme" :title="themeLabel"><svg v-if="themeIcon==='sun'" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="5"/><path d="M12 1v2M12 21v2M4.22 4.22l1.42 1.42M18.36 18.36l1.42 1.42M1 12h2M21 12h2M4.22 19.78l1.42-1.42M18.36 5.64l1.42-1.42"/></svg><svg v-else width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z"/></svg></button>
    </header>
    <section class="content">
      <div class="hero-section"><p class="section-label">OLLAMA 小白教程</p><h2 class="section-title">5 分钟在电脑上跑起本地 AI</h2><p class="section-desc">不用编程、不用显卡、不用联网 — 下载安装就能对话</p><div class="quick-stats"><div><strong>🆓</strong><span>完全免费</span></div><div><strong>🔒</strong><span>隐私安全</span></div><div><strong>⚡</strong><span>5 分钟上手</span></div></div></div>

      <div class="steps-flow">
        <div class="step-block glass">
          <div class="step-num-circle">1</div>
          <div class="step-content"><h3>下载 Ollama</h3><p>打开官网 <a href="https://ollama.com/download" target="_blank" style="color:var(--accent)">ollama.com/download</a>，点击你对应的系统版本：</p>
          <div class="dl-grid"><a href="https://ollama.com/download/windows" target="_blank" class="dl-btn"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M14 2H6a2 2 0 0 0-2 2v16a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2V8z"/><polyline points="14 2 14 8 20 8"/><line x1="16" y1="13" x2="8" y2="13"/><line x1="16" y1="17" x2="8" y2="17"/></svg>下载 Windows 版</a><a href="https://ollama.com/download/mac" target="_blank" class="dl-btn"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 20.94c1.5 0 2.75 1.06 4 1.06 3 0 6-8 6-12.22A4.91 4.91 0 0 0 17 5c-2.22 0-4 1.44-5 2-1-.56-2.78-2-5-2a4.9 4.9 0 0 0-5 4.78C2 14 5 22 8 22c1.25 0 2.5-1.06 4-1.06z"/></svg>下载 macOS 版</a></div></div></div>
        <div class="step-block glass">
          <div class="step-num-circle">2</div>
          <div class="step-content"><h3>安装 Ollama</h3>
          <div class="os-tabs"><div class="os-tab" :class="{active:activeOs==='win'}" @click="activeOs='win'">Windows</div><div class="os-tab" :class="{active:activeOs==='mac'}" @click="activeOs='mac'">macOS</div></div>
          <div v-if="activeOs==='win'" class="os-content"><div class="steps-list"><div class="step-item"><strong>①</strong> 双击下载的 <code>OllamaSetup.exe</code></div><div class="step-item"><strong>②</strong> 一路点「下一步」安装完成</div><div class="step-item"><strong>③</strong> 安装完后，Ollama 会自动在后台运行（看任务栏右下角有小羊驼图标 🦙）</div></div></div>
          <div v-if="activeOs==='mac'" class="os-content"><div class="steps-list"><div class="step-item"><strong>①</strong> 打开下载的 <code>Ollama-darwin.zip</code></div><div class="step-item"><strong>②</strong> 把 Ollama.app 拖到「应用程序」文件夹</div><div class="step-item"><strong>③</strong> 首次打开会提示「无法验证开发者」，去「系统设置 → 隐私与安全性」中点击「仍要打开」</div></div></div></div></div>
        <div class="step-block glass">
          <div class="step-num-circle">3</div>
          <div class="step-content"><h3>打开终端并运行 AI</h3><p>按下面的方法打开终端（命令行），然后输入命令即可开始对话：</p>
          <div class="os-tabs"><div class="os-tab" :class="{active:activeTerm==='win'}" @click="activeTerm='win'">Windows</div><div class="os-tab" :class="{active:activeTerm==='mac'}" @click="activeTerm='mac'">macOS</div></div>
          <div v-if="activeTerm==='win'" class="os-content"><div class="steps-list"><div class="step-item"><strong>按</strong> <kbd>Win</kbd> + <kbd>R</kbd> → 输入 <code>cmd</code> → 回车</div></div></div>
          <div v-if="activeTerm==='mac'" class="os-content"><div class="steps-list"><div class="step-item"><strong>按</strong> <kbd>Cmd</kbd> + <kbd>空格</kbd> → 搜索「终端」→ 回车打开</div></div></div>
          <div class="code-block" style="margin-top:12px"><code># 复制这行粘贴到终端，按回车（首次会自动下载模型，约 4GB）
ollama run deepseek-r1:7b</code></div>
          <p class="body-text" style="margin-top:8px">等待下载完成后，你就可以直接和 AI 对话了！输入你的问题，按回车就能得到回答。</p>
          <div class="terminal-preview"><div class="tp-header">终端</div><div class="tp-body"><div class="tp-line"><span class="tp-prompt">C:\Users\You&gt;</span> ollama run deepseek-r1:7b</div><div class="tp-line dim">pulling manifest ...</div><div class="tp-line dim">downloading 4.7GB ...</div><div class="tp-line" style="margin-top:4px"><span class="tp-prompt">&gt;&gt;&gt;</span> 你好，请介绍一下你自己</div><div class="tp-line answer">你好！我是 DeepSeek，一个 AI 助手。我可以帮你回答问题、写代码、翻译、创作等。有什么我可以帮你的吗？</div></div></div></div></div>
        <div class="step-block glass">
          <div class="step-num-circle">4</div>
          <div class="step-content"><h3>开始使用吧</h3><p>现在你可以在终端和 AI 聊天了！试试这些问题：</p>
          <div class="prompt-chips"><span class="chip" @click="showDemo='write'">✍️ 帮我写一篇文章</span><span class="chip" @click="showDemo='code'">💻 写段代码</span><span class="chip" @click="showDemo='trans'">🌍 翻译一段话</span></div>
          <div v-if="showDemo==='write'" class="demo-card"><div class="demo-label">在终端输入：</div><div class="code-block"><code>帮我写一篇 200 字的自我介绍，我是一个前端开发者</code></div></div>
          <div v-if="showDemo==='code'" class="demo-card"><div class="demo-label">在终端输入：</div><div class="code-block"><code>用 Python 写一个猜数字游戏，数字范围1-100</code></div></div>
          <div v-if="showDemo==='trans'" class="demo-card"><div class="demo-label">在终端输入：</div><div class="code-block"><code>把这段话翻译成英文：今天天气真好，适合出去散步</code></div></div>
        </div></div>
      </div>

      <div class="section-card glass" style="margin-top:20px">
        <div class="section-card-header" @click="openFaq=!openFaq"><span class="section-icon">❓</span><div class="section-title-wrap"><strong class="section-title-text">小白常见问题</strong><span class="section-subtitle">第一次用可能会遇到的问题</span></div><svg class="section-chevron" :class="{open:openFaq}" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M6 9l6 6 6-6"/></svg></div>
        <div class="section-card-body" v-show="openFaq">
          <div v-for="faq in faqs" :key="faq.q" class="faq-item"><strong>{{ faq.q }}</strong><p>{{ faq.a }}</p></div>
        </div>
      </div>

      <footer class="page-footer"><p>Ollama 小白教程 · 2026-06</p><div class="cross-links"><span>相关工具：</span><RouterLink to="/tool/cursor">Cursor</RouterLink><RouterLink to="/tool/dify">Dify</RouterLink><RouterLink to="/tool/ai-search">AI 搜索</RouterLink></div></footer>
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
useScrollReveal('.step-block, .section-card, .code-block')
const toggleTheme = theme.toggle
const themeIcon = computed(() => theme.current.value === 'dark' ? 'sun' : 'moon')
const themeLabel = computed(() => theme.current.value === 'dark' ? '切换日间模式' : '切换暗黑模式')
const activeOs = ref('win')
const activeTerm = ref('win')
const showDemo = ref('write')
const openFaq = ref(true)
const faqs = [
  { q: '❓ 我没有显卡能跑吗？', a: '可以！Ollama 用 CPU 也能跑，速度慢一点但完全能用。7B 模型在普通电脑上大约 2-5 秒生成一句话。内存建议 8GB 以上。' },
  { q: '❓ 下载速度很慢怎么办？', a: '模型文件约 4-5GB，第一次下载需要一些时间。建议用有线网络，或者晚上下载。如果多次失败，可以试试用手机热点。' },
  { q: '❓ 如何退出对话？', a: '在终端中输入 <code>/bye</code> 然后按回车，即可退出。下次再想用的时候，重新运行 <code>ollama run deepseek-r1:7b</code> 即可。' },
  { q: '❓ 这个和 ChatGPT 有什么区别？', a: 'ChatGPT 需要联网付费使用。Ollama 是免费的，在你自己电脑上运行，数据不会上传，断网也能用。能力方面日常对话、写作、编程完全够用。' },
  { q: '❓ 如何让它写中文更好？', a: '推荐使用 <code>ollama run qwen2.5:7b</code>（阿里千问），中文能力是目前开源模型里最好的之一。' },
  { q: '❓ 装完 Ollama 还能做什么？', a: '可以配合 Cursor 编辑器（在设置中选择 Ollama）、Dify 平台、或者安装 Open WebUI 获得类似 ChatGPT 的网页界面。' },
]
</script>

<style scoped>
.tutorial-page{position:relative;min-height:100vh;background:var(--bg-primary);overflow-x:hidden}.bg-grid{position:fixed;inset:0;z-index:0;pointer-events:none;background-image:linear-gradient(var(--grid-color) 1px,transparent 1px),linear-gradient(90deg,var(--grid-color) 1px,transparent 1px);background-size:60px 60px}.bg-orbs{position:fixed;inset:0;z-index:0;pointer-events:none;overflow:hidden}.orb{position:absolute;border-radius:50%;filter:blur(80px);opacity:.8;animation:orbFloat 20s ease-in-out infinite}.orb-1{width:500px;height:500px;top:-10%;left:-5%;background:radial-gradient(circle,var(--orb-1) 0%,transparent 70%)}.orb-2{width:400px;height:400px;bottom:-5%;right:-5%;background:radial-gradient(circle,var(--orb-2) 0%,transparent 70%);animation-delay:-8s}.orb-3{width:350px;height:350px;top:40%;right:15%;background:radial-gradient(circle,color-mix(in srgb,var(--accent) 6%,transparent) 0%,transparent 70%);animation-delay:-14s;display:block}.glass{background:var(--glass-bg);backdrop-filter:blur(20px);-webkit-backdrop-filter:blur(20px);border:1px solid var(--glass-border)}code{padding:3px 8px;background:var(--accent-light);color:var(--accent);border-radius:6px;font-size:13px;font-family:'Cascadia Code','Fira Code','Consolas',monospace;font-weight:600}.code-block{background:var(--code-bg);border:1px solid var(--border);border-radius:12px;padding:16px 20px;overflow-x:auto;margin-bottom:8px}.code-block code{font-family:'Cascadia Code','Fira Code','Consolas',monospace;font-size:14px;color:var(--code-color);line-height:1.8;white-space:pre;background:transparent;padding:0}.tutorial-header{display:flex;align-items:center;gap:20px;padding:16px 24px;border-bottom:1px solid var(--border);position:sticky;top:0;z-index:100;border-radius:0}.back-link{display:flex;align-items:center;gap:6px;color:var(--text-secondary);font-weight:600;font-size:14px;transition:all .2s;white-space:nowrap;text-decoration:none}.back-link:hover{color:var(--accent);transform:translateX(-2px)}.header-center{display:flex;align-items:center;gap:14px;flex:1;justify-content:center}.header-icon{font-size:28px}.header-info{text-align:center}.header-info h1{margin:0;font-size:20px;font-weight:800;background:linear-gradient(135deg,var(--accent),#a78bfa);-webkit-background-clip:text;-webkit-text-fill-color:transparent;background-clip:text}.header-info p{margin:2px 0 0;color:var(--text-secondary);font-size:13px}.theme-btn{display:grid;place-items:center;width:40px;height:40px;border-radius:12px;border:1px solid var(--border);background:var(--glass-bg);color:var(--text-secondary);cursor:pointer;transition:all .3s;flex-shrink:0}.theme-btn:hover{border-color:var(--accent);color:var(--accent)}.content{position:relative;z-index:1;max-width:800px;margin:0 auto;padding:40px 20px 80px}.hero-section{text-align:center;margin-bottom:32px}.section-label{font-size:12px;font-weight:700;letter-spacing:3px;color:var(--text-muted);text-transform:uppercase;margin:0 0 12px}.section-title{font-size:26px;font-weight:800;color:var(--text-primary);margin:0 0 8px}.section-desc{color:var(--text-secondary);margin:0 0 24px;font-size:15px}.quick-stats{display:flex;justify-content:center;gap:32px;flex-wrap:wrap}.quick-stats div{text-align:center}.quick-stats strong{display:block;font-size:20px;font-weight:800;color:var(--text-primary)}.quick-stats span{font-size:13px;color:var(--text-muted)}.steps-flow{display:grid;gap:16px}.step-block{display:flex;gap:16px;padding:20px;border-radius:16px;align-items:flex-start}.step-num-circle{width:40px;height:40px;border-radius:50%;background:var(--accent-gradient);color:#fff;display:grid;place-items:center;font-size:18px;font-weight:800;flex-shrink:0}.step-content{flex:1}.step-content h3{font-size:17px;font-weight:700;color:var(--text-primary);margin:0 0 6px}.step-content>p{font-size:14px;color:var(--text-secondary);margin:0 0 12px;line-height:1.7}.dl-grid{display:flex;gap:12px;flex-wrap:wrap;margin-top:8px}.dl-btn{display:flex;align-items:center;gap:8px;padding:10px 18px;border-radius:10px;background:var(--glass-bg);border:1px solid var(--border);color:var(--text-primary);font-size:14px;font-weight:600;text-decoration:none;transition:all .2s}.dl-btn:hover{border-color:var(--accent);color:var(--accent);transform:translateY(-1px)}.os-tabs{display:flex;gap:4px;background:var(--glass-bg);border:1px solid var(--border);border-radius:10px;padding:4px;margin-bottom:12px;width:fit-content}.os-tab{padding:6px 16px;border-radius:8px;font-size:13px;font-weight:600;color:var(--text-secondary);cursor:pointer;transition:all .2s;user-select:none}.os-tab.active{background:var(--accent-gradient);color:#fff}.os-content .steps-list{display:grid;gap:8px}.os-content .step-item{padding:10px 14px;background:var(--glass-bg);border:1px solid var(--border);border-radius:8px;font-size:14px;color:var(--text-secondary);line-height:1.6}.os-content .step-item strong{color:var(--text-primary)}kbd{padding:2px 8px;background:var(--code-bg);border:1px solid var(--border);border-radius:4px;font-size:12px;font-family:inherit;font-weight:600;color:var(--text-primary)}.body-text{color:var(--text-secondary);line-height:1.8;font-size:14px;margin:0}.terminal-preview{border:1px solid var(--border);border-radius:12px;overflow:hidden;margin-top:12px}.tp-header{padding:8px 14px;background:var(--code-bg);font-size:12px;color:var(--text-muted);border-bottom:1px solid var(--border)}.tp-body{padding:14px;font-family:'Cascadia Code','Fira Code','Consolas',monospace;font-size:13px;line-height:1.7}.tp-line{color:var(--text-primary);white-space:pre-wrap}.tp-line.dim{color:var(--text-muted)}.tp-line.answer{color:var(--accent)}.tp-prompt{color:var(--text-muted)}.prompt-chips{display:flex;gap:8px;flex-wrap:wrap;margin:8px 0}.chip{padding:8px 14px;border-radius:20px;background:var(--glass-bg);border:1px solid var(--border);font-size:13px;color:var(--text-secondary);cursor:pointer;transition:all .2s;user-select:none}.chip:hover{border-color:var(--accent);color:var(--accent)}.demo-card{margin:4px 0 8px}.demo-label{font-size:13px;color:var(--text-muted);margin-bottom:4px}.section-card{border-radius:16px;overflow:hidden;margin-top:20px}.section-card-header{display:flex;align-items:center;gap:12px;padding:16px 20px;cursor:pointer;user-select:none}.section-card-header:hover{background:color-mix(in srgb,var(--accent) 4%,transparent)}.section-icon{font-size:20px;flex-shrink:0}.section-title-wrap{flex:1}.section-title-text{display:block;font-size:16px;color:var(--text-primary)}.section-subtitle{display:block;font-size:12px;color:var(--text-muted);margin-top:2px}.section-chevron{color:var(--text-muted);transition:transform .3s;flex-shrink:0}.section-chevron.open{transform:rotate(180deg)}.section-card-body{padding:0 20px 20px}.faq-item{padding:14px 16px;border:1px solid var(--border);border-radius:10px;margin-bottom:8px;background:var(--glass-bg)}.faq-item strong{color:var(--text-primary);font-size:14px}.faq-item p{color:var(--text-secondary);margin:6px 0 0;font-size:14px;line-height:1.7}.page-footer{text-align:center;padding:32px 0 0;color:var(--text-muted);font-size:13px;border-top:1px solid var(--border);margin-top:32px}.page-footer a,.cross-links a{color:var(--accent);text-decoration:none}.cross-links{margin-top:10px;display:flex;justify-content:center;gap:16px;flex-wrap:wrap;font-size:13px}.cross-links a:hover{text-decoration:underline}@keyframes orbFloat{0%,100%{transform:translate(0,0)scale(1)}25%{transform:translate(30px,-40px)scale(1.05)}50%{transform:translate(-20px,20px)scale(.95)}75%{transform:translate(40px,30px)scale(1.02)}}
</style>
