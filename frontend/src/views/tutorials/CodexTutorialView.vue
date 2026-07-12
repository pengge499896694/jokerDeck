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
          <div><strong>⚡</strong><span>终端 AI 代理</span></div>
          <div><strong>🆓</strong><span>开源免费</span></div>
          <div><strong>🏢</strong><span>企业级实战</span></div>
        </div>
      </div>

      <div class="sections-list">
        <div v-for="(sec, si) in sections" :key="sec.id" class="section-card glass glow-card">
          <div class="section-card-header" @click="toggleSection(sec.id)">
            <span class="section-icon">{{ sec.icon }}</span>
            <div class="section-title-wrap">
              <strong class="section-title-text">{{ sec.title }}</strong>
              <span class="section-subtitle">{{ sec.subtitle }}</span>
            </div>
            <svg class="section-chevron" :class="{open: openSections.includes(sec.id)}" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M6 9l6 6 6-6"/></svg>
          </div>
          <div class="section-card-body" v-show="openSections.includes(sec.id)">
            <div v-if="sec.id === 'm2'" class="ui-mockup" style="margin-bottom:20px">
              <div class="mockup-browser">
                <div class="mockup-browser-bar">
                  <div class="mockup-dots"><div class="mockup-dot red"></div><div class="mockup-dot yellow"></div><div class="mockup-dot green"></div></div>
                  <div class="mockup-url">Terminal — codex</div>
                </div>
                <div class="mockup-content" style="background:#0d1117;padding:16px;min-height:200px;font-family:'Cascadia Code',monospace;font-size:13px;line-height:1.8">
                  <div style="color:#58a6ff">$ codex</div>
                  <div style="color:#8b949e;margin-top:8px">Welcome to Codex CLI v1.0.7</div>
                  <div style="color:#8b949e">Model: gpt-5-codex · Approval: on-request</div>
                  <div style="color:#8b949e;margin-top:8px">? Describe what you want to do:</div>
                  <div style="color:#cdd6f4;margin-top:4px">▸ 重构 src/api/users.ts，提取公共类型</div>
                  <div style="color:#8b949e;margin-top:8px">⚡ Analyzing project structure...</div>
                  <div style="color:#8b949e">⚡ Reading 3 files...</div>
                  <div style="color:#3fb950;margin-top:8px">✓ Proposing changes:</div>
                  <div style="color:#cdd6f4;padding-left:16px">→ Create src/types/user.ts</div>
                  <div style="color:#cdd6f4;padding-left:16px">→ Update src/api/users.ts</div>
                  <div style="color:#8b949e;margin-top:8px">[y]es [n]o [e]dit [a]pprove all</div>
                </div>
              </div>
              <p class="mockup-caption">Codex CLI 交互界面 — 终端 AI 代理</p>
            </div>
            <div class="module-body">
              <div v-for="(lesson, li) in sec.lessons" :key="li" class="lesson-block">
                <div class="lesson-head" @click="toggleLesson(sec.id, li)">
                  <span class="lesson-num">{{ pad(li + 1) }}</span>
                  <span class="lesson-title">{{ lesson.title }}</span>
                  <svg class="lesson-chevron" :class="{ open: openLessons[sec.id]?.includes(li) }" width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M6 9l6 6 6-6"/></svg>
                </div>
                <div class="lesson-body" v-show="openLessons[sec.id]?.includes(li)">
                  <p>{{ lesson.content }}</p>
                  <div v-if="lesson.code" class="code-block"><code>{{ lesson.code }}</code></div>
                  <div v-if="lesson.tip" class="tip-block">
                    <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                    {{ lesson.tip }}
                  </div>
                </div>
              </div>
            </div>
          </div>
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
  </main>
</template>

<script setup lang="ts">
import { computed, reactive, ref } from 'vue'
import { useTheme } from '../../composables/useTheme'
import { useCodeCopy } from '../../composables/useCodeCopy'
import { useScrollReveal } from '../../composables/useScrollReveal'

const theme = useTheme()
useCodeCopy()
useScrollReveal('.section-card, .lesson-block, .code-block, .tip-block')
const toggleTheme = theme.toggle
const themeIcon = computed(() => theme.current.value === 'dark' ? 'sun' : 'moon')
const themeLabel = computed(() => theme.current.value === 'dark' ? '切换日间模式' : '切换暗黑模式')

const openSections = ref(['m1'])
function toggleSection(id: string) { const i = openSections.value.indexOf(id); if (i >= 0) openSections.value.splice(i, 1); else openSections.value.push(id) }

const openLessons = reactive<Record<string, number[]>>({ m1: [0] })

function toggleLesson(modId: string, idx: number) {
  if (!openLessons[modId]) openLessons[modId] = []
  const i = openLessons[modId].indexOf(idx)
  if (i >= 0) openLessons[modId].splice(i, 1)
  else openLessons[modId].push(idx)
}

function pad(n: number) { return String(n).padStart(2, '0') }

const sections = [
  {
    id: 'm1', icon: '⚡', title: 'Codex 是什么', subtitle: '了解 OpenAI Codex CLI 的核心概念',
    lessons: [
      { title: 'Codex CLI 简介', content: 'Codex CLI 是 OpenAI 官方推出的终端 AI 编程代理，能在你的项目目录中读取代码、修改文件、执行命令。它基于 Rust 实现，性能出色，支持多种 AI 模型。', tip: 'Codex CLI 开源免费，GitHub 仓库：github.com/openai/codex' },
      { title: '与其他工具的区别', content: '聊天式 AI（如 ChatGPT）需要手动复制粘贴代码。IDE 插件（如 Copilot）只关注当前文件。Codex CLI 作为代理能自动扫描项目、理解架构、执行命令、修改文件，是真正的"项目级"AI 助手。' },
      { title: '应用场景', content: '代码审查、遗留系统文档化、批量重构、测试覆盖率提升、API 集成代码生成、数据库迁移脚本编写。适用于前端、后端、DevOps 等多种角色。' },
      { title: 'Codex 的工作方式', content: '通过终端交互，用自然语言描述需求，Codex 自动规划执行步骤、读取相关文件、生成变更、执行验证命令。可用 --ask-for-approval（untrusted/on-failure/on-request/never）配合 --sandbox（read-only/workspace-write/danger-full-access）控制审批与沙箱权限，用户始终掌控执行权。' },
    ]
  },
  {
    id: 'relay', icon: '🌐', title: '中转 API 配置（anyrouter）', subtitle: '通过 anyrouter.top 中转服务连接 Codex',
    lessons: [
      { title: '安装 Node.js', content: '确保 Node.js 版本 ≥ 18.0。如果未安装，访问 nodejs.org 下载安装，或使用 nvm 管理版本。', code: 'node --version', tip: '推荐使用 nvm 管理 Node.js 版本：nvm install 20 && nvm use 20' },
      { title: '安装 Codex CLI', content: '使用 npm 全局安装 OpenAI Codex CLI。', code: 'npm i -g @openai/codex\ncodex --version' },
      { title: '获取 Auth Token', content: '在 API 令牌页面点击「添加令牌」获得（以 sk- 开头）。名称随意，额度建议设为无限额度，其他保持默认设置即可。' },
      { title: '创建 config.toml', content: '创建 ~/.codex/config.toml 文件，配置 anyrouter.top 作为模型供应商。', code: 'model = "gpt-5-codex"\nmodel_provider = "anyrouter"\npreferred_auth_method = "apikey"\n\n[model_providers.anyrouter]\nname = "Any Router"\nbase_url = "https://anyrouter.top/v1"\nwire_api = "responses"', tip: '~/.codex 目录路径也可用 CODEX_HOME 环境变量指定' },
      { title: '创建 auth.json', content: '创建 ~/.codex/auth.json 文件，填入你申请的 API Key。', code: '{\n  "OPENAI_API_KEY":"这里换成你申请的 KEY"\n}' },
      { title: '启动 Codex', content: '进入项目目录，运行 codex 命令即可开始使用。', code: 'cd your-project-folder\ncodex' },
    ]
  },
  {
    id: 'm2', icon: '📥', title: '环境搭建与配置', subtitle: '快速安装 Codex 并完成配置',
    lessons: [
      { title: '前置准备（新手必看）', content: '零基础按顺序准备好环境即可：先安装 Node.js/npm，然后 npm i -g @openai/codex（或用官方脚本安装）；API Key 从 platform.openai.com 获取，并设置 OPENAI_API_KEY 环境变量。', tip: '不想用 API Key 也可在首次运行 codex 时用 ChatGPT 账号登录。' },
      { title: '系统要求', content: '支持 macOS 12+、Linux（Ubuntu 20.04+/Debian 10+）、Windows 11（推荐 WSL2）。需要 Node.js 20+ 和至少 4GB 可用内存。', tip: 'Node.js 推荐使用 nvm 管理版本：nvm install 20 && nvm use 20' },
      { title: '安装 Codex CLI', content: '使用 npm 全局安装：npm install -g @openai/codex。安装后验证：codex --version。macOS 也可用 Homebrew：brew install codex（Homebrew 名称以官方为准，也可用 npm 安装）', code: 'npm install -g @openai/codex\ncodex --version' },
      { title: '登录方式', content: 'Codex CLI 支持两种登录方式：1) ChatGPT 账号登录（直接使用 ChatGPT 订阅权益）2) OpenAI API Key 登录（按量计费）。首次运行 codex 会自动进入登录流程。', code: '# 方式一：ChatGPT 登录（推荐）\ncodex\n\n# 方式二：API Key 登录\nexport OPENAI_API_KEY="sk-..."\ncodex' },
      { title: '配置文件', content: '用户级配置位于 ~/.codex/config.toml，项目级配置放在 .codex/config.toml（优先级更高）。支持自定义 model_provider 和 base_url，可接入第三方 API 网关。', code: '# ~/.codex/config.toml\nmodel = "gpt-5-codex"\nmodel_provider = "openai"\n\n# 自定义 provider 示例\n[model_providers.custom]\nname = "Custom API"\nbase_url = "https://your-endpoint/v1"\nenv_key = "CUSTOM_API_KEY"' },
    ]
  },
  {
    id: 'm3', icon: '💬', title: '提示词工程', subtitle: '掌握与 Codex 高效沟通的核心技巧',
    lessons: [
      { title: '提示词基本结构', content: '一个好的提示词包含四个要素：角色（你是谁）、目标（想要什么）、约束（边界条件）、验收标准（怎样算完成）。例如："你是一个资深 TypeScript 开发者。重构这个函数使其支持泛型。不要改变对外接口。确保通过现有测试。"', tip: '提示词越具体，Codex 的产出质量越高。"把这段代码改好"远不如"提取成独立函数，加 JSDoc，处理边界 case"。' },
      { title: '基本使用方式', content: '直接在命令行传入提示词，或用 codex 进入交互模式。Codex 会自动读取当前目录的代码作为上下文。', code: '# 一次性任务\ncodex "解释这个项目的架构"\n\n# 进入交互模式\ncodex\n\n# 指定审批策略\ncodex --ask-for-approval on-request "重构这个模块"' },
      { title: '审批与沙箱', content: '审批与权限由两个参数控制：--ask-for-approval 决定何时请求你批准（untrusted/on-failure/on-request/never），--sandbox 决定读写与命令权限范围（read-only/workspace-write/danger-full-access）。便捷标志 --full-auto 相当于「工作区可写 + 命令失败才询问」，适合放手让 Codex 自动完成任务。', code: '# 只读分析，任何写操作/命令都要批准\ncodex --ask-for-approval untrusted --sandbox read-only "审查这个模块"\n\n# 工作区内自动读写，命令失败时才询问\ncodex --ask-for-approval on-failure --sandbox workspace-write "修复这个 bug"\n\n# 便捷全自动（工作区可写、低打扰）\ncodex --full-auto "运行测试并修复失败用例"' },
      { title: 'AGENTS.md 项目规范', content: '在项目根目录创建 AGENTS.md 文件，定义项目规范、技术栈、编码约定等。Codex 会自动读取作为系统提示词的一部分，确保输出符合团队规范。', code: '# AGENTS.md 示例\n## Tech Stack\n- Frontend: Vue 3 + TypeScript\n- Backend: Node.js + Express\n\n## Conventions\n- 使用函数式组件\n- API 遵循 RESTful 规范\n- 所有公共函数必须有 JSDoc' },
    ]
  },
  {
    id: 'm4', icon: '📁', title: '项目管理与上下文', subtitle: '让 Codex 深入理解你的项目',
    lessons: [
      { title: 'AGENTS.md 最佳实践', content: 'AGENTS.md 是 Codex 理解项目的核心文件，包含：技术栈与版本、目录结构说明、编码规范与风格、常用命令与脚本、API 设计约定。维护好这个文件能显著提升 Codex 的输出质量。', code: '## Tech Stack\n- Frontend: Vue 3 + TypeScript + Pinia\n- Backend: Node.js + Express + Prisma\n- Database: PostgreSQL 15\n\n## Conventions\n- 使用函数式组件，不使用 Options API\n- API 路由遵循 RESTful 规范\n- 所有公共函数必须有 JSDoc' },
      { title: '多项目管理', content: 'Codex 支持多项目独立配置。每个项目可以有自己的 AGENTS.md 和 .codex/config.toml。适合同时维护多个微服务或 monorepo 中多个 package 的团队。' },
      { title: '持续更新上下文', content: '随着项目演进，需要定期更新 AGENTS.md。建议在重大架构变更、新增技术栈、重构核心模块后更新文件，保持 Codex 对项目的理解准确。' },
      { title: 'Profile 切换', content: '使用 --profile 参数可以在不同配置之间切换，方便在开发/测试/生产环境或不同 AI 提供商之间快速切换。', code: 'codex --profile production "部署检查"\ncodex --profile staging "测试新功能"' },
    ]
  },
  {
    id: 'm5', icon: '🔍', title: '代码理解与质量', subtitle: '利用 Codex 进行代码分析和质量把控',
    lessons: [
      { title: '代码审查', content: '使用 Codex 审查代码变更，让 Codex 分析 git diff，检查潜在 bug、安全漏洞和性能问题。适合作为 CI 流程的一环，在 PR 提交前自动审查。', tip: '搭配 Git hooks 使用效果更佳，在 pre-commit 或 pre-push 时自动触发审查。' },
      { title: '遗留代码分析', content: '接手旧项目时，让 Codex 帮你快速理解代码结构、识别未使用的代码、检测潜在的技术债务。', code: 'codex "分析这个项目的依赖关系，找出循环依赖和过度耦合的模块"' },
      { title: '自动生成文档', content: 'Codex 可以根据代码自动生成文档，支持 JSDoc、OpenAPI/Swagger、README 等多种格式。', code: 'codex "为 src/services 目录下的所有函数生成 API 文档"' },
      { title: '测试覆盖率提升', content: '让 Codex 自动分析未覆盖的代码路径并生成测试用例，可以指定测试框架和覆盖率目标。', code: 'codex "为 src/api/users.ts 编写集成测试，覆盖成功和失败场景"' },
    ]
  },
  {
    id: 'm6', icon: '⚙️', title: '任务自动化', subtitle: '用 Codex 自动化重复性开发任务',
    lessons: [
      { title: '批量代码重构', content: '描述重构规则，Codex 自动执行。大规模重构前建议先用只读沙箱（--sandbox read-only）预览变更范围，确认无误后再放开权限执行。', tip: '使用 --sandbox workspace-write 配合 --ask-for-approval on-request，可自动修改文件，执行命令前仍会询问。' },
      { title: '数据库迁移', content: 'Codex 可以自动生成数据库迁移脚本，支持 Prisma、TypeORM、Sequelize 等 ORM。', code: 'codex "给 users 表添加 avatar_url 字段，更新相关 model 和 API"' },
      { title: 'API 集成代码生成', content: '根据 API 文档生成类型安全的客户端代码，支持 OpenAPI 3.x、GraphQL 等规范。', code: 'codex "根据 openapi.yaml 生成 TypeScript 客户端"' },
      { title: 'CI/CD 流水线集成', content: '将 Codex 集成到 CI/CD 流程中，实现自动化质量门禁。可以在 GitHub Actions 中配置 Codex 自动审查 PR 代码。', code: '# .github/workflows/codex-review.yml\nname: Codex Review\non: [pull_request]\njobs:\n  review:\n    runs-on: ubuntu-latest\n    steps:\n      - uses: actions/checkout@v4\n      - uses: actions/setup-node@v4\n      - run: npm install -g @openai/codex\n      - run: codex --full-auto "审查本次 PR 的代码变更"' },
    ]
  },
  {
    id: 'm7', icon: '🏢', title: '企业最佳实践', subtitle: '团队协作与规模化落地经验',
    lessons: [
      { title: '团队接入策略', content: '建议分阶段接入：先选一个项目试点（2 周），再推广到核心团队（1 个月），最后全部门覆盖。初期以"辅助代码审查"和"文档生成"为切入点，ROI 立竿见影。', tip: '设定量化指标：代码审查时间缩短%、测试覆盖率提升%、新人上手天数减少%。' },
      { title: '统一规范管理', content: '在组织级别维护统一的 AGENTS.md 模板，包含编码规范、安全规则、命名约定、Git 提交规范等。确保 Codex 在所有项目中输出一致的代码风格。' },
      { title: '安全与权限控制', content: 'API 密钥存储在本地配置或环境变量中。建议使用 .gitignore 排除敏感文件。企业可配置内部 API 网关统一管理访问。', code: '# .gitignore\n.codex/\n.env*\n*.key\n*.pem' },
      { title: 'ROI 度量与复盘', content: '定期复盘 Codex 的实际效果：统计每周减少的重复性工作量、代码审查速度提升、bug 发现率等。建议每月进行一次团队回顾，收集反馈并优化 AGENTS.md 配置。' },
    ]
  },
  {
    id: 'm8', icon: '❓', title: '故障排查与 FAQ', subtitle: '常见问题与解决方案',
    lessons: [
      { title: '安装与配置问题', content: '"command not found" — 检查 npm 全局安装路径是否在 PATH 中。运行 npm config get prefix 查看全局安装前缀（全局 bin 就在该目录下）。"API key 无效" — 检查 OPENAI_API_KEY 环境变量是否正确设置。' },
      { title: '输出质量问题', content: '检查 AGENTS.md 是否完整，补充项目上下文。尝试切换不同模型。复杂任务拆分为多个小步骤。在提示词中增加具体示例。', tip: 'Codex 的输出质量与提示词质量强相关，花时间打磨提示词是最高杠杆的操作。' },
      { title: '性能问题', content: '大型项目建议在 AGENTS.md 中标记核心目录。分模块处理，避免一次性分析整个 monorepo。' },
      { title: '网络问题', content: '国内用户可能遇到网络连接问题，建议配置代理或使用第三方 API 网关。可以在 config.toml 中配置自定义 base_url。', code: '# ~/.codex/config.toml\nmodel = "gpt-5-codex"\nmodel_provider = "custom"\n\n[model_providers.custom]\nname = "Custom Gateway"\nbase_url = "https://your-gateway.com/v1"\nenv_key = "GATEWAY_API_KEY"' },
    ]
  }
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

.sections-list { display: grid; gap: 16px; }
@keyframes fadeIn { from { opacity: 0; transform: translateY(-4px); } to { opacity: 1; transform: translateY(0); } }
.section-card { border-radius: 16px; overflow: hidden; }
.section-card-header { display: flex; align-items: center; gap: 14px; padding: 18px 20px; cursor: pointer; transition: background 0.2s; user-select: none; }
.section-card-header:hover { background: color-mix(in srgb, var(--accent) 4%, transparent); }
.section-icon { font-size: 24px; flex-shrink: 0; }
.section-title-wrap { flex: 1; }
.section-title-text { display: block; font-size: 16px; font-weight: 700; color: var(--text-primary); }
.section-subtitle { display: block; font-size: 13px; color: var(--text-muted); margin-top: 2px; }
.section-chevron { color: var(--text-muted); transition: transform 0.3s; flex-shrink: 0; }
.section-chevron.open { transform: rotate(180deg); }
.section-card-body { padding: 0 20px 20px; animation: fadeIn 0.25s ease; }

.module-body { display: grid; gap: 4px; }
.lesson-block { border: 1px solid var(--border); border-radius: 12px; overflow: hidden; }
.lesson-head { display: flex; align-items: center; gap: 10px; padding: 12px 16px; cursor: pointer; transition: background 0.2s; user-select: none; }
.lesson-head:hover { background: color-mix(in srgb, var(--accent) 3%, transparent); }
.lesson-num { display: grid; place-items: center; width: 22px; height: 22px; border-radius: 6px; background: var(--glass-bg); border: 1px solid var(--border); font-size: 10px; font-weight: 700; color: var(--text-muted); flex-shrink: 0; }
.lesson-title { flex: 1; font-size: 14px; font-weight: 600; color: var(--text-primary); }
.lesson-chevron { color: var(--text-muted); transition: transform 0.3s; flex-shrink: 0; }
.lesson-chevron.open { transform: rotate(180deg); }
.lesson-body { padding: 0 16px 16px 48px; animation: fadeIn 0.2s ease; }
.lesson-body p { color: var(--text-secondary); line-height: 1.8; font-size: 14px; margin: 0 0 12px; }
.lesson-body p strong { color: var(--text-primary); }

.code-block { background: var(--code-bg); border: 1px solid var(--border); border-radius: 12px; padding: 14px 16px; overflow-x: auto; margin-bottom: 12px; }
.code-block code { font-family: 'Cascadia Code','Fira Code','Consolas',monospace; font-size: 13px; color: var(--code-color); line-height: 1.7; white-space: pre; }

.tip-block { display: flex; align-items: flex-start; gap: 8px; padding: 10px 14px; border-radius: 8px; background: color-mix(in srgb, var(--accent) 6%, transparent); border: 1px solid color-mix(in srgb, var(--accent) 15%, transparent); font-size: 13px; color: var(--accent); line-height: 1.6; }
.tip-block svg { flex-shrink: 0; margin-top: 2px; }

.page-footer { text-align: center; padding: 32px 0 0; color: var(--text-muted); font-size: 13px; border-top: 1px solid var(--border); margin-top: 32px; }
.page-footer a { color: var(--accent); }
.cross-links { margin-top: 10px; display: flex; justify-content: center; gap: 16px; flex-wrap: wrap; font-size: 13px; }
.cross-links a { color: var(--accent); text-decoration: none; }
.cross-links a:hover { text-decoration: underline; }

@media (max-width: 800px) {
  .section-card-header { padding: 14px 16px; }
  .section-card-body { padding: 0 16px 16px; }
}
</style>
