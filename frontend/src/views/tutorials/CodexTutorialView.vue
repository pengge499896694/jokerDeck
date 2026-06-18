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
        <div class="header-icon">⚡</div>
        <div class="header-info">
          <h1>Codex 企业实战教程</h1>
          <p>从入门到交付 — AI 编程代理引导式学习</p>
        </div>
      </div>
      <button class="theme-btn" @click="toggleTheme" :title="themeLabel">
        <svg v-if="themeIcon === 'sun'" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="5"/><path d="M12 1v2M12 21v2M4.22 4.22l1.42 1.42M18.36 18.36l1.42 1.42M1 12h2M21 12h2M4.22 19.78l1.42-1.42M18.36 5.64l1.42-1.42"/></svg>
        <svg v-else width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z"/></svg>
      </button>
    </header>

    <section class="content">
      <div class="hero-section">
        <p class="section-label">ENTERPRISE CODEX</p>
        <h2 class="section-title">Codex 企业实战教程</h2>
        <p class="section-desc">AI 编程代理的引导式学习路径 — 提示词、代码理解、项目交付</p>
        <div class="quick-stats">
          <div><strong>8 模块</strong><span>系统课程</span></div>
          <div><strong>32 课</strong><span>实战内容</span></div>
          <div><strong>企业级</strong><span>最佳实践</span></div>
        </div>
      </div>

      <div class="progress-bar-wrap">
        <div class="progress-track">
          <div class="progress-fill" :style="{ width: overallProgress + '%' }" />
        </div>
        <span class="progress-label">{{ overallProgress }}% 完成</span>
      </div>

      <div class="layout">
        <aside class="sidebar glass glow-card">
          <div class="sidebar-label">课程目录</div>
          <button
            v-for="(mod, i) in modules"
            :key="mod.id"
            :class="['nav-item', { active: activeModule === mod.id, done: completedModules.includes(mod.id) }]"
            @click="goToModule(mod.id)"
          >
            <span class="nav-index">{{ completedModules.includes(mod.id) ? '✓' : pad(i + 1) }}</span>
            <div class="nav-text">
              <span class="nav-title">{{ mod.title }}</span>
              <span class="nav-lessons">{{ mod.lessons.length }} 课</span>
            </div>
          </button>
        </aside>

        <div class="main-area">
          <transition name="fade" mode="out-in">
            <div class="module-card glass glow-card" :key="activeModule">
              <div class="module-header">
                <span class="module-badge">模块 {{ moduleIndex + 1 }} / {{ modules.length }}</span>
                <h2>{{ currentModule.title }}</h2>
                <p>{{ currentModule.description }}</p>
              </div>

              <div class="module-body">
                <div v-for="(lesson, li) in currentModule.lessons" :key="li" class="lesson-block">
                  <div class="lesson-head" @click="toggleLesson(activeModule, li)">
                    <span class="lesson-num">{{ pad(li + 1) }}</span>
                    <span class="lesson-title">{{ lesson.title }}</span>
                    <svg class="lesson-chevron" :class="{ open: openLessons[activeModule]?.includes(li) }" width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M6 9l6 6 6-6"/></svg>
                  </div>
                  <div v-show="openLessons[activeModule]?.includes(li)" class="lesson-body">
                    <p>{{ lesson.content }}</p>
                    <div v-if="lesson.code" class="code-block"><code>{{ lesson.code }}</code></div>
                    <div v-if="lesson.tip" class="tip-block">
                      <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                      {{ lesson.tip }}
                    </div>
                  </div>
                </div>
              </div>

              <div class="module-actions">
                <button class="nav-btn" :disabled="moduleIndex === 0" @click="prevModule">
                  <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M19 12H5M12 19l-7-7 7-7"/></svg>
                  上一模块
                </button>
                <button v-if="moduleIndex < modules.length - 1" class="nav-btn primary" @click="nextModule">
                  下一模块
                  <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M5 12h14M12 5l7 7-7 7"/></svg>
                </button>
                <button v-else class="nav-btn success" @click="finishCourse">
                  <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M22 11.08V12a10 10 0 1 1-5.93-9.14"/><path d="M22 4L12 14.01l-3-3"/></svg>
                  完成课程
                </button>
              </div>
            </div>
          </transition>
        </div>
      </div>

      <footer class="page-footer">
        <p>基于 Codex 官方文档编写 — 教程内容为原创</p>
        <div class="cross-links">
          <span>相关教程：</span>
          <RouterLink to="/tool/opencode">OpenCode</RouterLink>
          <RouterLink to="/tool/ccswitch">CC Switch</RouterLink>
          <RouterLink to="/tool/codexpp">Codex++</RouterLink>
          <RouterLink to="/tool/claude-setup">Claude 配置</RouterLink>
          <RouterLink to="/tool/ai-short-drama">AI 短剧制作</RouterLink>
        </div>
      </footer>
    </section>

    <div v-if="showCongrats" class="congrats-overlay" @click="showCongrats = false">
      <div class="congrats-card glass" @click.stop>
        <div class="congrats-icon">🎉</div>
        <h2>恭喜完成所有模块！</h2>
        <p>你已经完成了 Codex 企业实战教程的全部内容。现在可以：</p>
        <div class="congrats-links">
          <RouterLink to="/" class="nav-btn primary">返回导航首页</RouterLink>
          <RouterLink to="/tool/opencode" class="nav-btn">OpenCode 教程</RouterLink>
          <RouterLink to="/tool/ccswitch" class="nav-btn">CC Switch</RouterLink>
          <RouterLink to="/tool/codexpp" class="nav-btn">Codex++</RouterLink>
        </div>
      </div>
    </div>
  </main>
</template>

<script setup lang="ts">
import { computed, reactive, ref } from 'vue'
import { useTheme } from '../../composables/useTheme'
import { useCodeCopy } from '../../composables/useCodeCopy'
import { useScrollReveal } from '../../composables/useScrollReveal'

const theme = useTheme()
useCodeCopy()
useScrollReveal('.module-card, .lesson-block, .code-block, .tip-block')
const toggleTheme = theme.toggle
const themeIcon = computed(() => theme.current.value === 'dark' ? 'sun' : 'moon')
const themeLabel = computed(() => theme.current.value === 'dark' ? '切换日间模式' : '切换暗黑模式')

const activeModule = ref('m1')
const completedModules = ref<string[]>([])
const showCongrats = ref(false)

const openLessons = reactive<Record<string, number[]>>({})

function toggleLesson(modId: string, idx: number) {
  if (!openLessons[modId]) openLessons[modId] = []
  const i = openLessons[modId].indexOf(idx)
  if (i >= 0) openLessons[modId].splice(i, 1)
  else openLessons[modId].push(idx)
}

function pad(n: number) { return String(n).padStart(2, '0') }

const modules = [
  {
    id: 'm1', title: 'Codex 是什么', description: '了解 AI 编程代理的核心概念与企业价值',
    lessons: [
      { title: 'AI 编程代理简介', content: 'Codex 是一个智能 AI 编程代理（Agent），运行在终端环境中。与传统代码补全工具不同，它能理解整个项目的上下文结构，自动分析代码依赖关系，并执行开发任务。企业团队可以用它加速开发、统一代码规范、降低新人上手成本。', tip: 'Codex 适合从 1 人到 100 人以上的团队，部署越早 ROI 越高。' },
      { title: '与传统工具的区别', content: '聊天式 AI（如 ChatGPT）需要手动复制粘贴代码，缺少项目感知。IDE 插件（如 Copilot）只关注当前文件，无法理解模块间依赖。Codex 作为代理（Agent）能自动扫描项目、理解架构、执行命令、修改文件，是真正的"项目级"AI 助手。' },
      { title: '企业应用场景', content: '代码审查自动化、遗留系统文档化、批量重构、测试覆盖率提升、新人 onboarding 加速、API 集成代码生成、数据库迁移脚本编写。适用于前端、后端、DevOps、数据工程等多种角色。' },
      { title: 'Codex 的工作方式', content: '通过终端 CLI 或 TUI 界面交互。用户用自然语言描述需求，Codex 自动规划执行步骤、读取相关文件、生成变更、执行验证命令。支持 Plan（仅输出方案）和 Build（直接执行）两种模式，用户始终掌控审批权。' },
    ]
  },
  {
    id: 'm2', title: '环境搭建与配置', description: '快速安装 Codex 并完成企业级配置',
    lessons: [
      { title: '系统要求', content: '支持 macOS 12+、Linux（内核 5.x+）、Windows 10/11（推荐 WSL2）。需要 Node.js 18+ 和至少 4GB 可用内存。企业环境建议使用 Linux 服务器或 macOS CI 节点。', tip: 'Node.js 推荐使用 nvm 管理版本：nvm install 20 / nvm use 20。Windows 用户用 nvm-windows。' },
      { title: '安装 Codex', content: '推荐使用 npm 全局安装：npm install -g codex-ai。安装后验证：codex --version。其他方式：pnpm add -g codex-ai、brew install codex-ai（macOS）。企业批量部署可通过内部 npm registry 或 Docker 镜像分发。' },
      { title: '配置文件结构', content: '配置文件位于 ~/.config/codex/config.json（macOS/Linux）或 %APPDATA%/codex/config.json（Windows）。也可以在每个项目根目录创建 codex.json 实现项目级配置，优先级高于全局配置。', code: '{\n  "provider": "openai",\n  "apiKey": "sk-...",\n  "model": "gpt-4",\n  "temperature": 0.2\n}' },
      { title: 'AI 提供商配置', content: 'Codex 支持多种 AI 提供商：OpenAI（GPT-4）、Anthropic（Claude）、Google（Gemini）等。企业可配置多个提供商，通过 .env 文件管理密钥，避免敏感信息泄露到代码仓库。建议为不同项目配置不同的模型。', code: '# .env\nCODEX_PROVIDER=anthropic\nANTHROPIC_API_KEY=sk-ant-...\nCODEX_MODEL=claude-3-opus-20240229' },
    ]
  },
  {
    id: 'm3', title: '提示词工程', description: '掌握与 Codex 高效沟通的核心技巧',
    lessons: [
      { title: '提示词基本结构', content: '一个好的提示词包含四个要素：角色（你是谁）、目标（想要什么）、约束（边界条件）、验收标准（怎样算完成）。例如："你是一个资深 TypeScript 开发者。重构这个函数使其支持泛型。不要改变对外接口。确保通过现有测试。"', tip: '提示词越具体，Codex 的产出质量越高。"把这段代码改好"远不如"提取成独立函数，加 JSDoc，处理边界 case"。' },
      { title: '上下文引用 @ 语法', content: '使用 @ 符号引用项目中的文件或目录，让 Codex 精确读取指定代码。例如："分析 @src/auth/middleware.ts 中的认证逻辑，提取出可复用的工具函数"。Codex 会自动解析引用的文件内容作为上下文。', code: 'codex "给 @src/api/users.ts 添加分页查询，参考 @src/api/posts.ts 的实现风格"' },
      { title: '分步骤描述复杂任务', content: '对于复杂任务，建议拆解为多个步骤。Codex 的 Plan 模式特别适合先出方案再执行。先在 Plan 模式下描述需求，审核方案后再切换到 Build 模式执行。这种方式适合代码审查严格的团队。', code: 'codex plan "为订单系统添加支付回调处理"\n# 审核 plan.md 后\ncodex build plan.md' },
      { title: '企业级提示词模板', content: '建议团队统一提示词模板，确保输出一致性。在项目根目录创建 .codex/prompts/ 目录，存放常用提示词模板。结合 AGENTS.md 文件定义项目规范，Codex 会自动读取作为系统提示词的一部分。' },
    ]
  },
  {
    id: 'm4', title: '项目管理与上下文', description: '让 Codex 深入理解你的项目',
    lessons: [
      { title: '项目初始化 /init', content: '在项目根目录运行 codex，然后在 TUI 中执行 /init 命令。Codex 会自动扫描项目结构、识别技术栈、分析依赖关系，生成 AGENTS.md 文件。这个文件记录项目上下文，建议提交到 Git 仓库，团队共享。', tip: 'AGENTS.md 首次生成后，建议手动补充业务术语和架构决策。' },
      { title: 'AGENTS.md 最佳实践', content: 'AGENTS.md 是 Codex 理解项目的核心文件，包含：技术栈与版本、目录结构说明、编码规范与风格、常用命令与脚本、API 设计约定、数据库 Schema 概览。维护好这个文件能显著提升 Codex 的输出质量。', code: '## Tech Stack\n- Frontend: Vue 3 + TypeScript + Pinia\n- Backend: Node.js + Express + Prisma\n- Database: PostgreSQL 15\n\n## Conventions\n- 使用函数式组件，不使用 Options API\n- API 路由遵循 RESTful 规范\n- 所有公共函数必须有 JSDoc' },
      { title: '多项目管理', content: 'Codex 支持多项目独立配置。每个项目可以有自己的 codex.json 和 AGENTS.md。通过 TUI 的多标签功能可以同时管理多个项目对话。适合同时维护多个微服务或 monorepo 中多个 package 的团队。' },
      { title: '持续更新上下文', content: '随着项目演进，需要定期更新 AGENTS.md。建议在重大架构变更、新增技术栈、重构核心模块后重新运行 /init。也可以在 AGENTS.md 中写入自动更新规则，让 Codex 在检测到大变更时提示更新。' },
    ]
  },
  {
    id: 'm5', title: '代码理解与质量', description: '利用 Codex 进行代码分析和质量把控',
    lessons: [
      { title: '代码审查自动化', content: '使用 Codex 审查代码变更：codex "审查本次 git diff，检查潜在 bug、安全漏洞和性能问题"。Codex 会逐行分析变更，给出改进建议。适合作为 CI 流程的一环，在 PR 提交前自动审查。', tip: '搭配 Git hooks 使用效果更佳，在 pre-commit 或 pre-push 时自动触发审查。' },
      { title: '遗留代码分析', content: '接手旧项目时，让 Codex 帮你快速理解代码：codex "分析 @src/legacy 目录，生成模块关系图和数据流"。Codex 会自动扫描代码结构、识别未使用的代码、检测潜在的技术债务。', code: 'codex "分析整个项目的依赖关系，找出循环依赖和过度耦合的模块，给出重构建议"' },
      { title: '自动生成文档', content: 'Codex 可以根据代码自动生成文档：codex "为 @src/services 目录下的所有函数生成 API 文档，Markdown 格式，包含参数、返回值、示例"。支持 JSDoc、OpenAPI/Swagger、README 等多种格式。' },
      { title: '测试覆盖率提升', content: '让 Codex 自动分析未覆盖的代码路径并生成测试用例：codex "分析 @src/utils/calculator.ts 的代码覆盖率盲区，补充单元测试"。可以指定测试框架（Vitest、Jest、Mocha）和覆盖率目标。', code: 'codex "为 @src/api/users.ts 编写集成测试，覆盖成功和失败场景，使用 supertest"' },
    ]
  },
  {
    id: 'm6', title: '任务自动化', description: '用 Codex 自动化重复性开发任务',
    lessons: [
      { title: '批量代码重构', content: '描述重构规则，Codex 自动执行：codex "将所有 any 类型替换为具体类型，保持逻辑不变"。支持自定义重构脚本，可以通过 .codex/rules/ 目录定义团队级重构规则。', tip: '大规模重构前先在 Plan 模式下预览变更范围，确认无误后再执行。' },
      { title: '数据库迁移', content: 'Codex 可以自动生成数据库迁移脚本：codex "给 users 表添加 avatar_url 字段，更新相关 model 和 API"。支持 Prisma、TypeORM、Sequelize 等 ORM。' },
      { title: 'API 集成代码生成', content: '根据 API 文档生成类型安全的客户端代码：codex "根据 openapi.yaml 生成 TypeScript 客户端，使用 fetch API，包含完整的类型定义"。支持 OpenAPI 3.x、GraphQL 等规范。', code: 'codex "读取 @docs/api-spec.yaml，为所有接口生成对应的 API 调用函数和 TypeScript 接口"' },
      { title: 'CI/CD 流水线集成', content: '将 Codex 集成到 CI/CD 流程中，实现自动化质量门禁。例如在 GitHub Actions 中配置 Codex 自动审查 PR 代码、生成变更日志、更新版本号。支持 GitLab CI、Jenkins、CircleCI 等主流 CI 平台。', code: '# .github/workflows/codex-review.yml\nname: Codex Review\non: [pull_request]\njobs:\n  review:\n    runs-on: ubuntu-latest\n    steps:\n      - uses: actions/checkout@v4\n      - run: npx codex review-git-diff' },
    ]
  },
  {
    id: 'm7', title: '企业最佳实践', description: '团队协作与规模化落地经验',
    lessons: [
      { title: '团队接入策略', content: '建议分阶段接入：先选一个项目试点（2 周），再推广到核心团队（1 个月），最后全部门覆盖。初期以"辅助代码审查"和"文档生成"为切入点，ROI 立竿见影。培养 1-2 名 Codex 专家作为内部推广大使。', tip: '设定量化指标：代码审查时间缩短%、测试覆盖率提升%、新人上手天数减少%。' },
      { title: '统一规范管理', content: '在组织级别维护一份 .codex/rules/ 规范目录，包含编码规范、安全规则、命名约定、Git 提交规范等。所有项目通过 symlink 或 Git submodule 引用。确保 Codex 在所有项目中输出一致的代码风格。' },
      { title: '安全与权限控制', content: 'Codex 不会自动上传代码到外部服务器。使用本地模型（如 Ollama）可完全离线运行。API 密钥存储在本地配置或环境变量中。建议配置 .codexignore 文件排除敏感目录。', code: '# .codexignore\nnode_modules/\ndist/\n.env*\nsecrets/\n*.key\n*.pem' },
      { title: 'ROI 度量与复盘', content: '定期复盘 Codex 的实际效果：统计每周减少的重复性工作量、代码审查速度提升、bug 发现率等。建议每月进行一次团队回顾，收集反馈并优化提示词模板和 AGENTS.md 配置。' },
    ]
  },
  {
    id: 'm8', title: '故障排查与 FAQ', description: '常见问题与解决方案',
    lessons: [
      { title: '安装与配置问题', content: '"command not found" — 检查 npm 全局安装路径是否在 PATH 中。运行 npm bin -g 查看路径，添加到 shell 配置文件。"API key 无效" — 检查提供商配置是否正确，确认密钥未过期。' },
      { title: '输出质量问题', content: '检查 AGENTS.md 是否完整，补充项目上下文。尝试切换不同模型（如从 GPT-4 切换到 Claude）。复杂任务拆分为多个小步骤。在提示词中增加具体示例。', tip: 'Codex 的输出质量与提示词质量强相关，花时间打磨提示词是最高杠杆的操作。' },
      { title: '性能问题', content: '大型项目建议在 AGENTS.md 中标记核心目录，减少不必要的扫描范围。在 .codexignore 中排除生成代码、第三方库等无关目录。分模块处理，避免一次性分析整个 monorepo。' },
      { title: '安全注意事项', content: 'Codex 的 /share 功能默认为手动触发，不会自动共享数据。定期检查配置中的 API 密钥安全性。使用本地模型可确保代码不出内网。及时更新 Codex 版本获取安全修复。' },
    ]
  }
]

const moduleIndex = computed(() => modules.findIndex(m => m.id === activeModule.value))
const currentModule = computed(() => modules[moduleIndex.value])

const overallProgress = computed(() => {
  return Math.round((completedModules.value.length / modules.length) * 100)
})

function goToModule(id: string) {
  if (!openLessons[id]) openLessons[id] = [0]
  activeModule.value = id
}

function nextModule() {
  const next = moduleIndex.value + 1
  if (next < modules.length) {
    if (!completedModules.value.includes(activeModule.value)) {
      completedModules.value.push(activeModule.value)
    }
    if (!openLessons[modules[next].id]) openLessons[modules[next].id] = [0]
    activeModule.value = modules[next].id
  }
}

function prevModule() {
  const prev = moduleIndex.value - 1
  if (prev >= 0) {
    activeModule.value = modules[prev].id
    if (!openLessons[modules[prev].id]) openLessons[modules[prev].id] = [0]
  }
}

function finishCourse() {
  if (!completedModules.value.includes(activeModule.value)) {
    completedModules.value.push(activeModule.value)
  }
  showCongrats.value = true
}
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

.content { position: relative; z-index: 1; max-width: 1100px; margin: 0 auto; padding: 32px 20px 80px; }
.hero-section { text-align: center; margin-bottom: 28px; }
.section-label { font-size: 12px; font-weight: 700; letter-spacing: 3px; color: var(--text-muted); text-transform: uppercase; margin: 0 0 12px; }
.section-title { font-size: 28px; font-weight: 800; color: var(--text-primary); margin: 0 0 8px; letter-spacing: -0.5px; }
.section-desc { color: var(--text-secondary); margin: 0 0 24px; font-size: 15px; }
.quick-stats { display: flex; justify-content: center; gap: 32px; flex-wrap: wrap; }
.quick-stats div { text-align: center; }
.quick-stats strong { display: block; font-size: 20px; font-weight: 800; color: var(--text-primary); }
.quick-stats span { font-size: 13px; color: var(--text-muted); }

.progress-bar-wrap { display: flex; align-items: center; gap: 14px; margin-bottom: 28px; }
.progress-track { flex: 1; height: 6px; border-radius: 3px; background: var(--border); overflow: hidden; }
.progress-fill { height: 100%; border-radius: 3px; background: var(--accent-gradient); transition: width 0.5s ease; }
.progress-label { font-size: 13px; font-weight: 700; color: var(--text-muted); white-space: nowrap; }

.layout { display: grid; grid-template-columns: 220px 1fr; gap: 20px; align-items: start; }

.sidebar { border-radius: 14px; padding: 12px; position: sticky; top: 90px; }
.sidebar-label { font-size: 11px; font-weight: 700; text-transform: uppercase; letter-spacing: 1.5px; color: var(--text-muted); padding: 4px 10px 8px; }
.nav-item { display: flex; align-items: center; gap: 10px; width: 100%; padding: 10px 10px; border: 0; border-radius: 10px; background: transparent; color: var(--text-secondary); cursor: pointer; text-align: left; transition: all 0.2s; font-family: inherit; }
.nav-item:hover { background: color-mix(in srgb, var(--accent) 5%, transparent); }
.nav-item.active { background: var(--accent-light); color: var(--accent); }
.nav-item.done .nav-index { background: var(--accent); color: #fff; border-color: var(--accent); }
.nav-index { display: grid; place-items: center; width: 24px; height: 24px; border-radius: 6px; border: 1px solid var(--border); font-size: 11px; font-weight: 700; flex-shrink: 0; }
.nav-text { flex: 1; }
.nav-title { display: block; font-size: 13px; font-weight: 600; }
.nav-lessons { display: block; font-size: 11px; color: var(--text-muted); margin-top: 1px; }

.main-area { min-height: 400px; }
.fade-enter-active, .fade-leave-active { transition: opacity 0.2s ease; }
.fade-enter-from, .fade-leave-to { opacity: 0; }

.module-card { border-radius: 16px; padding: 28px; }
.module-header { margin-bottom: 24px; }
.module-badge { display: inline-block; font-size: 11px; font-weight: 700; text-transform: uppercase; letter-spacing: 1px; color: var(--accent); padding: 3px 10px; border-radius: 100px; border: 1px solid var(--accent-light); margin-bottom: 10px; }
.module-header h2 { margin: 0 0 6px; font-size: 22px; color: var(--text-primary); }
.module-header p { margin: 0; color: var(--text-secondary); font-size: 14px; }

.module-body { display: grid; gap: 4px; }
.lesson-block { border: 1px solid var(--border); border-radius: 12px; overflow: hidden; }
.lesson-head { display: flex; align-items: center; gap: 10px; padding: 12px 16px; cursor: pointer; transition: background 0.2s; user-select: none; }
.lesson-head:hover { background: color-mix(in srgb, var(--accent) 3%, transparent); }
.lesson-num { display: grid; place-items: center; width: 22px; height: 22px; border-radius: 6px; background: var(--glass-bg); border: 1px solid var(--border); font-size: 10px; font-weight: 700; color: var(--text-muted); flex-shrink: 0; }
.lesson-title { flex: 1; font-size: 14px; font-weight: 600; color: var(--text-primary); }
.lesson-chevron { color: var(--text-muted); transition: transform 0.3s; flex-shrink: 0; }
.lesson-chevron.open { transform: rotate(180deg); }
.lesson-body { padding: 0 16px 16px 48px; }
.lesson-body p { color: var(--text-secondary); line-height: 1.8; font-size: 14px; margin: 0 0 12px; }
.lesson-body p strong { color: var(--text-primary); }

.code-block { background: var(--code-bg); border: 1px solid var(--border); border-radius: 12px; padding: 14px 16px; overflow-x: auto; margin-bottom: 12px; }
.code-block code { font-family: 'Cascadia Code','Fira Code','Consolas',monospace; font-size: 13px; color: var(--code-color); line-height: 1.7; white-space: pre; }

.tip-block { display: flex; align-items: flex-start; gap: 8px; padding: 10px 14px; border-radius: 8px; background: color-mix(in srgb, var(--accent) 6%, transparent); border: 1px solid color-mix(in srgb, var(--accent) 15%, transparent); font-size: 13px; color: var(--accent); line-height: 1.6; }
.tip-block svg { flex-shrink: 0; margin-top: 2px; }

.module-actions { display: flex; justify-content: space-between; margin-top: 24px; gap: 12px; }
.nav-btn { display: inline-flex; align-items: center; gap: 6px; padding: 10px 22px; border: 1px solid var(--border); border-radius: 10px; background: var(--glass-bg); color: var(--text-secondary); font-size: 14px; font-weight: 600; cursor: pointer; transition: all 0.2s; font-family: inherit; text-decoration: none; }
.nav-btn:hover:not(:disabled) { border-color: var(--accent); color: var(--accent); }
.nav-btn:disabled { opacity: 0.4; cursor: not-allowed; }
.nav-btn.primary { background: var(--accent-gradient); color: #fff; border: 0; }
.nav-btn.primary:hover { box-shadow: 0 4px 20px color-mix(in srgb, var(--accent) 30%, transparent); }
.nav-btn.success { background: linear-gradient(135deg, #059669, #10b981); color: #fff; border: 0; }
.nav-btn.success:hover { box-shadow: 0 4px 20px rgba(5,150,105,0.35); }

.page-footer { text-align: center; padding: 32px 0 0; color: var(--text-muted); font-size: 13px; border-top: 1px solid var(--border); margin-top: 32px; }
.page-footer a { color: var(--accent); }
.cross-links { margin-top: 10px; display: flex; justify-content: center; gap: 16px; flex-wrap: wrap; font-size: 13px; }
.cross-links a { color: var(--accent); text-decoration: none; }
.cross-links a:hover { text-decoration: underline; }

.congrats-overlay { position: fixed; inset: 0; z-index: 200; display: grid; place-items: center; background: rgba(0,0,0,0.5); backdrop-filter: blur(4px); padding: 20px; }
.congrats-card { max-width: 460px; width: 100%; padding: 48px 36px; border-radius: 20px; text-align: center; }
.congrats-icon { font-size: 56px; margin-bottom: 16px; }
.congrats-card h2 { margin: 0 0 12px; font-size: 24px; color: var(--text-primary); }
.congrats-card p { color: var(--text-secondary); font-size: 15px; margin: 0 0 24px; line-height: 1.6; }
.congrats-links { display: flex; gap: 12px; justify-content: center; flex-wrap: wrap; }

@media (max-width: 800px) {
  .layout { grid-template-columns: 1fr; }
  .sidebar { position: static; display: flex; flex-wrap: wrap; gap: 4px; padding: 8px; }
  .sidebar-label { display: none; }
  .nav-item { width: auto; }
  .nav-lessons { display: none; }
  .module-actions { flex-direction: column; }
  .nav-btn { justify-content: center; }
}
</style>
