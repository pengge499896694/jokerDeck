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
          <div class="dl-grid"><a href="https://ollama.com/download/windows" target="_blank" class="dl-btn"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M14 2H6a2 2 0 0 0-2 2v16a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2V8z"/><polyline points="14 2 14 8 20 8"/><line x1="16" y1="13" x2="8" y2="13"/><line x1="16" y1="17" x2="8" y2="17"/></svg>下载 Windows 版</a><a href="https://ollama.com/download/mac" target="_blank" class="dl-btn"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 20.94c1.5 0 2.75 1.06 4 1.06 3 0 6-8 6-12.22A4.91 4.91 0 0 0 17 5c-2.22 0-4 1.44-5 2-1-.56-2.78-2-5-2a4.9 4.9 0 0 0-5 4.78C2 14 5 22 8 22c1.25 0 2.5-1.06 4-1.06z"/></svg>下载 macOS 版</a></div>
          <div class="terminal-preview" style="margin-top:12px"><div class="tp-header">浏览器下载页面</div><div class="tp-body"><div class="tp-line"><span class="tp-prompt">https://ollama.com/download</span></div><div class="tp-line dim">Windows: OllamaSetup.exe (145 MB)</div><div class="tp-line dim">macOS: Ollama.dmg (152 MB)</div><div class="tp-line dim">Linux: curl -fsSL https://ollama.com/install.sh | sh</div><div class="tp-line answer">✓ 选择对应系统点击下载</div></div></div></div></div>
        <div class="step-block glass">
          <div class="step-num-circle">2</div>
          <div class="step-content"><h3>安装 Ollama</h3>
          <div class="os-tabs"><div class="os-tab" :class="{active:activeOs==='win'}" @click="activeOs='win'">Windows</div><div class="os-tab" :class="{active:activeOs==='mac'}" @click="activeOs='mac'">macOS</div></div>
          <div v-if="activeOs==='win'" class="os-content"><div class="steps-list"><div class="step-item"><strong>①</strong> 双击下载的 <code>OllamaSetup.exe</code></div><div class="step-item"><strong>②</strong> 一路点「下一步」安装完成</div><div class="step-item"><strong>③</strong> 安装完后，Ollama 会自动在后台运行（看任务栏右下角有小羊驼图标 🦙）</div></div>
          <div class="terminal-preview" style="margin-top:12px"><div class="tp-header">Windows 安装验证</div><div class="tp-body"><div class="tp-line"><span class="tp-prompt">C:\Users\You&gt;</span> ollama --version</div><div class="tp-line dim">ollama version is 0.9.0</div><div class="tp-line answer">✓ Ollama 安装成功</div></div></div></div>
          <div v-if="activeOs==='mac'" class="os-content"><div class="steps-list"><div class="step-item"><strong>①</strong> 打开下载的 <code>Ollama.dmg</code></div><div class="step-item"><strong>②</strong> 把 Ollama.app 拖到「应用程序」文件夹</div><div class="step-item"><strong>③</strong> 首次打开会提示「无法验证开发者」，去「系统设置 → 隐私与安全性」中点击「仍要打开」</div></div>
          <div class="error-box" style="margin-top:12px"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><line x1="15" y1="9" x2="9" y2="15"/><line x1="9" y1="9" x2="15" y2="15"/></svg><span><strong>macOS 安全提示</strong>：如果提示「无法验证开发者」，不要点击「移到废纸篓」，而是去「系统设置 → 隐私与安全性」中点击「仍要打开」。</span></div></div></div></div>
        <div class="step-block glass">
          <div class="step-num-circle">3</div>
          <div class="step-content"><h3>打开终端并运行 AI</h3><p>按下面的方法打开终端（命令行），然后输入命令即可开始对话：</p>
          <div class="os-tabs"><div class="os-tab" :class="{active:activeTerm==='win'}" @click="activeTerm='win'">Windows</div><div class="os-tab" :class="{active:activeTerm==='mac'}" @click="activeTerm='mac'">macOS</div></div>
          <div v-if="activeTerm==='win'" class="os-content"><div class="steps-list"><div class="step-item"><strong>按</strong> <kbd>Win</kbd> + <kbd>R</kbd> → 输入 <code>cmd</code> → 回车</div></div></div>
          <div v-if="activeTerm==='mac'" class="os-content"><div class="steps-list"><div class="step-item"><strong>按</strong> <kbd>Cmd</kbd> + <kbd>空格</kbd> → 搜索「终端」→ 回车打开</div></div></div>
          <div class="code-block" style="margin-top:12px"><code># 复制这行粘贴到终端，按回车（首次会自动下载模型，约 4GB）
ollama run deepseek-r1:7b</code></div>
          <p class="body-text" style="margin-top:8px">模型名里的「7b」指约 70 亿参数，下载后约占 4-5GB 磁盘空间，建议内存 8GB 起——参数越大越聪明，也越占内存和磁盘。</p>
          <p class="body-text" style="margin-top:8px">等待下载完成后，你就可以直接和 AI 对话了！输入你的问题，按回车就能得到回答。</p>
          <div class="terminal-preview"><div class="tp-header">终端 - Ollama 运行</div><div class="tp-body"><div class="tp-line"><span class="tp-prompt">C:\Users\You&gt;</span> ollama run deepseek-r1:7b</div><div class="tp-line dim">pulling manifest ...</div><div class="tp-line dim">downloading 4.7GB ...</div><div class="tp-line dim">[========================================] 100%</div><div class="tp-line" style="margin-top:4px"><span class="tp-prompt">&gt;&gt;&gt;</span> 你好，请介绍一下你自己</div><div class="tp-line answer">你好！我是 DeepSeek，一个 AI 助手。我可以帮你回答问题、写代码、翻译、创作等。有什么我可以帮你的吗？</div></div></div>
          <div class="ui-mockup"><div class="mockup-chat"><div class="mockup-chat-header">Ollama — deepseek-r1:7b (本地运行)</div><div class="mockup-chat-body"><div class="mockup-chat-msg user">用 Python 写一个猜数字游戏</div><div class="mockup-chat-msg ai">好的，这是一个猜数字游戏的 Python 代码：<br><br>import random<br>number = random.randint(1, 100)<br>attempts = 0<br>while True:<br>&nbsp;&nbsp;&nbsp;&nbsp;guess = int(input("猜一个数字(1-100): "))<br>&nbsp;&nbsp;&nbsp;&nbsp;attempts += 1<br>&nbsp;&nbsp;&nbsp;&nbsp;if guess &lt; number:<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;print("太小了！")<br>&nbsp;&nbsp;&nbsp;&nbsp;elif guess &gt; number:<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;print("太大了！")<br>&nbsp;&nbsp;&nbsp;&nbsp;else:<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;print(f"恭喜！{attempts}次猜中")<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;break</div></div><div class="mockup-chat-input"><div class="mockup-chat-input-field">发送消息... (本地运行，无需联网)</div><div class="mockup-chat-send">发送</div></div></div></div>
          <p class="mockup-caption">Ollama 本地对话界面 — 完全离线运行</p>
          <div class="error-box" style="margin-top:12px"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><line x1="15" y1="9" x2="9" y2="15"/><line x1="9" y1="9" x2="15" y2="15"/></svg><span><strong>下载失败</strong>：如果模型下载失败或速度很慢，可能是网络问题。尝试切换网络环境或使用手机热点。</span></div>
          <div class="solution-box"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M22 11.08V12a10 10 0 1 1-5.93-9.14"/><polyline points="22 4 12 14.01 9 11.01"/></svg><span><strong>解决方案</strong>：使用有线网络连接，或在网络空闲时段（如晚上）下载。多次失败可尝试配置代理或使用镜像源。</span></div></div></div>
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
  { q: '❓ 装完 Ollama 还能做什么？', a: '推荐搭配 Open WebUI 或 Chatbox——这类专为本地模型设计的前端，能获得类似 ChatGPT 的网页/桌面界面；也可以接入 Dify 平台搭建应用。Cursor 等云端编辑器虽然可以填写自定义 API 地址接入 Ollama，但核心能力仍走云端，对纯本地模型的支持比较有限。' },
]
</script>

<style scoped>
/* 使用共享样式，仅保留页面特有样式 */
.steps-flow { display: grid; gap: 16px; }
.step-block { display: flex; gap: 16px; padding: 20px; border-radius: 16px; align-items: flex-start; }
.step-num-circle { width: 40px; height: 40px; border-radius: 50%; background: var(--accent-gradient); color: #fff; display: grid; place-items: center; font-size: 18px; font-weight: 800; flex-shrink: 0; }
.step-content { flex: 1; }
.step-content h3 { font-size: 17px; font-weight: 700; color: var(--text-primary); margin: 0 0 6px; }
.step-content > p { font-size: 14px; color: var(--text-secondary); margin: 0 0 12px; line-height: 1.7; }
.dl-grid { display: flex; gap: 12px; flex-wrap: wrap; margin-top: 8px; }
.dl-btn { display: flex; align-items: center; gap: 8px; padding: 10px 18px; border-radius: 10px; background: var(--glass-bg); border: 1px solid var(--border); color: var(--text-primary); font-size: 14px; font-weight: 600; text-decoration: none; transition: all 0.2s; }
.dl-btn:hover { border-color: var(--accent); color: var(--accent); transform: translateY(-1px); }
.os-tabs { display: flex; gap: 4px; background: var(--glass-bg); border: 1px solid var(--border); border-radius: 10px; padding: 4px; margin-bottom: 12px; width: fit-content; }
.os-tab { padding: 6px 16px; border-radius: 8px; font-size: 13px; font-weight: 600; color: var(--text-secondary); cursor: pointer; transition: all 0.2s; user-select: none; }
.os-tab.active { background: var(--accent-gradient); color: #fff; }
.os-content .steps-list { display: grid; gap: 8px; }
.os-content .step-item { padding: 10px 14px; background: var(--glass-bg); border: 1px solid var(--border); border-radius: 8px; font-size: 14px; color: var(--text-secondary); line-height: 1.6; }
.os-content .step-item strong { color: var(--text-primary); }
kbd { padding: 2px 8px; background: var(--code-bg); border: 1px solid var(--border); border-radius: 4px; font-size: 12px; font-family: inherit; font-weight: 600; color: var(--text-primary); }
.body-text { color: var(--text-secondary); line-height: 1.8; font-size: 14px; margin: 0; }
.terminal-preview { border: 1px solid var(--border); border-radius: 12px; overflow: hidden; margin-top: 12px; }
.tp-header { padding: 8px 14px; background: var(--code-bg); font-size: 12px; color: var(--text-muted); border-bottom: 1px solid var(--border); }
.tp-body { padding: 14px; font-family: 'Cascadia Code', 'Fira Code', 'Consolas', monospace; font-size: 13px; line-height: 1.7; }
.tp-line { color: var(--text-primary); white-space: pre-wrap; }
.tp-line.dim { color: var(--text-muted); }
.tp-line.answer { color: var(--accent); }
.tp-prompt { color: var(--text-muted); }
.prompt-chips { display: flex; gap: 8px; flex-wrap: wrap; margin: 8px 0; }
.chip { padding: 8px 14px; border-radius: 20px; background: var(--glass-bg); border: 1px solid var(--border); font-size: 13px; color: var(--text-secondary); cursor: pointer; transition: all 0.2s; user-select: none; }
.chip:hover { border-color: var(--accent); color: var(--accent); }
.demo-card { margin: 4px 0 8px; }
.demo-label { font-size: 13px; color: var(--text-muted); margin-bottom: 4px; }
.content { max-width: 800px; }
</style>
