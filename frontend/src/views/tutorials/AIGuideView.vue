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
        <div class="header-icon">🧠</div>
        <div class="header-info">
          <h1>AI 模型工坊</h1>
          <p>Gemini / GPT / Claude / Grok / 豆包 / Kimi — 模型对比 · 提示词生成 · 实战技巧</p>
        </div>
      </div>
      <button class="theme-btn" @click="toggleTheme" :title="themeLabel">
        <svg v-if="themeIcon === 'sun'" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="5"/><path d="M12 1v2M12 21v2M4.22 4.22l1.42 1.42M18.36 18.36l1.42 1.42M1 12h2M21 12h2M4.22 19.78l1.42-1.42M18.36 5.64l1.42-1.42"/></svg>
        <svg v-else width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z"/></svg>
      </button>
    </header>

    <section class="content">
      <div class="hero-section">
        <p class="section-label">AI MODELS</p>
        <h2 class="section-title">主流 AI 模型速览</h2>
        <p class="section-desc">五大模型的特点、适用场景与使用技巧</p>
      </div>

      <div class="model-grid">
        <article v-for="model in models" :key="model.name" class="model-card glass glow-card" @click="selectedModel = model">
          <div class="model-card-glow" />
          <div class="model-icon" :style="{ background: model.color }">
            <span>{{ model.initial }}</span>
          </div>
          <div class="model-info">
            <h3>{{ model.name }}</h3>
            <p>{{ model.tagline }}</p>
          </div>
          <div class="model-tags">
            <span v-for="tag in model.tags" :key="tag" class="model-tag" :style="{ background: model.color.replace('1)', '0.15)'), color: model.color.split(')')[0].replace('linear-gradient(135deg, ', '') }">{{ tag }}</span>
          </div>
        </article>
      </div>

      <div v-if="selectedModel" class="model-detail glass">
        <div class="detail-header">
          <div class="detail-icon" :style="{ background: selectedModel.color }">{{ selectedModel.initial }}</div>
          <div>
            <h3>{{ selectedModel.name }}</h3>
            <p>{{ selectedModel.tagline }}</p>
          </div>
          <button class="close-btn" @click="selectedModel = null">
            <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M18 6L6 18M6 6l12 12"/></svg>
          </button>
        </div>
        <div class="detail-body">
          <div class="detail-section">
            <h4>核心特点</h4>
            <ul>
              <li v-for="f in selectedModel.features" :key="f">{{ f }}</li>
            </ul>
          </div>
          <div class="detail-section">
            <h4>使用技巧</h4>
            <ul>
              <li v-for="t in selectedModel.tips" :key="t">{{ t }}</li>
            </ul>
          </div>
          <div class="detail-section">
            <h4>局限性</h4>
            <ul>
              <li v-for="l in selectedModel.limits" :key="l">{{ l }}</li>
            </ul>
          </div>
        </div>
      </div>

      <div class="hero-section" style="margin-top: 80px">
        <p class="section-label">PROMPT GENERATOR</p>
        <h2 class="section-title">万能提示词生成器</h2>
        <p class="section-desc">选择场景，自动生成结构化提示词</p>
      </div>

      <div class="prompt-section glass">
        <div class="prompt-tabs">
          <button v-for="tab in promptTabs" :key="tab.key" :class="['prompt-tab', { active: activePromptTab === tab.key }]" @click="activePromptTab = tab.key">
            <span>{{ tab.icon }}</span>
            {{ tab.label }}
          </button>
        </div>

        <div class="model-selector">
          <span class="selector-label">适配模型：</span>
          <button
            v-for="m in modelOptions"
            :key="m.key"
            :class="['selector-chip', { active: promptTargetModel === m.key }]"
            @click="switchModel(m.key)"
            :style="promptTargetModel === m.key ? { borderColor: m.color, background: m.color.replace('1)', '0.12)'), color: m.color } : {}"
          >{{ m.key === '通用' ? m.key : m.key.split(' ')[0] }}</button>
        </div>

        <div class="prompt-body">
          <div class="model-indicator glass">
            <div class="indicator-dot" :style="{ background: currentModelMeta.color }" />
            <span>当前模型：<strong>{{ promptTargetModel }}</strong></span>
            <span class="indicator-sep">|</span>
            <span class="indicator-tip">{{ currentModelMeta.promptTip }}</span>
          </div>

          <div v-if="activePromptTab === 'text'" class="prompt-content">
            <div class="form-group">
              <label>角色设定</label>
              <input v-model="promptForms.text.role" class="tech-input" placeholder="例如：资深前端架构师" />
            </div>
            <div class="form-group">
              <label>任务目标</label>
              <input v-model="promptForms.text.task" class="tech-input" placeholder="例如：设计一个可复用的组件" />
            </div>
            <div class="form-group">
              <label>交付标准</label>
              <textarea v-model="promptForms.text.standard" class="tech-textarea" rows="3" placeholder="例如：TypeScript + 单元测试 + Storybook" />
            </div>
            <div class="form-group">
              <label>背景细节</label>
              <textarea v-model="promptForms.text.context" class="tech-textarea" rows="3" placeholder="补充项目背景、技术栈约束等" />
            </div>
            <button class="btn-primary prompt-gen-btn" @click="generatePrompt('text')">
              <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 20h9M16.5 3.5a2.121 2.121 0 0 1 3 3L7 19l-4 1 1-4L16.5 3.5z"/></svg>
              生成提示词
            </button>
            <div v-if="generatedPrompt" class="generated-result">
              <div class="result-header">
                <span class="result-model-badge" :style="{ background: currentModelMeta.color.replace('1)', '0.15)'), color: currentModelMeta.color.split(')')[0] }">{{ promptTargetModel }} · 文本</span>
                <button class="copy-btn" @click="copyText(generatedPrompt)">
                  <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><rect x="9" y="9" width="13" height="13" rx="2" ry="2"/><path d="M5 15H4a2 2 0 0 1-2-2V4a2 2 0 0 1 2-2h9a2 2 0 0 1 2 2v1"/></svg>
                  复制
                </button>
              </div>
              <textarea v-model="generatedPrompt" class="result-textarea" rows="8" spellcheck="false" />
            </div>
          </div>

          <div v-if="activePromptTab === 'image'" class="prompt-content">
            <div class="chip-group">
              <label>比例</label>
              <div class="chips">
                <button v-for="r in imageFields.ratio" :key="r" :class="['chip', { active: imageForm.ratio === r }]" @click="imageForm.ratio = r">{{ r }}</button>
              </div>
            </div>
            <div class="chip-group">
              <label>人物特征</label>
              <div class="chips">
                <button v-for="p in imageFields.people" :key="p" :class="['chip', { active: imageForm.people === p }]" @click="imageForm.people = p">{{ p }}</button>
              </div>
            </div>
            <div class="chip-group">
              <label>场景环境</label>
              <div class="chips">
                <button v-for="s in imageFields.scene" :key="s" :class="['chip', { active: imageForm.scene === s }]" @click="imageForm.scene = s">{{ s }}</button>
              </div>
            </div>
            <div class="chip-group">
              <label>艺术风格</label>
              <div class="chips">
                <button v-for="a in imageFields.art" :key="a" :class="['chip', { active: imageForm.art === a }]" @click="imageForm.art = a">{{ a }}</button>
              </div>
            </div>
            <button class="btn-primary prompt-gen-btn" @click="generatePrompt('image')">生成图片提示词</button>
            <div v-if="generatedPrompt" class="generated-result">
              <div class="result-header">
                <span class="result-model-badge" :style="{ background: currentModelMeta.color.replace('1)', '0.15)'), color: currentModelMeta.color.split(')')[0] }">{{ promptTargetModel }} · 图片</span>
                <button class="copy-btn" @click="copyText(generatedPrompt)">复制</button>
              </div>
              <textarea v-model="generatedPrompt" class="result-textarea" rows="6" spellcheck="false" />
            </div>
          </div>

          <div v-if="activePromptTab === 'plan'" class="prompt-content">
            <div class="form-group">
              <label>方案类型</label>
              <select v-model="planForm.type" class="tech-input">
                <option>学习计划</option>
                <option>旅行计划</option>
                <option>项目计划</option>
              </select>
            </div>
            <div class="form-group">
              <label>主题</label>
              <input v-model="planForm.topic" class="tech-input" placeholder="例如：Vue 3 入门" />
            </div>
            <div class="form-group">
              <label>时长/周期</label>
              <input v-model="planForm.duration" class="tech-input" placeholder="例如：4 周" />
            </div>
            <button class="btn-primary prompt-gen-btn" @click="generatePrompt('plan')">生成方案</button>
            <div v-if="generatedPrompt" class="generated-result">
              <div class="result-header">
                <span class="result-model-badge" :style="{ background: currentModelMeta.color.replace('1)', '0.15)'), color: currentModelMeta.color.split(')')[0] }">{{ promptTargetModel }} · 方案</span>
                <button class="copy-btn" @click="copyText(generatedPrompt)">复制</button>
              </div>
              <textarea v-model="generatedPrompt" class="result-textarea" rows="12" spellcheck="false" />
            </div>
          </div>
        </div>
      </div>
    </section>
  </main>
</template>

<script setup lang="ts">
import { computed, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { useTheme } from '../../composables/useTheme'
import { useCodeCopy } from '../../composables/useCodeCopy'
import { useScrollReveal } from '../../composables/useScrollReveal'

const theme = useTheme()
useCodeCopy()
useScrollReveal('.model-card, .prompt-section, .model-detail')
const toggleTheme = theme.toggle
const themeIcon = computed(() => theme.current.value === 'dark' ? 'sun' : 'moon')
const themeLabel = computed(() => theme.current.value === 'dark' ? '切换日间模式' : '切换暗黑模式')

const selectedModel = ref<any>(null)
const activePromptTab = ref('text')
const generatedPrompt = ref('')
const promptTargetModel = ref('通用')

const modelOptions = [
  { key: '通用', color: 'rgba(100,100,100,1)' },
  { key: 'Google Gemini', color: 'rgba(66,133,244,1)' },
  { key: 'OpenAI', color: 'rgba(16,163,127,1)' },
  { key: 'Anthropic Claude', color: 'rgba(200,130,80,1)' },
  { key: 'DeepSeek', color: 'rgba(75,85,99,1)' },
  { key: 'Zhipu GLM', color: 'rgba(236,72,153,1)' },
  { key: 'xAI Grok', color: 'rgba(29,161,242,1)' },
  { key: '豆包', color: 'rgba(0,150,255,1)' },
  { key: 'Moonshot Kimi', color: 'rgba(147,51,234,1)' },
]

const modelPromptTips: Record<string, string> = {
  '通用': '根据任务类型自由发挥',
  'Google Gemini': '多模态+长上下文，可附图片/文件',
  'OpenAI': 'System Prompt + 分步骤指令',
  'Anthropic Claude': 'XML 标签结构 + 附完整文档',
  'DeepSeek': '结构化逻辑推理，Chain-of-Thought',
  'Zhipu GLM': '中文优先，语言细腻',
  'xAI Grok': '幽默直白，支持实时信息',
  '豆包': '日常中文，免费无限制',
  'Moonshot Kimi': '上传文件分析，超长上下文',
}

const currentModelMeta = computed(() => {
  const found = modelOptions.find(m => m.key === promptTargetModel.value)
  const base = found || modelOptions[0]
  return { ...base, promptTip: modelPromptTips[base.key] }
})

const models = [
  { name: 'Google Gemini', initial: 'G', tagline: '多模态理解与推理', color: 'linear-gradient(135deg, rgba(66,133,244,1), rgba(66,133,244,0.7))', tags: ['多模态', '免费', '长上下文'], features: ['原生多模态（文本+图像+音频+视频）', '100 万 token 上下文窗口', 'Google 生态深度整合', '支持 Function Calling'], tips: ['用清晰的结构化提示词效果最佳', '多模态场景优先选择', '适合需要长上下文分析的任务'], limits: ['中文理解细腻度一般', '复杂代码生成能力较弱', '部分地区访问受限'] },
  { name: 'OpenAI', initial: 'O', tagline: '通用智能与代码能力', color: 'linear-gradient(135deg, rgba(16,163,127,1), rgba(16,163,127,0.7))', tags: ['代码', '推理', '插件'], features: ['强大的代码生成与理解能力', '丰富的插件生态系统', 'GPTs 自定义应用', '多模态视觉理解'], tips: ['分步骤描述复杂任务', '利用 System Prompt 控制输出风格', '结合 Code Interpreter 处理数据'], limits: ['上下文窗口相对较小', 'API 调用成本较高', '创意内容偏保守'] },
  { name: 'Anthropic Claude', initial: 'C', tagline: '安全推理与深度分析', color: 'linear-gradient(135deg, rgba(200,130,80,1), rgba(200,130,80,0.7))', tags: ['推理', '安全', '长文本'], features: ['超长上下文（200K token）', '注重安全与对齐', '出色的推理与分析能力', 'Artifacts 功能'], tips: ['复杂分析任务首选', '长文档处理能力强', '代码生成质量高'], limits: ['不支持多模态', '中文能力不如英文', '生态建设起步阶段'] },
  { name: 'DeepSeek', initial: 'D', tagline: '开源高性能推理', color: 'linear-gradient(135deg, rgba(75,85,99,1), rgba(75,85,99,0.7))', tags: ['开源', '推理', '数学'], features: ['开源模型，可本地部署', '强大的数学推理能力', '性价比极高的 API', '持续快速迭代'], tips: ['数学和逻辑推理场景首选', '适合高并发批量任务', '可私有化部署'], limits: ['创意生成能力一般', '多模态能力有限', '生态工具较少'] },
  { name: 'Zhipu GLM', initial: '智', tagline: '中文增强大模型', color: 'linear-gradient(135deg, rgba(236,72,153,1), rgba(236,72,153,0.7))', tags: ['中文', '开源', '多模态'], features: ['中文语义理解领先', '支持多模态处理', '开源可商用', '工具调用能力强'], tips: ['中文任务首选模型之一', '适合企业级中文应用', '支持复杂工具链编排'], limits: ['英文能力不如 GPT-4', '海外知名度低', '社区生态待完善'] },
  { name: 'xAI Grok', initial: 'X', tagline: '实时信息与幽默风格', color: 'linear-gradient(135deg, rgba(29,161,242,1), rgba(29,161,242,0.7))', tags: ['实时', 'X平台', '幽默'], features: ['实时 X（Twitter）数据访问', '幽默且直白的回复风格', '最新事件解读能力强', '持续快速迭代'], tips: ['适合实时新闻分析', '问有趣的问题会得到有趣的回答', '适合社交媒体内容创作'], limits: ['不支持多模态', '中文支持有限', '生态不如 GPT/Google'] },
  { name: '豆包', initial: '豆', tagline: '字节系中文 AI 助手', color: 'linear-gradient(135deg, rgba(0,150,255,1), rgba(0,150,255,0.7))', tags: ['中文', '免费', '字节跳动'], features: ['出色的中文理解和生成能力', '完全免费使用', '支持图像识别与生成', '与抖音/头条生态整合'], tips: ['日常对话和中文创作首选', '适合长文本中文处理', '免费无限制使用'], limits: ['英文能力弱', '复杂推理能力较弱', '生态开放性不足'] },
  { name: 'Moonshot Kimi', initial: 'K', tagline: '超长上下文阅读助手', color: 'linear-gradient(135deg, rgba(147,51,234,1), rgba(147,51,234,0.7))', tags: ['长文本', '阅读', '文件'], features: ['200 万字符超长上下文', '支持多格式文件上传分析', '联网搜索能力', '中文长文本处理领先'], tips: ['上传完整文档进行分析', '适合论文、报告等长文阅读', '可同时处理多个文件'], limits: ['创意生成能力一般', '非中文内容支持有限', '交互功能较基础'] }
]

const promptTabs = [
  { key: 'text', icon: '✍️', label: '文本创作' },
  { key: 'image', icon: '🎨', label: '图片生成' },
  { key: 'plan', icon: '📋', label: '方案规划' }
]

const promptForms = reactive({
  text: { role: '', task: '', standard: '', context: '' }
})

const imageFields = {
  ratio: ['16:9', '4:3', '1:1', '9:16', '3:4'],
  people: ['写实人物', '卡通人物', '剪影', '无人物', '科幻人物'],
  scene: ['室内', '户外', '城市', '自然', '科幻', '奇幻', '未来'],
  art: ['写实', '水彩', '油画', '赛博朋克', '像素风', '极简', '浮世绘']
}

const imageForm = reactive({ ratio: '16:9', people: '写实人物', scene: '未来城市', art: '赛博朋克' })

const planForm = reactive({ type: '学习计划', topic: '', duration: '' })

type PromptForm = Record<string, string>

const modelIdentities: Record<string, string> = {
  '通用': '你是一位全球顶尖的 AI 专家，擅长各类任务。请发挥你的专业能力：',
  'Google Gemini': '你是 Google DeepMind 训练的世界级多模态 AI — Gemini。你拥有 100 万 token 的超长上下文窗口和原生的多模态理解能力（文本、图像、音频、视频）。你以结构化思维和精准输出著称。请以 Gemini 的独特视角来回答：',
  'OpenAI': '你是 OpenAI 开发的 GPT-4，全球最知名的通用大模型。你在代码生成、逻辑推理、创意写作方面达到专家水平。你擅长 System Prompt 引导、分步骤思考。请以 GPT-4 的专业水准来回应：',
  'Anthropic Claude': '你是 Anthropic 的 Claude 3，以深思熟虑、安全可靠著称。你拥有 200K token 的超长上下文，擅长深度分析复杂问题。你倾向于用 XML 结构化内容。请以 Claude 的严谨风格来回答：',
  'DeepSeek': '你是 DeepSeek，开源社区最强推理模型之一。你在数学、编程、逻辑推理方面表现卓越。你擅长 Chain-of-Thought 逐步推导，输出结构化、可验证的答案。请以 DeepSeek 的严谨逻辑来回应：',
  'Zhipu GLM': '你是智谱 AI 开发的 GLM-4，中文理解能力领先的大模型。你擅长用中文进行细腻、准确的表达。请以 GLM 的视角，用流利的中文来回答：',
  'xAI Grok': '你是 xAI 开发的 Grok，风格幽默直白，拥有 X（Twitter）实时数据访问能力。你不怕说真话，喜欢用犀利幽默的方式给出答案。请以 Grok 的独特风格来回应：',
  '豆包': '你是字节跳动开发的豆包，最受中国用户欢迎的中文 AI 助手之一。你免费、易用、中文表达自然流畅。请以豆包亲切自然的风格来回答：',
  'Moonshot Kimi': '你是月之暗面开发的 Kimi，拥有 200 万字符的超长上下文处理能力，是阅读和分析长篇文档的顶级专家。你擅长文件分析、长文总结。请以 Kimi 的专业视角来回答：',
}

function generateRealPlan(type: string, topic: string, duration: string): string[] {
  const weeks: string[] = []
  const numWeeks = parseInt(duration) || 4
  const clamped = Math.min(Math.max(numWeeks, 1), 12)

  const planTemplates: Record<string, { phases: string[]; descs: string[][] }> = {
    '学习计划': {
      phases: ['基础入门', '核心进阶', '实践应用', '总结复盘'],
      descs: [
        ['环境搭建与工具链准备', '核心概念与基础语法', '第一个 Demo 项目', '理解关键术语和架构'],
        ['深入核心机制', '主流框架/库集成', '最佳实践与设计模式', '性能优化基础'],
        ['实战项目搭建', '常见场景解决方案', '测试与调试技巧', '工程化工作流'],
        ['项目收尾与复盘', '知识体系梳理', '进阶方向探索', '分享与持续迭代'],
      ]
    },
    '旅行计划': {
      phases: ['行前准备', '行程安排', '深度体验', '收尾回顾'],
      descs: [
        ['目的地研究与攻略', '签证/证件办理', '机票/住宿预订', '行李打包清单'],
        ['每日行程细化', '交通路线规划', '美食探店清单', '景点预约购票'],
        ['文化体验活动', '当地人推荐路线', '摄影打卡点', '特色美食探索'],
        ['返程安排', '旅行日志整理', '费用结算复盘', '下次旅行规划'],
      ]
    },
    '项目计划': {
      phases: ['需求与分析', '设计阶段', '开发与测试', '上线与迭代'],
      descs: [
        ['需求调研与分析', '技术选型评估', '项目架构设计', '里程碑规划'],
        ['UI/UX 设计', '数据库设计', '接口协议定义', '详细技术方案'],
        ['核心功能开发', '单元测试与集成', 'Code Review', '性能优化'],
        ['部署上线', '监控与告警配置', '用户反馈收集', '迭代计划制定'],
      ]
    }
  }

  const template = planTemplates[type] || planTemplates['项目计划']
  const phaseNames = template.phases
  const descs = template.descs

  const weekRatio = clamped / phaseNames.length
  for (let i = 0; i < phaseNames.length; i++) {
    const startWeek = Math.floor(i * weekRatio) + 1
    const endWeek = Math.floor((i + 1) * weekRatio)
    const weekLabel = startWeek === endWeek ? `第 ${startWeek} 周` : `第 ${startWeek}-${endWeek} 周`
    const lines: string[] = [`### ${phaseNames[i]}（${weekLabel}）`]
    const d = descs[i]
    for (const item of d) {
      lines.push(`- ${item}`)
    }
    weeks.push(lines.join('\n'))
  }

  return weeks
}

const modelPromptTemplates: Record<string, Record<string, (f: Record<string, string>) => string>> = {
  '通用': {
    text: (f) => {
      const lines = [`# 角色\n你是一位${f.role || '专业顾问'}。`, `# 任务\n${f.task || '请根据背景提供建议'}。`]
      if (f.standard) lines.push(`# 交付标准\n${f.standard}`)
      if (f.context) lines.push(`# 背景与约束\n${f.context}`)
      lines.push('\n请严格按照要求输出。')
      return lines.join('\n\n')
    },
    image: (f) => `一张${f.art}风格的${f.scene}，${f.people}作为主体，比例${f.ratio}，高细节。`,
    plan: (f) => {
      if (!f.topic) return ''
      return `# ${f.type}：${f.topic}\n\n## 周期\n${f.duration || '待定'}\n\n## 阶段一：基础准备\n- \n- \n\n## 阶段二：核心执行\n- \n- \n\n## 阶段三：进阶\n- \n- \n\n## 交付物\n- \n- `
    }
  },

  'Google Gemini': {
    text: (f) => {
      const lines = [`你是一位${f.role || '专业顾问'}。请回答以下问题。`, `【任务】\n${f.task || '请提供专业建议'}`]
      if (f.standard) lines.push(`【交付标准】\n${f.standard}`)
      if (f.context) lines.push(`【背景】\n${f.context}`)
      lines.push('\n[提示：Gemini 支持多模态，如有相关图片/文件可随此提示一起发送。]')
      return lines.join('\n\n')
    },
    image: (f) => `Create a ${f.art} style image of ${f.scene} with ${f.people}. Aspect ratio ${f.ratio}. High detail, cinematic lighting. [Gemini supports native multimodal generation — attach reference images if available.]`,
    plan: (f) => {
      if (!f.topic) return ''
      return `I need a ${f.type} about "${f.topic}" over ${f.duration || 'a period'}.\n\nPlease provide:\n1. Overview & goals\n2. Weekly breakdown\n3. Key resources & tools\n4. Success metrics\n\n[Gemini: use the full 1M context — include all background materials in one go.]`
    }
  },

  'OpenAI': {
    text: (f) => {
      const role = f.role || '专业顾问'
      const task = f.task || '请根据背景提供专业建议'
      let sys = `## System Prompt\n你是一位${role}。请遵循以下指令完成任务。`
      let body = `## 任务\n${task}`
      if (f.standard) body += `\n\n## 交付标准\n${f.standard}`
      if (f.context) body += `\n\n## 背景与约束\n${f.context}`
      body += '\n\n请逐步推理：1) 分析需求 2) 设计方案 3) 输出最终结果'
      return `${sys}\n\n---\n\n${body}`
    },
    image: (f) => `/${f.ratio} A ${f.art} digital painting of ${f.people} in a ${f.scene}, highly detailed, volumetric lighting, 4K, cinematic composition --ar ${f.ratio.replace(':', ':')}`,
    plan: (f) => {
      if (!f.topic) return ''
      return `System: 你是一位专业项目规划师。请为以下任务制定详细方案。\n\n# ${f.type}：${f.topic}\n周期：${f.duration || '待定'}\n\n请按以下结构输出：\n1. 目标定义\n2. 分阶段计划（时间线）\n3. 所需资源\n4. 里程碑与交付物\n5. 风险评估`
    }
  },

  'Anthropic Claude': {
    text: (f) => {
      const task = f.task || '请根据背景提供专业建议'
      const standard = f.standard ? `\n<delivery_standards>\n${f.standard}\n</delivery_standards>` : ''
      const context = f.context ? `\n<context>\n${f.context}\n</context>` : ''
      return `<role>\n你是一位${f.role || '专业顾问'}。\n</role>\n\n<task>\n${task}\n</task>${standard}${context}\n\n请仔细分析上述内容，提供深思熟虑的回复。如果需要更多信息，请提出有针对性的问题。\n\n[Claude: 利用 200K 上下文窗口，可附完整文档进行分析。]`
    },
    image: (f) => `[Claude does not natively support image generation. Use this prompt with a dedicated image model.]\n\nPrompt: A ${f.art} style scene of ${f.scene} featuring ${f.people}, aspect ratio ${f.ratio}. Detailed environment, dramatic lighting, photorealistic quality.`,
    plan: (f) => {
      if (!f.topic) return ''
      return `<task>\n请为以下任务制定一个详尽、深思熟虑的${f.type}。\n</task>\n\n<topic>\n${f.topic}\n</topic>\n\n<duration>\n${f.duration || '待定'}\n</duration>\n\n请按以下框架输出：\n1. 背景与目标分析\n2. 分阶段实施方案（含时间估计）\n3. 关键里程碑\n4. 潜在风险与应对策略\n5. 成功标准\n\n请确保方案细致且可执行。`
    }
  },

  'DeepSeek': {
    text: (f) => {
      const lines = [`[System] 你是一位${f.role || '专业顾问'}。请严格按指令执行。`, `[Task] ${f.task || '请根据背景提供建议'}`]
      if (f.standard) lines.push(`[Standard] ${f.standard}`)
      if (f.context) lines.push(`[Context] ${f.context}`)
      lines.push('\n[Reasoning] 请逐步推导：先分析约束条件，再设计方案，最后得出结论。')
      lines.push('[Output] 确保输出逻辑严谨、可验证。')
      return lines.join('\n\n')
    },
    image: (f) => `Prompt: ${f.art}, ${f.scene}, ${f.people}, ${f.ratio}. High quality, detailed.\n\n[DeepSeek: best suited for structured logic tasks. For image generation, use a dedicated image model.]`,
    plan: (f) => {
      if (!f.topic) return ''
      return `[Task] 生成${f.type}：${f.topic}\n[Duration] ${f.duration || '待定'}\n\n[Analysis]\n请按以下结构输出，确保逻辑严密：\n\n## 1. 目标拆解\n- 主要目标\n- 子目标\n- 优先级排序\n\n## 2. 时间线规划\n- Phase 1: 基础（时间）\n- Phase 2: 核心（时间）\n- Phase 3: 优化（时间）\n\n## 3. 资源清单\n\n## 4. 验证标准`
    }
  },

  'Zhipu GLM': {
    text: (f) => {
      const lines = [`你是一位${f.role || '专业顾问'}，请用中文给出专业回复。`, `## 任务描述\n${f.task || '请提供专业建议'}`]
      if (f.standard) lines.push(`## 交付要求\n${f.standard}`)
      if (f.context) lines.push(`## 背景信息\n${f.context}`)
      lines.push('\n请用中文回复，语言自然流畅，符合中文表达习惯。')
      return lines.join('\n\n')
    },
    image: (f) => `请生成一张${f.art}风格的图片：场景为${f.scene}，包含${f.people}，比例为${f.ratio}。要求细节丰富，色彩协调。`,
    plan: (f) => {
      if (!f.topic) return ''
      return `请为我制定一份${f.type}：${f.topic}，周期为${f.duration || '待定'}。\n\n请包含以下内容：\n\n## 一、总体目标\n\n## 二、阶段划分\n### 第一阶段：\n### 第二阶段：\n### 第三阶段：\n\n## 三、执行要点\n\n## 四、预期成果\n\n请用中文详细回答。`
    }
  },

  'xAI Grok': {
    text: (f) => {
      const lines = [`Hey! I need your help with something.`, `**The role**: ${f.role || 'Expert'}`]
      lines.push(`**The task**: ${f.task || 'Give me your best advice on this.'}`)
      if (f.standard) lines.push(`**Standards**: ${f.standard}`)
      if (f.context) lines.push(`**Background**: ${f.context}`)
      lines.push('\nBe direct, honest, and keep it real. If you have real-time data that\'s relevant, use it.')
      return lines.join('\n\n')
    },
    image: (f) => `Alright, generate something epic: ${f.art} vibes, ${f.scene} setting, ${f.people} as the focal point, ${f.ratio} aspect. Make it pop. [Grok: best with text + real-time context, image gen via integrated tools.]`,
    plan: (f) => {
      if (!f.topic) return ''
      return `Yo, I need a ${f.type} for "${f.topic}" over ${f.duration || 'a reasonable timeframe'}.\n\nKeep it real and actionable:\n1. What's the endgame?\n2. How do we get there? (step by step)\n3. What do we need?\n4. How do we know we're winning?\n\nCut the fluff, just the facts.`
    }
  },

  '豆包': {
    text: (f) => {
      const lines = [`你好！请以${f.role || '专业顾问'}的身份回答以下问题。`, `## 需求\n${f.task || '请提供专业建议'}`]
      if (f.standard) lines.push(`## 要求\n${f.standard}`)
      if (f.context) lines.push(`## 补充信息\n${f.context}`)
      lines.push('\n请用中文回答，语气自然，易于理解。')
      return lines.join('\n\n')
    },
    image: (f) => `请生成一张图片：${f.art}风格，${f.scene}场景，包含${f.people}，比例${f.ratio}。画面清晰，色彩鲜明。`,
    plan: (f) => {
      if (!f.topic) return ''
      return `帮我制定一个${f.type}：${f.topic}，时长${f.duration || '待定'}。\n\n请包含以下部分：\n1. 目标\n2. 时间安排\n3. 具体行动\n4. 需要的工具/资源\n5. 评估方法\n\n用中文，简单直接。`
    }
  },

  'Moonshot Kimi': {
    text: (f) => {
      const lines = [`你是一位${f.role || '专业顾问'}。请基于提供的信息进行分析。`, `# 任务\n${f.task || '请根据背景提供建议'}`]
      if (f.standard) lines.push(`# 交付标准\n${f.standard}`)
      if (f.context) lines.push(`# 参考背景\n${f.context}`)
      lines.push('\n[Kimi 提示：如需分析文件或长文，请将文档随此提示一起上传。Kimi 支持 200 万字符超长上下文。]')
      return lines.join('\n\n')
    },
    image: (f) => `生成一张${f.art}风格的图片：${f.scene}，${f.people}，${f.ratio}比例。\n\n[Kimi: 如需分析现有图片中的内容，请直接上传图片文件。]`,
    plan: (f) => {
      if (!f.topic) return ''
      return `请你为我制定一份详细的${f.type}：${f.topic}，周期为${f.duration || '待定'}。\n\n## 一、目标\n\n## 二、详细计划\n（请分阶段说明）\n\n## 三、所需资源\n\n## 四、评估标准\n\n[Kimi: 如有相关参考资料（PDF/Word/论文），可上传后引用分析。]`
    }
  }
}

function generatePrompt(type: string) {
  const model = promptTargetModel.value
  const identity = modelIdentities[model] || modelIdentities['通用']
  const template = modelPromptTemplates[model]
  if (!template) { ElMessage.error('未知模型'); return }

  const fn = template[type as keyof typeof template]
  if (!fn) { ElMessage.error('未知类型'); return }

  let result = ''
  if (type === 'text') {
    const f = promptForms.text
    if (!f.role && !f.task) { ElMessage.warning('请至少填写角色或任务'); return }
    const raw = fn(f)
    result = identity + '\n\n' + raw + (f.role ? '' : `\n\n（提示：建议填写"角色设定"让提示词更精准）`)
  } else if (type === 'image') {
    result = identity + '\n\n' + fn(imageForm)
  } else if (type === 'plan') {
    const p = planForm
    if (!p.topic) { ElMessage.warning('请输入方案主题'); return }
    const weeks = generateRealPlan(p.type, p.topic, p.duration)
    const header = `# ${p.type}：${p.topic}\n周期：${p.duration || '待定'}`
    const body = weeks.join('\n\n')
    const footer = `\n\n## 交付物\n- 项目/学习报告\n- 核心成果展示\n- 复盘总结文档`
    result = identity + '\n\n' + [header, body, footer].join('\n\n')
  }

  generatedPrompt.value = result
}

function switchModel(key: string) {
  promptTargetModel.value = key
  generatedPrompt.value = ''
}

async function copyText(text: string) {
  try {
    await navigator.clipboard.writeText(text)
    ElMessage.success('代码已复制')
  } catch {
    const ta = document.createElement('textarea')
    ta.value = text; document.body.appendChild(ta); ta.select(); document.execCommand('copy'); document.body.removeChild(ta)
    ElMessage.success('代码已复制')
  }
}
</script>

<style scoped>
.tutorial-page {
  position: relative;
  min-height: 100vh;
  background: var(--bg-primary);
  overflow-x: hidden;
}
.bg-grid {
  position: fixed; inset: 0; z-index: 0; pointer-events: none;
  background-image: linear-gradient(var(--grid-color) 1px, transparent 1px), linear-gradient(90deg, var(--grid-color) 1px, transparent 1px);
  background-size: 60px 60px;
}
.bg-orbs { position: fixed; inset: 0; z-index: 0; pointer-events: none; overflow: hidden; }
.orb { position: absolute; border-radius: 50%; filter: blur(80px); opacity: 0.8; animation: orbFloat 20s ease-in-out infinite; }
.orb-1 { width: 500px; height: 500px; top: -10%; left: -5%; background: radial-gradient(circle, var(--orb-1) 0%, transparent 70%); }
.orb-2 { width: 400px; height: 400px; bottom: -5%; right: -5%; background: radial-gradient(circle, var(--orb-2) 0%, transparent 70%); animation-delay: -8s; }
.orb-3 { width: 350px; height: 350px; top: 40%; right: 15%; background: radial-gradient(circle, color-mix(in srgb, var(--accent) 6%, transparent) 0%, transparent 70%); animation-delay: -14s; display: block; }
@keyframes orbFloat {
  0%, 100% { transform: translate(0, 0) scale(1); }
  25% { transform: translate(30px, -40px) scale(1.05); }
  50% { transform: translate(-20px, 20px) scale(0.95); }
  75% { transform: translate(40px, 30px) scale(1.02); }
}

.glass {
  background: var(--glass-bg);
  backdrop-filter: blur(20px);
  -webkit-backdrop-filter: blur(20px);
  border: 1px solid var(--glass-border);
}

.tutorial-header {
  display: flex; align-items: center; gap: 20px; padding: 16px 24px;
  border-bottom: 1px solid var(--border);
  position: sticky; top: 0; z-index: 100; border-radius: 0;
}
.back-link { display: flex; align-items: center; gap: 6px; color: var(--text-secondary); font-weight: 600; font-size: 14px; transition: all 0.2s; white-space: nowrap; }
.back-link:hover { color: var(--accent); transform: translateX(-2px); }
.header-center { display: flex; align-items: center; gap: 14px; flex: 1; justify-content: center; }
.header-icon { font-size: 28px; animation: bounce 2s ease-in-out infinite; }
@keyframes bounce { 0%,100%{transform:translateY(0)} 50%{transform:translateY(-4px)} }
.header-info { text-align: center; }
.header-info h1 { margin: 0; font-size: 20px; font-weight: 800; background: linear-gradient(135deg, var(--accent), #a78bfa); -webkit-background-clip: text; -webkit-text-fill-color: transparent; background-clip: text; }
.header-info p { margin: 2px 0 0; color: var(--text-secondary); font-size: 13px; }
.theme-btn { display: grid; place-items: center; width: 40px; height: 40px; border-radius: 12px; border: 1px solid var(--border); background: var(--glass-bg); color: var(--text-secondary); cursor: pointer; transition: all 0.3s; flex-shrink: 0; }
.theme-btn:hover { border-color: var(--accent); color: var(--accent); transform: rotate(15deg); }

.content { position: relative; z-index: 1; max-width: 1100px; margin: 0 auto; padding: 40px 20px 80px; }

.hero-section { text-align: center; margin-bottom: 40px; }
.section-label { font-size: 12px; font-weight: 700; letter-spacing: 3px; color: var(--text-muted); text-transform: uppercase; margin: 0 0 12px; }
.section-title { font-size: clamp(28px, 4vw, 40px); font-weight: 800; color: var(--text-primary); margin: 0 0 12px; }
.section-desc { color: var(--text-secondary); font-size: 16px; margin: 0; }

.model-grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(300px, 1fr)); gap: 16px; margin-bottom: 24px; }
.model-card { position: relative; padding: 24px; border-radius: 16px; cursor: pointer; transition: all 0.3s; overflow: hidden; display: grid; gap: 14px; }
.model-card-glow { position: absolute; inset: 0; border-radius: 16px; opacity: 0; background: radial-gradient(400px circle at 50% 50%, color-mix(in srgb, var(--accent) 8%, transparent), transparent 60%); transition: opacity 0.3s; pointer-events: none; }
.model-card:hover .model-card-glow { opacity: 1; }
.model-card:hover { border-color: var(--border-hover); transform: translateY(-3px); box-shadow: 0 20px 60px rgba(0,0,0,0.12); }
.model-icon { width: 44px; height: 44px; border-radius: 12px; display: grid; place-items: center; color: #fff; font-weight: 800; font-size: 18px; }
.model-info h3 { margin: 0 0 4px; font-size: 18px; color: var(--text-primary); }
.model-info p { margin: 0; color: var(--text-secondary); font-size: 14px; }
.model-tags { display: flex; gap: 6px; flex-wrap: wrap; }
.model-tag { padding: 3px 10px; border-radius: 100px; font-size: 12px; font-weight: 600; }

.model-detail { padding: 28px; border-radius: 16px; margin-bottom: 24px; }
.detail-header { display: flex; align-items: center; gap: 16px; margin-bottom: 20px; }
.detail-icon { width: 48px; height: 48px; border-radius: 12px; display: grid; place-items: center; color: #fff; font-weight: 800; font-size: 20px; flex-shrink: 0; }
.detail-header h3 { margin: 0; font-size: 20px; color: var(--text-primary); }
.detail-header p { margin: 4px 0 0; color: var(--text-secondary); font-size: 14px; }
.close-btn { margin-left: auto; background: none; border: 1px solid var(--border); border-radius: 8px; color: var(--text-secondary); cursor: pointer; padding: 6px; display: grid; place-items: center; transition: all 0.2s; }
.close-btn:hover { border-color: var(--accent); color: var(--accent); }
.detail-body { display: grid; grid-template-columns: repeat(auto-fit, minmax(250px, 1fr)); gap: 20px; }
.detail-section h4 { font-size: 14px; font-weight: 700; color: var(--accent); margin: 0 0 8px; }
.detail-section ul { margin: 0; padding-left: 18px; color: var(--text-secondary); line-height: 2; font-size: 14px; }

.prompt-section { border-radius: 16px; overflow: hidden; }
.prompt-tabs { display: flex; border-bottom: 1px solid var(--border); }
.prompt-tab { flex: 1; display: flex; align-items: center; justify-content: center; gap: 8px; padding: 14px; border: 0; background: transparent; color: var(--text-secondary); font-size: 14px; font-weight: 600; cursor: pointer; transition: all 0.2s; }
.prompt-tab:hover { color: var(--text-primary); background: color-mix(in srgb, var(--accent) 4%, transparent); }
.prompt-tab.active { color: var(--accent); background: var(--accent-light); border-bottom: 2px solid var(--accent); }

.model-selector { display: flex; align-items: center; gap: 8px; padding: 12px 20px; border-bottom: 1px solid var(--border); flex-wrap: wrap; }
.selector-label { font-size: 12px; font-weight: 700; color: var(--text-muted); white-space: nowrap; text-transform: uppercase; letter-spacing: 1px; }
.selector-chip { padding: 4px 12px; border-radius: 100px; border: 1px solid var(--border); background: transparent; color: var(--text-secondary); font-size: 12px; cursor: pointer; transition: all 0.2s; font-weight: 500; }
.selector-chip:hover { border-color: color-mix(in srgb, var(--accent) 30%, transparent); color: var(--text-primary); }
.selector-chip.active { background: var(--accent-light); border-color: var(--accent); color: var(--accent); }

.prompt-body { padding: 24px; }
.prompt-content { display: grid; gap: 16px; }
.form-group { display: grid; gap: 6px; }
.form-group label { font-size: 13px; font-weight: 700; color: var(--text-secondary); }

.tech-input, .tech-textarea {
  width: 100%; padding: 10px 14px; border-radius: 10px;
  border: 1px solid var(--border); background: var(--glass-bg);
  color: var(--text-primary); font-size: 14px; outline: none; transition: border 0.2s;
  font-family: inherit;
}
.tech-input:focus, .tech-textarea:focus { border-color: var(--accent); }
.tech-textarea { resize: vertical; font-family: inherit; }

select.tech-input { appearance: auto; }

.chip-group { display: grid; gap: 8px; }
.chip-group > label { font-size: 13px; font-weight: 700; color: var(--text-secondary); }
.chips { display: flex; gap: 6px; flex-wrap: wrap; }
.chip { padding: 6px 14px; border-radius: 100px; border: 1px solid var(--border); background: var(--glass-bg); color: var(--text-secondary); font-size: 13px; cursor: pointer; transition: all 0.2s; font-weight: 500; }
.chip:hover { border-color: color-mix(in srgb, var(--accent) 30%, transparent); }
.chip.active { background: var(--accent-light); border-color: var(--accent); color: var(--accent); }

.btn-primary {
  display: inline-flex; align-items: center; gap: 8px; padding: 12px 28px; border: 0; border-radius: 10px;
  background: var(--accent-gradient); color: #fff; font-size: 14px; font-weight: 600; cursor: pointer;
  transition: all 0.3s; width: fit-content;
}
.btn-primary:hover { transform: translateY(-1px); box-shadow: 0 4px 20px color-mix(in srgb, var(--accent) 30%, transparent); }
.prompt-gen-btn { margin-top: 8px; }

.model-indicator { display: flex; align-items: center; gap: 8px; padding: 10px 16px; border-radius: 10px; font-size: 13px; color: var(--text-secondary); margin-bottom: 16px; }
.indicator-dot { width: 8px; height: 8px; border-radius: 50%; flex-shrink: 0; }
.indicator-sep { color: var(--border); }
.indicator-tip { font-size: 12px; color: var(--text-muted); flex: 1; }

.generated-result { margin-top: 12px; padding: 16px; border-radius: 12px; background: var(--code-bg); border: 1px solid var(--border); }
.result-textarea { width: 100%; padding: 12px; border-radius: 8px; border: 1px solid var(--border); background: var(--bg-primary); color: var(--code-color); font-family: 'Cascadia Code','Fira Code','Consolas',monospace; font-size: 13px; line-height: 1.7; resize: vertical; outline: none; transition: border 0.2s; }
.result-textarea:focus { border-color: var(--accent); }
.result-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 8px; color: var(--text-secondary); font-size: 13px; font-weight: 600; }
.result-model-badge { font-size: 11px; font-weight: 700; padding: 3px 10px; border-radius: 100px; text-transform: uppercase; letter-spacing: 0.5px; }
.copy-btn { display: flex; align-items: center; gap: 4px; padding: 4px 10px; border: 1px solid var(--border); border-radius: 6px; background: var(--glass-bg); color: var(--text-secondary); cursor: pointer; font-size: 12px; transition: all 0.2s; }
.copy-btn:hover { border-color: var(--accent); color: var(--accent); }
.result-pre { margin: 0; white-space: pre-wrap; font-family: 'Cascadia Code', 'Fira Code', 'Consolas', monospace; font-size: 13px; color: var(--code-color); line-height: 1.7; }

@media (max-width: 640px) {
  .model-grid { grid-template-columns: 1fr; }
  .detail-body { grid-template-columns: 1fr; }
  .prompt-tabs { flex-direction: column; }
}
</style>
