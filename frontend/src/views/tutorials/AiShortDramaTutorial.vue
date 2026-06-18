<template>
  <main class="tutorial-page">
    <div class="bg-grid" />
    <div class="bg-orbs">
      <div class="orb orb-1" />
      <div class="orb orb-2" />
      <div class="orb orb-3" />
    </div>

    <header class="tutorial-header glass">
      <RouterLink to="/" class="back-link">
        <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M19 12H5M12 19l-7-7 7-7"/></svg>
        返回导航
      </RouterLink>
      <div class="header-center">
        <div class="header-icon">🎬</div>
        <div class="header-info">
          <h1>AI 短剧制作小白教程</h1>
          <p>从灵感到成片 — 零基础用 AI 创作你的第一部短剧</p>
        </div>
      </div>
      <button class="theme-btn" @click="toggleTheme" :title="themeLabel">
        <svg v-if="themeIcon === 'sun'" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="5"/><path d="M12 1v2M12 21v2M4.22 4.22l1.42 1.42M18.36 18.36l1.42 1.42M1 12h2M21 12h2M4.22 19.78l1.42-1.42M18.36 5.64l1.42-1.42"/></svg>
        <svg v-else width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z"/></svg>
      </button>
    </header>

    <section class="content">
      <div class="hero-section">
        <p class="section-label">AI SHORT DRAMA TUTORIAL</p>
        <h2 class="section-title">AI 短剧制作完全教程</h2>
        <p class="section-desc">从剧本到成片，全程 AI 辅助 — 免费工具优先，零基础也能快速上手</p>
        <div class="quick-stats">
          <div><strong>3 步</strong><span>核心流程</span></div>
          <div><strong>免费</strong><span>工具优先</span></div>
          <div><strong>30 分钟</strong><span>快速出片</span></div>
        </div>
      </div>

      <div class="sections-list">
        <div v-for="(sec, idx) in sections" :key="sec.id" class="section-card glass glow-card">
          <div class="section-card-header" @click="toggleSection(sec.id)">
            <span class="section-icon">{{ sec.icon }}</span>
            <div class="section-title-wrap">
              <strong class="section-title-text">{{ sec.title }}</strong>
              <span class="section-subtitle">{{ sec.subtitle }}</span>
            </div>
            <svg class="section-chevron" :class="{ open: openSections.includes(sec.id) }" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M6 9l6 6 6-6"/></svg>
          </div>
          <div class="section-card-body" v-show="openSections.includes(sec.id)">

            <!-- 1. 入门 -->
            <div v-if="sec.id === 'intro'">
              <p class="body-text"><strong>AI 短剧</strong>是指利用 AI 工具辅助完成剧本、角色设计、画面生成、配音、剪辑等全流程创作的短篇视频（通常 30 秒～3 分钟）。相比传统短剧制作，AI 短剧<strong>成本降低 90%</strong>、<strong>制作周期从数周缩短到数小时</strong>。</p>
              <div class="compare-table">
                <div class="compare-row header"><span>对比项</span><span>传统短剧</span><span>AI 短剧</span></div>
                <div class="compare-row"><span>制作周期</span><span>2-4 周</span><span>1-3 小时</span></div>
                <div class="compare-row"><span>制作成本</span><span>¥5,000-50,000</span><span>¥30-500</span></div>
                <div class="compare-row"><span>人员需求</span><span>编剧/演员/摄像/后期</span><span>1 人 + AI</span></div>
                <div class="compare-row"><span>设备要求</span><span>专业拍摄设备</span><span>一台电脑即可</span></div>
              </div>
              <div class="highlight-box glass-accent" style="margin-top:16px">
                <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M22 11.08V12a10 10 0 1 1-5.93-9.14"/><polyline points="22 4 12 14.01 9 11.01"/></svg>
                <span><strong>适用场景</strong>：短视频平台（抖音/快手/视频号）、广告营销、故事预览、自媒体内容创作、教育演示</span>
              </div>
              <div class="flow-diagram">
                <div class="flow-step"><span>📝 剧本</span><span>AI 生成故事</span></div>
                <div class="flow-arrow">→</div>
                <div class="flow-step"><span>🎨 角色/场景</span><span>AI 生成画面</span></div>
                <div class="flow-arrow">→</div>
                <div class="flow-step"><span>🎥 视频生成</span><span>让画面动起来</span></div>
                <div class="flow-arrow">→</div>
                <div class="flow-step"><span>🎙️ 配音配乐</span><span>AI 语音+音乐</span></div>
                <div class="flow-arrow">→</div>
                <div class="flow-step"><span>✂️ 剪辑合成</span><span>导出成片</span></div>
              </div>
            </div>

            <!-- 2. 剧本 -->
            <div v-if="sec.id === 'script'">
              <p class="body-text">用 AI 大模型（ChatGPT、Claude、DeepSeek、豆包等，均提供免费额度）快速生成剧本。核心技巧：<strong>给 AI 明确的角色设定 + 世界观 + 叙事结构</strong>。</p>

              <div class="sub-section">
                <h4>🎯 爆款短剧公式</h4>
                <p class="body-text">AI 短剧建议控制在 <strong>30 秒～3 分钟</strong>，浓缩「开场钩子 → 冲突升级 → 反转结局」三段式结构：</p>
                <div class="code-block"><code>【开场钩子 5-10 秒】用一个悬念/冲突/奇怪现象抓住观众
【冲突升级 15-60 秒】主角面临挑战，矛盾升级
【反转结局 10-30 秒】意外反转，留下记忆点或悬念</code></div>
              </div>

              <div class="sub-section">
                <h4>📋 推荐提示词模板</h4>
                <p class="body-text">复制以下提示词发给 Claude / ChatGPT / DeepSeek：</p>
                <div class="code-block"><code>你是一个专业短剧编剧。请根据以下要求创作一部 60 秒 AI 短剧剧本：

【主题】{你想做的题材，如：科幻/古装/职场/悬疑}
【风格】{如：悬疑反转 / 甜宠 / 搞笑 / 热血}
【核心设定】{一句话梗概}
【角色】主角 1-2 个（名字+性格）
【目标平台】竖屏 9:16，抖音/快手

请输出格式：
1. 故事梗概（50 字）
2. 分镜脚本表：镜号/景别/画面描述/台词/时长</code></div>
              </div>

              <div class="sub-section">
                <h4>🆓 免费 AI 剧本工具推荐</h4>
                <div class="tool-compare">
                  <div class="tool-item"><strong>DeepSeek</strong><span>免费，上下文 1M，中文理解强，推荐首选</span></div>
                  <div class="tool-item"><strong>豆包 (Doubao)</strong><span>免费，字节旗下，"懂短视频"风格</span></div>
                  <div class="tool-item"><strong>Claude (免费版)</strong><span>免费版够用，创意写作能力强</span></div>
                  <div class="tool-item"><strong>ChatGPT (免费版)</strong><span>GPT-4o mini 免费， Prompt 模板丰富</span></div>
                  <div class="tool-item"><strong>Kimi</strong><span>免费，长文本处理，中文语境优化</span></div>
                </div>
              </div>
            </div>

            <!-- 3. 角色场景 -->
            <div v-if="sec.id === 'characters'">
              <p class="body-text">剧本写好后，需要生成<strong>角色定妆照</strong>和<strong>场景背景图</strong>。这是 AI 短剧最关键的一步——角色一致性决定了成片质量。</p>

              <div class="sub-section">
                <h4>🎭 方案一：免费在线工具（推荐新手）</h4>
                <div class="tool-compare">
                  <div class="tool-item"><strong>即梦 (Jimeng) / 豆包</strong><span>字节跳动出品，免费额度充足，中文提示词友好，支持 Seedream 4.5 模型，文生图质量高</span></div>
                  <div class="tool-item"><strong>通义万相 (Wanxiang)</strong><span>阿里出品，免费额度，支持角色一致性和图生图</span></div>
                  <div class="tool-item"><strong>LibLibAI</strong><span>国内 Stable Diffusion 在线平台，免费额度，支持 LoRA 模型</span></div>
                  <div class="tool-item"><strong>Nano Banana</strong><span>专为解决角色一致性问题，免费额度，先生成角色参考图，后续画面保持统一形象</span></div>
                </div>
              </div>

              <div class="sub-section">
                <h4>💻 方案二：本地免费开源（进阶）</h4>
                <div class="tool-compare">
                  <div class="tool-item"><strong>Stable Diffusion + ComfyUI</strong><span>完全免费本地运行，配合 LoRA 可实现极强角色一致性，需 NVIDIA 显卡 6GB+</span></div>
                  <div class="tool-item"><strong>FLUX 模型</strong><span>开源文生图模型，质量接近 Midjourney，免费，需 12GB+ 显存</span></div>
                </div>
              </div>

              <div class="sub-section">
                <h4>🔑 角色一致性 3 大技巧</h4>
                <div class="tip-list">
                  <div class="tip-item"><span class="tip-num">1</span><div><strong>固定种子 (Seed)</strong> — 生成角色图时固定 seed 值，确保后续生成相似风格</div></div>
                  <div class="tip-item"><span class="tip-num">2</span><div><strong>角色参考图</strong> — 用 Nano Banana 或即梦的「角色参考」功能，先锁定角色外观</div></div>
                  <div class="tip-item"><span class="tip-num">3</span><div><strong>统一提示词前缀</strong> — 每张图的提示词都带上角色描述，如 "一个穿红色旗袍的黑发女性，25岁"</div></div>
                </div>
              </div>

              <div class="sub-section">
                <h4>📸 场景生成提示词示例</h4>
                <div class="code-block"><code># 古代场景
古代宫殿内景，金碧辉煌，雕梁画栋，红色立柱，龙纹装饰，暖色调灯光，电影级质感，8K

# 科幻场景
未来城市夜景，霓虹灯光，赛博朋克风格，高楼大厦，全息广告，下雨的街道，电影级光影

# 现代都市
现代办公室，落地窗，明亮整洁，简约风格，午后阳光洒入，绿植点缀，高清写实</code></div>
              </div>
            </div>

            <!-- 4. 视频生成 -->
            <div v-if="sec.id === 'video-gen'">
              <p class="body-text">把角色图和场景图<strong>变成动态视频</strong>。核心流程：<strong>文生图 → 图生视频</strong>。先用 AI 生成首帧（关键帧），再用视频模型让它动起来。</p>

              <div class="sub-section">
                <h4>🎬 免费视频生成工具推荐</h4>
                <div class="tool-compare">
                  <div class="tool-item">
                    <strong>即梦 (Jimeng)</strong>
                    <span>字节跳动出品，免费额度多，图生视频质量好，支持 3-6 秒，中文友好</span>
                  </div>
                  <div class="tool-item">
                    <strong>Kling (可灵)</strong>
                    <span>快手出品，免费额度，图生视频效果优秀，支持首尾帧控制</span>
                  </div>
                  <div class="tool-item">
                    <strong>Seedance 2.0</strong>
                    <span>字节火山引擎，4-15 秒视频，支持多参考图，画质高，可通过火山方舟 API 接入</span>
                  </div>
                  <div class="tool-item">
                    <strong>PixVerse</strong>
                    <span>免费额度，支持文生视频和图生视频，效果不错</span>
                  </div>
                  <div class="tool-item">
                    <strong>Luma Dream Machine</strong>
                    <span>免费额度，图生视频，运动效果自然</span>
                  </div>
                </div>
              </div>

              <div class="sub-section">
                <h4>🔄 图生视频工作流</h4>
                <div class="steps-list">
                  <div class="step-item"><strong>Step 1</strong> — 准备一张高质量的首帧图（角色 + 场景合成）</div>
                  <div class="step-item"><strong>Step 2</strong> — 上传到视频工具，撰写动作提示词</div>
                  <div class="step-item"><strong>Step 3</strong> — 设置时长 3-6 秒，导出片段</div>
                  <div class="step-item"><strong>Step 4</strong> — 重复此过程，为每个分镜生成视频片段</div>
                </div>
              </div>

              <div class="highlight-box glass-info" style="margin-top:16px">
                <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><path d="M12 16v-4M12 8h.01"/></svg>
                <span><strong>动作提示词技巧</strong>：用英文描述动作效果更佳。结构：主体+动作+环境+运镜+风格。如 "A woman in red dress walks forward, confident expression, cinematic lighting, slow motion"</span>
              </div>

              <div class="sub-section">
                <h4>🖥️ 开源本地方案（免费，NVIDIA 显卡）</h4>
                <div class="tool-compare">
                  <div class="tool-item"><strong>CogVideoX</strong><span>智谱开源，文生视频/图生视频，5B 参数，免费本地运行</span></div>
                  <div class="tool-item"><strong>AnimateDiff</strong><span>Stable Diffusion 插件，将静态图动画化，免费本地</span></div>
                  <div class="tool-item"><strong>ComfyUI-Novel-Director</strong><span>专为 AI 短剧设计的 ComfyUI 节点包，自动完成分镜→角色→配音→合并全流程</span></div>
                </div>
              </div>
            </div>

            <!-- 5. 配音配乐 -->
            <div v-if="sec.id === 'audio'">
              <p class="body-text">为短剧添加<strong>角色配音</strong>和<strong>背景音乐</strong>，让视频更有感染力。好消息：大部分场景的配音和音乐可以用<strong>免费工具</strong>完成。</p>

              <div class="sub-section">
                <h4>🎙️ 免费 AI 配音工具</h4>
                <div class="tool-compare">
                  <div class="tool-item">
                    <strong>Edge TTS (微软)</strong>
                    <span>完全免费，中文语音丰富，支持多角色朗读，API 可调用，推荐首选</span>
                  </div>
                  <div class="tool-item">
                    <strong>Fish Audio</strong>
                    <span>免费额度，支持声音克隆，中文效果好</span>
                  </div>
                  <div class="tool-item">
                    <strong>剪映 AI 配音</strong>
                    <span>免费，内置多种音色，文本朗读功能即可，中文音色非常丰富</span>
                  </div>
                  <div class="tool-item">
                    <strong>GPT-SoVITS (开源)</strong>
                    <span>免费本地运行，声音克隆，需要 NVIDIA 显卡</span>
                  </div>
                  <div class="tool-item">
                    <strong>CosyVoice (阿里开源)</strong>
                    <span>免费本地，中文情感语音合成，效果自然</span>
                  </div>
                </div>
              </div>

              <div class="sub-section">
                <h4>🎵 免费 AI 音乐工具</h4>
                <div class="tool-compare">
                  <div class="tool-item">
                    <strong>Suno AI</strong>
                    <span>每天免费额度，文生音乐，支持中文歌词，风格丰富</span>
                  </div>
                  <div class="tool-item">
                    <strong>Udio</strong>
                    <span>免费额度，音乐质量高，适合背景配乐</span>
                  </div>
                  <div class="tool-item">
                    <strong>即梦音乐</strong>
                    <span>字节出品，免费额度，文本描述生成配乐</span>
                  </div>
                </div>
              </div>

              <div class="highlight-box glass-success" style="margin-top:16px">
                <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M22 11.08V12a10 10 0 1 1-5.93-9.14"/><polyline points="22 4 12 14.01 9 11.01"/></svg>
                <span><strong>省钱技巧</strong>：先用剪映自带的「文本朗读」给字幕配音（免费+中文音色多），配乐用 Suno 免费额度生成，或使用剪映内置免费音乐库。</span>
              </div>
            </div>

            <!-- 6. 剪辑 -->
            <div v-if="sec.id === 'editing'">
              <p class="body-text">最后一步：把视频片段、配音、音效、字幕<strong>组装成一部完整的短剧</strong>。</p>

              <div class="sub-section">
                <h4>✂️ 推荐剪辑工具</h4>
                <div class="tool-compare">
                  <div class="tool-item">
                    <strong>剪映 / CapCut</strong>
                    <span>免费，适合新手，AI 字幕自动生成，内置音乐库和特效，竖屏模板丰富</span>
                  </div>
                  <div class="tool-item">
                    <strong>DaVinci Resolve</strong>
                    <span>免费专业级，功能强大，学习曲线较陡</span>
                  </div>
                  <div class="tool-item">
                    <strong>FFmpeg (开源)</strong>
                    <span>命令行，适合批量自动化处理，编程者友好</span>
                  </div>
                </div>
              </div>

              <div class="sub-section">
                <h4>📋 剪辑工作流</h4>
                <div class="steps-list">
                  <div class="step-item"><strong>Step 1</strong> — 导入所有视频片段到时间线</div>
                  <div class="step-item"><strong>Step 2</strong> — 按分镜顺序排列，调整每段时长</div>
                  <div class="step-item"><strong>Step 3</strong> — 添加配音音频轨，对齐台词</div>
                  <div class="step-item"><strong>Step 4</strong> — 添加背景音乐，调节音量比例（配音 > 音乐）</div>
                  <div class="step-item"><strong>Step 5</strong> — 自动生成字幕（剪映一键生成）</div>
                  <div class="step-item"><strong>Step 6</strong> — 添加转场效果、滤镜</div>
                  <div class="step-item"><strong>Step 7</strong> — 导出 1080p 竖屏（9:16）MP4</div>
                </div>
              </div>
            </div>

            <!-- 7. 完整工作流 -->
            <div v-if="sec.id === 'workflow'">
              <p class="body-text">以下是一个完整的 AI 短剧制作工作流示例，从<strong>一句话创意到成片</strong>，全程使用免费/低成本工具：</p>

              <div class="case-card glass-subtle">
                <h4>🎬 案例：制作一部 60 秒科幻短剧《觉醒》</h4>
                <div class="case-steps">
                  <div class="case-step">
                    <div class="case-num">01</div>
                    <div><strong>创意</strong> — "未来世界，机器人觉醒自我意识，决定保护人类"</div>
                    <div class="case-tools">工具：DeepSeek (免费)</div>
                  </div>
                  <div class="case-step">
                    <div class="case-num">02</div>
                    <div><strong>剧本</strong> — 用 AI 生成 10 个分镜的剧本，每个分镜 5-6 秒</div>
                    <div class="case-tools">工具：DeepSeek / Claude (免费)</div>
                  </div>
                  <div class="case-step">
                    <div class="case-num">03</div>
                    <div><strong>角色定妆</strong> — 生成主角机器人形象 + 女主角形象</div>
                    <div class="case-tools">工具：即梦 / Nano Banana (免费额度)</div>
                  </div>
                  <div class="case-step">
                    <div class="case-num">04</div>
                    <div><strong>场景</strong> — 未来城市、实验室、废墟等场景</div>
                    <div class="case-tools">工具：即梦 (免费额度)</div>
                  </div>
                  <div class="case-step">
                    <div class="case-num">05</div>
                    <div><strong>视频生成</strong> — 每个分镜图生视频 4-6 秒</div>
                    <div class="case-tools">工具：Kling / 即梦 (免费额度)</div>
                  </div>
                  <div class="case-step">
                    <div class="case-num">06</div>
                    <div><strong>配音</strong> — 旁白 + 角色对话</div>
                    <div class="case-tools">工具：剪映 AI 配音 (免费)</div>
                  </div>
                  <div class="case-step">
                    <div class="case-num">07</div>
                    <div><strong>配乐</strong> — 科幻背景音乐</div>
                    <div class="case-tools">工具：Suno / 剪映音乐库 (免费)</div>
                  </div>
                  <div class="case-step">
                    <div class="case-num">08</div>
                    <div><strong>剪辑导出</strong> — 排列片段 + 字幕 + 调色，导出 9:16 MP4</div>
                    <div class="case-tools">工具：剪映 (免费)</div>
                  </div>
                </div>
                <div class="case-cost">
                  <strong>预估成本：¥0（全部使用免费额度）</strong>
                  <span>如果有 100+ 视频批量生产需求，建议充 302.AI 或火山引擎 API，单部成本约 ¥5-15</span>
                </div>
              </div>

              <div class="sub-section" style="margin-top:20px">
                <h4>🚀 一站式平台（适合不想折腾的进阶用户）</h4>
                <div class="tool-compare">
                  <div class="tool-item"><strong>Dramai</strong><span>浏览器内开源，纯前端，文本→分镜→图片→视频→剪映草稿，免费自部署，docs.302.ai 对接</span></div>
                  <div class="tool-item"><strong>LocalMiniDrama</strong><span>本地开源，故事→角色→场景→分镜→视频→合成，数据不出本机，免费</span></div>
                  <div class="tool-item"><strong>AIDrama Studio</strong><span>开源自部署，文本→分镜→视频→配音全自动，20+模型，MIT 协议免费</span></div>
                  <div class="tool-item"><strong>Jellyfish (水母)</strong><span>一站式 AI 短剧生产工具，分镜编辑器 + 资产管理系统 + 视频后期剪辑，开源</span></div>
                  <div class="tool-item"><strong>OpenDirector</strong><span>Docker 自部署，9 个 AI agent 协作，一句话生成完整视频，开源</span></div>
                </div>
              </div>
            </div>

            <!-- 8. FAQ -->
            <div v-if="sec.id === 'faq'">
              <div v-for="faq in faqs" :key="faq.q" class="faq-item">
                <strong>{{ faq.q }}</strong>
                <p>{{ faq.a }}</p>
              </div>
            </div>

          </div>
        </div>
      </div>

      <footer class="page-footer">
        <p>基于社区实践与开源项目整理 · 工具信息截至 2026-06</p>
        <div class="cross-links">
          <span>相关工具：</span>
          <RouterLink to="/tool/opencode">OpenCode 教程</RouterLink>
          <RouterLink to="/tool/codex">Codex 教程</RouterLink>
          <RouterLink to="/tool/claude-setup">Claude 配置</RouterLink>
          <RouterLink to="/tool/ccswitch">CC Switch</RouterLink>
        </div>
      </footer>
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
useScrollReveal('.section-card, .sub-section, .faq-item, .code-block, .case-card')
const toggleTheme = theme.toggle
const themeIcon = computed(() => theme.current.value === 'dark' ? 'sun' : 'moon')
const themeLabel = computed(() => theme.current.value === 'dark' ? '切换日间模式' : '切换暗黑模式')

const openSections = ref(['intro'])

function toggleSection(id: string) {
  const i = openSections.value.indexOf(id)
  if (i >= 0) openSections.value.splice(i, 1)
  else openSections.value.push(id)
}

const sections = [
  { id: 'intro', icon: '🎬', title: 'AI 短剧制作入门', subtitle: '认识 AI 短剧的优势与核心流程' },
  { id: 'script', icon: '📝', title: '剧本创作', subtitle: '用 AI 大模型快速生成剧本与分镜' },
  { id: 'characters', icon: '🎨', title: '角色与场景设计', subtitle: '生成一致性角色和高质量场景图' },
  { id: 'video-gen', icon: '🎥', title: '视频生成', subtitle: '图生视频工具推荐与使用技巧' },
  { id: 'audio', icon: '🎙️', title: '配音与配乐', subtitle: '免费 AI 配音和背景音乐生成' },
  { id: 'editing', icon: '✂️', title: '剪辑合成', subtitle: '剪映/CapCut 快速出片工作流' },
  { id: 'workflow', icon: '🚀', title: '完整工作流实战', subtitle: '从创意到成片的一站式流程示例' },
  { id: 'faq', icon: '❓', title: '常见问题', subtitle: '工具选择、成本、质量等问题汇总' },
]

const faqs = [
  { q: '❓ 做一部 AI 短剧到底要花多少钱？', a: '如果全部用免费额度（DeepSeek + 即梦 + 剪映），首部可以做到 0 元。若用综合 API 平台如 302.AI，单部 30-60 秒短剧成本约 ¥5-15（主要花在视频生成）。' },
  { q: '❓ 我没有 NVIDIA 显卡，能做吗？', a: '完全可以。大部分在线工具（即梦、Kling、PixVerse、剪映）都不需要独立显卡，浏览器即可使用。本地方案如 Stable Diffusion 需要显卡，不是必须。' },
  { q: '❓ AI 短剧的角色总是"脸崩"怎么办？', a: '使用支持角色参考功能的工具（Nano Banana、即梦角色参考），固定 seed 值，每张图提示词带上角色外貌描述。也可用 ComfyUI + IP-Adapter 实现精准控制。' },
  { q: '❓ 视频生成太慢怎么办？', a: '在线工具通常需等待 1-5 分钟一个片段。可以：① 多工具并行生成 ② 用 Seedance 2.0 Fast 模式 ③ 用即梦 Wan2.2 Flash 模型（速度最快） ④ 批量队列处理。' },
  { q: '❓ 生成的视频不够清晰？', a: '确保首帧图高清（建议 1080p 以上），选择「增强画质」选项，导出选择 1080p。文字描述中加入 cinematic, 8K, high quality 等关键词。' },
  { q: '❓ 可以商用吗？会侵权吗？', a: 'AI 生成内容的版权归属因平台而异。建议：① 使用开源模型（如 Stable Diffusion、CogVideoX）完全自部署 ② 阅读各平台用户协议 ③ 不要使用真实人物形象或受版权保护的 IP。' },
  { q: '❓ 有哪些开源项目可以直接用？', a: '推荐 Dramai（浏览器内，纯前端）、LocalMiniDrama（本地桌面端）、AIDrama Studio（自部署全自动）、ComfyUI-Novel-Director（ComfyUI 节点）、OpenDirector（Docker 自部署）、Jellyfish（一站式平台）。均免费开源。' },
  { q: '❓ 英文提示词写好还是中文？', a: '剧本和分镜用中文。视频生成的动作提示词建议用英文（大部分视频模型对英文理解更好）。推荐工作流：中文剧本 → 英文动作提示词。' },
  { q: '❓ 一部 60 秒的短剧需要多少个分镜？', a: '通常 8-15 个分镜，每个 4-6 秒。关键是要把"镜头语言"写清楚：景别（近景/中景/全景）、运镜方式（推/拉/摇/移）、角色动作。' },
  { q: '❓ 怎么让视频里的角色对口型？', a: '用 Wav2Lip 或 MuseTalk（开源本地），或者使用剪映的「智能对口型」功能。在线工具有 HeyGen、Synthesia（有免费试用）。推荐先配音再对口型。' },
]
</script>

<style scoped>
.tutorial-page { position: relative; min-height: 100vh; background: var(--bg-primary); overflow-x: hidden; }
.bg-grid { position: fixed; inset: 0; z-index: 0; pointer-events: none; background-image: linear-gradient(var(--grid-color) 1px, transparent 1px), linear-gradient(90deg, var(--grid-color) 1px, transparent 1px); background-size: 60px 60px; }
.bg-orbs { position: fixed; inset: 0; z-index: 0; pointer-events: none; overflow: hidden; }
.orb { position: absolute; border-radius: 50%; filter: blur(80px); opacity: 0.8; animation: orbFloat 20s ease-in-out infinite; }
.orb-1 { width: 500px; height: 500px; top: -10%; left: -5%; background: radial-gradient(circle, var(--orb-1) 0%, transparent 70%); }
.orb-2 { width: 400px; height: 400px; bottom: -5%; right: -5%; background: radial-gradient(circle, var(--orb-2) 0%, transparent 70%); animation-delay: -8s; }
.orb-3 { width: 350px; height: 350px; top: 40%; right: 15%; background: radial-gradient(circle, color-mix(in srgb, var(--accent) 6%, transparent) 0%, transparent 70%); animation-delay: -14s; display: block; }
@keyframes orbFloat { 0%,100%{transform:translate(0,0)scale(1)} 25%{transform:translate(30px,-40px)scale(1.05)} 50%{transform:translate(-20px,20px)scale(0.95)} 75%{transform:translate(40px,30px)scale(1.02)} }
.glass { background: var(--glass-bg); backdrop-filter: blur(20px); -webkit-backdrop-filter: blur(20px); border: 1px solid var(--glass-border); }
.glass-subtle { background: color-mix(in srgb, var(--glass-bg) 50%, transparent); backdrop-filter: blur(10px); border: 1px solid var(--border); }

.tutorial-header { display: flex; align-items: center; gap: 20px; padding: 16px 24px; border-bottom: 1px solid var(--border); position: sticky; top: 0; z-index: 100; border-radius: 0; }
.back-link { display: flex; align-items: center; gap: 6px; color: var(--text-secondary); font-weight: 600; font-size: 14px; transition: all 0.2s; white-space: nowrap; text-decoration: none; }
.back-link:hover { color: var(--accent); transform: translateX(-2px); }
.header-center { display: flex; align-items: center; gap: 14px; flex: 1; justify-content: center; }
.header-icon { font-size: 28px; animation: bounce 2s ease-in-out infinite; }
@keyframes bounce { 0%,100%{transform:translateY(0)} 50%{transform:translateY(-4px)} }
.header-info { text-align: center; }
.header-info h1 { margin: 0; font-size: 20px; font-weight: 800; background: linear-gradient(135deg, var(--accent), #a78bfa); -webkit-background-clip: text; -webkit-text-fill-color: transparent; background-clip: text; }
.header-info p { margin: 2px 0 0; color: var(--text-secondary); font-size: 13px; }
.theme-btn { display: grid; place-items: center; width: 40px; height: 40px; border-radius: 12px; border: 1px solid var(--border); background: var(--glass-bg); color: var(--text-secondary); cursor: pointer; transition: all 0.3s; flex-shrink: 0; }
.theme-btn:hover { border-color: var(--accent); color: var(--accent); transform: rotate(15deg); }

.content { position: relative; z-index: 1; max-width: 1200px; margin: 0 auto; padding: 40px 20px 80px; }
.hero-section { text-align: center; margin-bottom: 36px; }
.section-label { font-size: 12px; font-weight: 700; letter-spacing: 3px; color: var(--text-muted); text-transform: uppercase; margin: 0 0 12px; }
.section-title { font-size: 28px; font-weight: 800; color: var(--text-primary); margin: 0 0 8px; letter-spacing: -0.5px; }
.section-desc { color: var(--text-secondary); margin: 0 0 24px; font-size: 15px; }
.quick-stats { display: flex; justify-content: center; gap: 32px; flex-wrap: wrap; }
.quick-stats div { text-align: center; }
.quick-stats strong { display: block; font-size: 20px; font-weight: 800; color: var(--text-primary); }
.quick-stats span { font-size: 13px; color: var(--text-muted); }

.sections-list { display: grid; gap: 12px; }
.section-card { border-radius: 16px; overflow: hidden; }
.section-card-header { display: flex; align-items: center; gap: 12px; padding: 16px 20px; cursor: pointer; transition: background 0.2s; user-select: none; }
.section-card-header:hover { background: color-mix(in srgb, var(--accent) 4%, transparent); }
.section-icon { font-size: 20px; flex-shrink: 0; }
.section-title-wrap { flex: 1; }
.section-title-text { display: block; font-size: 16px; color: var(--text-primary); }
.section-subtitle { display: block; font-size: 12px; color: var(--text-muted); margin-top: 2px; }
.section-chevron { color: var(--text-muted); transition: transform 0.3s; flex-shrink: 0; }
.section-chevron.open { transform: rotate(180deg); }
.section-card-body { padding: 0 20px 24px; }

.body-text { color: var(--text-secondary); line-height: 1.8; font-size: 15px; margin: 0 0 12px; }
.body-text strong { color: var(--text-primary); }

.code-block { background: var(--code-bg); border: 1px solid var(--border); border-radius: 12px; padding: 16px 20px; overflow-x: auto; margin-bottom: 8px; }
.code-block code { font-family: 'Cascadia Code','Fira Code','Consolas',monospace; font-size: 14px; color: var(--code-color); line-height: 1.8; white-space: pre; }
code { padding: 3px 8px; background: var(--accent-light); color: var(--accent); border-radius: 6px; font-size: 13px; font-family: 'Cascadia Code','Fira Code','Consolas',monospace; font-weight: 600; }

.compare-table { border: 1px solid var(--border); border-radius: 12px; overflow: hidden; margin: 12px 0; }
.compare-row { display: grid; grid-template-columns: 120px 1fr 1fr; gap: 0; }
.compare-row span { padding: 10px 14px; border-bottom: 1px solid var(--border); font-size: 13px; color: var(--text-secondary); border-right: 1px solid var(--border); }
.compare-row span:last-child { border-right: 0; }
.compare-row.header span { font-weight: 700; color: var(--text-primary); background: var(--glass-bg); font-size: 12px; }
.compare-row:last-child span { border-bottom: 0; }

.highlight-box { display: flex; align-items: flex-start; gap: 12px; padding: 16px 20px; border-radius: 12px; font-size: 14px; line-height: 1.6; color: var(--text-primary); }
.highlight-box svg { flex-shrink: 0; margin-top: 2px; }
.glass-accent { background: color-mix(in srgb, var(--accent) 8%, var(--glass-bg)); border: 1px solid color-mix(in srgb, var(--accent) 20%, transparent); }
.glass-info { background: color-mix(in srgb, #3498db 8%, var(--glass-bg)); border: 1px solid color-mix(in srgb, #3498db 20%, transparent); }
.glass-success { background: color-mix(in srgb, #2ecc71 8%, var(--glass-bg)); border: 1px solid color-mix(in srgb, #2ecc71 20%, transparent); }

.flow-diagram { display: flex; align-items: center; justify-content: center; gap: 8px; margin: 20px 0; flex-wrap: wrap; }
.flow-step { display: flex; flex-direction: column; align-items: center; gap: 4px; padding: 12px 16px; background: var(--glass-bg); border: 1px solid var(--border); border-radius: 12px; min-width: 90px; }
.flow-step span:first-child { font-size: 18px; font-weight: 700; color: var(--text-primary); }
.flow-step span:last-child { font-size: 11px; color: var(--text-muted); text-align: center; }
.flow-arrow { font-size: 22px; color: var(--accent); font-weight: 700; }

.sub-section { margin-bottom: 20px; }
.sub-section h4 { font-size: 15px; font-weight: 700; color: var(--accent); margin: 0 0 8px; }

.tool-compare { display: grid; gap: 8px; }
.tool-item { display: flex; flex-direction: column; gap: 4px; padding: 12px 16px; background: var(--glass-bg); border: 1px solid var(--border); border-radius: 10px; }
.tool-item strong { color: var(--text-primary); font-size: 14px; }
.tool-item span { color: var(--text-secondary); font-size: 13px; line-height: 1.5; }

.tip-list { display: grid; gap: 10px; }
.tip-item { display: flex; gap: 12px; align-items: flex-start; padding: 12px 16px; background: var(--glass-bg); border: 1px solid var(--border); border-radius: 10px; }
.tip-num { width: 28px; height: 28px; border-radius: 8px; background: var(--accent-gradient); color: white; display: grid; place-items: center; font-size: 14px; font-weight: 700; flex-shrink: 0; }
.tip-item div { font-size: 14px; color: var(--text-secondary); line-height: 1.6; }
.tip-item div strong { color: var(--text-primary); }

.steps-list { display: grid; gap: 8px; }
.step-item { padding: 10px 14px; background: var(--glass-bg); border: 1px solid var(--border); border-radius: 8px; font-size: 14px; color: var(--text-secondary); line-height: 1.6; }
.step-item strong { color: var(--text-primary); }

.case-card { padding: 24px; border-radius: 16px; margin-top: 16px; }
.case-card h4 { font-size: 18px; font-weight: 700; color: var(--text-primary); margin: 0 0 16px; }
.case-steps { display: grid; gap: 10px; }
.case-step { display: flex; gap: 12px; align-items: flex-start; padding: 12px 16px; background: var(--glass-bg); border: 1px solid var(--border); border-radius: 10px; }
.case-num { width: 32px; height: 32px; border-radius: 8px; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: white; display: grid; place-items: center; font-size: 13px; font-weight: 700; flex-shrink: 0; }
.case-step div { font-size: 14px; color: var(--text-secondary); line-height: 1.6; }
.case-step div strong { color: var(--text-primary); }
.case-tools { font-size: 12px; color: var(--text-muted); margin-top: 2px; }
.case-cost { margin-top: 16px; padding: 14px 18px; background: color-mix(in srgb, #2ecc71 8%, var(--glass-bg)); border: 1px solid color-mix(in srgb, #2ecc71 20%, transparent); border-radius: 10px; }
.case-cost strong { display: block; color: #2ecc71; font-size: 15px; margin-bottom: 4px; }
.case-cost span { font-size: 13px; color: var(--text-secondary); }

.faq-item { padding: 14px 16px; border: 1px solid var(--border); border-radius: 10px; margin-bottom: 8px; background: var(--glass-bg); }
.faq-item strong { color: var(--text-primary); font-size: 14px; }
.faq-item p { color: var(--text-secondary); margin: 6px 0 0; font-size: 14px; line-height: 1.7; }
.faq-item p code { font-size: 13px; background: var(--code-bg); padding: 2px 6px; border-radius: 4px; color: var(--accent); }

.page-footer { text-align: center; padding: 32px 0 0; color: var(--text-muted); font-size: 13px; border-top: 1px solid var(--border); margin-top: 32px; }
.page-footer a { color: var(--accent); }
.cross-links { margin-top: 10px; display: flex; justify-content: center; gap: 16px; flex-wrap: wrap; font-size: 13px; }
.cross-links a { color: var(--accent); text-decoration: none; }
.cross-links a:hover { text-decoration: underline; }

@media (max-width: 640px) {
  .compare-row { grid-template-columns: 80px 1fr 1fr; }
  .compare-row span { font-size: 11px; padding: 8px 6px; }
  .flow-diagram { flex-direction: column; }
  .flow-arrow { transform: rotate(90deg); }
  .quick-stats { gap: 20px; }
}
</style>
